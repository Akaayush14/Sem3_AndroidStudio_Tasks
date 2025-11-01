package com.example.demo

//Making function
fun main(){
    println("hello")
    print("world")
    //Declaring variable-we have to define it as mutable ot immutable.
    //mutable variable = we can assign value later
    //immutable variable = we cannot
    //var is mutable, val is imutable
    var name: String = "Aayush"
    var age: Int = 18
    val terms: Boolean = false
    val weight : Double = 0.0


    //In java we use to do like this for printing: print("My name is" + name + "age is" + age)
    //In kotlin we do like this:
    print("my name is $name and age is $age")
    print("my name is ${name.uppercase()} and age is $age")
    //If i have to access only the value of that variable,
    //then i use $sign ahead id it. If i want to use its property then i will use ${variable_name.uppercase()}
}








