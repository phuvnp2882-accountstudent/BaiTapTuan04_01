package com.example.baitaptuan04_01.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.baitaptuan04_01.ui.theme.LibraryViewModel
import com.example.baitaptuan04_01.ui.theme.navigation.Screen

@Composable
fun ManageScreen(navController: NavController, vm: LibraryViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hệ thống Quản lý Thư viện",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        var inputName by remember { mutableStateOf("") }
        var confirmed by remember { mutableStateOf(false) }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = inputName,
                onValueChange = { inputName = it },
                label = { Text("Nhập tên sinh viên") },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    val found = vm.students.find { it.name.equals(inputName.trim(), ignoreCase = true) }
                    if (found != null) {
                        vm.selectStudent(found.id)
                        confirmed = true
                    } else {
                        confirmed = false
                    }
                },
                modifier = Modifier.height(56.dp)
            ) {
                Text("Thay đổi")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (confirmed) {
            Text(
                "Danh sách sách đã mượn",
                style = MaterialTheme.typography.titleMedium
            )

            if (vm.currentStudent.borrowedBooks.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Bạn chưa mượn quyển sách nào\nNhấn 'Thêm' để bắt đầu hành trình đọc sách!",
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn {
                    items(vm.currentStudent.borrowedBooks) { book ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Checkbox(
                                checked = true,
                                onCheckedChange = { vm.returnBook(book.id, it) }
                            )
                            Text(book.title, Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { navController.navigate(Screen.Books.route) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Thêm")
            }
        } else {
            // Hiển thị gợi ý nhập tên
            Spacer(Modifier.height(24.dp))
            Text(
                text = "Vui lòng nhập tên sinh viên rồi nhấn 'Thay đổi' để xem danh sách mượn sách.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
