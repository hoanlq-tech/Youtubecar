package com.carluxury.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.luxcar.auto.BuildConfig

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DeveloperHome(
                        developerMode = BuildConfig.DEVELOPER_MODE,
                        onContinue = { /* Connect restored app modules here. */ }
                    )
                }
            }
        }
    }
}

@Composable
private fun DeveloperHome(
    developerMode: Boolean,
    onContinue: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Youtubecar – Developer Edition", style = MaterialTheme.typography.headlineSmall)
        Text(
            if (developerMode) "Developer Mode: CMS không được cấu hình trong project khung."
            else "Production: cần tích hợp xác thực hợp lệ từ mã nguồn được sở hữu."
        )
        Button(onClick = onContinue, modifier = Modifier.padding(top = 20.dp)) {
            Text("Mở ứng dụng")
        }
        Text(
            "Bản khung phục hồi. Các module gốc cần được decompile và tích hợp lại.",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
