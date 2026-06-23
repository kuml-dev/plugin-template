package com.example.plugin.reverse

import dev.kuml.codegen.reverse.KumlReverseEngine
import dev.kuml.codegen.reverse.ReverseRequest
import dev.kuml.codegen.reverse.ReverseResult
import dev.kuml.core.model.DiagramType
import dev.kuml.core.model.KumlDiagram
import dev.kuml.core.model.KumlModel
import dev.kuml.core.model.ModelLevel
import dev.kuml.core.model.ModelingLanguage
import dev.kuml.plugin.api.core.KumlVersionRange
import dev.kuml.plugin.api.core.PluginCapability
import dev.kuml.plugin.api.core.PluginDescriptor
import dev.kuml.plugin.api.core.PluginPermission
import dev.kuml.plugin.api.core.PluginVersion
import dev.kuml.plugin.api.reverse.KumlReversePlugin
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

public class MyReversePlugin : KumlReversePlugin {
    override val descriptor: PluginDescriptor =
        PluginDescriptor(
            id = "com.example.my-reverse-plugin",
            name = "My Reverse Plugin",
            version = PluginVersion(major = 1, minor = 0, patch = 0),
            kumlVersionRange = KumlVersionRange(">=0.16.0"),
            capabilities = setOf(PluginCapability.REVERSE),
            requiredPermissions = setOf(PluginPermission.FS_READ),
            maintainer = "Your Name <your@email.com>",
            homepage = "https://github.com/your-org/my-reverse-plugin",
            licenseSpdx = "Apache-2.0",
        )

    override fun engines(): List<KumlReverseEngine> = listOf(MyReverseEngine())
}

/** Reverse engine stub — replace with your real analysis logic. */
public class MyReverseEngine : KumlReverseEngine {
    override val id: String = "my-reverse-plugin"
    override val description: String = "My Reverse Plugin engine."

    override suspend fun analyze(request: ReverseRequest): ReverseResult =
        withContext(Dispatchers.IO) {
            val startMs = System.currentTimeMillis()
            // TODO: walk request.sourcePaths, parse files, populate diagram elements
            val diagram =
                KumlDiagram(
                    id = request.targetModelName,
                    name = request.targetModelName,
                    type = DiagramType.CLASS,
                    elements = emptyList(),
                )
            val model =
                KumlModel(
                    root = diagram,
                    language = ModelingLanguage.UML,
                    level = ModelLevel.PIM,
                    name = request.targetModelName,
                )
            ReverseResult.Success(
                model = model,
                filesAnalysed = 0,
                elapsedMs = System.currentTimeMillis() - startMs,
            )
        }
}
