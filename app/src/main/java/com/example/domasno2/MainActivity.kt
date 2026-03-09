package com.example.domasno1

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFFEF6C00),
                    secondary = Color(0xFFFFB74D),
                    background = Color(0xFFFFF3E0),
                    surface = Color.White
                )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                ) {
                    TaggedSearchScreen()
                }
            }
        }
    }
}

@Composable
fun TaggedSearchScreen() {

    val context = LocalContext.current

    var searchQuery by remember { mutableStateOf("") }
    var tagQuery by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    var dictionary by remember { mutableStateOf(loadDictionary(context)) }

    val tags = listOf(
        "AndroidFP",
        "Deitel",
        "Google",
        "iPhoneFP",
        "JavaFP",
        "JavaHTP"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ElevatedCard(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.elevatedCardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.elevatedCardElevation(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Enter search query") },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = tagQuery,
            onValueChange = { tagQuery = it },
            label = { Text("Tag your query") },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                val query = searchQuery.lowercase()

                val found = dictionary.entries.find {
                    it.key.lowercase() == query || it.value.lowercase() == query
                }

                result = if (found != null) {
                    "${found.key} = ${found.value}"
                } else {
                    "Word not found"
                }

            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Save")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(result)

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Tagged Searches",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(18.dp))

        tags.forEach { tag ->
            TagItem(tag)
            Spacer(modifier = Modifier.height(14.dp))
        }

        Spacer(modifier = Modifier.height(30.dp))

        FilledTonalButton(
            onClick = {
                dictionary = emptyMap()
                result = "Dictionary cleared"
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = Color(0xFFFFCC80)
            )
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete Icon"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Remove Tags")
        }
    }
}

fun loadDictionary(context: Context): Map<String, String> {

    val map = mutableMapOf<String, String>()

    val inputStream = context.resources.openRawResource(
        context.resources.getIdentifier(
            "dictionary",
            "raw",
            context.packageName
        )
    )

    val reader = BufferedReader(InputStreamReader(inputStream))

    reader.forEachLine {

        val parts = it.split(",")

        if (parts.size == 2) {
            val eng = parts[0].trim()
            val mk = parts[1].trim()
            map[eng] = mk
        }
    }

    return map
}

@Composable
fun TagItem(tagName: String) {
    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.elevatedCardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = tagName,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = { },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Edit")
            }
        }
    }
}