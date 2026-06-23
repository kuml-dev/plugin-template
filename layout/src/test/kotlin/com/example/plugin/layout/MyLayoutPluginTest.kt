package com.example.plugin.layout

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class MyLayoutPluginTest : FunSpec({
    val plugin = MyLayoutPlugin()

    test("descriptor has correct id") {
        plugin.descriptor.id shouldBe "com.example.my-layout-plugin"
    }

    test("provides exactly one engine") {
        plugin.engines() shouldHaveSize 1
    }

    test("engine id matches artifact id") {
        plugin.engines().first().id.value shouldBe "my-layout-plugin"
    }
})
