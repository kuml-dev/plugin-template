package com.example.plugin.theme

import dev.kuml.plugin.api.core.KumlVersionRange
import dev.kuml.plugin.api.core.PluginCapability
import dev.kuml.plugin.api.core.PluginDescriptor
import dev.kuml.plugin.api.core.PluginVersion
import dev.kuml.plugin.api.theme.KumlThemePlugin
import dev.kuml.renderer.theme.core.KumlBorders
import dev.kuml.renderer.theme.core.KumlColor
import dev.kuml.renderer.theme.core.KumlColors
import dev.kuml.renderer.theme.core.KumlFont
import dev.kuml.renderer.theme.core.KumlTheme
import dev.kuml.renderer.theme.core.KumlTypography

public class MyThemePlugin : KumlThemePlugin {
    override val descriptor: PluginDescriptor =
        PluginDescriptor(
            id = "com.example.my-theme-plugin",
            name = "My Theme Plugin",
            version = PluginVersion(major = 1, minor = 0, patch = 0),
            kumlVersionRange = KumlVersionRange(">=0.16.0"),
            capabilities = setOf(PluginCapability.THEME),
            maintainer = "Your Name <your@email.com>",
            homepage = "https://github.com/your-org/my-theme-plugin",
            licenseSpdx = "Apache-2.0",
        )

    override fun themes(): List<KumlTheme> = listOf(myTheme())

    private fun myTheme(): KumlTheme =
        KumlTheme(
            name = "my-theme-plugin",
            colors =
                KumlColors(
                    background = KumlColor(hex = 0xFFFFFF),
                    foreground = KumlColor(hex = 0x000000),
                    border = KumlColor(hex = 0x333333),
                    muted = KumlColor(hex = 0xCCCCCC),
                    accent = KumlColor(hex = 0x186CB4), // TODO: replace with your accent colour
                    edge = KumlColor(hex = 0x333333),
                    edgeMuted = KumlColor(hex = 0x999999),
                ),
            typography =
                KumlTypography(
                    title = KumlFont(family = "Inter", sizePt = 14f, weight = 700),
                    subtitle = KumlFont(family = "Inter", sizePt = 12f, weight = 600),
                    body = KumlFont(family = "Inter", sizePt = 11f, weight = 400),
                    small = KumlFont(family = "Inter", sizePt = 9f, weight = 400),
                    stereotype = KumlFont(family = "Inter", sizePt = 9f, weight = 400, italic = true),
                ),
            borders =
                KumlBorders(
                    thinPx = 1f,
                    regularPx = 1.5f,
                    thickPx = 2.5f,
                    cornerRadiusPx = 3f,
                ),
        )
}
