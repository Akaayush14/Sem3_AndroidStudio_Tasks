package com.example.demo.Assignment1

fun main() {
    // Functions in Kotlin
    // 1. Built-in (Standard Library) functions
    // 2. User-defined functions

    // Note: 'Unit' in Kotlin is similar to 'void' in Java

    fun sumNumbers(a: Int, b: Int): Int {
        val total = a + b
        return total
    }

    val output = sumNumbers(5, 15)
    println(output)
}
