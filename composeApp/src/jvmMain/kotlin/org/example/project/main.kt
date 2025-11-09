package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.bouncycastle.pqc.jcajce.provider.BouncyCastlePQCProvider
import java.security.Security

fun main() {
    Security.addProvider(BouncyCastlePQCProvider())
    Security.addProvider(BouncyCastleProvider())
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "KmpProguardBug",
        ) {
            App()
        }
    }
}