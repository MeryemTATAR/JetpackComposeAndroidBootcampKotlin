package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

class Fonksiyonlar {

    // void - geri dönüş değeri olmayan fonksiyonlar
    fun selamla(){
        val sonuc  = "Merhaba"
        println(sonuc)
    }

    // return - geri dönüşlü fonksiyonlar
    fun selamla2(): String {
        val sonuc  = "Merhaba"
        return sonuc
    }

    // parametreli fonksiyonlar
    fun selamla3(isim: String){
        val sonuc  = "Merhaba $isim"
        println(sonuc)
    }

    fun toplama(sayi: Int, sayi2: Int): Int{
        val toplam = sayi + sayi2
        return toplam
    }

    // overloading durumu
    // overloading durumunu yok etmek için çözümler
    // 1- fonsiyondaki parametre türünü değiştirmek
    // 2- foksiyona yeni parametre eklemek

    fun carp(sayi: Int, sayi2: Int){
        val carpim = sayi * sayi2
    }

    fun carp(sayi: Double, sayi2: Int){
        val carpim = sayi * sayi2
    }

    fun carp(sayi: Int, sayi2: Double){
        val carpim = sayi * sayi2
    }

    fun carp(sayi: Double, sayi2: Double){
        val carpim = sayi * sayi2
    }

    fun carp(sayi: Int, sayi2: Int, isim: String){
        println("Carpim: ${sayi * sayi2}, isism")
    }
}