package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.FloatingActionButton
import screens.mainscreen
import screens.searchscreen
import services.data_insert


@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("ConstBD", "Search")

    Scaffold(

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    data_insert().add_to_firebase()
                },
                containerColor = Color(0xFF36ff7d),
                content = {
                    Icon(Icons.Filled.Add, contentDescription = "Add")
                }
            )
        },
        topBar = {
        TopAppBar(

            title = {
                Text(
                    text = tabs[selectedTab],
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF36ff7d), titleContentColor = Color.White
            ),

            )
    }, bottomBar = {
        NavigationBar(
            containerColor = Color.LightGray
        ) {
            // Home Tab
            NavigationBarItem(
                selected = selectedTab==0,
                onClick = { selectedTab=0 }, icon = {
                    Icon(Icons.Filled.Home, contentDescription = "Home")

                }, label = { Text("Home") })

            // Search Tab
            NavigationBarItem(
                selected = selectedTab==1,
                onClick = { selectedTab=1 },
                icon = {
                    Icon(Icons.Filled.Search, contentDescription = "Home")
                },
                label = { Text("Search") })

        }
    }

    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center
        ){
            if (selectedTab==0){
                mainscreen()
            }else{
                searchscreen()
            }
        }
    }
}

