package com.example.plugin.codegen

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class MyCodegenPluginTest : FunSpec({
    val plugin = MyCodegenPlugin()

    test("descriptor has correct id") {
        plugin.descriptor.id shouldBe "com.example.my-codegen-plugin"
    }

    test("declares fs.write permission") {
        plugin.descriptor.requiredPermissions.map { it.name } shouldBe listOf("FS_WRITE")
    }

    test("provides exactly one generator") {
        plugin.generators() shouldHaveSize 1
    }
})
