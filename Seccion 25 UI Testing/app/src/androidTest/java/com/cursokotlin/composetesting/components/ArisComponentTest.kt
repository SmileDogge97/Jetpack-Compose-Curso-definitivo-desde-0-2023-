package com.cursokotlin.composetesting.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test


class ArisComponentTest {

    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun myFirstTest(){
        composeTestRule.setContent {
            Ariscomponent()
        }

    }
}