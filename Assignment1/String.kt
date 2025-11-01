package com.example.demo.Assignment1

fun main() {
    val fullName: String = "Aayush Kharel"
    println("${fullName.length}\n")

    val nameLength: Int = fullName.length
    val anotherName: String = "Aayush Kharel"
    val shortName: String = "Hi"
    val spacedText: String = "   welcome   "

    println(fullName.equals(anotherName))
    println(fullName.equals(shortName))
    println(shortName.isEmpty())
    println(fullName.plus(shortName))
    println(fullName.plus(123.45))
    println(fullName.uppercase())
    println(fullName.lowercase())
    println(spacedText.trim())
}

