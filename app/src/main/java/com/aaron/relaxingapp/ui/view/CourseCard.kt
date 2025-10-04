package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.CourseData
import com.aaron.relaxingapp.ui.model.Course
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme
import com.aaron.relaxingapp.ui.theme.TransparentGray

@Composable
fun CourseCard(course: Course, modifier: Modifier = Modifier) {
   // Card Container
    Card (
        modifier = modifier
            .height(300.dp)
            .width(200.dp),
        colors = CardDefaults.cardColors(
            containerColor = course.color
        )

    ) {
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Image
            Image (
                painter = painterResource(imageNameToResId(course.imagePath)),
                contentDescription = course.title
            )

            // Title
            Text(
                text = course.title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )

            // Category
            Text(
                text = course.category,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.8f)
            )

            // Duration and Button
            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                // Duration
                Text(
                    text = course.duration,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )

                // Button
                Box (
                    modifier = Modifier
                        .background(
                            color = TransparentGray,
                            shape = RoundedCornerShape(32.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Start text
                    Text (
                        text = "Start",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White,
                        modifier = Modifier
                            .padding(vertical = 12.dp, horizontal = 24.dp)
                    )
                }
            }
        }
    }
}


@Preview (showSystemUi = false, showBackground = true)
@Composable
fun CourseCardPreview() {
    RelaxingAppTheme {
        val data = CourseData()
        val course = data.loadCourseData().first()
        CourseCard(course)
    }
}



/* =========================
======== FUNCTIONS =========
========================= */

@Composable
private fun imageNameToResId (imagePath: String): Int {
    val context = LocalContext.current
    val imageId = remember (imagePath) {
        context.resources.getIdentifier(
            imagePath,
            "drawable",
            context.packageName
        )
    }

    return imageId
}