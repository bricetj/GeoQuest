/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui

import com.example.geoquest.data.Datasource
import com.example.geoquest.model.Clue

/**
 * Data class that represents the UI state of the GeoQuest app.
 */
data class GeoQuestUiState (
    val rules: List<Int> = Datasource.getRules(),
    val clues: List<Clue> = Datasource.getClues(),
    val currentClue: Clue = Datasource.getClues()[0],
    val isQuestComplete: Boolean = false,
    val arePermissionsDenied: Boolean = false,
    val isHintRequested: Boolean = false,
    val wasLocationChecked: Boolean = false,
    val isLocationCorrect: Boolean = false,
    val isLoading: Boolean = false,
    val elapsedTime: Int = 0,
    val isTimerRunning: Boolean = false
)