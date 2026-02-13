package com.example.notes.features.noteedit.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notes.core.theme.LightPrimary
import com.example.notes.core.theme.TagBorder
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.window.Popup
import androidx.compose.foundation.lazy.items
import com.example.notes.core.navigation.Router

@Composable
fun TagDropdown(
    selectedTagId: Int?,
    isExpanded: Boolean,
    onOpen: () -> Unit,
    onClose: () -> Unit,
    onTagSelected: (Int?) -> Unit,
    router: Router
) {
    Box {
        // Компонент отображения текущего тега
        TagDisplayComponent(
            selectedTagId = selectedTagId,
            onOpen = onOpen
        )

        // Всплывающее меню с тегами
        if (isExpanded) {
            TagPopup(
                selectedTagId = selectedTagId,
                onClose = onClose,
                onTagSelected = onTagSelected,
                router = router
            )
        }
    }
}
@Composable
fun TagDisplayComponent(
    selectedTagId: Int?,
    onOpen: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (selectedTagId != null) Color.Black else LightPrimary)
            .clickable { onOpen() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = selectedTagId?.let { "#Тег $it" } ?: "Без тега",
            color = if (selectedTagId != null) Color.White else TagBorder,
            fontSize = 12.sp
        )
    }
}
@Composable
fun TagPopup(
    selectedTagId: Int?,
    onClose: () -> Unit,
    onTagSelected: (Int?) -> Unit,
    router: Router
) {
    Popup(onDismissRequest = onClose) {
        Box(
            modifier = Modifier
                .widthIn(max = 180.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color.Black.copy(alpha = 0.15f),
                    spotColor = Color.Black.copy(alpha = 0.15f)
                )
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(6.dp)
        ) {
            LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                items((0..6).toList()) { tag ->
                    TagItem(
                        tag = tag,
                        selectedTagId = selectedTagId,
                        onTagSelected = onTagSelected,
                        onClose = onClose
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    CreateNewTagOption(onClose = onClose, router = router)
                }
            }
        }
    }
}
@Composable
fun TagItem(
    tag: Int,
    selectedTagId: Int?,
    onTagSelected: (Int?) -> Unit,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (tag == selectedTagId) Color.Black else Color.White)
            .clickable {
                onTagSelected(tag)
                onClose()
            }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = "#Тег $tag",
            color = if (tag == selectedTagId) Color.White else TagBorder,
            fontSize = 12.sp
        )
    }
}

@Composable
fun CreateNewTagOption(
    onClose: () -> Unit,
    router: Router
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable {
                onClose()
                router.openTags()
            }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Создать новый тег",
            color = TagBorder,
            fontSize = 12.sp
        )
    }
}
