package com.example.baitaptuan04_01.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.baitaptuan04_01.ui.theme.LibraryViewModel

@Composable
fun StudentScreen(navController: NavController, vm: LibraryViewModel) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Danh sách sinh viên", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))

        LazyColumn {
            items(vm.students) { stu ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            vm.selectStudent(stu.id)
                            navController.popBackStack()
                        }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 12.dp, bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(stu.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "${stu.borrowedBooks.size} sách đã mượn",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        if (stu.id == vm.currentStudent.id) {
                            AssistChip(
                                onClick = {},
                                label = { Text("Đang chọn") },
                                enabled = false
                            )
                        }
                    }
                }
            }
        }
    }
}
