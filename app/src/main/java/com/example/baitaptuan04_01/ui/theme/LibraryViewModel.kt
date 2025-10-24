package com.example.baitaptuan04_01.ui.theme

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.baitaptuan04_01.data.Book
import com.example.baitaptuan04_01.data.LibraryRepository
import com.example.baitaptuan04_01.data.Student

class LibraryViewModel : ViewModel() {
    private val repo = LibraryRepository()

    var students = mutableStateListOf<Student>()
        private set
    var books = mutableStateListOf<Book>()
        private set
    var currentStudent by mutableStateOf(repo.getCurrentStudent())
        private set
    var selectedBookIds by mutableStateOf(setOf<Int>())
        private set

    init {
        students.addAll(repo.allStudents)
        books.addAll(repo.allBooks)
        currentStudent = repo.getCurrentStudent()
        selectedBookIds = currentStudent.borrowedBooks.map { it.id }.toSet()
    }

    fun selectStudent(id: Int) {
        repo.setCurrentStudent(id)
        currentStudent = repo.getCurrentStudent()
        selectedBookIds = currentStudent.borrowedBooks.map { it.id }.toSet()
    }

    fun toggleBookSelection(bookId: Int, checked: Boolean) {
        selectedBookIds = if (checked) selectedBookIds + bookId else selectedBookIds - bookId
    }

    fun confirmBorrow() {
        repo.borrowBooksForCurrent(selectedBookIds.toList())
        refresh()
    }

    fun returnBook(bookId: Int, checked: Boolean) {
        if (!checked) {
            repo.returnBookForCurrent(bookId)
            refresh()
        }
    }

    private fun refresh() {
        books.clear(); books.addAll(repo.allBooks)
        currentStudent = repo.getCurrentStudent()
        selectedBookIds = currentStudent.borrowedBooks.map { it.id }.toSet()
    }
}
