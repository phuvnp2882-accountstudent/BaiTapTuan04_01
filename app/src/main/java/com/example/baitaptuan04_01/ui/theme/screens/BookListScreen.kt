package com.example.baitaptuan04_01.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.Alignment
import com.example.baitaptuan04_01.ui.theme.LibraryViewModel

@Composable
fun BookListScreen(navController: NavController, vm: LibraryViewModel) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Danh sách sách", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))

        LazyColumn(Modifier.weight(1f)) {
            items(vm.books) { book ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = vm.selectedBookIds.contains(book.id),
                            onCheckedChange = { vm.toggleBookSelection(book.id, it) },
                            enabled = !book.isBorrowed || vm.selectedBookIds.contains(book.id)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }

                    Text(
                        text = if (book.isBorrowed) "Đã mượn" else "Có thể mượn",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }


        Button(
            onClick = {
                vm.confirmBorrow()
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lưu / Mượn")
        }
    }
}
