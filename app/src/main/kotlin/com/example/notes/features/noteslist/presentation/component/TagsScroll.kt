package com.example.notes.features.noteslist.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.sp
import com.example.notes.core.theme.LightPrimary
import com.example.notes.core.theme.TagBorder

@Composable
fun TagsScroll(
    selectedTagId: Int?,
    onTagSelected: (Int?) -> Unit
) {
    val tags = remember {
        listOf<Int?>(null, 1, 2, 3, 4, 5, 6) // null = все
    }

    TagsScrollRow(
        tags = tags,
        selectedTagId = selectedTagId,
        onTagSelected = onTagSelected
    )
}
@Composable
private fun TagsScrollRow(
    tags: List<Int?>,
    selectedTagId: Int?,
    onTagSelected: (Int?) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(start = 22.dp, end = 22.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = tags,
            key = { it ?: -1 }
        ) { tagId ->
            TagChip(
                tagId = tagId,
                isSelected = tagId == selectedTagId,
                onClick = { onTagSelected(tagId) }
            )
        }
    }
}

@Composable
private fun TagChip(
    tagId: Int?,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color.Black else Color.Transparent
    val textColor = if (isSelected) Color.White else TagBorder
    val borderColor = LightPrimary

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TagText(
            tagId = tagId,
            color = textColor
        )
    }
}

@Composable
private fun TagText(
    tagId: Int?,
    color: Color
) {
    Text(
        text = tagId?.let { "Тег $it" } ?: "Все",
        color = color,
        fontSize = 12.sp
    )
}


@Preview(showBackground = true)
@Composable
fun TagsScrollPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp)
        ) {
            TagsScroll(
                selectedTagId = 2,
                onTagSelected = {}
            )
        }
    }
}