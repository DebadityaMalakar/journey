package com.auriel.journey

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SettingsTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    @Test fun appearancePersistsAndAboutCreditsOriginalAuthor() {
        ui.onNodeWithContentDescription("Settings").performClick()
        ui.onNodeWithText("System").assertIsSelected()
        ui.onNodeWithText("Dark").performClick().assertIsSelected()
        ui.activityRule.scenario.recreate()
        ui.onNodeWithText("Dark").assertIsSelected()
        ui.onNodeWithText("Light").performClick().assertIsSelected()
        ui.onNodeWithText("Rahul Marban", substring = true).performScrollTo().assertIsDisplayed()
        ui.onNodeWithText("Back").performClick()
        ui.onNodeWithContentDescription("Settings").performClick()
        ui.onNodeWithText("Light").assertIsSelected()
    }
}
