package com.example.test_kotlin
/*
sealed class Shape {
    class Circle(val radius: Double) : Shape()
    class Rectangle(val length: Double, val width: Double) : Shape()
}
fun calculateArea(shape: Shape): Double {
    return when (shape) {
        is Shape.Circle -> 3.14 * shape.radius * shape.radius
        is Shape.Rectangle -> shape.length * shape.width
    }
}
fun main() {
    val circle = Shape.Circle(5.0)
    val rectangle = Shape.Rectangle(4.0, 6.0)

    println("Circle area: ${calculateArea(circle)}")
    println("Rectangle area: ${calculateArea(rectangle)}")
}

 */
sealed class Shape {}
class Circle(val radius: Double) : Shape()
class Rectangle(val length: Double, val width: Double) : Shape()
fun calculateArea(shape: Shape): Double {
    return when (shape) {
        is Circle -> 3.14 * shape.radius * shape.radius
        is Rectangle -> shape.length * shape.width
    }
}
fun main() {
    val circle = Circle(5.0)
    val rectangle = Rectangle(4.0, 6.0)

    println("Circle area: ${calculateArea(circle)}")
    println("Rectangle area: ${calculateArea(rectangle)}")
}


//class Shape(val width: Double, val height: Double) {
//
//    // Secondary constructor for squares
//    constructor(side: Double) : this(side, side)
//
//    // Another secondary constructor
//    constructor() : this(1.0, 1.0)
//
//    fun area() = width * height
//}
//
//fun main() {
//    val rect1 = Shape(5.0, 3.0)
//    val square = Shape(4.0)
//    val unit = Shape()
//}
//// Usage




//sealed class Shape {
//    class multi(val a: Int, val b: Int) : Shape()
//    class divide (val a:Int , val b:Int) : Shape()
//    fun operation(shape: Shape): Int{
//        return when (shape){
//            is multi-> shape.a * shape.b
//            is divide -> shape.a / shape.b
//        }
//    }
//    fun main() {
//        val mul = Shape.multi(2,4)
//        val de = Shape.divide(5,2)
//        println("The result multi: "+ operation(mul))
//        println("The result devide: ${operation(de)}")
//    }
//}


