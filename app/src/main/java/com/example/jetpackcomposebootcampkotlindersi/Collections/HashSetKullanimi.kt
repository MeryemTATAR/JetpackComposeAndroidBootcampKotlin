package com.example.jetpackcomposebootcampkotlindersi.Collections

fun main() {

    /*
    HashSet Temel Özellikler
    Tekil elemanlar: Aynı elemandan sadece bir tane bulunur
    Sırasız koleksiyon: Elemanların eklenme sırası korunmaz
    Null değer desteği: null değer eklenebilir
    Mutable (değiştirilebilir): Eleman ekleme, çıkarma işlemleri yapılabilir
     */
    val meyveler = HashSet<String>()
    meyveler.add("Elma")
    meyveler.add("Kiraz")
    meyveler.add("Muz")
    println("Meyveler: $meyveler")

    meyveler.add("Elma") //Aynı elemanı eklemeye izin vermediğinden hashsete eklenmez
    println("Meyveler: $meyveler")

    println("Meyveler: ${meyveler.size}") //hashset boyutunu belirtir
    println("Meyveler: ${meyveler.isEmpty()}") //null kontrolu yapar

    for (m in meyveler) {
        println("Sonuc: $m")
    }

    for ((i, m) in meyveler.withIndex()) { //index ile birlikte ekrana yazılır
        println("Sonuc: $i -> $m")
    }

    meyveler.remove("Elma") //Hashset ten elmayı siler
    println("Meyveler: $meyveler")

    meyveler.clear() //hashseti boşaltır
    println("Meyveler: $meyveler")
    
}