package com.example.jetpackcomposebootcampkotlindersi.Collections

fun main() {

    //hashmap - dictionary

    /*
    Temel Özellikler
    Key-Value çiftleri: Her eleman bir anahtar ve değer çiftinden oluşur
    Tekil anahtarlar: Aynı anahtardan sadece bir tane bulunur
    Sırasız: Anahtar-değer çiftlerinin sırası korunmaz
    Null desteği: Hem anahtar hem de değer için null kullanılabilir
    Mutable: Eleman ekleme, silme, güncelleme işlemleri yapılabilir
     */

    val iller = HashMap<Int, String>() //int: key, string: value
    iller.put(16, "bursa")
    iller.put(34, "istanbul")
    iller[6] = "Ankara"
    println("iller: ${iller}")

    println("iller: ${iller.get(16)}") // 16 değerindeki key değerini getirir

    iller.put(16, "yeni bursa")
    println("iller: ${iller}")

    println("iller: ${iller.size}")
    println("iller: ${iller.isEmpty()}")

    for ((anahtar, deger) in iller) {
        println("$anahtar -> $deger")
    }

    iller.remove(34)
    println("iller: ${iller}")
    iller.clear()
    println("iller: $iller")

}