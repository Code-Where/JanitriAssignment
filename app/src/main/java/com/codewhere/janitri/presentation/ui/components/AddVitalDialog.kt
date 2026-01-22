package com.codewhere.janitri.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.codewhere.janitri.presentation.ui.state.MainScreenState
import com.codewhere.janitri.presentation.ui.theme.darkBlue
import com.codewhere.janitri.presentation.ui.theme.darkPurple

@Composable
fun AddVitalDialog(
    modifier: Modifier = Modifier,
    state: MainScreenState,
    onSystolicChange: (String) -> Unit,
    onDiastolicChange: (String) -> Unit,
    onHeartRateChange: (String) -> Unit,
    onWeightChange: (String) -> Unit,
    onBabyKicksChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onSubmit: () -> Unit
) {
    val txtFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = darkPurple,
        unfocusedBorderColor = Color.DarkGray,
        cursorColor = darkPurple,
        focusedLabelColor = darkPurple,
        unfocusedLabelColor = Color.DarkGray,
        focusedTextColor = darkPurple,
        unfocusedTextColor = darkPurple
    )
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Card(
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        )
        {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = modifier
                    .padding(10.dp)
                    .fillMaxWidth(0.8f)
            ) {
                Text(
                    text = "Add Vital",
                    fontWeight = FontWeight.Bold,
                    color = darkBlue
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(15.dp)
                ) {
                    OutlinedTextField(
                        value = state.systolic,
                        onValueChange = {
                            onSystolicChange(it)
                        },
                        label = {
                            Text(text = "Sys BP")
                        },
                        colors = txtFieldColors,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = state.diastolic,
                        onValueChange = {
                            onDiastolicChange(it)
                        },
                        label = {
                            Text(text = "Dia BP")
                        },
                        colors = txtFieldColors,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = state.heartRate,
                    onValueChange = {
                        onHeartRateChange(it)
                    },
                    label = {
                        Text(text = "Heart Rate")
                    },
                    colors = txtFieldColors,
                    suffix = {
                        Text(text = "bpm", color = Color.LightGray)
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = state.weight,
                    onValueChange = {
                        onWeightChange(it)
                    },
                    label = {
                        Text(text = "Weight")
                    },
                    suffix = {
                        Text(text = "kg", color = Color.LightGray)
                    },
                    colors = txtFieldColors,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = state.babyKicks,
                    onValueChange = {
                        onBabyKicksChange(it)
                    },
                    label = {
                        Text(text = "Baby Kicks")
                    },
                    colors = txtFieldColors,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                Button(
                    onClick = onSubmit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = darkPurple,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Submit")
                }
            }
        }
    }
}
