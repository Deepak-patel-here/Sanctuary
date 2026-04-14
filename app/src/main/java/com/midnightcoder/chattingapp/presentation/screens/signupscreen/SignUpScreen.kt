package com.midnightcoder.chattingapp.presentation.screens.signupscreen


import com.midnightcoder.chattingapp.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.imePadding
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.midnightcoder.chattingapp.presentation.viewmodel.AuthViewModel

@Preview
@Composable
fun SignUpScreen(modifier: Modifier= Modifier,authViewModel: AuthViewModel= hiltViewModel()) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val passwordFocus = remember { FocusRequester() }
    val emailFocus = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val authState=authViewModel.authState.collectAsStateWithLifecycle()
    val isLoading =authState.value.isLoading


    LaunchedEffect(authState) {
        if (authState.value.isLoading) {
            // Show loading indicator
        } else if (authState.value.error != null) {
            // Show error message
        } else{
            // go to home screen
        }
    }



    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7F6))
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {


        // Logo Circle
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFF0F6D5B)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Spa,
                contentDescription = null,
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Title
        Text(
            text = "Sanctuary",
            style = MaterialTheme.typography.titleLarge,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Create your quiet space for deep conversations.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Name Field
        CustomTextField(
            input = name,
            onChange = { name = it },
            label = "Name",
            trailingIcon = Icons.Default.Person,
            isPassword = false,
            imeAction = ImeAction.Next,
            keyboardActions = KeyboardActions(onNext = { emailFocus.requestFocus() })
        )


        // Email Field
        CustomTextField(
            input = email,
            onChange = { email = it },
            label = "Email",
            trailingIcon = Icons.Default.Email,
            isPassword = false,
            imeAction = ImeAction.Next,
            keyboardActions = KeyboardActions(onNext = { passwordFocus.requestFocus() }),
            modifier = Modifier.focusRequester(emailFocus)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        CustomTextField(
            input = password,
            onChange = { password = it },
            label = "Password",
            trailingIcon = Icons.Default.Lock,
            isPassword = true,
            show = R.drawable.show,
            hide = R.drawable.hide,
            imeAction = ImeAction.Done,
            keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
            modifier = Modifier.focusRequester(passwordFocus)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Sign Up Button
        Button(
            onClick = { authViewModel.signup(name,email,password) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0F6D5B)
            )
        ) {
            Text(
                text = "Sign Up →",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text(
                text = "Already a member? ",
                color = Color.Gray
            )
            Text(
                text = "Log In",
                color = Color(0xFF0F6D5B),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
    if (isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF4F7F6).copy(alpha = 0.5f))
        ) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color(0xFF0F6D5B)
            )
        }
    }
}