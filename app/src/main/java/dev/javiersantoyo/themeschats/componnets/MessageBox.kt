package dev.javiersantoyo.themeschats.componnets

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.javiersantoyo.themeschats.models.MessageData

@Composable
fun MessageBox(
    listOfMessagesData: List<MessageData>,
    scrollState: ScrollState)
 {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
    ) {
        listOfMessagesData.forEach { MessageCard(message = it)}
    }

}
