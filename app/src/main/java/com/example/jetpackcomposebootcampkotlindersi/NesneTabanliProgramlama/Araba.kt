package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

data class Araba(var renk: String, var hiz: Int, var calisiyorMu: Boolean) { //constructor veya init fonk

    //Data class, veri tutmak için özel olarak tasarlanmış,
    // otomatik olarak birçok fonksiyonun üretildiği sınıflardır.
    init {
        // Bu fonksiyon nesne üretildiğinde çalışır
        println("-----------Constructor çalıştı-----------")
    }
    fun calistir() {
        calisiyorMu = true
        hiz = 5
    }

    fun durdur() {
        calisiyorMu = false
        hiz = 0
    }

    fun hizlan(kacKm: Int) {
        hiz += kacKm
        //hiz = hiz + kacKm
    }

    fun yavasla(kacKm: Int) {
        hiz += kacKm
        //hiz = hiz + kacKm
    }

    fun bilgiAl() {
        println("-----------------------------")
        println("Renk: ${renk}")
        println("Hız: ${hiz}")
        println("Çalışıyor mu? : ${calisiyorMu}")
    }

}