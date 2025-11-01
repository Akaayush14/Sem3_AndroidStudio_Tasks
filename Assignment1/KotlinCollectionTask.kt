package com.example.demo.Assignment1
//Week 1, Lesson 5: Create a Dictionary app using mapOf() function where user will type a word and your program should return the meaning of that word.
fun main(){
    val questionAsked = mapOf(
        "hungry" to "He hasnot eaten anything",
        "ram" to "Lord has not found his sita",
        "sambriddha" to "he is Naruto"
    )
    println("Enter your word: ")
    val input : String = readln().lowercase()

    val meaning = questionAsked[input]
    if(meaning != null){
        println("Meaning: $meaning")
    }else{
        println("Sorry ,'$input' is not found in the dictionary")
    }
}