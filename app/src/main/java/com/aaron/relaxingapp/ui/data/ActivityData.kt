package com.aaron.relaxingapp.ui.data

import com.aaron.relaxingapp.ui.model.Activity
import com.aaron.relaxingapp.ui.model.Course

class ActivityData {
    val activityDatas: List<Activity> = listOf(
        Activity (
            "Focus",
            "MEDITATION",
            "3-10 MIN",
            "meditation_1"
        ),

        Activity (
            "Happiness",
            "MEDITATION",
            "3-10 MIN",
            "being_happy_1"
        ),

        Activity (
            "Focus",
            "MEDITATION",
            "3-10 MIN",
            "meditation_1"
        )
    )


    fun loadActivityData(): List<Activity> {
        return activityDatas
    }
}