package com.example.urlanh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.urlanh.ui.theme.UrlanhTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UrlanhTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ImageFromUrlInputScreen()
                }
            }
        }
    }
}

@Composable
fun ImageFromUrlInputScreen() {
    // 📝 Lưu URL người dùng nhập
    var urlText by remember { mutableStateOf(TextFieldValue("")) }
    // 🔄 Lưu URL cuối cùng đã xác nhận để hiển thị
    var imageUrl by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Nhập URL ảnh để hiển thị",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Ô nhập URL
        OutlinedTextField(
            value = urlText,
            onValueChange = { urlText = it },
            label = { Text("Dán URL ảnh vào đây") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nút hiển thị ảnh
        Button(onClick = {
            imageUrl = urlText.text.ifBlank { null }
        }) {
            Text("Hiển thị ảnh")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Vùng hiển thị ảnh
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center
        ) {
            when {
                imageUrl == null -> Text("Chưa có URL ảnh nào được nhập")
                else -> SubcomposeAsyncImage(
                    model = imageUrl,
                    contentDescription = "Ảnh từ URL người dùng nhập",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    loading = {
                        CircularProgressIndicator(modifier = Modifier.size(40.dp))
                    },
                    error = {
                        Text("Không thể tải ảnh từ URL này")
                    }
                )
            }
        }
    }
}
