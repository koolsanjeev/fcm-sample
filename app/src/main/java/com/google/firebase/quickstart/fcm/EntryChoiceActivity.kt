package com.google.firebase.quickstart.fcm

import android.content.Intent

class EntryChoiceActivity : BaseEntryChoiceActivity() {

    override fun getChoices(): List<Choice> {
        return listOf(
            Choice(
                "Kotlin",
                "Run the Firebase Cloud Messaging written in Kotlin.",
                Intent(this, com.google.firebase.quickstart.fcm.kotlin.MainActivity::class.java),
            ),
        )
    }
}
