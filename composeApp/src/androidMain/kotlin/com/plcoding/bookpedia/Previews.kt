package com.plcoding.bookpedia

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.plcoding.bookpedia.book.domain.Book
import com.plcoding.bookpedia.core.presentation.book_list.BookListScreen
import com.plcoding.bookpedia.core.presentation.book_list.BookListState


private val books = (1..100).map {
    Book(
        id = "$it",
        title = "Book Tiltle $it",
        imageUrl = "invalid",
        authors = listOf("Authors"),
        description = "Book Description $it",
        languages = emptyList(),
        firstPublishYear = null,
        averageRating = 3.7,
        ratingCount = 5,
        numPages = 100,
        numEditions = 1
    )
}

@Preview
@Composable
private fun BookListScreenPreview() {
    BookListScreen(
        state = BookListState(
            searchResults = books
        ),
        onAction = { }
    )
}
