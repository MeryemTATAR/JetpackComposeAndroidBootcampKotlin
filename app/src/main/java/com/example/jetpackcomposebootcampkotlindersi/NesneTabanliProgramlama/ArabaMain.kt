package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main(){

    // Nesne oluşturma
    val bmw = Araba("gri", 0, false)
    val sahin = Araba("beyaz", 10, true)

    // veri okuma
    println("-----------------------------")
    println("Renk: ${bmw.renk}")
    println("Hız: ${bmw.hiz}")
    println("Çalışıyor mu? : ${bmw.calisiyorMu}")

    println("-----------------------------")
    println("Renk: ${sahin.renk}")
    println("Hız: ${sahin.hiz}")
    println("Çalışıyor mu? : ${sahin.calisiyorMu}")

    // veri atama
    bmw.renk = "mavi"
    bmw.hiz = 10
    bmw.calisiyorMu = true

    bmw.bilgiAl()
    bmw.durdur()
    bmw.bilgiAl()
    bmw.hizlan(30)
    bmw.bilgiAl()

    sahin.yavasla(10)
    sahin.bilgiAl()

}