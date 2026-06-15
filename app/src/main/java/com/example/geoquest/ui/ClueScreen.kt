/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geoquest.R
import com.example.geoquest.model.Clue
import com.example.geoquest.ui.components.ActionButton
import com.example.geoquest.ui.components.CountUpTimer
import com.example.geoquest.ui.components.PopupOverlay

/**
 * Composable function for screen that displays clues to the
 * user and allows them to check their location.
 */
@Composable
fun ClueScreen(
    topBar: @Composable () -> Unit,
    currentClue: Clue,
    timer: String,
    onFoundIt: () -> Unit,
    wasLocationChecked: Boolean,
    isLocationCorrect: Boolean,
    isHintRequested: Boolean,
    onPopupDismiss: () -> Unit,
    isLoading: Boolean
) {
    Scaffold(
        topBar = topBar
    ) { innerPadding ->
        if (wasLocationChecked && !isLocationCorrect && !isLoading) {
            PopupOverlay(
                displayPopup = true,
                popupTitle = stringResource(R.string.wrong_location_warning),
                popupText = stringResource(R.string.wrong_location_message),
                onPopupDismiss = onPopupDismiss
            )
        }

        if (isHintRequested) {
            PopupOverlay(
                displayPopup = true,
                popupTitle = stringResource(R.string.hint_popup_title),
                popupText = stringResource(id = currentClue.hint),
                onPopupDismiss = onPopupDismiss
            )
        }
        Surface(
            color = Color.LightGray,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxSize()
            ){
                CountUpTimer(timer = timer)

                Card(
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 10.dp
                    ),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    modifier = Modifier
                        .padding(horizontal = 15.dp, vertical = 50.dp)
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(20.dp),
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.clue_number_subtitle, currentClue.id),
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold

                        )
                        Text(
                            text = stringResource(id = currentClue.text),
                            fontSize = 25.sp,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = stringResource(R.string.where_am_I_question),
                            fontSize = 25.sp,
                            fontStyle = FontStyle.Italic
                        )
                    }
                }

                ActionButton(
                    text = stringResource(R.string.found_it_button),
                    onClick = onFoundIt,
                    isLoading = isLoading,
                    modifier = Modifier
                        .padding(top = 50.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun ClueScreenPreview() {
    ClueScreen(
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
        onFoundIt = {},
        wasLocationChecked = false,
        isLocationCorrect = false,
        isHintRequested = false,
        onPopupDismiss = {},
        isLoading = false
    )
}

@Composable
@Preview
fun IncorrectLocationPopupPreview() {
    PopupOverlay(
        displayPopup = true,
        popupTitle = stringResource(R.string.wrong_location_warning),
        popupText = stringResource(R.string.wrong_location_message),
        onPopupDismiss = {}
    )
}

@Composable
@Preview
fun HintPopupPreview() {
    PopupOverlay(
        displayPopup = true,
        popupTitle = stringResource(R.string.hint_popup_title),
        popupText = stringResource(R.string.clue_1_hint),
        onPopupDismiss = {}
    )
}

