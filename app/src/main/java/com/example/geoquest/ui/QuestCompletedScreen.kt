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
 * when they have completed the game and information about the final
 * clue they solved.
 */
@Composable
fun QuestCompletedScreen(
     topBar: @Composable () -> Unit,
     currentClue: Clue,
     timer: String,
     onHome: () -> Unit
) {
    ClueInfoTemplate(
        topBar = topBar,
        title1 = stringResource(R.string.quest_comp_subtitle_1),
        title2 = stringResource(R.string.quest_comp_subtitle_2),
        currentClue = currentClue,
        timer = timer,
        buttonText = stringResource(R.string.home_button),
        buttonAction = onHome,
        modifier = Modifier
    )
}

@Composable
@Preview
fun QuestCompletedScreenPreview() {
    QuestCompletedScreen(
        topBar = {},
        currentClue = Clue(
            id = 1,
            title = R.string.clue_2_title,
            text = R.string.clue_2_text,
            hint = R.string.clue_2_hint,
            info = R.string.clue_2_info,
            image = R.drawable.streets_at_southpoint,
            lat = 35.9046,
            long = -78.9414
        ),
        timer = "00:00",
        onHome = {}
    )
}


