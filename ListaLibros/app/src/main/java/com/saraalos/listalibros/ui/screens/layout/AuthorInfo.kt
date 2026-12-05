package com.saraalos.listalibros.ui.screens.layout

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saraalos.listalibros.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth

// Componente propio para mostrar la información del autor

@Composable
fun AuthorInfo(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .then(modifier),
        horizontalArrangement = Arrangement.spacedBy( 20.dp, Alignment.CenterHorizontally ),
        verticalAlignment = Alignment.CenterVertically,
        ) {
        Image(
            painter = painterResource(id = R.drawable.satrapi),
            contentDescription = "Foto de Marjane",
            modifier = Modifier
                .clip(CircleShape)
                .border( width = 3.dp, color = MaterialTheme.colorScheme.onPrimary, shape = CircleShape )
                .width(60.dp)
        )
        Text(
            text = "Marjane Satrapi",
            fontSize = 35.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}