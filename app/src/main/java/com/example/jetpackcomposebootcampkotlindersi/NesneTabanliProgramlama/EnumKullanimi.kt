package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main() {

    ucretHesapla(124, KonserveBoyutu.ORTA)

}

fun ucretHesapla(adet: Int, boyut: KonserveBoyutu) {

    when(boyut) {

        KonserveBoyutu.KUCUK -> println("Maliyet: ${adet * 30}")
        KonserveBoyutu.ORTA -> println("Maliyet: ${adet * 40}")
        KonserveBoyutu.BUYUK -> println("Maliyet: ${adet * 50}")
    }
}