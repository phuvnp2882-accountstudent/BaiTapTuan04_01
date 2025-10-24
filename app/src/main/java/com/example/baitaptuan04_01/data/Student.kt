package com.example.baitaptuan04_01.data

data class Student(
    val id: Int,
    val name: String,
    val borrowedBooks: MutableList<Book> = mutableListOf()
) {
    fun borrowBook(book: Book) {
        if (!book.isBorrowed && borrowedBooks.none { it.id == book.id }) {
            borrowedBooks.add(book)
            book.isBorrowed = true
        }
    }

    fun returnBook(book: Book) {
        borrowedBooks.removeAll { it.id == book.id }
        book.isBorrowed = false
    }
}
