package com.example.demo.Assignment1

fun main(){
    var age = arrayListOf<Int>(17,21,45)
    println(age)

    var name = ArrayList<String>()
    name.add("Aayush")
    name.add("Kharel")
    name.add("Namaste")
    println(name[2])
    name.removeAt(2)
    println(name)

    val mixed = arrayListOf<Any>('I',"am","aayush")
    print(mixed)
}