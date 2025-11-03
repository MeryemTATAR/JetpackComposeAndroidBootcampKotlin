package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Kalitim.OverrideKullanimi

open class Memeli : Hayvan() {

    // super = üst sınıf(hayvan)
    // this = nulunduğu sınıfı temsil eder(memeli)

    override fun sesCikar() {
        super.sesCikar() // super = üst sınıf
    }

}