/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.geoquest.R
import com.example.geoquest.model.Clue
import com.example.geoquest.ui.components.ClueInfoTemplate

/**
 * Composable function for screen that displays a message to the user
 * when they have solved a clue and information about the location
 * clue they solved.
 */
@Composable
fun ClueSolvedScreen(
    topBar: @Composable () -> Unit,
    currentClue: Clue,
    timer: String,
    onContinue: () -> Unit
) {
    ClueInfoTemplate(
        topBar = topBar,
        title1 = stringResource(R.string.clue_solved_subtitle_1),
        title2 = stringResource(R.string.clue_solved_subtitle_2),
        currentClue = currentClue,
        timer = timer,
        buttonText = stringResource(R.string.continue_button),
        buttonAction = onContinue,
        modifier = Modifier
    )
}

@Composable
@Preview
fun ClueSolvedScreenPreview() {
    ClueSolvedScreen(
        topBar = {},
        currentClue = Clue(
            id = 1,
            title = R.string.clue_1_title,
            text = R.string.clue_1_text,
            hint = R.string.clue_1_hint,
            info = R.string.clue_1_info,
            image = R.drawable.durham_bulls_baseball_stadium,
            lat = 35.9915,
            long = -78.9049
        ),
        timer = "00:00",
        onContinue = {}
    )
}
