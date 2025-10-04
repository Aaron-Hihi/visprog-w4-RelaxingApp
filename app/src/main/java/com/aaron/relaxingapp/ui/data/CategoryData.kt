package com.aaron.relaxingapp.ui.data

import com.aaron.relaxingapp.ui.model.Category

class CategoryData {
    val categoryDatas: List<Category> = listOf(
        Category("All"),
        Category("Favorites"),
        Category("Anxious"),
        Category("Sleep"),
        Category("Music"),
        Category("Meditation"),
        Category("Dream"),
        Category("Target"),
        Category("Journaling"),
    )


    fun loadCategoryDatas(): List<Category> {
        return categoryDatas
    }
}