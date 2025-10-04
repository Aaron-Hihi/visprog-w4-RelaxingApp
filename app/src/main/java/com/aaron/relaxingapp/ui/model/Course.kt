package com.aaron.relaxingapp.ui.model

import androidx.compose.ui.graphics.Color
import com.aaron.relaxingapp.ui.theme.Gray

data class Course (
    val title: String,
    val category: String,
    val duration: String,
    val color: Color = Gray,
    val imagePath: String
)