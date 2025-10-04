package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.CourseData
import com.aaron.relaxingapp.ui.model.Course
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun CourseList (courseList: List<Course>, modifier: Modifier = Modifier) {
    // Scroll row
    LazyRow (
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.Transparent
            ),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // List of all categories
        items(courseList) { course ->
            CourseCard(
                course = course
            )
        }
    }
}






@Composable
@Preview(showBackground = true)
private fun CourseListPreview () {
    RelaxingAppTheme {
        val data = CourseData()
        CourseList(data.loadCourseData())
    }
}