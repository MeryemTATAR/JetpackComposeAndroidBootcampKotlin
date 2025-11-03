package com.example.jetpackcomposebootcampkotlindersi.standart_programlama

fun main() {

    val a = 40
    val b = 50
    val x = 90
    val y = 80

    println("a == b : ${a==b}")
    println("a != b : ${a!=b}")
    println("a > b  : ${a>b}")
    println("a >= b : ${a>=b}")
    println("a < b  : ${a<b}")
    println("a <= b : ${a<=b}")

    println("a > b || x > y : ${a > b || x > y}") // OR : false-false durumunda false, diğer durumlarda true döner
    println("a > b && x > y : ${a > b || x > y}") // AND : true-true durumunda true, diğer durumlarda false döner

}