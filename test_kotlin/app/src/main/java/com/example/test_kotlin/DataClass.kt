package com.example.test_kotlin
//
data class DataClass(val name: String, val age: Int)
fun main() {
    val user1 = DataClass("Mina",12)
    val user2 = user1.hashCode()
    val user3 = user1.copy()
    val user4 = user3.component2()

    println("user1 with toString() : ${user1.toString()}")
    println("user2 with hashCode() : $user2")
    println("user3 with copy() : $user3")
    println("user3 with equals() : "+ user1.equals(user3))
    println("User 4 with component2() : $user4")
}



