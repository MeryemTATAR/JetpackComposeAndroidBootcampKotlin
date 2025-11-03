package com.example.jetpackcomposebootcampkotlindersi.standart_programlama

fun main() {

    // for döngüsü
    for (i in 1..3) {
        println("Döngü1 : $i")
    }

    // 10 ile 20 aralığında 5'erli artış
    for (i in 10..20 step 5){
        println("Dongu2 : $i")
    }

    // 20 ile 10 aralığında 5'erli azalış
    for (i in 20 downTo 10 step 5){
        println("Dongu3 : $i")
    }

    // while döngüsü

    var sayac = 1
    while (sayac < 6){
        println("Dongu 4 : $sayac")
        sayac++
        //sayac = sayac + 1
        //sayac += 1
    }

    // break kullanımı

    for (i in 1..5) {
        if(i == 3){
            break
        }
        println("Dongu5 : $i")
    }

    // continue kullanımı

    for (i in 1..5) {
        if(i == 3){
            continue
        }
        println("Dongu6 : $i")
    }

}

