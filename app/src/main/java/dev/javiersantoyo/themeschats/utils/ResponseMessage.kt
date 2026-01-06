package dev.javiersantoyo.themeschats.utils

import dev.javiersantoyo.themeschats.models.MessageData

val listOfResponses = listOf<String>(
    "Hola",
    "Que tal",
    "Buen dia",
    "Adios",
    "Que bien",
    "Que mal",
    "Un gusto",
    "No me digas",
    "No me gusta",
    "Eso me encanta"
)

fun automaticResponse(): MessageData {
    val randoResponse = listOfResponses.random()
    val response =
        MessageData(
            isMine = false,
            text = randoResponse
        )
    return response
}