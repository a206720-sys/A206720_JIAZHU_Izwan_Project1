package com.example.a206720_jiazhu_izwan_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a206720_jiazhu_izwan_project1.ui.theme.AppAccentYellow
import com.example.a206720_jiazhu_izwan_project1.ui.theme.AppGrayText
import com.example.a206720_jiazhu_izwan_project1.ui.theme.HealthCardBlue
import com.example.a206720_jiazhu_izwan_project1.ui.theme.HealthCardRing
import com.example.a206720_jiazhu_izwan_project1.ui.theme.LightBlueCard
import com.example.a206720_jiazhu_izwan_project1.ui.theme.OrangeHighlight
import com.example.a206720_jiazhu_izwan_project1.ui.theme.WellTrackTheme

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Input : Screen("input")
    object Calculation : Screen("calculation")
    object Detail : Screen("detail")
    object Summary : Screen("summary")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WellTrackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Project1App()
                }
            }
        }
    }
}

@Composable
fun Project1App(healthViewModel: HealthViewModel = viewModel()) {
    val navController = rememberNavController()

    val goHome: () -> Unit = {
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Home.route) { inclusive = true }
        }
    }

    val goInput: () -> Unit = {
        navController.navigate(Screen.Input.route)
    }

    val goCalculation: () -> Unit = {
        navController.navigate(Screen.Calculation.route)
    }

    val goDetail: () -> Unit = {
        navController.navigate(Screen.Detail.route)
    }

    val goSummary: () -> Unit = {
        navController.navigate(Screen.Summary.route)
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onGoInput = goInput,
                onGoSummary = goSummary,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoHome = goHome
            )
        }

        composable(Screen.Input.route) {
            InputScreen(
                healthViewModel = healthViewModel,
                onGoCalculation = goCalculation,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoDetail = goDetail,
                onGoSummary = goSummary
            )
        }

        composable(Screen.Calculation.route) {
            CalculationScreen(
                healthViewModel = healthViewModel,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation
            )
        }

        composable(Screen.Detail.route) {
            DetailScreen(
                healthViewModel = healthViewModel,
                onGoSummary = goSummary,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail
            )
        }

        composable(Screen.Summary.route) {
            SummaryScreen(
                healthViewModel = healthViewModel,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoSummary = goSummary
            )
        }
    }
}

@Composable
fun HomeScreen(
    onGoInput: () -> Unit,
    onGoSummary: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Project Name: A206720_JIAZHU_Izwan_Project1",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "SDG 3: Good Health and Well-Being",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Input Screen",
            onClick = onGoInput
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            AppCard(
                shape = RoundedCornerShape(20.dp),
                bg = LightBlueCard,
                elevation = 2.dp
            ) {
                Text(
                    text = "Home",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Health Problem",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Students often do not track water, sleep, and exercise consistently.",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    border = BorderStroke(8.dp, HealthCardRing)
                ) {
                    Box(
                        modifier = Modifier.size(110.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "5",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "screens",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Column {
                    InfoText("SDG", "3")
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoText("App", "Ready")
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        IndicatorDots()
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Routes",
                subtitle = "Defined",
                value = "5",
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "State",
                subtitle = "Managed",
                value = "VM",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Solution",
            subtitle = "This app helps students log health habits and review them across multiple screens."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoCalculation,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Calculation", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoDetail,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Detail", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoSummary,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Summary", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "home",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary
        )
    }
}

@Composable
fun InputScreen(
    healthViewModel: HealthViewModel,
    onGoCalculation: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit
) {
    var name by remember { mutableStateOf(healthViewModel.currentName) }
    var water by remember { mutableStateOf(healthViewModel.currentWater) }
    var sleep by remember { mutableStateOf(healthViewModel.currentSleep) }
    var exercise by remember { mutableStateOf(healthViewModel.currentExercise) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Form Input Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Save and Go Calculation",
            onClick = {
                healthViewModel.updateCurrentInput(name, water, sleep, exercise)
                onGoCalculation()
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = 6.dp
        ) {
            Text(
                text = "Input Health Record",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Enter your daily health information.",
                fontSize = 14.sp,
                color = AppGrayText
            )

            Spacer(modifier = Modifier.height(18.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = water,
                onValueChange = { water = it },
                label = { Text("Water Intake") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = sleep,
                onValueChange = { sleep = it },
                label = { Text("Sleep Hours") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = exercise,
                onValueChange = { exercise = it },
                label = { Text("Exercise Minutes") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    healthViewModel.updateCurrentInput(name, water, sleep, exercise)
                    onGoCalculation()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Save and Go Calculation",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Name",
                subtitle = "Current",
                value = if (name.isBlank()) "-" else name,
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Water",
                subtitle = "Current",
                value = if (water.isBlank()) "-" else water,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Input Tip",
            subtitle = "This screen updates temporary input using the ViewModel."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoHome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Back to Home", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "input",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary
        )
    }
}

@Composable
fun CalculationScreen(
    healthViewModel: HealthViewModel,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit
) {
    val status = healthViewModel.calculateHealthStatus()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Calculation Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Detail Screen",
            onClick = onGoDetail
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Processing Result",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Basic health evaluation",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    border = BorderStroke(8.dp, HealthCardRing)
                ) {
                    Box(
                        modifier = Modifier.size(110.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "OK",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "status",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Column {
                    InfoText("Result", status)
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoText("Data", "Processed")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Explanation",
            subtitle = "This screen processes the current input and prepares data before adding it."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                healthViewModel.addRecord()
                onGoSummary()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Add Record and Go Summary", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "calculation",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary
        )
    }
}

@Composable
fun DetailScreen(
    healthViewModel: HealthViewModel,
    onGoSummary: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit
) {
    val record = HealthRecord(
        name = healthViewModel.currentName,
        water = healthViewModel.currentWater,
        sleep = healthViewModel.currentSleep,
        exercise = healthViewModel.currentExercise
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Detail Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Summary Screen",
            onClick = onGoSummary
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                text = "Health Profile Detail",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Name: ${if (record.name.isBlank()) "-" else record.name}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Water Intake: ${if (record.water.isBlank()) "-" else record.water}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Sleep Hours: ${if (record.sleep.isBlank()) "-" else record.sleep}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Exercise Minutes: ${if (record.exercise.isBlank()) "-" else record.exercise}", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Water",
                subtitle = "Detail",
                value = if (record.water.isBlank()) "-" else record.water,
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Sleep",
                subtitle = "Detail",
                value = if (record.sleep.isBlank()) "-" else record.sleep,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoHome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Back to Home", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "detail",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary
        )
    }
}

@Composable
fun SummaryScreen(
    healthViewModel: HealthViewModel,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit
) {
    val records = healthViewModel.records

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Summary List Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Back to Home",
            onClick = onGoHome
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Saved Record List",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "ViewModel shared state",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoText("Total Records", records.size.toString())
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (records.isEmpty()) {
            BottomCard(
                title = "No Record",
                subtitle = "No health record has been added yet."
            )
        } else {
            records.forEach { record ->
                AppCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Text(
                        text = "Name: ${record.name}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Water: ${record.water}", fontSize = 16.sp)
                    Text("Sleep: ${record.sleep}", fontSize = 16.sp)
                    Text("Exercise: ${record.exercise}", fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoInput,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Add Another Record", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "summary",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary
        )
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AppCard(
                shape = CircleShape,
                padding = 0.dp,
                bg = LightBlueCard
            ) {
                Box(
                    modifier = Modifier.size(56.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "AP",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "WellTrack",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Project 1 SDG App",
                    fontSize = 13.sp,
                    color = AppGrayText
                )
            }
        }

        AppCard(
            shape = CircleShape,
            padding = 0.dp
        ) {
            Box(
                modifier = Modifier.size(38.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🔔",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun BigActionButton(
    text: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = AppAccentYellow),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun InfoText(label: String, value: String) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 15.sp
    )
    Text(
        text = value,
        color = Color.White,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun IndicatorDots() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(4) { index ->
            Text(
                text = "●",
                color = if (index == 0) MaterialTheme.colorScheme.primary else Color.Gray,
                fontSize = 12.sp
            )
            if (index < 3) Spacer(modifier = Modifier.width(6.dp))
        }
    }
}

@Composable
fun SmallCard(
    title: String,
    subtitle: String,
    value: String,
    modifier: Modifier = Modifier
) {
    AppCard(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle(title)
            Text(
                text = subtitle,
                color = AppGrayText,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = value,
                color = OrangeHighlight,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BottomCard(
    title: String,
    subtitle: String
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle(title)
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = AppGrayText
            )
        }
    }
}

@Composable
fun BottomNavBar(
    currentScreen: String,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Home",
                color = if (currentScreen == "home") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "home") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoHome() }
            )
            Text(
                text = "Input",
                color = if (currentScreen == "input") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "input") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoInput() }
            )
            Text(
                text = "Calc",
                color = if (currentScreen == "calculation") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "calculation") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoCalculation() }
            )
            Text(
                text = "Detail",
                color = if (currentScreen == "detail") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "detail") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoDetail() }
            )
            Text(
                text = "Summary",
                color = if (currentScreen == "summary") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "summary") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoSummary() }
            )
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    bg: Color = MaterialTheme.colorScheme.surface,
    elevation: Dp = 4.dp,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = bg),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Column(
            modifier = Modifier.padding(padding),
            content = content
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Project1Preview() {
    WellTrackTheme {
        Project1App()
    }
}