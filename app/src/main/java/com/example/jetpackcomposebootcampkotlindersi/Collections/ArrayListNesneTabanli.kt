package com.example.jetpackcomposebootcampkotlindersi.Collections

fun main() {

    val o1 = Ogrenciler(200, "Meryem", "9/C")
    val o2 = Ogrenciler(201, "Rumeysa", "10/Z")
    val o3 = Ogrenciler(202, "Betul", "11/A")

    val ogrenciler = ArrayList<Ogrenciler>()
    ogrenciler.add(o1)
    ogrenciler.add(o2)
    ogrenciler.add(o3)

    for(o in ogrenciler) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sinif: ${o.Sinif}")
    }

    // Sort - Sıralama
    println("Saysisal: kucukten buyuge")
    val siralama = ogrenciler.sortedWith(compareBy { it.No }) // ASD: ascend
    for (o in siralama) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

    println("Saysisal: buyukten kucuge")
    val siralama2 = ogrenciler.sortedWith(compareByDescending { it.No })// DESC: descent
    for (o in siralama2) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

    println("Metinsel: a'dan z'ye")
    val siralama4 = ogrenciler.sortedWith(compareBy { it.Ad }) // ASD: ascend
    for (o in siralama4) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

    println("Metinsel: z'den a'ya")
    val siralama3 = ogrenciler.sortedWith(compareByDescending { it.Ad })// DESC: descent
    for (o in siralama3) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

    //Filter - Filtreleme
    println("Filtreleme 1: No'su 200 den buyuk olanlar")
    val filtreleme = ogrenciler.filter { it.No > 200}
    for (o in filtreleme) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

    println("Filtreleme 2: Adında B bulunanlar")
    val filtreleme2 = ogrenciler.filter { it.Ad.contains("B")}
    for (o in filtreleme2) {
        println("No: ${o.No} - Ad: ${o.Ad} - Sınıf: ${o.Sinif}")
    }

}