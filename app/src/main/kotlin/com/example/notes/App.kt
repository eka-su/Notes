package com.example.notes

import android.app.Application
import androidx.compose.ui.graphics.toArgb
import com.example.notes.core.di.AppModule
import com.example.notes.core.theme.TagBlue
import com.example.notes.core.theme.TagPink
import com.example.notes.core.theme.TagPurple
import com.example.notes.core.theme.TagYellow
import com.example.notes.features.noteslist.data.local.NoteEntity
import com.example.notes.features.noteslist.data.local.NotesDao
import com.jakewharton.threetenabp.AndroidThreeTen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.java.KoinJavaComponent.getKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        AndroidThreeTen.init(this)
        startKoin {
            androidContext(this@App)
            modules(AppModule.modules)
        }

        val dao: NotesDao = getKoin().get()
        seedFakeNotes(dao)
    }
}


fun seedFakeNotes(notesDao: NotesDao) {
    val fakeNotes = listOf(
        // Очень короткая заметка
        NoteEntity(
            title = "Пароль от Wi-Fi",
            content = "qwerty12345",
            createdAt = System.currentTimeMillis() - 86400000L * 30,
            tagId = 1,
            color = TagBlue.toArgb()
        ),

        // Короткая заметка
        NoteEntity(
            title = "Встреча",
            content = "Завтра в 15:00 с командой",
            createdAt = System.currentTimeMillis() - 86400000L * 7,
            tagId = 2,
            color = TagPink.toArgb()
        ),

        // Средняя заметка - покупки
        NoteEntity(
            title = "Покупки",
            content = "Молоко, Хлеб, Яйца\n" +
                    "Сыр, Масло, Йогурт\n" +
                    "Фрукты: яблоки, бананы\n" +
                    "Хозяйственное: мыло",
            createdAt = System.currentTimeMillis() - 86400000L * 3,
            tagId = 1,
            color = TagBlue.toArgb()
        ),

        // Большая заметка - работа
        NoteEntity(
            title = "Рабочие задачи",
            content = "Сделать отчёт по проекту\n" +
                    "Подготовить презентацию для собрания\n" +
                    "Созвониться с заказчиком в 14:00\n" +
                    "Проверить почту\n" +
                    "Обновить документацию\n" +
                    "Исправить баги",
            createdAt = System.currentTimeMillis() - 86400000L * 2,
            tagId = 2,
            color = TagPink.toArgb()
        ),

        // Очень большая заметка - учёба
        NoteEntity(
            title = "Учёба",
            content = "Прочитать главы 3 и 4 по истории\n" +
                    "Подготовить реферат по литературе\n" +
                    "Решить задачи по математике №15-25\n" +
                    "Выучить новые слова по английскому: 30 слов\n" +
                    "Посмотреть лекции по программированию\n" +
                    "Написать конспект по философии\n" +
                    "Сделать лабораторную работу по физике\n" +
                    "Подготовиться к контрольной по химии\n" +
                    "Повторить правила русского языка\n" +
                    "Сделать презентацию по биологии\n" +
                    "Написать эссе по обществознанию",
            createdAt = System.currentTimeMillis() - 86400000L,
            tagId = 3,
            color = TagYellow.toArgb()
        ),

        // План на неделю - большая заметка
        NoteEntity(
            title = "План на неделю",
            content = "Понедельник: посетить врача\n" +
                    "Вторник: оплатить коммунальные услуги\n" +
                    "Среда: забрать заказ\n" +
                    "Четверг: поздравить маму\n" +
                    "Пятница: сходить в спортзал\n" +
                    "Суббота: уборка\n" +
                    "Воскресенье: отдых",
            createdAt = System.currentTimeMillis(),
            tagId = 4,
            color = TagPurple.toArgb()
        ),

        // Рецепт - большая заметка
        NoteEntity(
            title = "Рецепт пасты",
            content = "Ингредиенты:\n" +
                    "- Спагетти 200г\n" +
                    "- Чеснок 2 зубчика\n" +
                    "- Оливковое масло 3 ст. ложки\n" +
                    "- Перец чили\n" +
                    "- Петрушка\n" +
                    "- Пармезан 50г\n\n" +
                    "Приготовление:\n" +
                    "1. Отварить спагетти\n" +
                    "2. Обжарить чеснок и перец\n" +
                    "3. Добавить пасту\n" +
                    "4. Посыпать сыром",
            createdAt = System.currentTimeMillis() - 43200000L,
            tagId = 1,
            color = TagBlue.toArgb()
        ),

        // Идеи - средняя заметка
        NoteEntity(
            title = "Идеи для проекта",
            content = "1. Добавить тёмную тему\n" +
                    "2. Реализовать поиск\n" +
                    "3. Сделать экспорт\n" +
                    "4. Добавить виджет",
            createdAt = System.currentTimeMillis() - 3600000L,
            tagId = 2,
            color = TagPink.toArgb()
        ),

        // Очень короткая заметка - напоминание
        NoteEntity(
            title = "Важно!",
            content = "Позвонить вечером",
            createdAt = System.currentTimeMillis() - 1800000L,
            tagId = 3,
            color = TagYellow.toArgb()
        ),

        // Длинная заметка - книга
        NoteEntity(
            title = "Книги к прочтению",
            content = "1. Преступление и наказание - Достоевский\n" +
                    "2. Война и мир - Толстой (том 1)\n" +
                    "3. Мастер и Маргарита - Булгаков\n" +
                    "4. 1984 - Оруэлл\n" +
                    "5. Маленький принц - Экзюпери\n" +
                    "6. Три товарища - Ремарк\n" +
                    "7. Портрет Дориана Грея - Уайльд\n" +
                    "8. Сто лет одиночества - Маркес\n" +
                    "9. Улисс - Джойс\n" +
                    "10. Шум и ярость - Фолкнер",
            createdAt = System.currentTimeMillis() - 86400000L * 14,
            tagId = 3,
            color = TagPurple.toArgb()
        ),

        // Средняя заметка - фильмы
        NoteEntity(
            title = "Фильмы на выходные",
            content = "1. Начало\n2. Интерстеллар\n3. Матрица\n4. Бойцовский клуб\n5. Зелёная миля",
            createdAt = System.currentTimeMillis() - 86400000L * 5,
            tagId = 4,
            color = TagPink.toArgb()
        ),

        // Короткая заметка - день рождения
        NoteEntity(
            title = "День рождения",
            content = "Купить подарок Анне (25 мая)",
            createdAt = System.currentTimeMillis() - 86400000L * 10,
            tagId = 1,
            color = TagBlue.toArgb()
        ),

        // Длинная заметка - цели на год
        NoteEntity(
            title = "Цели на 2026 год",
            content = "✓ Личное развитие:\n" +
                    "- Выучить английский до B2\n" +
                    "- Прочитать 12 книг\n" +
                    "- Научиться играть на гитаре\n\n" +
                    "✓ Здоровье:\n" +
                    "- Записаться в спортзал\n" +
                    "- Сбросить 5 кг\n" +
                    "- Правильное питание\n\n" +
                    "✓ Финансы:\n" +
                    "- Накопить 500 000 ₽\n" +
                    "- Сделать ремонт\n" +
                    "- Купить новый ноутбук\n\n" +
                    "✓ Путешествия:\n" +
                    "- Санкт-Петербург\n" +
                    "- Казань\n" +
                    "- Калининград",
            createdAt = System.currentTimeMillis() - 86400000L * 45,
            tagId = 2,
            color = TagYellow.toArgb()
        ),

        // Очень короткая заметка - код
        NoteEntity(
            title = "Код от домофона",
            content = "1234#",
            createdAt = System.currentTimeMillis() - 86400000L * 60,
            tagId = 4,
            color = TagPurple.toArgb()
        )
    )

    CoroutineScope(Dispatchers.IO).launch {
        notesDao.deleteAllNotes()
        fakeNotes.forEach { notesDao.insertNote(it) }
    }
}