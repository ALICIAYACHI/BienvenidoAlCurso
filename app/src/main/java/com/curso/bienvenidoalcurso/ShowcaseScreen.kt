package com.curso.bienvenidoalcurso

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ShowcaseScreen() {
    LazyColumn {
        item { DemoLazyColumn() }
        item { DemoLazyRow() }
        item { DemoGrid() }
        item { DemoConstraintLayout() }
        item { DemoScaffold() }
        item { DemoSurface() }
        item { DemoChipLike() }
        item { DemoFlowRow() }
        item { DemoFlowColumn() }

        item { DemoAlertDialog() }
        item { DemoCard() }
        item { DemoCheckbox() }
        item { DemoFAB() }
        item { DemoIcon() }
        item { DemoImage() }
        item { DemoProgressBar() }
        item { DemoRadioButton() }
        item { DemoSlider() }
        item { DemoSpacer() }
        item { DemoSwitch() }
        item { DemoTopAppBarSimple() }

        item { DemoBottomNavigation() }
        item { DemoDialog() }
        item { DemoDivider() }
        item { DemoDropDownMenu() }
        item { DemoLazyVerticalGrid() }
        item { DemoNavigationRail() }
        item { DemoOutlinedTextField() }
        item { DemoPager() }
        item { DemoSnackbar() }
        item { DemoTabRowSimple() }
        item { DemoTooltip() }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewShowcase() {
    ShowcaseScreen()
}
