/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import com.example.geoquest.R
import com.example.geoquest.model.Clue

/**
 * Template for Clue Info pages (Clue Solved and Quest Completed).
 */
@Composable
fun ClueInfoTemplate(
    topBar: @Composable () -> Unit,
    title1: String,
    title2: String,
    currentClue: Clue,
    timer: String,
    buttonText: String,
    buttonAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = topBar
    ) { innerPadding ->
        Surface(
            color = Color.LightGray,
            modifier = modifier
                .fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                CountUpTimer(timer = timer)

                ClueSolvedPageTitle(
                    title1 = title1,
                    title2 = title2,
                    modifier = Modifier.padding(vertical = 20.dp)
                )

                ClueInformationCard(
                    currentClue = currentClue
                )

                ActionButton(
                    text = buttonText,
                    onClick = buttonAction,
                    modifier = Modifier
                        .padding(top = 30.dp)
                )
            }
        }
    }
}

/**
 * Overlay for displaying a popup message (includes background
 * overlay and popup dialogue box).
 */
@Composable
fun PopupOverlay(
    displayPopup: Boolean,
    popupTitle: String,
    popupText: String,
    onPopupDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (displayPopup) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
                .zIndex(10f)
        ) {
            Dialog(
                onDismissRequest = onPopupDismiss,
            ) {
                Box (
                    modifier = Modifier
                        .wrapContentSize()
                        .background(Color.Transparent)
                        .padding(24.dp)
                ) {
                    PopupBox(
                        popupTitle = popupTitle,
                        popupText = popupText
                    )
                }
            }
        }
    }
}

/**
 * Box for displaying a popup message.
 */
@Composable
fun PopupBox(
    popupTitle: String,
    popupText: String,
    modifier: Modifier = Modifier
) {
    Card {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = popupTitle,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                modifier = modifier.padding(16.dp)
            )
            Text(
                text = popupText,
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                modifier = modifier.padding(16.dp)
            )
        }
    }
}

/**
 * Timer displayed at the top of the screen.
 */
@Composable
fun CountUpTimer(
    timer: String,
    modifier: Modifier = Modifier
) {
    Card (
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.Black
        ),
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Text(
            text = timer,
            fontSize = 20.sp,
            modifier = Modifier
                .padding(horizontal = 15.dp, vertical = 10.dp)
        )
    }
}

/**
 * Card for displaying clue information on the Clue Solved and
 * Quest Completed Screens.
 */
@Composable
fun ClueInformationCard(
    currentClue: Clue,
    modifier: Modifier = Modifier
) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.Black
        ),
        modifier = modifier
            .padding(horizontal = 15.dp)
            .size(450.dp)
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = stringResource(currentClue.title),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Image(
                painter = painterResource(id = currentClue.image),
                contentDescription = null,
                modifier = Modifier.height(200.dp)
            )
            Text(
                text = stringResource(R.string.info_subtitle),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Text(
                    text = stringResource(currentClue.info),
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                )
            }
        }
    }
}

/**
 * Title for Clue Solved and Quest Completed Screens.
 */
@Composable
fun ClueSolvedPageTitle(
    title1: String,
    title2: String,
    modifier: Modifier = Modifier
) {
    Box (
        modifier = modifier
            .height(100.dp)
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ){
            Text(
                text = title1,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 30.dp)
            )

            Text(
                text = title2,
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 30.dp)
            )
        }
    }
}

/**
 * Reusable button composable for all screens.
 */
@Composable
fun ActionButton(
    text: String,
    onClick: () -> Unit,
    isLoading: Boolean = false,
    modifier: Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF212121)),
        modifier = modifier
            .width(200.dp)
            .height(70.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(10.dp)
                    .size(24.dp),
                color = Color(0xFFF1F1F1)
            )
        } else {
            Text(
                text = text,
                fontFamily = FontFamily.SansSerif,
                fontSize = 25.sp,
                color = Color(0xFFF1F1F1),
                modifier = Modifier
                    .padding(10.dp)
            )
        }
    }
}