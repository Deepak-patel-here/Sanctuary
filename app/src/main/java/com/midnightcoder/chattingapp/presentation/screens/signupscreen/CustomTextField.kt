package com.midnightcoder.chattingapp.presentation.screens.signupscreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions


import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction

import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

import androidx.compose.ui.unit.dp

@Composable
fun CustomTextField(
    input: String,
    onChange: (String) -> Unit,
    label: String,
    trailingIcon: ImageVector,
    isPassword: Boolean,
    hide: Int?=null,
    show: Int?=null,
    imeAction: ImeAction,
    keyboardActions: KeyboardActions,
    modifier: Modifier = Modifier
) {

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = Color(0xFF0F6D5B)
        )

        Spacer(modifier = Modifier.height(6.dp))

        var isShow by remember { mutableStateOf(true) }
        OutlinedTextField(
            value = input,
            onValueChange = { onChange(it) },
            modifier = modifier.fillMaxWidth(),
            singleLine = true,
            maxLines = 1,
            minLines = 1,
            label = { Text(label) },
            leadingIcon = {
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = null,
                )
            },
            visualTransformation = if (isShow)  VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                if (isPassword) {
                    IconButton(onClick = { isShow = !isShow }) {
                        Icon(
                            painter = painterResource(if (isShow) show!! else hide!!),
                            contentDescription = null,
                            modifier=Modifier.size(24.dp)
                        )
                    }
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = imeAction),
            keyboardActions = keyboardActions,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xFFFFA532),
                focusedLabelColor =  Color(0xFFFFA532),
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent
            )

        )

    }
}


//colors = OutlinedTextFieldDefaults.colors(
//focusedBorderColor = Color.Transparent,
//unfocusedBorderColor = Color.Transparent,
//focusedContainerColor = Color(0xFFEFEFEF),
//unfocusedContainerColor = Color(0xFFEFEFEF)
//)