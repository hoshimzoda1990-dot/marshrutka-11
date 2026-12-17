package com.marshrutka11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MarshrutkaAppScreen()
                }
            }
        }
    }
}

@Composable
fun MarshrutkaAppScreen() {
    var trips by remember { mutableIntStateOf(0) }
    var passengers by remember { mutableIntStateOf(0) }
    var isForward by remember { mutableIntStateOf(true) }

    val forwardStops = listOf(
        "Остановка 1 (начальная — укажи свою точку)",
        "Остановка 2 (промежуточная)",
        "Остановка 3 (центр / пересадка)",
        "Остановка 4 (конечная — укажи свою точку)"
    )
    val returnStops = forwardStops.reversed()
    val activeStops = if (isForward) forwardStops else returnStops

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Маршрутка 11 — Худжанд",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Рабочий экран учёта и маршрута",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Городской маршрут № 11",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Рейсов за смену: $trips   •   Пассажиров: $passengers",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Интервал и заметки: укажи свои данные по смене",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        item {
            CounterCard(
                title = "Счётчик рейсов",
                value = trips,
                onAddOne = { trips++ },
                onAddFive = { trips += 5 },
                onMinusOne = { if (trips > 0) trips-- },
                onReset = { trips = 0 }
            )
        }

        item {
            CounterCard(
                title = "Счётчик пассажиров",
                value = passengers,
                onAddOne = { passengers++ },
                onAddFive = { passengers += 5 },
                onMinusOne = { if (passengers > 0) passengers-- },
                onReset = { passengers = 0 }
            )
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Остановки маршрута № 11",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = isForward,
                            onClick = { isForward = true },
                            label = { Text("Туда") }
                        )
                        FilterChip(
                            selected = !isForward,
                            onClick = { isForward = false },
                            label = { Text("Обратно") }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    activeStops.forEachIndexed { index, stopName ->
                        if (index > 0) {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        }
                        Text(
                            text = "${index + 1}. $stopName",
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CounterCard(
    title: String,
    value: Int,
    onAddOne: () -> Unit,
    onAddFive: () -> Unit,
    onMinusOne: () -> Unit,
    onReset: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value.toString(),
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onMinusOne,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "−1", fontSize = 16.sp)
                }
                Button(
                    onClick = onAddOne,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "+1", fontSize = 16.sp)
                }
                Button(
                    onClick = onAddFive,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "+5", fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onReset,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Сбросить")
            }
        }
    }
}
