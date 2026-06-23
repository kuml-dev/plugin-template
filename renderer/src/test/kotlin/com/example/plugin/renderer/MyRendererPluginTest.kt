package com.example.plugin.renderer

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class MyRendererPluginTest : FunSpec({
    val plugin = MyRendererPlugin()

    test("descriptor has correct id") {
        plugin.descriptor.id shouldBe "com.example.my-renderer-plugin"
    }

    test("declares at least one supported format") {
        plugin.renderCapabilities.supportedFormats.isNotEmpty() shouldBe true
    }
})
