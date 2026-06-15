/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * Represents a clue in the game. Contains information about the clue,
 * including its title, text, hint, information, image, latitude, and
 * longitude.
 */
data class Clue (
    val id: Int,
    @StringRes val title: Int,
    @StringRes val text: Int,
    @StringRes val hint: Int,
    @StringRes val info: Int,
    @DrawableRes val image: Int,
    val lat: Double,
    val long: Double
)