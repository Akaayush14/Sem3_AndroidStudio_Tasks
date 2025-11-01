package com.example.demo.Assignment1

import kotlin.random.Random

// Demonstration of Kotlin Control Structures
// Decision Making: if, when
// Looping: for, for-each, while, do-while

fun main() {

    // IF Statement Example
//    print("Enter any number:\n")
//    val number = readln().toInt()
//    if (number % 2 == 0) {
//        println("The number is Even")
//    } else {
//        println("The number is Odd")
//    }

    // WHEN Statement Example
//    print("Enter month number (1–12): ")
//    val monthNum = readln().toInt()
//    val monthName = when (monthNum) {
//        1 -> "January"
//        2 -> "February"
//        3 -> "March"
//        4 -> "April"
//        5 -> "May"
//        6 -> "June"
//        7 -> "July"
//        8 -> "August"
//        9 -> "September"
//        10 -> "October"
//        11 -> "November"
//        12 -> "December"
//        else -> "Invalid month"
//    }
//    println("You selected: $monthName")

    // FOR Loop Example
//    for (x in 1..5) {
//        println("Counting: $x")
//    }

//    for (y in 0 until 5) {
//        println("Index value: $y")
//    }

    // FOR-EACH Example
//    val fruits = arrayListOf("Apple", "Banana", "Cherry", "Mango")
//    fruits.forEach {
//        println("Fruit: $it")
//    }

    // WHILE Loop Example
//    var counter = 1
//    while (counter <= 5) {
//        println("Loop count: $counter")
//        counter++
//    }

    // Simple Guessing Game (While Loop)
//    val secretNum = Random.nextInt(1, 50)
//    println("Guess a number between 1 and 50")
//    while (true) {
//        val guess = readln().toInt()
//        if (guess == secretNum) {
//            println("Correct! You guessed the number.")
//            break
//        } else if (guess < secretNum) {
//            println("Try a higher number!")
//        } else {
//            println("Try a lower number!")
//        }
//    }

// DO-WHILE Loop Example
    var count = 10
    do {
        println("Current value: $count")
        count--
    } while (count >= 1)
}
