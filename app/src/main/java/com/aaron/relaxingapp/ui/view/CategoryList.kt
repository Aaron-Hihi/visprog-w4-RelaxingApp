package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.data.CategoryData
import com.aaron.relaxingapp.ui.model.Category
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun CategoryList (categoryList: List<Category>, selectedCategory: Category, whenCategorySelected: (Category) -> Unit, modifier: Modifier = Modifier) {
    // Scroll row
    LazyRow (
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.Transparent
            ),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        // List of all categories
        items(categoryList) { category ->
            val isSelected = isSelected(category, selectedCategory)

            CategoryButton(
                text = category.name,
                isSelected = isSelected,
                onClick = { whenCategorySelected(category) }
            )
        }
    }
}






@Composable
@Preview(showBackground = true)
private fun CategoryListPreview () {
    RelaxingAppTheme {
        val categoryData = remember { CategoryData() }
        val categoryList = remember { categoryData.loadCategoryDatas() }
        val (selectedCategory, setSelectedCategory) = remember {
            mutableStateOf(categoryList[0])
        }

        CategoryList(
            categoryList = categoryList,
            selectedCategory = selectedCategory,
            whenCategorySelected = { setSelectedCategory(it) }
        )
    }
}



/* ==============================
=========== FUNCTION ============
============================== */
fun isSelected(category: Category, selectedCategory: Category): Boolean {
    return (category == selectedCategory)
}