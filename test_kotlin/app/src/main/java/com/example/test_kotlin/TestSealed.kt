package com.example.test_kotlin

import com.example.test_kotlin.TestSealed.Add
import com.example.test_kotlin.TestSealed.Minus

sealed class TestSealed {
    class Add(val a: Int, val b: Int): TestSealed()
    class Minus(val a:Int, val b: Int): TestSealed()
}
fun operate(cal : TestSealed): Int{
    return when(cal){
        is TestSealed.Minus -> cal.a - cal.b
        is TestSealed.Add -> cal.a + cal.b
    }

}
fun main() {
    val add = TestSealed.Add(2,3)
    val min = TestSealed.Minus(9,7)
    println("ADD: ${operate(add)}")
    println("MIN: ${operate(min)}")
}

