package com.example.labs

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.labs.ui.theme.LabsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabsTheme {
                Name()
            }
        }
    }
}

//TEXT ENTRY FIELD WITH NAVIGATION
//
//
val navigationText = listOf("Radio", "Dice", "Nav")
val navigationIcon = listOf(Icons.Filled.AddCircle, Icons.Filled.Build, Icons.Filled.Menu)
@Composable
fun NavigationComponents() {

}

@Composable
fun Name(initial : String = ""){
    val (name, setName) = remember { mutableStateOf(initial) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
//            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ShowText("Please enter your name", "Hello ", name, "!")
            EditTextField(description = "name", text = name, onChange = setName)
        }
    }
}

@Composable
fun ShowText(empty: String, prefix: String, value: String, suffix: String) {
    Text(text = if(value == "") empty else "$prefix$value$suffix")
}

@Composable
fun EditTextField(description: String, text: String, onChange: (String) -> Unit) {
    TextField(value = text, onValueChange = { onChange(it) }, label = { Text(description) })
}

//DICE ROLL THING
//
//
//@Composable
//fun RollDiceToggle() {
//    var bold by rememberSaveable() { mutableStateOf(false) }
//    Surface(
//        modifier = Modifier.fillMaxSize(),
//        color = MaterialTheme.colorScheme.background
//    ) {
//        Column (
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Roller(enabled = bold)
//            Bold(bold = bold, onBoldToggle = {bold = it})
//        }
//    }
//}
//
//@Composable
//fun Roller(modifier: Modifier = Modifier, value: Int = 0, enabled: Boolean = false) {
//    var rolled by remember { mutableStateOf(value) }
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = if (!enabled) "Dice Disabled." else if(rolled == 0) "Please Roll The Dice."  else "$rolled",
//            modifier = modifier
//        )
//        Button(onClick = {
//            rolled = (1 .. 6).random()},
//            enabled = enabled)
//        {
//            Text("Roll Dice")
//        }
//    }
//}
//
//@Composable
//fun Bold(bold: Boolean, onBoldToggle: (Boolean) -> Unit){
//    Row(
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.Center)
//    {
//        Switch(bold, onBoldToggle)
//        Spacer(Modifier.size(8.dp))
//        Text(text = if(bold) "On" else "Off")
//    }
//}

//lab 3a
//RADIO BUTTONS
//
//
//@Composable
//fun RadioButtons() {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(10.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.Start
//    ) {
//        Text("Shirt Size")
//        val choices = listOf("small", "medium", "large", "extra large")
//        val (shirt_size, onSelectedFun) = remember { mutableStateOf("") }
//        choices.forEach { description ->
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                RadioButton(description == shirt_size,
//                    {onSelectedFun(description)})
//                Text(description)
//            }
//        }
//    }
//}