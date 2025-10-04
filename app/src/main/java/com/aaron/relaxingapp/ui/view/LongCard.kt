package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.CourseData
import com.aaron.relaxingapp.ui.model.Course
import com.aaron.relaxingapp.ui.theme.DarkGray
import com.aaron.relaxingapp.ui.theme.Gray
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun LongCard(course: Course, modifier: Modifier = Modifier) {
    Card (
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = DarkGray
        )
    ) {

        // Center
        Box (
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            // Separation between title and button
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                // Title & category - duration
                Column (
                    modifier = Modifier
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(
                        space = 8.dp,
                        alignment = Alignment.CenterVertically
                    )
                ) {

                    // Title
                    Text(
                        text = course.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )

                    // Category & Duration
                    Text(
                        text = "${course.category} • ${course.duration}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White
                    )
                }

                // Play Icon
                Box (
                    modifier = Modifier
                        .fillMaxSize(0.35f)
                        .aspectRatio(1f)
                        .align (Alignment.CenterVertically)
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(48.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Start",
                        tint = DarkGray,
                        modifier = Modifier
                            .fillMaxSize(0.65f)
                    )
                }
            }
        }
    }
}








@Preview (showSystemUi = false, showBackground = true)
@Composable
fun LongCardPreview() {
    RelaxingAppTheme {
        LongCard(course = CourseData().loadDailyThought())
    }
}