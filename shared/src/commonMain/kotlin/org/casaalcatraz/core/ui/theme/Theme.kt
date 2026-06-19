package org.casaalcatraz.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,          // Botones principales, elementos de marca importantes
    onPrimary = Color.White,         // Texto dentro de botones principales (blanco para contrastar con el verde)
    secondary = SecondaryLight,      // Detalles dorados, acentos, íconos especiales
    tertiary = TertiaryLight,        // Color de marca secundario
    error = ErrorLight,              // Mensajes de error y números negativos (como comisiones)

    background = TertiaryLight,      // Fondo general de la app (el tono hueso claro orgánico 0xFFF5F5F0)
    onBackground = NeutralLight,     // Texto principal sobre el fondo claro (gris oscuro 0xFF2D2D2D)

    surface = Color.White,           // Tarjetas estándar (un blanco limpio para que resalten sobre el fondo hueso)
    onSurface = NeutralLight,        // Texto dentro de las tarjetas

    surfaceVariant = SurfaceContainerLight, // Tarjetas secundarias (tu gris claro 0xFFF6F3F2)
    onSurfaceVariant = NeutralLight, // Texto dentro de las tarjetas secundarias

    // Contenedor especial para la sección de Finanzas (un toque suave de tu verde primario)
    primaryContainer = PrimaryLight.copy(alpha = 0.12f),
    onPrimaryContainer = PrimaryLight
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,           // Elementos principales interactivos en modo oscuro
    onPrimary = Color.Black,         // Texto dentro de los botones principales en modo oscuro
    secondary = SecondaryDark,       // Detalles dorados adaptados para la noche
    tertiary = TertiaryDark,
    error = ErrorDark,               // Errores en tonos pastel legibles en fondo negro

    background = BackgroundDark,     // Fondo general oscuro (0xFF121413)
    onBackground = NeutralDark,      // Texto principal sobre el fondo oscuro (0xFFE3E3DC)

    surface = SurfaceDark,           // Tarjetas estándar oscuras
    onSurface = NeutralDark,         // Texto sobre tarjetas oscuras

    surfaceVariant = SurfaceContainerDark, // Tarjetas secundarias oscuras (0xFF1E211F)
    onSurfaceVariant = NeutralDark,  // Texto sobre tarjetas secundarias oscuras

    // Contenedor de Finanzas en modo oscuro (un toque suave de tu verde esmeralda claro)
    primaryContainer = PrimaryDark.copy(alpha = 0.15f),
    onPrimaryContainer = PrimaryDark
)

@Composable
fun CasaAlcatrazTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}