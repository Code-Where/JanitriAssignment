package com.codewhere.janitri.presentation.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codewhere.janitri.JanitriApp
import com.codewhere.janitri.common.constants.Constants
import com.codewhere.janitri.common.uiEvents.UiEvents
import com.codewhere.janitri.domain.model.VitalModel
import com.codewhere.janitri.presentation.ui.components.AddVitalDialog
import com.codewhere.janitri.presentation.ui.components.NoVitalOverlay
import com.codewhere.janitri.presentation.ui.components.VitalListItem
import com.codewhere.janitri.presentation.ui.theme.darkPurple
import com.codewhere.janitri.presentation.ui.theme.titleBarColor
import com.codewhere.janitri.presentation.ui.theme.titleBarTextColor
import com.codewhere.janitri.presentation.viewmodel.MainScreenViewModel
import com.codewhere.janitri.presentation.viewmodel.MainScreenViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    showAddVitalDialog: Boolean = false,
    viewModel: MainScreenViewModel = viewModel(
        factory = MainScreenViewModelFactory((LocalContext.current.applicationContext as JanitriApp).repository)
    )
) {
    val state = viewModel.state.collectAsState()
    val vitalList = viewModel.vitalLists.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(showAddVitalDialog) {
        if (showAddVitalDialog) viewModel.onAddVitalDialog()
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                is UiEvents.ShowToast -> {
                    Toast.makeText(
                        context,
                        event.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Track My Pregnancy",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = titleBarColor,
                    titleContentColor = titleBarTextColor
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = viewModel::onAddVitalDialog,
                containerColor = darkPurple,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add New Vital",
                    modifier = Modifier.size(32.dp)
                )
            }
        },
        modifier = modifier.fillMaxSize()
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            if (vitalList.value.isEmpty()) {
                NoVitalOverlay(
                    onAddVitalButtonClick = viewModel::onAddVitalDialog
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(vitalList.value) { vital ->
                        VitalListItem(vitalData = vital)
                    }
                }
            }
        }
    }

    if (state.value.isAddVitalDialogVisible){
        AddVitalDialog(
            state = state.value,
            onSystolicChange = viewModel::onSystolicChange,
            onDiastolicChange = viewModel::onDiastolicChange,
            onHeartRateChange = viewModel::onHeartRateChange,
            onWeightChange = viewModel::onWeightChange,
            onBabyKicksChange = viewModel::onBabyKicksChange,
            onDismiss = viewModel::onDismiss,
            onSubmit = viewModel::addVital
        )
    }

}
