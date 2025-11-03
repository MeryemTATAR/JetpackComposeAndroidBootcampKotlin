package com.example.jetpackcomposebootcampkotlindersi.standart_programlama

fun main() {

    // if-else kullanımı

    val yas = 19
    val isim = "ahmet"

    if(yas >= 18){
        println("Kullanıcı reşit !")
    }else
        println("Kullancı reşit DEĞİL !")

    if(isim == "ahmet"){
        println("Merhaba ahmet")
    }
    else if(isim == "mehmet"){
        println("Merhaba mehmet")
    }else
        println("Tanınmayan kişi !")

    val kullaniciAdi = "admin"
    val sifre = 123456

    if(kullaniciAdi == "admin" && sifre == 123456){
        println("Giriş başarılı.")
    }else
        println("Kullanıcı adınızı veya şifrenizi yanlış girdiniz !")

    val sayi = 11
    if(sayi == 10 || sayi == 20){
        println("Sayı 10 veya 20'dir.")
    }else
        println("Sayı 10 veya 20'değildir !")

    // when kullanımı (javada : switch)

    val gun = 3
    when(gun){
        1 -> println("pazartesi")
        2 -> println("salı")
        3 -> println("çarşamba")
        4 -> println("perşembe")
        5 -> println("cuma")
        6 -> println("cumartesi")
        7 -> println("pazar")
        else-> println("Geçersiz gün !")
    }

}