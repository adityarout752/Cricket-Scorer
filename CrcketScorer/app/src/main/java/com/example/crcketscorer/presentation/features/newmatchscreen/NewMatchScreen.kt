package com.example.crcketscorer.presentation.features.newmatchscreen

import android.annotation.SuppressLint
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@SuppressLint("InvalidColorHexValue")
@Composable
@Preview(showBackground = true)
fun NewMatchScreen(
    onStartMatch: () -> Unit = {}
) {
    var team1 by remember { mutableStateOf("") }
    var team2 by remember { mutableStateOf("") }
    var matchType by remember { mutableStateOf(MatchType.Team1) }
    var tossEnabled by remember { mutableStateOf(true) }
    var venue by remember { mutableStateOf("") }
    var overs by remember { mutableStateOf("") }

    val gradient =  Brush.verticalGradient(
        colorStops = arrayOf(
            0.00f to Color(0xFF0F1918),
            0.45f to Color(0xFF2C4A44),
            1.00f to Color(0xFF0E241E)
        )
    )

    val blueGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF3B82F6),
            Color(0xFF6366F1)
        )
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
               Color(0xFFf0f4f5)

            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(24.dp))

        //    ScreenTitle("New Match")

            Spacer(Modifier.height(24.dp))

            InputCard(
                value = team1,
                hint = "Enter Team 1 Name",
                onValueChange = { team1 = it },
                showGradientBorder = true
            )

            Spacer(Modifier.height(14.dp))

            InputCard(
                value = team2,
                hint = "Enter Team 2 Name",
                onValueChange = { team2 = it },
                showGradientBorder = true
            )

            Spacer(Modifier.height(24.dp))

            MatchTypeSelector(
                selectedType = matchType,
                onTypeSelected = { matchType = it }
            )

            Spacer(Modifier.height(24.dp))

            ToggleRow(
                label = "Toss Won To Bat/Bowl",
                checked = tossEnabled,
                onCheckedChange = { tossEnabled = it }
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Overs Match ?",
                style = TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF616c7f)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            InputCard(
                value = overs,
                hint = "Enter Overs",
                onValueChange = { overs = it },
                showGradientBorder = true
            )

            Spacer(Modifier.height(24.dp))

            Spacer(Modifier.height(32.dp))

            PrimaryButton(
                text = "Start Match",
                onClick = onStartMatch
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Advanced Settings",
                style = TextStyle(
                    fontSize = 13.sp,
                    color = Color(0xFF616c7f),
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun ScreenTitle(title: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = TextStyle(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                letterSpacing = 0.5.sp
            )
        )
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF3B82F6),
                            Color(0xFF6366F1)
                        )
                    )
                )
                .padding(top = 8.dp)
        )
    }
}


@Composable
fun InputCard(
    value: String,
    hint: String,
    trailingIcon: ImageVector? = null,
    onValueChange: (String) -> Unit,
    showGradientBorder: Boolean = true
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFEFEFE)) // exact card fill
            .then(
                if (showGradientBorder) {
                    Modifier.drawBehind {
                        val strokeWidth = 1.dp.toPx()
                        val gradientBrush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF3B82F6),
                                Color(0xFF6366F1)
                            )
                        )
                        drawRoundRect(
                            brush = gradientBrush,
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidth),
                            cornerRadius = CornerRadius(14.dp.toPx())
                        )
                    }
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    color = Color(0xFFEAF5F3),
                    fontSize = 15.sp
                ),
                modifier = Modifier
                    .weight(1f),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = hint,
                            color = Color(0xFF616c7f),
                            fontSize = 14.sp
                        )
                    }
                    innerTextField()
                }
            )

            trailingIcon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    tint = Color(0xFF9FB7B3),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}


enum class MatchType { Team1, Team2 }

@Composable
fun MatchTypeSelector(
    selectedType: MatchType,
    onTypeSelected: (MatchType) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Toss Won By ?",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF616c7f)
        )

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF334155))
        ) {
            MatchTypeButton(
                text = MatchType.Team1.name,
                selected = selectedType == MatchType.Team1
            ) { onTypeSelected(MatchType.Team1) }

            MatchTypeButton(
                text = MatchType.Team2.name,
                selected = selectedType == MatchType.Team2
            ) { onTypeSelected(MatchType.Team2) }
        }
    }
}

@Composable
fun MatchTypeButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(
                brush = if (selected) {
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF3B82F6),
                            Color(0xFF6366F1)
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Transparent)
                    )
                }
            )
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color =  Color.White,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
fun ToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF616c7f)
        )

        CustomSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun CustomSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .width(48.dp)
            .height(26.dp)
            .clickable { onCheckedChange(!checked) }
    ) {
        // Track with gradient background when checked
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(13.dp))
                .background(
                    brush = if (checked) {
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF3B82F6),
                                Color(0xFF6366F1)
                            )
                        )
                    } else {
                        Brush.verticalGradient(
                            colors = listOf(Color(0xFF475569), Color(0xFF475569))
                        )
                    }
                )
        )

        // Thumb
        Box(
            modifier = Modifier
                .width(20.dp)
                .height(20.dp)
                .padding(start = if (checked) 22.dp else 2.dp, top = 3.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}



@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF3B82F6),
                        Color(0xFF6366F1)
                    )
                )
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
    }
}
