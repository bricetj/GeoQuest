/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geoquest.R
import com.example.geoquest.ui.components.ActionButton
import com.example.geoquest.ui.components.PopupOverlay

/**
 * Composable function for screen that displays a message to the user
 * to accept location permissions for the app.
 */
@Composable
fun PermissionScreen(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit,
    onPopupDismiss: () -> Unit,
    arePermissionsDenied: Boolean,
    modifier: Modifier = Modifier
) {
    val locationPermissionRequest = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted : Boolean ->
        if (isGranted) {
            onPermissionGranted()
        } else {
            onPermissionDenied()
        }
    }

    if (arePermissionsDenied) {
        PopupOverlay(
            displayPopup = true,
            popupTitle = stringResource(R.string.perm_denied_title),
            popupText = stringResource(R.string.perm_denied_text),
            onPopupDismiss = onPopupDismiss,
            modifier = Modifier
        )
    }

    Surface(
        color = Color.LightGray,
        modifier = Modifier
            .fillMaxSize()
    ) {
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
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = modifier
                    .fillMaxSize()
                    .padding(vertical = 10.dp)
            ){
                Text(
                    text = stringResource(R.string.permissions_statement),
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 25.sp,
                    fontStyle = FontStyle.Italic,
                    lineHeight = 35.sp,
                    modifier = Modifier
                        .padding(35.dp)
                )

                Box (
                    modifier = Modifier
                        .padding(horizontal = 35.dp)
                ){
                    Column (
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ){
                        Text(
                            text = stringResource(R.string.permissions_question),
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 20.sp,
                            fontStyle = FontStyle.Italic,
                            modifier = Modifier
                        )

                        Text(
                            text = stringResource(R.string.perm_reason_1),
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 20.sp,
                            modifier = Modifier
                        )

                        Text(
                            text = stringResource(R.string.perm_reason_2),
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 20.sp,
                            modifier = Modifier
                        )

                        Text(
                            text = stringResource(R.string.perm_reason_3),
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 20.sp,
                            modifier = Modifier
                        )
                    }
                }

                ActionButton(
                    text = stringResource(R.string.allow_access_button),
                    onClick = {
                        locationPermissionRequest.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    },
                    modifier = Modifier
                        .width(250.dp)
                        .padding(vertical = 50.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun PermissionScreenPreview() {
    PermissionScreen(
        onPermissionGranted = {},
        onPermissionDenied = {},
        onPopupDismiss = {},
        arePermissionsDenied = false
    )
}

