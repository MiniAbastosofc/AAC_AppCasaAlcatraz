package org.casaalcatraz

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.casaalcatraz.core.ui.navigation.NavigationWrapper
import org.casaalcatraz.core.ui.theme.CasaAlcatrazTheme

@Composable
fun App() {
    CasaAlcatrazTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            NavigationWrapper()
        }
    }
}