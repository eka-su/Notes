package com.example.notes.features.noteslist.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.threeten.bp.LocalDate
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.example.notes.core.theme.LightPrimary
import org.threeten.bp.format.TextStyle
import java.util.Locale

@Composable
fun DateScroll(
    selectedDate: LocalDate?,
    today: LocalDate,
    onDateSelected: (LocalDate) -> Unit
) {
    val dates = remember(today) {
        (-7..7).map { today.plusDays(it.toLong()) }
    }

    val initialIndex = dates.indexOf(today)

    val listState = rememberLazyListState(initialFirstVisibleItemIndex = initialIndex)

    DateScrollLayout(
        dates = dates,
        selectedDate = selectedDate,
        onDateSelected = onDateSelected,
        listState = listState
    )
}

@Composable
private fun DateScrollLayout(
    dates: List<LocalDate>,
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    listState: LazyListState
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .clipToBounds()
    ) {
        val sidePadding = 22.dp
        val itemSpacing = 5.dp
        val visibleItems = 6

        val itemWidth =
            (maxWidth - sidePadding * 2 - itemSpacing * (visibleItems - 1)) / visibleItems

        LazyRow(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = sidePadding, vertical = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(itemSpacing)
        ) {
            items(
                items = dates,
                key = { it.toEpochDay() }
            ) { date ->
                DateCard(
                    date = date,
                    isSelected = date == selectedDate,
                    width = itemWidth,
                    onClick = { onDateSelected(date) }
                )
            }
        }
    }
}

@Composable
private fun DateCard(
    date: LocalDate,
    isSelected: Boolean,
    width: Dp,
    onClick: () -> Unit
) {
    val textColor = if (isSelected) Color.White else Color.Black
    val backgroundColor = if (isSelected) Color.Black else Color.Transparent
    val borderColor = if (isSelected) Color.Transparent else LightPrimary

    Column(
        modifier = Modifier
            .width(width)
            .aspectRatio(42f / 76f)
            .background(backgroundColor, RoundedCornerShape(14.dp))
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DateWeekDay(date, textColor)
        Spacer(Modifier.height(4.dp))
        DateDayNumber(date, textColor)
        Spacer(Modifier.height(4.dp))
        DateMonth(date, textColor)
    }
}

@Composable
private fun DateWeekDay(
    date: LocalDate,
    color: Color
) {
    Text(
        text = date.dayOfWeek
            .getDisplayName(TextStyle.SHORT, Locale("ru"))
            .take(2),
        fontSize = 12.sp,
        color = color
    )
}

@Composable
private fun DateDayNumber(
    date: LocalDate,
    color: Color
) {
    Text(
        text = date.dayOfMonth.toString(),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = color
    )
}

@Composable
private fun DateMonth(
    date: LocalDate,
    color: Color
) {
    Text(
        text = date.month
            .getDisplayName(TextStyle.SHORT, Locale("ru"))
            .take(3),
        fontSize = 12.sp,
        color = color
    )
}



@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun DateScrollSimplePreview() {
    DateScroll(
        selectedDate = LocalDate.of(2024, 1, 18),
        today = LocalDate.of(2024, 1, 15),
        onDateSelected = {}
    )
}