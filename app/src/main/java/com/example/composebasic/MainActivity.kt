package com.example.composebasic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composebasic.Komponen.ButtonWithIcon
import com.example.composebasic.Komponen.EditTextExample
import com.example.composebasic.Komponen.ImageViewExample
import com.example.composebasic.Komponen.NotOutlinedEditTextExample
import com.example.composebasic.ui.theme.ComposeBasicTheme
import com.example.composebasic.Komponen.Imageredirectnotice

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                    ) {

                        EditTextExample()
                        NotOutlinedEditTextExample()
                        ButtonWithIcon()
                        ImageViewExample()
                        Imageredirectnotice()
                    }
                }
            }
        }
    }
}

