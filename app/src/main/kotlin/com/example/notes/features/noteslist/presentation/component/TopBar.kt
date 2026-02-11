package com.example.notes.features.noteslist.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.notes.R
import com.example.notes.core.theme.DarkPrimary
import com.example.notes.core.theme.TagBorder

@Composable
fun NotesTopBar(
    search: String,
    onSearchChange: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(top = 60.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.width(22.dp))

            SearchField(
                search = search,
                onSearchChange = onSearchChange,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(9.dp))

            SettingsButton(
                onClick = onSettingsClick,
                size = 50.dp
            )

            Spacer(modifier = Modifier.width(22.dp))
        }
    }
}

@Composable
fun SearchField(
    search: String,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(50.dp)
            .background(DarkPrimary, RoundedCornerShape(13.dp))
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_find),
                contentDescription = "Search",
                tint = TagBorder,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            BasicTextField(
                value = search,
                onValueChange = onSearchChange,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                cursorBrush = SolidColor(TagBorder),
                decorationBox = { innerTextField ->
                    if (search.isEmpty()) {
                        Text(
                            text = "поиск по заметкам",
                            color = TagBorder
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
fun SettingsButton(
    onClick: () -> Unit,
    size: Dp
) {
    Box(
        modifier = Modifier
            .height(size)
            .width(size),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_settings),
                contentDescription = "Settings",
                tint = Color.Black
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun NotesTopBarPreview() {
    NotesTopBar(
        search = "",
        onSearchChange = {},
        onSettingsClick = {}
    )
}