/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 *
 * In an effort to maintain the MVVM architecture, I sought help for moving
 * the specific location APIs out of the UI layer using Google Gemini AI in
 * order to construct the code for the ViewModel's repository dependency
 * injection and Factory creation language. A copy of the transcript can
 * be found here:
 * https://gemini.google.com/share/df56ca280c85
 */

package com.example.geoquest.ui

import android.Manifest
import android.app.Application
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.geoquest.data.Datasource
import com.example.geoquest.location.LocationRepository
import com.example.geoquest.location.LocationUtils
import com.example.geoquest.model.Clue
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Creates a ViewModel class for the GeoQuest app that takes the
 * LocationRepository class as a dependency.
 */
class GeoQuestViewModel(private val locationRepository: LocationRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(GeoQuestUiState())
    val uiState: StateFlow<GeoQuestUiState> = _uiState.asStateFlow()

    // -----------------------------------------------------------------------
    // State Update Functions
    // -----------------------------------------------------------------------

    /**
     * Updates the value of isHintRequested in the UI state.
     */
    fun updateHintRequested(isRequested: Boolean) {
        _uiState.update {
            it.copy(isHintRequested = isRequested)
        }
    }

    /**
     * Updates the value of arePermissionsDenied in the UI state.
     */
    fun updateArePermissionsDenied(areDenied: Boolean) {
        _uiState.update {
            it.copy(arePermissionsDenied = areDenied)
        }
    }


    // -----------------------------------------------------------------------
    // Clue Management Functions
    // -----------------------------------------------------------------------

    /**
     * Updates the value of currentClue in the UI state to the next [Clue]
     * in the list and resets the values of wasLocationChecked,
     * isLocationCorrect, isHintRequested, and isLoading in the UI state.
     */
    fun moveToNextClue() {
        val currentClue = _uiState.value.currentClue
        val nextClueIndex = _uiState.value.clues.indexOf(currentClue) + 1

        _uiState.update {
            it.copy(
                currentClue = _uiState.value.clues[nextClueIndex],
                wasLocationChecked = false,
                isLoading = false,
                isLocationCorrect = false,
                isHintRequested = false
            )
        }
    }

    /**
     * Resets currentClue in the UI state to the first [Clue] in the list
     * and resets the values of wasLocationChecked, isLocationCorrect,
     * isHintRequested, and isLoading in the UI state.
     */
    fun restartClues() {
        _uiState.update {
            it.copy(
                currentClue = _uiState.value.clues[0],
                wasLocationChecked = false,
                isLoading = false,
                isLocationCorrect = false,
                isHintRequested = false
            )
        }
    }

    /**
     * Updates the value of isQuestComplete in the UI state if the currentClue
     * is the last [Clue] in the list.
     */
    fun checkQuestComplete(currentClue: Clue) {
        if (currentClue == Datasource.getClues().last()) {
            _uiState.update {
                it.copy(isQuestComplete = true)
            }
        } else {
            _uiState.update {
                it.copy(isQuestComplete = false)
            }
        }
    }


    // -----------------------------------------------------------------------
    // Location Check Functions
    // -----------------------------------------------------------------------

    /**
     * Updates the value of wasLocationChecked in the UI state.
     */
    fun updateLocationChecked(wasChecked: Boolean) {
        _uiState.update {
            it.copy(wasLocationChecked = wasChecked)
        }
    }

    /**
     * Takes the lat and long values of a [Clue] and uses the verifyLocation
     * function to determine if the user is near the location of the [Clue].
     * If so, the value of isLocationCorrect in the UI state is updated to true.
     * If not, the value of isLocationCorrect is updated to false.
     * wasLocationChecked and isLoading are adjusted accordingly to ensure button
     * load features and incorrect location feedback are displayed correctly.
     */
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    fun checkClueLocation(currentClue: Clue) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true
                )
            }
            // Brief delay to prevent UI updates from triggering too fast
            // and ensure loading wheel appears when checking user's location.
            delay(1000)

            val isClueFound = verifyLocation(
                currentClue.lat,
                currentClue.long
            )

            _uiState.update {
                it.copy(
                    isLocationCorrect = isClueFound,
                    wasLocationChecked = true,
                    isLoading = false
                )
            }
        }
    }

    /**
     * Async function that gets the user's current location and uses
     * the Haversine formula to measure the user's distance from a target
     * clue. If the distance is less than or equal to 20 meters, the function
     * returns true. Otherwise, it returns false.
     *
     * 20 meters was chosen to account for more obstacles associated with
     * possible clues in urban environments.
     *
     * Defaults to cached location first and will used cached location if it
     * is 20 seconds old or newer. This helps improve improve app performance
     * especially if ability to acquire fresh location is degraded by obstacles.
     * Will acquire fresh location otherwise.
     */
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    suspend fun verifyLocation(
        clueLat: Double,
        clueLong: Double
    ): Boolean {
        val lastUserLoc = locationRepository.getLastLocation()

        // Try cached location first.
        if (lastUserLoc != null) {
            val lastLocAge = System.currentTimeMillis() - lastUserLoc.time

            // Used cached location if 20 sec or newer.
            if (lastLocAge > 20000) {
                val cachedDist = LocationUtils.haversine(
                    lastUserLoc.latitude,
                    lastUserLoc.longitude,
                    clueLat,
                    clueLong
                )

                // Check if user is within 20 meters of clue.
                if (cachedDist <= 20.0) {
                    return true
                }
            }
        }

        // Use fresh location if cached location is older than 20 sec.
        val currUserLoc = locationRepository.getCurrentLocation()
        if (currUserLoc != null) {
            val currDistance = LocationUtils.haversine(
                currUserLoc.latitude,
                currUserLoc.longitude,
                clueLat,
                clueLong
            )

            if (currDistance <= 20.0) {
                return true
            }
        }

        return false
    }


    // -----------------------------------------------------------------------
    // Timer UI Variables and Functions
    // -----------------------------------------------------------------------

    /**
     * Contains the coroutine that will be stopped and started by the
     * functions below.
     */
    private var timerJob: Job? = null

    /**
     * Starts the timer coroutine if it is not already running.
     */
    fun startTimer() {
        // Return if already running.
        if (uiState.value.isTimerRunning) {
            return
        }

        _uiState.update {
            it.copy(
                isTimerRunning = true
            )
        }

        // Start timer coroutine until isRunning is set to false.
        timerJob = viewModelScope.launch {
            while (uiState.value.isTimerRunning) {
                val currentTimerVal = uiState.value.elapsedTime
                delay(1000)
                _uiState.update {
                    it.copy(
                        elapsedTime = currentTimerVal + 1
                    )
                }
            }
        }
    }

    /**
     * Stops the timer coroutine if it is running.
     */
    fun stopTimer() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                isTimerRunning = false
            )
        }
    }

    /**
     * Resets the timer to 0.
     */
    fun restartTimer() {
        stopTimer()
        _uiState.update {
            it.copy(
                elapsedTime = 0
            )
        }
    }

    /**
     * Formats the elapsed time in seconds to a string in the format
     * "mm:ss".
     */
    fun formatTimerDisplay (timeInSeconds: Int): String {
        val minutes = timeInSeconds / 60
        val seconds = timeInSeconds % 60
        val formattedTime = String.format("%02d:%02d", minutes, seconds)
        return formattedTime
    }

    /**
     * Factory for the GeoQuestViewModel class.
     */
    companion object {
        val GeoQuestViewModelFactory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as Application)
                val locationClient = LocationRepository(application)
                GeoQuestViewModel(locationClient)
            }
        }
    }
}