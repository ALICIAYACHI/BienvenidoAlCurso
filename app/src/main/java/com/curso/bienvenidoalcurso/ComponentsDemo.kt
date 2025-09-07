@file:OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalPagerApi::class
)

package com.curso.bienvenidoalcurso

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.constraintlayout.compose.ConstraintLayout
import com.google.accompanist.flowlayout.FlowColumn
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.pager.*
import kotlinx.coroutines.launch

// ---------- CONTENEDORES ----------

@Composable
fun DemoLazyColumn() {
    LazyColumn(modifier = Modifier.height(120.dp)) {
        items(5) { index ->
            Text("LazyColumn Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun DemoLazyRow() {
    LazyRow(modifier = Modifier.height(60.dp)) {
        items(5) { index ->
            Text("LazyRow Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun DemoGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.height(150.dp)
    ) {
        items((1..4).toList()) { item ->
            Card(modifier = Modifier.padding(6.dp)) {
                Box(
                    modifier = Modifier
                        .height(60.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Grid $item")
                }
            }
        }
    }
}

@Composable
fun DemoConstraintLayout() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        val (title, subtitle) = createRefs()
        Text("Título", modifier = Modifier.constrainAs(title) {
            top.linkTo(parent.top)
            start.linkTo(parent.start)
        })
        Text("Subtítulo", modifier = Modifier.constrainAs(subtitle) {
            bottom.linkTo(parent.bottom)
            end.linkTo(parent.end)
        })
    }
}

@Composable
fun DemoScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Demo Scaffold") }) },
        floatingActionButton = { FloatingActionButton(onClick = {}) { Text("+") } }
    ) { padding ->
        Text("Contenido del Scaffold", modifier = Modifier.padding(padding))
    }
}

@Composable
fun DemoSurface() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        color = Color.LightGray
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Surface con fondo gris")
        }
    }
}

@Composable
fun DemoChipLike() {
    AssistChip(onClick = {}, label = { Text("Soy un Chip") })
}

@Composable
fun DemoFlowRow() {
    FlowRow(
        mainAxisSpacing = 8.dp,
        crossAxisSpacing = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        repeat(6) {
            Text(
                "Item $it",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )
        }
    }
}

@Composable
fun DemoFlowColumn() {
    FlowColumn(
        mainAxisSpacing = 8.dp,
        crossAxisSpacing = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        repeat(4) {
            Text(
                "Col Item $it",
                modifier = Modifier
                    .background(Color.Cyan)
                    .padding(8.dp)
            )
        }
    }
}

// ---------- CONTROLES ----------

@Composable
fun DemoAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            confirmButton = {
                TextButton(onClick = { open = false }) { Text("OK") }
            },
            title = { Text("Alerta") },
            text = { Text("Este es un AlertDialog.") }
        )
    }
}

@Composable
fun DemoCard() {
    Card(modifier = Modifier.padding(8.dp)) {
        Text("Soy una Card", modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun DemoCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Checkbox(checked = checked, onCheckedChange = { checked = it })
}

@Composable
fun DemoFAB() {
    FloatingActionButton(onClick = {}) { Text("FAB") }
}

@Composable
fun DemoIcon() {
    Icon(Icons.Default.Favorite, contentDescription = "Icono favorito")
}

@Composable
fun DemoImage() {
    // Usa tu logo en drawable si quieres, aquí pongo un ícono de ejemplo
    Icon(Icons.Default.Favorite, contentDescription = "Imagen simulada")
}

@Composable
fun DemoProgressBar() {
    CircularProgressIndicator()
}

@Composable
fun DemoRadioButton() {
    var selected by remember { mutableStateOf(false) }
    RadioButton(selected = selected, onClick = { selected = !selected })
}

@Composable
fun DemoSlider() {
    var value by remember { mutableStateOf(0f) }
    Slider(value = value, onValueChange = { value = it })
}

@Composable
fun DemoSpacer() {
    Column {
        Text("Arriba")
        Spacer(modifier = Modifier.height(20.dp))
        Text("Abajo")
    }
}

@Composable
fun DemoSwitch() {
    var checked by remember { mutableStateOf(false) }
    Switch(checked = checked, onCheckedChange = { checked = it })
}

@Composable
fun DemoTopAppBarSimple() {
    TopAppBar(title = { Text("Soy un TopAppBar") })
}

@Composable
fun DemoBottomNavigation() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
            label = { Text("Inicio") }
        )
    }
}

@Composable
fun DemoDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        Dialog(onDismissRequest = { open = false }) {
            Surface(modifier = Modifier.padding(16.dp)) {
                Text("Soy un Dialog simple", modifier = Modifier.padding(24.dp))
            }
        }
    }
}

@Composable
fun DemoDivider() {
    Column {
        Text("Texto arriba")
        Divider()
        Text("Texto abajo")
    }
}

@Composable
fun DemoDropDownMenu() {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Button(onClick = { expanded = true }) { Text("Mostrar menú") }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text("Opción 1") }, onClick = { expanded = false })
            DropdownMenuItem(text = { Text("Opción 2") }, onClick = { expanded = false })
        }
    }
}

@Composable
fun DemoLazyVerticalGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.height(150.dp)
    ) {
        items((1..4).toList()) { item ->
            Card(modifier = Modifier.padding(6.dp)) {
                Box(
                    modifier = Modifier
                        .height(60.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Grid $item")
                }
            }
        }
    }
}

@Composable
fun DemoNavigationRail() {
    NavigationRail {
        NavigationRailItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
            label = { Text("Item 1") }
        )
        NavigationRailItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
            label = { Text("Item 2") }
        )
    }
}

@Composable
fun DemoOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Nombre") })
}

@Composable
fun DemoPager() {
    val pagerState = rememberPagerState(initialPage = 0)
    val pageCount = 3
    Column {
        HorizontalPager(
            state = pagerState,
            count = pageCount
        ) { page ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Página $page", fontSize = 20.sp)
            }
        }
        HorizontalPagerIndicator(
            pagerState = pagerState,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(8.dp)
        )
    }
}

@Composable
fun DemoSnackbar() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Column {
        Button(onClick = {
            scope.launch {
                snackbarHostState.showSnackbar("Hola desde Snackbar")
            }
        }) {
            Text("Mostrar Snackbar")
        }
        SnackbarHost(snackbarHostState)
    }
}

@Composable
fun DemoTabRowSimple() {
    var selectedTab by remember { mutableStateOf(0) }
    TabRow(selectedTabIndex = selectedTab) {
        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Tab 1") })
        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Tab 2") })
    }
}

@Composable
fun DemoTooltip() {
    var show by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Mantén presionado aquí",
            modifier = Modifier
                .clickable { show = !show }
                .background(Color.Yellow)
                .padding(8.dp)
        )
        if (show) {
            Surface(
                shadowElevation = 4.dp,
                color = Color.Black
            ) {
                Text(
                    "Soy un Tooltip 🎉",
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
