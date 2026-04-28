package com.example.composebasic.Komponen

import android.media.Image
import com.example.composebasic.R
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size


@Composable
fun EditTextExample() {

    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Ini adalah teks Outline") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Blue,
            unfocusedIndicatorColor = Color.Black
        )
    )
}

@Composable
fun NotOutlinedEditTextExample() {

    var text by remember { mutableStateOf("") }

    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(stringResource(id = R.string.sample)) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 16.dp)
    )
}

@Composable
fun ButtonWithIcon() {

    var showDialog by remember { mutableStateOf(false) }

    Button(onClick = { showDialog = true }) {
        Icon(
            painter = painterResource(id = R.drawable.baseline_fastfood_24),
            contentDescription = null
        )

        Text("Smile")
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(onClick = { showDialog = false }) {
                    Text("Baybay")
                }
            },
            title = { Text("Tetaplah tersenyum dan bahagia") },
            text = { Text("Smiley sudah menyapamu") }
        )
    }
}
@Composable
fun ImageViewExample() {
    Image(
        painter = painterResource(id = R.drawable.baseline_fastfood_24),
        contentDescription = stringResource(id = R.string.image_description),
        modifier = Modifier.size(200.dp)
    )
}

@Composable
fun Imageredirectnotice() {
    Image(
        painter = painterResource(id = R.drawable.redirectnotice),
        contentDescription = stringResource(id = R.string.image_description),
        modifier = Modifier.size(200.dp)
    )
}



@Preview(showBackground = true)
@Composable
fun UIElementsPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        EditTextExample()
    }

}