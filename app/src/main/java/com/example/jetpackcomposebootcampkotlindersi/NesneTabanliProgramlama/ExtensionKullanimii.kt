package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main() {

    val sonuc = 5 carp 10// 5 = this infix
    println("Sonuc: $sonuc")

}
infix fun Int.carp(sayi: Int): Int{ // infix ile this.carp(sayi) yerine bunu kullanırız: this * sayi
    return this * sayi // this: int sınıfı
}