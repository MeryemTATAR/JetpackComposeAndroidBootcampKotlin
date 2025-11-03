package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Kalitim.OverrideKullanimi

fun main() {

    // Nesneler
    val hayvan = Hayvan()
    val memeli = Memeli()
    val kedi = Kedi()
    val kopek = Kopek()

    hayvan.sesCikar() // Kalıtım yok kendi sınıfına erişti
    memeli.sesCikar() // Super class a erişerek kalıtım yaptı
    kedi.sesCikar() // Kalıtım var override ile kendi fonksiyonlarını kullandı
    kopek.sesCikar() // Kalıtım var override ile kendi fonksiyonlarını kullandı
}