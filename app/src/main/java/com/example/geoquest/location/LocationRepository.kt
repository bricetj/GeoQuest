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

package com.example.geoquest.location

import android.Manifest
import android.content.Context
import android.location.Location
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.tasks.await

/**
 * Creates a class that can return the current or last known
 * location of a device using Google's FusedLocationProviderClient.
 */
class LocationRepository(private val context: Context) {
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    /**
     * Returns the current, precise location of a device.
     */
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    suspend fun getCurrentLocation(): Location? {
        return fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            null
        ).await()
    }

    /**
     * Returns the last known location of a device.
     */
    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    suspend fun getLastLocation(): Location? {
        return fusedLocationClient.lastLocation.await()
    }
}