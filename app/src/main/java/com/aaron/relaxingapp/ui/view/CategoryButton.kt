package com.aaron.relaxingapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.relaxingapp.ui.theme.DarkGray
import com.aaron.relaxingapp.ui.theme.Gray
import com.aaron.relaxingapp.ui.theme.RelaxingAppTheme

@Composable
fun CategoryButton(text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(
                color = if (isSelected) DarkGray
                    else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = if (isSelected) Color.White
                else Gray,

            modifier = Modifier
                .padding(vertical = 8.dp, horizontal = 16.dp)
        )
    }
}






@Preview (showSystemUi = false, showBackground = true)
@Composable
fun CategoryButtonPreview() {
    RelaxingAppTheme {
        CategoryButton("Sleep", true, {})
    }
}