package com.example.taskcard

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TaskCardUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun buttonClick_marksTaskDone_andIncrementsCounter() {

        // Click button
        composeTestRule
            .onNodeWithTag("toggleButton")
            .performClick()

        // Check status indicator changed
        composeTestRule
            .onNodeWithTag("statusIndicator")
            .assertTextEquals("✔️")

        // Check counter increased
        composeTestRule
            .onNodeWithTag("clickCounter")
            .assertTextEquals("Clicked times: 1")
    }

    @Test
    fun buttonClick_twice_resetsTask() {

        val button = composeTestRule.onNodeWithTag("toggleButton")

        button.performClick()
        button.performClick()

        composeTestRule
            .onNodeWithTag("statusIndicator")
            .assertTextEquals("🔴")

        composeTestRule
            .onNodeWithTag("clickCounter")
            .assertTextEquals("Clicked times: 2")
    }
}