package com.example.gismetioapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherLauncherScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var selectedCity by remember { mutableStateOf(cities.first()) }
    var selectedPeriod by remember { mutableStateOf(ForecastPeriod.TODAY) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Погода на Gismeteo",
            color = Color(0xFF1B5E20),
            fontSize = 28.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Выберите город:",
            color = Color(0xFF2E7D32),
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .border(1.dp, Color(0xFF81C784))
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(cities) { city ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (selectedCity == city),
                                onClick = { selectedCity = city }
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (selectedCity == city),
                            onClick = null
                        )
                        Text(
                            text = city.title,
                            color = Color(0xFF1B5E20)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Выберите период:",
            color = Color(0xFF2E7D32),
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        ForecastPeriod.entries.forEach { period ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selectedPeriod = period }
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedPeriod == period,
                    onClick = { selectedPeriod = period }
                )
                Text(
                    text = period.title,
                    color = Color(0xFF1B5E20)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                val url = selectedCity.baseUrl + selectedPeriod.suffix
                context.openInBrowser(url)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32),
                contentColor = Color.White
            )
        ) {
            Text("Открыть")
        }
    }
}
