package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.ActivityData
import com.aaron.relaxingapp.ui.model.Activity
import com.aaron.relaxingapp.ui.theme.DarkGray
import com.aaron.relaxingapp.ui.theme.Gray
import com.aaron.relaxingapp.ui.theme.LightGray2
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun ActivityCard(activity: Activity, modifier: Modifier = Modifier) {
    // Card Container
    Card (
        modifier = modifier
            .wrapContentHeight()
            .width(200.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        // Layout
        Column (
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(
                space = 8.dp,
                alignment = Alignment.Top
            )
        ) {

            // Image
            Box (
                modifier = Modifier
                    .width(240.dp)
                    .aspectRatio(1f)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .background(
                        color = LightGray2,
                        shape = RoundedCornerShape(16.dp)
                    )
            ) {
                Image(
                    painter = painterResource(imageNameToResId(activity.imagePath)),
                    contentDescription = activity.title,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Title
            Text(
                text = activity.title,
                style = MaterialTheme.typography.titleLarge,
                color = DarkGray
            )

            // Category and Duration
            Text(
                text = "${activity.category} • ${activity.duration} ",
                style = MaterialTheme.typography.bodySmall,
                color = Gray
            )
        }
    }
}


@Preview (showSystemUi = false, showBackground = true)
@Composable
fun ActivityCardPreview () {
    RelaxingAppTheme {
        val data = ActivityData()
        ActivityCard(data.loadActivityData()[0])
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