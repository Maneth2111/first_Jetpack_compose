package com.example.test_kotlin

class polyTest {
    fun add(a: Int , b: Int): Int{
        return a+b
    }
    fun add (c: Double, d: Double): Double{
        return c+d
    }
}
fun main() {
    val sum = polyTest()
    val result1 = sum.add(1,2)
    val result2 =sum.add(3.1,4.2)

    println("The result 1: $result1")
    println("The result 2: $result2")
}