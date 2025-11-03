package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main(){

    val f = Fonksiyonlar()

    f.selamla()

    val gelenSonuc =  f.selamla2()
    println("Gelen sonuc : $gelenSonuc")

    f.selamla3("meryem")

    val gelentoplam = f.toplama(23, 2)
    println("Gelen toplam: $gelentoplam")

    f.carp(2,10,"meryem")

}