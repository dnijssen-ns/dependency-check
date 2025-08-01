package com.example.dependencycheck

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DependencyCheckSpringAotApplication

fun main(args: Array<String>) {
	runApplication<DependencyCheckSpringAotApplication>(*args)
}
