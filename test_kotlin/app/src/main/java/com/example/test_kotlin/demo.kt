package com.example.test_kotlin

fun main() {
    createProfile("ho","ajdksfjkdsjs.com",12)
    hg("Maneth"){it -> println(it)}

}
fun createProfile (name: String , email: String , age: Int){
    if (email.isEmpty() && email.contains("@gmail")){
        println("Name: $name, Email: $email Age: $age")
    }else{
        println("email is incorrect")
    }

}

fun hg (name: String , action: (String)-> Unit){
    action(name)
}