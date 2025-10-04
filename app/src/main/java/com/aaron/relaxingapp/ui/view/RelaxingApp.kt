package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.ActivityData
import com.aaron.relaxingapp.ui.data.CategoryData
import com.aaron.relaxingapp.ui.data.CourseData
import com.aaron.relaxingapp.ui.model.Category
import com.aaron.relaxingapp.ui.theme.DarkGray
import com.aaron.relaxingapp.ui.theme.Gray
import com.aaron.relaxingapp.ui.theme.LightGray
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme


@Composable
fun RelaxingAppView() {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Data initialize
    val categoryData = remember { CategoryData() }
    val courseData = remember { CourseData() }
    val activityData = remember { ActivityData() }

    // Data
    val categoryList = categoryData.loadCategoryDatas()
    val courseList = courseData.loadCourseData()
    val dailyThought = courseData.loadDailyThought()
    val activityList = activityData.loadActivityData()

    // Category Logic
    var selectedCategory by remember { mutableStateOf(Category("All")) }
    val whenCategorySelected: (Category) -> Unit = { newCategory -> selectedCategory = newCategory }

    // Scroll state
    val scrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Column (
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(
                color = LightGray
            )
            .verticalScroll(scrollState)
            .padding(top = 32.dp)
    ) {

        // Spacing
        Spacer(
            modifier = Modifier
                .height(12.dp)
        )

        // Greeting
        Column (
            modifier = Modifier
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Morning
            Text(
                text = "Good Morning, Aaron!",
                style = MaterialTheme.typography.displayLarge,
                color = DarkGray,

                modifier = Modifier
                    .fillMaxWidth()
            )

            // Sub greeting
            Text(
                text = "We wish you have a good day",
                style = MaterialTheme.typography.displayMedium,
                color = Gray,

                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        // Spacing
        Spacer(
            modifier = Modifier
        )

        // List of categories
        CategoryList(categoryList, selectedCategory, whenCategorySelected,
            modifier = Modifier
                .padding(start = 16.dp))

        // List of courses (colorful)
        CourseList(courseList,
            modifier = Modifier
                .padding(start = 16.dp))

        // Daily thought
        LongCard(dailyThought,
            modifier = Modifier
                .padding(horizontal = 16.dp))

        // Activities (recommended for you)
        ActivityList("Recommended for you", activityList,
            modifier = Modifier
                .padding(start = 16.dp))

        // Spacing
        Spacer(
            modifier = Modifier.height(32.dp)
        )
    }
}



@Preview (showSystemUi = true, showBackground = true)
@Composable
fun RelaxingAppPreview() {
    RelaxingAppTheme {
        RelaxingAppView()
    }
}