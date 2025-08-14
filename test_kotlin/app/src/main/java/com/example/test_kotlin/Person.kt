package com.example.test_kotlin

class Person(val name: String, val age: Int){
    var score: Double = 0.0
    constructor(name: String, age: Int,score: Double) : this(name,age){
        this.score = score
    }
    fun showInfo(){
        println("hello my name is $name, I'm $age years old . My score $score")
    }

}

fun main() {
    val info = Person("ho", 12)
    info.showInfo()
    val info1 = Person("over",1 ,23.3)
    info1.showInfo()
}
