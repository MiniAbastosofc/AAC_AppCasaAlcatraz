package org.casaalcatraz.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import casaalcatraz.shared.generated.resources.Res
import io.github.alexzhirkevich.compottie.*
import org.jetbrains.compose.resources.ExperimentalResourceApi
import io.github.alexzhirkevich.compottie.Compottie

//import org.casaalcatraz.

@OptIn(ExperimentalResourceApi::class)
@Composable
fun NoInternetView(onRetryClick: () -> Unit) {
    val composition by rememberLottieComposition {
        val animationBytes = Res.readBytes("files/no_internet.json")
        LottieCompositionSpec.JsonString(animationBytes.decodeToString())
    }
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = Int.MAX_VALUE
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        androidx.compose.foundation.Image(
            painter = rememberLottiePainter(
                composition = composition,
                progress = { progress }
            ),
            contentDescription = "Sin conexión a internet",
            modifier = Modifier.size(250.dp) // Tamaño idóneo
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Parece que no tienes conexión",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary // Tu verde botella
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Verifica tu Wi-Fi o datos móviles e inténtalo de nuevo.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onRetryClick,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Reintentar", color = MaterialTheme.colorScheme.tertiary)
        }
    }
}
