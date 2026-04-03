package com.example.agendaadmin

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.agendaadmin.ui.screens.LoginScreen
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun loginTitle_isDisplayed() {
        composeRule.setContent { LoginScreen(onLogin = {}) }
        composeRule.onNodeWithText("Agenda Admin").assertIsDisplayed()
    }
}
