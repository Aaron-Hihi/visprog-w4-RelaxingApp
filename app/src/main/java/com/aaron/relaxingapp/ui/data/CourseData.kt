package com.aaron.relaxingapp.ui.data

import com.aaron.relaxingapp.ui.model.Course
import com.aaron.relaxingapp.ui.theme.Gray
import com.aaron.relaxingapp.ui.theme.Magenta
import com.aaron.relaxingapp.ui.theme.Yellow

class CourseData {
    val courseDatas: List<Course> = listOf(
        Course (
            "Basics",
            "COURSE",
            "3-10 MIN",
            Magenta,
            imagePath = "heart_face"
        ),

        Course(
            "Relaxation",
            "MUSIC",
            "3-10 MIN",
            Yellow,
            imagePath = "reading_a_book"
        ),

        Course(
            "Basics",
            "COURSE",
            "3-10 MIN",
            Magenta,
            imagePath = "heart_face"
        ),

        Course(
            "Daily Thought",
            "MEDITATION",
            "3-10 MIN",
            Gray,
            imagePath = "heart_face"
        ),
    )


    fun loadCourseData(): List<Course> {
        return courseDatas
    }

    fun loadDailyThought(): Course {
        return courseDatas[3]
    }
}