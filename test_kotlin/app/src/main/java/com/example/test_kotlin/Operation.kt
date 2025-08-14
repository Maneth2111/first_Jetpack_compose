package com.example.test_kotlin

open class Operation {
    open fun calculate (a: Int, b: Int): Int{
        return 0
    }
}

class Addition : Operation() {
     fun calculates (a: Int, b: Int): Int{
        return a + b
    }
}

class Subtraction : Operation() {
    override fun calculate(a: Int, b: Int): Int {
        return a - b
    }
}
fun main() {
    val a = 10 ;val b = 5

    var operate : Operation
    operate = Addition()
    println("The result of Addition: ${operate.calculate(a,b)}")

    operate = Subtraction()
    println("The result of Subtraction: ${operate.calculate(a,b)}")
}