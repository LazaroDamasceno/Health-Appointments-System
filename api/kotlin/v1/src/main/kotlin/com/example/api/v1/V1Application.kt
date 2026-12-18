package com.example.api.v1

import jdk.jpackage.internal.model.Application
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.modulith.core.ApplicationModules


@SpringBootApplication
class V1Application

fun main(args: Array<String>) {
	val modules = ApplicationModules.of(Application::class.java)
	modules.verify()
	runApplication<V1Application>(*args)
}
