package com.himanshu.composelearn

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.himanshu.composelearn.ui.theme.ComposeLearnTheme
import kotlinx.coroutines.CoroutineScope


val LocalColorTheme = staticCompositionLocalOf<String> { error("gsa") }  // Default value


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLearnTheme {
                Scaffold { innerPadding ->
                    ContactRow(
                        contact = Contact(
                            name = "Himanshu",
                            address = "9760924528"
                        ),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ContactRow(
    contact: Contact,
    modifier: Modifier = Modifier,
) {
    var selected by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        ContactDetails(contact)

        Switch(
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Green,
                uncheckedThumbColor = Color.Gray,
                checkedTrackColor = Color.hsv(200f, .8f, .6f),
                uncheckedTrackColor = Color.DarkGray
            ),
            thumbContent = {
                Text(
                    text = if (selected) "ON" else "OFF",
                    fontSize = 10.sp
                )
            },
            checked = selected,
            onCheckedChange = { selected = !selected }
        )

    }
}

@Composable
fun ContactDetails(contact: Contact) {
    Row(
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = {}
        ),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(text = contact.name)
        Text(text = contact.address)

    }
}

@Composable
fun UpdatableTextView() {
    var text by remember { mutableStateOf("Initial Text") }

    Column {
        Button(onClick = { text = "Updated from Compose" }) {
            Text("Update TextView")
        }

        AndroidView(
            factory = { context ->
                TextView(context).apply {
                    textSize = 20f
                }
            },
            update = { textView ->
                textView.text = text
            }
        )
    }
}

@Composable
fun NavScreen() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Home"
    ) {
        composable("Home") { HomeScreen(navController) }
        composable("second/{itemId}/{id}") { navEntry ->

            val itemId = navEntry.arguments?.getString("itemId")
            val id = navEntry.arguments?.getString("id")
            SecondScreen(navController, itemId!!, id!!)
        }
    }
}

@Composable
fun HomeScreen(navController: NavController = rememberNavController()) {

    CompositionLocalProvider(LocalColorTheme provides "HPS") {

    }


    Column {

        Text("Home Screen")

        Button(
            onClick = { navController.navigate("second/{24}/{23}") }
        ) {
            Text(
                LocalColorTheme.current
            )

        }
    }
}

@Composable
fun SecondScreen(
    navController: NavController = rememberNavController(),
    itemId: String,
    id: String
) {

    val scope = rememberCoroutineScope()

    snapshotFlow { }


    Column {
        Text("Second Screen $itemId $id")

        Button(
            onClick = { navController.navigate("Home") }
        ) {
            Text("Go Home")
        }
    }
}

@Composable
fun ListItem(listState: LazyListState) {

    val isVisible = remember(listState.firstVisibleItemIndex) {

        listState.firstVisibleItemIndex > 6
    }

    LazyColumn(state = listState) {
        items(40) { item ->
            Text(
                "Item number  $item", modifier = Modifier
                    .padding(10.dp)
                    .height(50.dp)
            )
        }

    }
    if (isVisible) {
        FloatingActionButton(onClick = {
        }, modifier = Modifier.size(50.dp)) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowUp,
                contentDescription = "button"
            )
        }
    }
}

@Composable
fun DerivedStateExample() {
    var text by remember { mutableStateOf("") }

    // derivedStateOf creates a derived state that only updates when `text` changes
    val isTextLong by remember {
        derivedStateOf { text.length > 5 }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = text,
            onValueChange = { newText -> text = newText },
            label = { Text("Enter text") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // `isTextLong` will only be recomposed when `text` changes
        Text(
            text = if (text.length > 5) "Text is long enough" else "Text is too short",
            color = if (text.length > 5) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
    }
}


data class Contact(
    val name: String,
    val address: String
) {
    fun getDetails() = "$name lives at $address"
}


@Composable
fun RowComposable() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(50))
            .background(Color.Blue)
            .clip(RoundedCornerShape(50))


    ) {

    }
}


@Preview(showBackground = true)
@Composable
fun ContactCard(
    name: String = "John Doe",
    phone: String = "123-456-7890"
) {
    Row(
        modifier = Modifier
            .background(Color.Gray)
            .padding(16.dp)
            .customColor(isError = false)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.Blue)
    ) {
        Text("Himanshu")
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = null
        )
    }

}

fun Modifier.customColor(isError: Boolean) =
    this.then(Modifier.background(if (isError) Color.Red else Color.Green))


