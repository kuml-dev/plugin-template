package com.example.plugin.layout

import dev.kuml.layout.DiagramKind
import dev.kuml.layout.EdgeRoute
import dev.kuml.layout.EdgeRouteStyle
import dev.kuml.layout.KumlLayoutEngine
import dev.kuml.layout.LayoutCapabilities
import dev.kuml.layout.LayoutEngineId
import dev.kuml.layout.LayoutGraph
import dev.kuml.layout.LayoutHints
import dev.kuml.layout.LayoutResult
import dev.kuml.layout.NodeLayout
import dev.kuml.layout.Point
import dev.kuml.layout.Rect
import dev.kuml.layout.Size
import dev.kuml.plugin.api.core.KumlVersionRange
import dev.kuml.plugin.api.core.PluginCapability
import dev.kuml.plugin.api.core.PluginDescriptor
import dev.kuml.plugin.api.core.PluginVersion
import dev.kuml.plugin.api.layout.KumlLayoutPlugin

public class MyLayoutPlugin : KumlLayoutPlugin {
    override val descriptor: PluginDescriptor =
        PluginDescriptor(
            id = "com.example.my-layout-plugin",
            name = "My Layout Plugin",
            version = PluginVersion(major = 1, minor = 0, patch = 0),
            kumlVersionRange = KumlVersionRange(">=0.16.0"),
            capabilities = setOf(PluginCapability.LAYOUT),
            maintainer = "Your Name <your@email.com>",
            homepage = "https://github.com/your-org/my-layout-plugin",
            licenseSpdx = "Apache-2.0",
        )

    override fun engines(): List<KumlLayoutEngine> = listOf(MyLayoutEngine())
}

/** Replace this stub with your real layout algorithm. */
public class MyLayoutEngine : KumlLayoutEngine {
    override val id: LayoutEngineId = LayoutEngineId(value = "my-layout-plugin")

    override val capabilities: LayoutCapabilities =
        LayoutCapabilities(
            deterministic = true,
            supportedDiagramKinds = setOf(DiagramKind.Generic),
            supportedEdgeStyles = setOf(EdgeRouteStyle.Direct),
            respectsGridHints = false,
            respectsRelativeConstraints = false,
            maxRecommendedNodes = 100,
        )

    override fun layout(
        graph: LayoutGraph,
        hints: LayoutHints,
    ): LayoutResult {
        // TODO: implement your layout algorithm — this stub places everything at (0,0)
        val nodeLayouts =
            graph.nodes.associate { node ->
                node.id to
                    NodeLayout(
                        bounds = Rect(origin = Point(x = 0f, y = 0f), size = node.intrinsicSize),
                        ports = emptyMap(),
                    )
            }
        val edgeRoutes = graph.edges.associate { edge -> edge.id to EdgeRoute.Direct }
        return LayoutResult(
            engineId = id,
            seed = hints.deterministicSeed,
            canvas = Size(width = 800f, height = 600f),
            nodes = nodeLayouts,
            edges = edgeRoutes,
            groups = emptyMap(),
        )
    }
}
