package com.example.plugin.reverse

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class MyReversePluginTest : FunSpec({
    val plugin = MyReversePlugin()

    test("descriptor has correct id") {
        plugin.descriptor.id shouldBe "com.example.my-reverse-plugin"
    }

    test("declares fs.read permission") {
        plugin.descriptor.requiredPermissions.map { it.name } shouldBe listOf("FS_READ")
    }

    test("provides exactly one engine") {
        plugin.engines() shouldHaveSize 1
    }
})
