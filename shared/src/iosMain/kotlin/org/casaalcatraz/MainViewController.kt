package org.casaalcatraz

import androidx.compose.ui.window.ComposeUIViewController
import org.casaalcatraz.core.di.initKoin

fun MainViewController() = ComposeUIViewController(configure = { initKoin() }) { App() }

