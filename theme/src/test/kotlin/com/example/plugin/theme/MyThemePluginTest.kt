package com.example.plugin.theme

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class MyThemePluginTest : FunSpec({
    val plugin = MyThemePlugin()

    test("descriptor has correct id") {
        plugin.descriptor.id shouldBe "com.example.my-theme-plugin"
    }

    test("provides at least one theme") {
        plugin.themes() shouldHaveSize 1
    }

    test("theme name matches artifact id") {
        plugin.themes().first().name shouldBe "my-theme-plugin"
    }
})
