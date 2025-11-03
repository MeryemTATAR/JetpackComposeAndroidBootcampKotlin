package com.example.jetpackcomposebootcampkotlindersi.HataYonetimi

fun main() {

    // 1. compile error
    //ornek:
    val x = 10
    //x = 20 // hata verir

    // 2. exception - Runtime error
    //val a = 10
    //val b = 0 // 0 olduğundan hata fırlatır hata logcat bölümündede görünür
    //println("Sonuc: ${a/b}")
    //println("Bolme islemi yapıldı")

    //hata fırlatılmaması için try-catch kullanabiliriz

    try {
        val a = 10
        val b = 0
        println("Sonuc: ${a/b}")
    }catch (e: Exception){
        println("ikinci sayı 0 olmaz")
    }
}