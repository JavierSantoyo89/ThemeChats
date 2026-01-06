package dev.javiersantoyo.themeschats

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.javiersantoyo.themeschats.componnets.ChatTextField
import dev.javiersantoyo.themeschats.componnets.MessageBox
import dev.javiersantoyo.themeschats.enums.Themes
import dev.javiersantoyo.themeschats.models.MessageData
import dev.javiersantoyo.themeschats.utils.automaticResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen( changeTheme: (Themes) -> Unit) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    modifier = Modifier.padding(16.dp),
                    text = "Select theme",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                HorizontalDivider(color = Color.Gray)


                Box(
                    modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .clickable{
                            scope.launch {
                                changeTheme(Themes.ORIGINAL)
                                drawerState.close()
                            }
            }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(Color(0xFF4F8200))
                        ) {}
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Original theme",
                            fontSize = 20.sp,
                        )
                    }
                }
                HorizontalDivider(
                    color = Color.LightGray,
                )

                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .clickable{
                            scope.launch {
                                changeTheme(Themes.NATURAL)
                                drawerState.close()
                            }
                        }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(Color.Green)
                        ) {}
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Natural theme",
                            fontSize = 20.sp,
                        )
                    }
                }

                HorizontalDivider(
                    color = Color.LightGray,
                )

                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .clickable{
                            scope.launch {
                                changeTheme(Themes.SUNSET)
                                drawerState.close()
                            }
                        }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(Color.Red)
                        ) {}
                        Text(
                            modifier = Modifier.padding(start = 16.dp),
                            text = "Sunset theme",
                            fontSize = 20.sp,
                        )
                    }
                }
            }
        },
        drawerState = drawerState
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }) {
//                    Icon(, contentDescription = "Menu")
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                    title = {
                        Text(text = "Themes Chat")
                    },
                )
            },
            modifier = Modifier
                .fillMaxSize()
        ) { innerPadding ->
            var listOfMessagesData by rememberSaveable { mutableStateOf(listOf<MessageData>()) }
            var textInputMessage by rememberSaveable { mutableStateOf("") }
            val scrollState = rememberScrollState()

            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                //Message
                MessageBox(
                    listOfMessagesData = listOfMessagesData,
                    scrollState = rememberScrollState()
                )
                //Text field input
                ChatTextField(
                    textInputMessage = textInputMessage,
                    onChangeValueTextInput = { textInputMessage = it },
                    onSendMessage = {
                        val newMessage = MessageData(isMine = true, text = textInputMessage)
                        listOfMessagesData = listOfMessagesData + newMessage
                        textInputMessage = ""
                        val responseMessage = automaticResponse()
                        scope.launch {
                            delay(100)
                            scrollState.animateScrollTo(scrollState.maxValue)
                        }
                        scope.launch {
                            delay(200)
                            listOfMessagesData = listOfMessagesData + responseMessage
                        }
                        scope.launch {
                            delay(100)
                            scrollState.animateScrollTo(scrollState.maxValue)
                        }
                    },

                    )

            }
        }
    }
}