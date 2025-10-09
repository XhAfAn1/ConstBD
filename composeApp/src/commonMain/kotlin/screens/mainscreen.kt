package screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun mainscreen() {
    var showAlert by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }
    var showCustomDialog by remember { mutableStateOf(false) }
    var showPopup by remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Alert & Dialog Showcase", style = MaterialTheme.typography.titleLarge)

        Button(onClick = { showAlert = true }) { Text("Simple AlertDialog") }
        Button(onClick = { showConfirm = true }) { Text("Confirm Dialog") }
        Button(onClick = { showCustomDialog = true }) { Text("Custom Dialog") }
        Button(onClick = { showPopup = true }) { Text("Popup Example") }
        Button(onClick = { showBottomSheet = true }) { Text("Bottom Sheet") }
    }

    // 1️⃣ Simple Alert
    if (showAlert) {
//        Snackbar(
//            action = {
//                TextButton(onClick = {
//                    showAlert = false
//                }) {
//                    Text("Undo")
//                }
//            },
//            content = {
//                Text("This is a manual Snackbar")
//            },
//            actionOnNewLine = true,
//            dismissAction = {
//                TextButton(onClick = {
//                    showAlert = false
//                }) {
//                    Text("Dismiss")
//                }
//            }
//        )

        showSnackbar("This is a manual Snackbar")
    }

    // 2️⃣ Confirm Dialog
    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Action") },
            text = { Text("Are you sure you want to continue?") },
            confirmButton = {
                TextButton(onClick = { showConfirm = false }) { Text("Yes") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) { Text("No") }
            }
        )
    }

    // 3️⃣ Custom Dialog
    if (showCustomDialog) {
        Dialog(onDismissRequest = { showCustomDialog = false }) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = Color(0xFFF9F9F9),
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Custom Dialog", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("You can design anything inside this dialog.")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { showCustomDialog = false }) {
                        Text("Close")
                    }
                }
            }
        }
    }

    // 4️⃣ Popup
    if (showPopup) {
        Popup(
            alignment = Alignment.Center,
            onDismissRequest = { showPopup = false },
            properties = PopupProperties(focusable = true)
        ) {
            Surface(
                color = Color(0xFFEEEEEE),
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Popup Example")
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { showPopup = false }) { Text("Dismiss") }
                }
            }
        }
    }

    // 5️⃣ Bottom Sheet
    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Bottom Sheet Dialog")
                Spacer(modifier = Modifier.height(10.dp))
                Text("Useful for menus or options.")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { showBottomSheet = false }) {
                    Text("Close Sheet")
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

expect fun showSnackbar(string: String)

