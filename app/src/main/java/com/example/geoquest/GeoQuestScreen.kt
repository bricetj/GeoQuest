/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest

import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.geoquest.ui.ClueScreen
import com.example.geoquest.ui.ClueSolvedScreen
import com.example.geoquest.ui.GeoQuestViewModel
import com.example.geoquest.ui.PermissionScreen
import com.example.geoquest.ui.QuestCompletedScreen
import com.example.geoquest.ui.StartScreen

/**
 * Enum class representing the different screens in the GeoQuest app.
 */
enum class GeoQuestScreen() {
    Permissions,
    Start,
    Clue,
    ClueSolved,
    QuestCompleted
}

/**
 * Composable function that creates a top app bar for the GeoQuest app
 * and implements the cancel and hint features.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeoQuestBar(
    viewModel: GeoQuestViewModel,
    onCancel: () -> Unit,
    isHintDisplayed: Boolean,
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        title = {
            Image(
                painter = painterResource(id = R.drawable.geoquest_topappbar_logo),
                contentDescription = null,
            )
        },
        navigationIcon = {
            IconButton(onClick = {
                onCancel()
                viewModel.restartClues()
                viewModel.restartTimer()
            }) {
                Icon(
                    imageVector = Icons.Default.Close,
                    tint = Color(0xFFF1F1F1),
                    contentDescription = "close",
                    modifier = Modifier
                        .size(30.dp)
                )
            }
        },
        actions = {
            if (isHintDisplayed) {
                IconButton(onClick = {
                    viewModel.updateHintRequested(true)
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                        tint = Color(0xFFF1F1F1),
                        contentDescription = "hint",
                        modifier = Modifier
                            .size(30.dp)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF212121),
        ),
        modifier = modifier
    )
}

/**
 * Composable function that creates a navigation graph for the GeoQuest app.
 */
@Composable
fun GeoQuestApp (
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val geoQuestViewModel: GeoQuestViewModel = viewModel(factory = GeoQuestViewModel.GeoQuestViewModelFactory)
    val geoQuestUiState = geoQuestViewModel.uiState.collectAsState()

    val rules = geoQuestUiState.value.rules
    val currentClue = geoQuestUiState.value.currentClue
    val isLocationCorrect = geoQuestUiState.value.isLocationCorrect
    val isQuestComplete = geoQuestUiState.value.isQuestComplete

    fun onCancel() {
        navController.navigate(GeoQuestScreen.Start.name) {
            popUpTo(GeoQuestScreen.Start.name) {
                inclusive = true
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = GeoQuestScreen.Permissions.name,
        modifier = Modifier
    ) {
        composable(route = GeoQuestScreen.Permissions.name) {
            // Check for location permission and navigate to Start screen if granted.
            LaunchedEffect(Unit) {
                val hasLocationPermission = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED

                if (hasLocationPermission) {
                    navController.navigate(GeoQuestScreen.Start.name) {
                        popUpTo(GeoQuestScreen.Permissions.name) {
                            inclusive = true
                        }
                    }
                    geoQuestViewModel.updateArePermissionsDenied(false)
                }
            }

            PermissionScreen(
                onPermissionGranted = {
                    navController.navigate(GeoQuestScreen.Start.name) {
                        popUpTo(GeoQuestScreen.Permissions.name) {
                            inclusive = true
                        }
                    }
                },
                onPermissionDenied = {
                    geoQuestViewModel.updateArePermissionsDenied(true)
                },
                onPopupDismiss = {
                    geoQuestViewModel.updateArePermissionsDenied(false)
                },
                arePermissionsDenied = geoQuestUiState.value.arePermissionsDenied
            )
        }

        composable(route = GeoQuestScreen.Start.name) {
            StartScreen(
                rules = rules,
                onStart = {
                    navController.navigate(GeoQuestScreen.Clue.name) {
                        popUpTo(GeoQuestScreen.Start.name) {
                            inclusive = true
                        }
                    }
                    geoQuestViewModel.startTimer()
                }
            )
        }

        composable(route = GeoQuestScreen.Clue.name) {
            // Check if location is correct and navigate to ClueSolved screen or
            // Quest completed screen (if last clue was solved).
            LaunchedEffect(isLocationCorrect, isQuestComplete) {
                geoQuestViewModel.checkQuestComplete(currentClue)

                // If not the last clue.
                if (isLocationCorrect && !isQuestComplete) {
                    navController.navigate(GeoQuestScreen.ClueSolved.name) {
                        popUpTo(GeoQuestScreen.Clue.name) {
                            inclusive = true
                        }
                    }
                    geoQuestViewModel.stopTimer()
                // If last clue.
                } else if (isLocationCorrect) {
                    navController.navigate(GeoQuestScreen.QuestCompleted.name) {
                        popUpTo(GeoQuestScreen.Clue.name) {
                            inclusive = true
                        }
                    }
                    geoQuestViewModel.stopTimer()
                }

                geoQuestViewModel.updateLocationChecked(false)
            }

            ClueScreen(
                topBar = {
                    GeoQuestBar(
                        onCancel = { onCancel() },
                        viewModel = geoQuestViewModel,
                        isHintDisplayed = true
                    )
                },
                currentClue = currentClue,
                timer = geoQuestViewModel.formatTimerDisplay(geoQuestUiState.value.elapsedTime),
                onFoundIt = {
                    geoQuestViewModel.checkClueLocation(currentClue)
                },
                wasLocationChecked = geoQuestUiState.value.wasLocationChecked,
                isLocationCorrect = isLocationCorrect,
                isHintRequested = geoQuestUiState.value.isHintRequested,
                onPopupDismiss = {
                    geoQuestViewModel.updateHintRequested(false)
                    geoQuestViewModel.updateLocationChecked(false)
                },
                isLoading = geoQuestUiState.value.isLoading
            )
        }

        composable(route = GeoQuestScreen.ClueSolved.name) {
            // Create a copy of the current clue to be passed to the ClueSolvedScreen.
            // Prevents app from showing next solved clue info when switching back to
            // Clue screen.
            val solvedClue = remember { currentClue }

            ClueSolvedScreen(
                topBar = {
                    GeoQuestBar(
                        onCancel = { onCancel() },
                        viewModel = geoQuestViewModel,
                        isHintDisplayed = false
                    )
                },
                currentClue = solvedClue,
                timer = geoQuestViewModel.formatTimerDisplay(geoQuestUiState.value.elapsedTime),
                onContinue = {
                    navController.navigate(GeoQuestScreen.Clue.name) {
                        popUpTo(GeoQuestScreen.ClueSolved.name) {
                            inclusive = true
                        }
                    }
                    geoQuestViewModel.moveToNextClue()
                    geoQuestViewModel.startTimer()
                }
            )
        }

        composable(route = GeoQuestScreen.QuestCompleted.name) {
            val solvedClue = remember { currentClue }

            QuestCompletedScreen(
                topBar = {
                    GeoQuestBar(
                        onCancel = { onCancel() },
                        viewModel = geoQuestViewModel,
                        isHintDisplayed = false
                    )
                },
                currentClue = solvedClue,
                timer = geoQuestViewModel.formatTimerDisplay(geoQuestUiState.value.elapsedTime),
                onHome = {
                    geoQuestViewModel.restartClues()
                    geoQuestViewModel.restartTimer()
                    navController.navigate(GeoQuestScreen.Start.name) {
                        popUpTo(GeoQuestScreen.QuestCompleted.name) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}