package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Kalitim

fun main() {

    val topkapiSarayi = Saray(5,300)
    val bogazVilla = Villa(true, 10)

    println(topkapiSarayi.kuleSayisi)
    println(topkapiSarayi.pencereSayisii)
    println(bogazVilla.garajVarMi)
    println(bogazVilla.pencereSayisi)

    if (topkapiSarayi is Saray) {
        println("Bu bir saray !")
    }else {
        println("Bu saray değildir !")
    }

    // DownCasting
    val ev1 = Ev(7)
    val saray = ev1 as Saray

    // UpCasting
    val ev:Ev = bogazVilla
    
}