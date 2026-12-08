package com.augusto.meuprimeiroappcompose.ui.component.basic_demo

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.augusto.meuprimeiroappcompose.R
import com.augusto.meuprimeiroappcompose.ui.theme.MeuPrimeiroAppComposeTheme
import java.nio.file.WatchEvent

@Composable
fun BasicDemo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Texto
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = LoremIpsum(words = 200).values.joinToString(),
            color = Color.Red,
            fontSize = TextUnit(value = 16f, type = TextUnitType.Sp),
            textAlign = TextAlign.Start,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            // ...
        )

        // Botão
        val context = LocalContext.current
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = true,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(
                width = 2.dp,
                Brush.linearGradient(
                    listOf(
                        Color.Green,
                        Color.Blue
                    )
                )
            ),
            elevation = ButtonDefaults.elevatedButtonElevation(defaultElevation = 8.dp),
            onClick = {
                Toast.makeText(context, "Botão clicado!", Toast.LENGTH_SHORT).show()
            }
        ) {
            Text("Botão")
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            enabled = true,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(
                width = 2.dp,
                Brush.linearGradient(
                    listOf(
                        Color.Green,
                        Color.Blue
                    )
                )
            ),
            onClick = {
                Toast.makeText(context, "Botão clicado!", Toast.LENGTH_SHORT).show()
            }
        ) {
            Row {
                // Image
                Image(
                    modifier = Modifier.size(24.dp),
                    painter = painterResource(R.drawable.ic_launcher_background),
                    contentDescription = null
                )
                // Icone
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
                // Espaçamento
                Spacer(Modifier.width(8.dp))
                Text("Botão")
            }
        }

        // Checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = true,
                onCheckedChange = { isChecked ->

                },
                colors = CheckboxDefaults.colors(checkedColor = Color.Magenta)
            )
            Text("Item 1")
        }

        // Switch
        Switch(
            checked = true,
            onCheckedChange = { isChecked ->
            },
            thumbContent = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
            colors = SwitchDefaults.colors(
                checkedTrackColor = Color.Cyan,
                checkedThumbColor = Color.Blue,
                checkedIconColor = Color.Green
            )
        )

        // Card
        Card(
            modifier = Modifier.size(width = 300.dp, height = 200.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
            border = BorderStroke(width = 2.dp, color = Color.Red),
        ) {
            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                Row {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null
                    )
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = LoremIpsum(words = 5).values.joinToString(),
                        color = Color.Red,
                        fontSize = TextUnit(value = 16f, type = TextUnitType.Sp),
                        textAlign = TextAlign.Start,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge,
                        // ...
                    )
                }
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = LoremIpsum(words = 25).values.joinToString(),
                    color = Color.Red,
                    textAlign = TextAlign.Start,
                    style = MaterialTheme.typography.bodyMedium,
                    // ...
                )
            }
        }

        // TextField
        TextField(
            value = "",
            onValueChange = { text ->

            },
            placeholder = {
                Text("Placeholder")
            },
            supportingText = {
                Text("Support Text")
            },
            label = {
                Text("Label")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
            // ...
        )

        OutlinedTextField(
            value = "",
            onValueChange = { text ->

            },
            placeholder = {
                Text("Placeholder")
            },
            supportingText = {
                Text("Support Text")
            },
            label = {
                Text("Label")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
            // ...
        )

        // Botão de seleção única
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = true,
                onClick = {

                }
            )
            Text("Item 1")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BasicDemoPreview() {
    MeuPrimeiroAppComposeTheme {
        BasicDemo()
    }
}