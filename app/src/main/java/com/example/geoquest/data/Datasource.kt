/**
 * Name: Brice Jenkins
 * Email: jenkibri@oregonstate.edu
 * Assignment: Assignment 7 - Mobile Treasure Hunt
 * Class: CS 492 / Oregon State University
 */

package com.example.geoquest.data

import com.example.geoquest.R
import com.example.geoquest.model.Clue

/**
 * The [Datasource] object creates a list of [Clue] objects and a
 * list of [Int] objects (string resource ids) representing game rules.
 * Provides methods for accessing these lists.
 */
object Datasource {
    // -------------------------------------------------------------
    // Variables and Methods for Clues
    // -------------------------------------------------------------

    /**
     * A list of [Clue] objects representing clues for the game.
     */
    private val clues: List<Clue> = listOf(
        Clue(
            id = 1,
            title = R.string.clue_1_title,
            text = R.string.clue_1_text,
            hint = R.string.clue_1_hint,
            info = R.string.clue_1_info,
            image = R.drawable.durham_bulls_baseball_stadium,
            lat = 35.9915,
            long = -78.9049
        ),
        Clue(
            id = 2,
            title = R.string.clue_2_title,
            text = R.string.clue_2_text,
            hint = R.string.clue_2_hint,
            info = R.string.clue_2_info,
            image = R.drawable.streets_at_southpoint,
            lat = 35.9046,
            long = -78.9414
        )
    )

    /**
     * Returns a list of [Clue] objects.
     */
    fun getClues(): List<Clue> {
        return clues.toList()
    }


    // -------------------------------------------------------------
    // Variables and Methods for Game Rules
    // -------------------------------------------------------------

    /**
     * A list of [Int] objects (string resource ids) representing game
     * rules.
     */
    private val rules: List<Int> = listOf(
        R.string.game_rule_1,
        R.string.game_rule_2,
        R.string.game_rule_3,
        R.string.game_rule_4,
        R.string.game_rule_5,
        R.string.game_rule_6,
        R.string.game_rule_7,
        R.string.game_rule_8,
        R.string.game_rule_9
    )

    /**
     * Returns the list of game rules.
     */
    fun getRules(): List<Int> {
        return rules.toList()
    }
}