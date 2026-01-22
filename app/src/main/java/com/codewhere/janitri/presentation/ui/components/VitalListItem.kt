package com.codewhere.janitri.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.codewhere.janitri.R
import com.codewhere.janitri.common.shared.getFormattedDate
import com.codewhere.janitri.domain.model.VitalModel
import com.codewhere.janitri.presentation.ui.theme.darkBlue
import com.codewhere.janitri.presentation.ui.theme.darkPurple
import com.codewhere.janitri.presentation.ui.theme.lightPurple

@Composable
fun VitalListItem(
    modifier: Modifier = Modifier,
    vitalData: VitalModel
) {
    Column(
        modifier = modifier.fillMaxSize().padding(10.dp)
    ) {
        Card (
            colors = CardDefaults.cardColors(
                containerColor = lightPurple,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = modifier
                .fillMaxWidth()
        ){
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    CardItem(
                        icon = R.drawable.heart_rate,
                        title = "${vitalData.heartRate} bpm",
                        desc = "Heart Rate is ${vitalData.heartRate}"
                    )
                    CardItem(
                        icon = R.drawable.scale,
                        title = "${vitalData.weight} kg",
                        desc = "Weight is ${vitalData.weight} Kilogram"
                    )
                }
                Column {
                    CardItem(
                        icon = R.drawable.blood_pressure,
                        title = "${vitalData.systolic}/${vitalData.diastolic} mmHg",
                        desc = "Blood Pressure is ${vitalData.systolic} / ${vitalData.diastolic}"
                    )
                    CardItem(
                        icon = R.drawable.new_born,
                        title = "${vitalData.babyKicks} kicks",
                        desc = "Baby Kicks is ${vitalData.babyKicks}"
                    )

                }
            }
            Text(
                text = getFormattedDate(vitalData.timestamp),
                textAlign = TextAlign.End,
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(darkPurple)
                    .padding(vertical = 10.dp, horizontal = 10.dp)
            )
        }
    }
}

@Composable
fun CardItem(
    icon: Int,
    title: String,
    desc: String,
    modifier: Modifier = Modifier
) {
    Row (
        modifier = modifier
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            painter = painterResource(id = icon),
            contentDescription = desc,
            modifier = modifier
                .size(30.dp)
        )
        Text(
            text = title,
            color = darkBlue
        )
    }
}


