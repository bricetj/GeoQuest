/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.location


import kotlin.math.*

/**
 * Contains a utility function to calculate the distance between two locations
 * using the Haversine formula.
 */
object LocationUtils {
    private const val EARTH_RADIUS_KM = 6371.0

    /**
     * Calculates the distance between two locations using the Haversine formula.
     */
    fun haversine(
        lat1: Double,
        long1: Double,
        lat2: Double,
        long2: Double
    ): Double {
        // Convert degrees to radians.
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(long2 - long1)
        val originLat = Math.toRadians(lat1)
        val destinationLat = Math.toRadians(lat2)

        // Apply the Haversine formula.
        val a = sin(dLat / 2).pow(2) +
                sin(dLon / 2).pow(2) *
                cos(originLat) * cos(destinationLat)
        val c = 2 * asin(sqrt(a))

        // Convert kilometers to meters for easier comparison.
        return (EARTH_RADIUS_KM * c) * 1000
    }
}