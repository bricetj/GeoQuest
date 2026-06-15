/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geoquest.R
import com.example.geoquest.ui.components.ActionButton

/**
 * Composable function for screen that displays the game rules and
 * allows the user to start the game.
 */
@Composable
fun StartScreen(
    rules: List<Int>,
    onStart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.LightGray,
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.geoquest_logo),
                contentDescription = null,
                modifier = Modifier
                    .height(140.dp)
            )

            Text(
                text = stringResource(R.string.game_rules_subtitle),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 20.dp)
            )

            Card (
                colors = CardDefaults.cardColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                modifier = Modifier
                    .padding(horizontal = 20.dp)
            ) {
                LazyColumn (
                    verticalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxHeight(0.5f)
                ) {
                    items(rules) { ruleResId ->
                        Row(modifier = Modifier.padding(start = 10.dp, end = 10.dp, top = 5.dp, bottom = 5.dp)) {
                            Text(text = "•", fontSize = 20.sp, modifier = Modifier.padding(end = 8.dp))
                            Text(text = stringResource(id = ruleResId), fontSize = 18.sp)
                        }
                    }
                }
            }

            ActionButton(
                text = stringResource(R.string.start_quest_button),
                onClick = onStart,
                modifier = Modifier
                    .width(260.dp)
                    .padding(top = 50.dp)
            )
        }
    }

}

@Preview
@Composable
fun StartScreenPreview() {
    StartScreen(
        rules = listOf(
            R.string.game_rule_1,
            R.string.game_rule_2,
            R.string.game_rule_3,
            R.string.game_rule_4,
            R.string.game_rule_5,
            R.string.game_rule_6,
            R.string.game_rule_7
        ),
        onStart = {}
    )
}