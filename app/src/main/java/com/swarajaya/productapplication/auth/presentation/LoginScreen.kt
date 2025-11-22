package com.swarajaya.productapplication.auth.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.auth.presentation.viewmodel.LoginViewModel
import com.swarajaya.productapplication.core.presentation.AppNavigationScreen
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.utils.AppLogger

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = hiltViewModel()
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isUsernameError by remember { mutableStateOf(false) }
    var isPasswordError by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    val loginState by viewModel.loginState.collectAsState()
    val context = LocalContext.current

    // Observe the login state to handle navigation or show errors
    LaunchedEffect(loginState) {
        when (val state = loginState) {
            is ResultEvent.Success -> {
                // Navigate to product list and clear the back stack
                viewModel.saveToken(state.data.accessToken)
                navController.navigate(AppNavigationScreen.PRODUCT_LIST.name) {
                    popUpTo(AppNavigationScreen.LOGIN.name) {
                        inclusive = true
                    }
                }
            }

            is ResultEvent.Error -> {
                AppLogger.error(tag = "LoginScreen", message = "in ResultEvent.Error")
                snackbarHostState.showSnackbar(
                    message = state.message,
                    duration = SnackbarDuration.Long,
                    actionLabel = context.getString(R.string.str_dismiss),
                    withDismissAction = true
                )
            }

            else -> { /* Handle Idle and Loading states */
            }
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.background,

            ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth(0.8f)
                ) {
                    Text(
                        stringResource(R.string.str_login),
                        style = MaterialTheme.typography.headlineLarge
                    )

                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it
                            isUsernameError = false
                        },
                        label = { Text(stringResource(R.string.str_username)) },
                        isError = isUsernameError,
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            isPasswordError = false
                        },
                        label = { Text(stringResource(R.string.str_password)) },
                        isError = isPasswordError,
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            isUsernameError = username.isBlank()
                            isPasswordError = password.isBlank()
                            if (!isUsernameError && !isPasswordError) {
                                viewModel.performLogin(username, password)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = loginState !is ResultEvent.Loading // Disable button while loading
                    ) {
                        if (loginState is ResultEvent.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text(stringResource(R.string.str_login))
                        }
                    }
                }
            }
        }
    }
}