package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.ActivityData
import com.aaron.relaxingapp.ui.model.Activity
import com.aaron.relaxingapp.ui.theme.DarkGray
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun ActivityList (title:String, activityList: List<Activity>, modifier: Modifier = Modifier) {
    Column (
        verticalArrangement = Arrangement.spacedBy(
            space = 12.dp),
        modifier = modifier
    ) {
        // Title
        Text (
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = DarkGray
        )

        // Scroll row
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.Transparent
                ),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // List of all categories
            items(activityList) { activity ->
                ActivityCard(
                    activity = activity,
                )
            }
        }
    }
}






@Composable
@Preview(showBackground = true)
private fun ActivityListPreview () {
    RelaxingAppTheme {
        val data = ActivityData()
        ActivityList("Recommended for you", data.loadActivityData())
    }
}