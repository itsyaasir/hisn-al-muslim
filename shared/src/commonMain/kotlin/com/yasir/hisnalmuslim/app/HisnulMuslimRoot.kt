package com.yasir.hisnalmuslim.app

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.yasir.hisnalmuslim.core.designsystem.theme.HisnulMuslimTheme
import com.yasir.hisnalmuslim.core.model.ThemeSettings
import com.yasir.hisnalmuslim.navigation.HisnulMuslimNavHost

@Composable
fun HisnulMuslimRoot(
    themeSettings: ThemeSettings,
    onExit: () -> Unit = {},
) {
    HisnulMuslimTheme(
        settings = themeSettings,
    ) {
        Surface {
            HisnulMuslimNavHost(onExit = onExit)
        }
    }
}
