package com.example.jetpackcomposebootcampkotlindersi.Collections

fun main() {

    // Arraylist tanımı
    val sayilar = ArrayList<Int>()
    val meyveler = ArrayList<String>()

    // Veri ekleme
    meyveler.add("Elma")
    meyveler.add("Muz")
    meyveler.add("Visne")
    println("Meyveler: $meyveler")

    // Güncelleme
    // 1. yol
    meyveler.set(0, "Mandalina")
    println("Meyveler: $meyveler")
    // 2. yol
    meyveler[1] = "Cilek"
    println("Meyveler: $meyveler")

    // Insert işlemi
    meyveler.add(1, "Portakal")
    println("Meyveler: $meyveler")

    // Okuma işlemi
    // 1. yol
    println("Meyve: ${meyveler[3]}")
    // 2. yol
    println("Meyve: ${meyveler.get(2)}")

    // Diğer işlemler
    println("Boyut: ${meyveler.size}") // ArrayList boyutunu döndürür
    println("Boyut: ${meyveler.count()}") // ArrayList boyutunu döndürür
    println("Bos kontrolu: ${meyveler.isEmpty()}") // ArrayListte boş kontrolü yapr
    println("Içeriyor mu: ${meyveler.contains("Portakal")}") // ArrayList içinde seçili değerin olup olmadığını kontrol eder
    println("Içeriyor mu: ${meyveler.contains("Patates")}") // ArrayList içinde seçili değerin olup olmadığını kontrol eder
    meyveler.reverse() // ArrayListi elemanlarını tersten yazar
    println("Meyveler: $meyveler")
    meyveler.sort()  // ArrayList sayısal tipte ise sayıya göre
    println("Meyveler: $meyveler")

    for (meyve in meyveler) {
        println("Sonuc: $meyve")
    }

    for ((index, meyve) in meyveler.withIndex()) { // enumarated
        println("$index. -> $meyve")
    }

    meyveler.removeAt(2) // 2. index teki meyveyi siler
    println("Meyveler: $meyveler")
    meyveler.clear() // meyveler liste elemenlarını siler
    println("Meyveler: $meyveler")

}