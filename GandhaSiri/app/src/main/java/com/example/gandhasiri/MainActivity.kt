package com.example.gandhasiri

import android.os.Bundle
import android.telephony.SmsManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import java.util.UUID


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Success Criteria: Sandal/Wood color palette
            Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF5F5DC)) {
                SandalwoodApp()
            }
        }
    }

    @Composable
    fun SandalwoodApp() {
        var girthValue by remember { mutableStateOf("") }
        var infoText by remember { mutableStateOf("Ready to tag trees") }

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "Gandha-Siri Register",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFF5D4037)
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = girthValue,
                onValueChange = { girthValue = it },
                label = { Text("Girth (cm)") },
                modifier = Modifier.fillMaxWidth()
            )

            // FIX: Added the curly braces {} at the end for the Button label
            Button(
                onClick = {
                    val gValue = girthValue.toDoubleOrNull() ?: 0.0
                    val uniqueID = "SRI-${UUID.randomUUID().toString().take(5).uppercase()}"
                    val maturity = if (gValue >= 60.0) "Mature (Harvest Ready)" else "Growing"
                    infoText = "Tree ID: $uniqueID\nStatus: $maturity"
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5D4037))
            ) {
                Text("Register & Tag Tree", color = Color.White)
            }

            Text(infoText, color = Color(0xFF2E7D32), style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {
                    try {
                        // Updated for newer Android versions
                        val smsManager: SmsManager = this@MainActivity.getSystemService(SmsManager::class.java)
                        smsManager.sendTextMessage(
                            "911",
                            null,
                            "SECURITY ALERT: Theft activity detected!",
                            null,
                            null
                        )
                        Toast.makeText(this@MainActivity, "Alert Sent!", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("PANIC BUTTON", color = Color.White)
            }


        }
    }
}