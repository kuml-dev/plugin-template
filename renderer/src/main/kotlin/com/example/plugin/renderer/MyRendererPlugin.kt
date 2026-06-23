package com.example.plugin.renderer

import dev.kuml.core.model.KumlModel
import dev.kuml.plugin.api.core.KumlVersionRange
import dev.kuml.plugin.api.core.PluginCapability
import dev.kuml.plugin.api.core.PluginDescriptor
import dev.kuml.plugin.api.core.PluginVersion
import dev.kuml.plugin.api.renderer.KumlRendererPlugin
import dev.kuml.plugin.api.renderer.RendererCapabilities

public class MyRendererPlugin : KumlRendererPlugin {
    override val descriptor: PluginDescriptor =
        PluginDescriptor(
            id = "com.example.my-renderer-plugin",
            name = "My Renderer Plugin",
            version = PluginVersion(major = 1, minor = 0, patch = 0),
            kumlVersionRange = KumlVersionRange(">=0.16.0"),
            capabilities = setOf(PluginCapability.RENDERER),
            maintainer = "Your Name <your@email.com>",
            homepage = "https://github.com/your-org/my-renderer-plugin",
            licenseSpdx = "Apache-2.0",
        )

    override val renderCapabilities: RendererCapabilities =
        RendererCapabilities(
            supportedFormats = setOf("txt"), // TODO: replace with your output format(s), e.g. "pdf", "dot"
            supportedDiagramTypes = setOf("*"),
        )

    override fun render(
        model: KumlModel,
        format: String,
        options: Map<String, String>,
    ): ByteArray {
        // TODO: implement your renderer
        return "kUML model: ${model.name}".toByteArray()
    }
}
