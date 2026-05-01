package com.codingjunction.healthtracker.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.codingjunction.healthtracker.ui.components.CycleTrends
import com.codingjunction.healthtracker.elemants.MetabolicChart
import com.codingjunction.healthtracker.ui.components.BodyMetabolicCard
import com.codingjunction.healthtracker.ui.components.BodySignal
import com.codingjunction.healthtracker.ui.components.BottomBar
import com.codingjunction.healthtracker.ui.components.LifeStyleImpact
import com.codingjunction.healthtracker.ui.components.ScreenHeader
import com.codingjunction.healthtracker.ui.components.StabilityCard
import com.codingjunction.healthtracker.ui.theme.BackgroundGray

@Composable
fun InsightScreen() {

    Scaffold(
        containerColor = BackgroundGray,

        bottomBar = {
            BottomBar()
        }

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),

            contentPadding = PaddingValues(
                top = 18.dp,
                bottom = 100.dp // extra breathing space above bottom bar
            ),

            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {

            item { ScreenHeader(title = "Insights") }
            item { StabilityCard() }
            item { CycleTrends() }
            item { BodyMetabolicCard() }
            item { BodySignal() }
            item { LifeStyleImpact() }
        }
    }
}