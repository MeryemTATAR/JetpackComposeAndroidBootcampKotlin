package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Composition

data class Filmler(var film_id: Int,
                   var filim_ad: String,
                   var film_yil: Int,
                   var kategori: Kategoriler, //compositipon
                   var yonetmen: Yonetmenler) //compositipon
