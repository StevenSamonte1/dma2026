package com.dma.studentapplication.data

import android.content.Context
import com.dma.studentapplication.model.QuestionList
import kotlinx.serialization.json.Json

fun loadQuestion(
    context: Context,
    topicName: String
): QuestionList {

    val jsonString = context.assets
        .open("$topicName.json")
        .bufferedReader()
        .use {it.readText()}

    return Json.decodeFromString<QuestionList>(jsonString)
    }
