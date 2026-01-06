package dev.javiersantoyo.themeschats.componnets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChatTextField(
    textInputMessage: String,
    onChangeValueTextInput: (String) -> Unit,
    onSendMessage: () -> Unit
) {
    // Text field
    Box(modifier = Modifier
        .padding(horizontal = 16.dp)
        .imePadding()
    ) {
        OutlinedTextField(
            placeholder = {
                Text(text = "Type your message")
            },
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.large
                ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.primary,
            ),
            trailingIcon = {
                IconButton(
                    enabled = !textInputMessage.isEmpty(),
                    onClick = {
                    onSendMessage()
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send message"
                    )
                }
            },
            value = textInputMessage,
            onValueChange = { onChangeValueTextInput(it) },
        )
    }
}