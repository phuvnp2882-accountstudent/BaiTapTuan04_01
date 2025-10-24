package com.example.baitaptuan04_01.data

class LibraryRepository {
    val allBooks = mutableListOf(
        Book(1, "Sách 01"),
        Book(2, "Sách 02"),
        Book(3, "Sách 03"),
        Book(4, "Sách 04"),
        Book(5, "Sách 05")
    )

    val allStudents = mutableListOf(
        Student(1, "Nguyen Van A"),
        Student(2, "Nguyen Thi B"),
        Student(3, "Nguyen Van C")
    )

    private var currentStudentId = 1

    fun getCurrentStudent(): Student = allStudents.first { it.id == currentStudentId }

    fun setCurrentStudent(id: Int) { currentStudentId = id }

    fun borrowBooksForCurrent(selectedBookIds: List<Int>) {
        val student = getCurrentStudent()
        selectedBookIds.forEach { id ->
            val book = allBooks.first { it.id == id }
            student.borrowBook(book)
        }
    }

    fun returnBookForCurrent(bookId: Int) {
        val student = getCurrentStudent()
        student.borrowedBooks.firstOrNull { it.id == bookId }?.let { student.returnBook(it) }
    }
}
