package com.example.jetpackcomposebootcampkotlindersi.degiskenler

fun main() {

    var ogrenciAdi = "Ahmet"
    var ogrenciYas = 23
    var ogrenciBoy = 1.98
    var ogrenciAdiBasHarfi = 'A'
    var ogrenciDevamEdiyorMu = true

    println(ogrenciAdi)
    println(ogrenciYas)
    println(ogrenciBoy)
    println(ogrenciAdiBasHarfi)
    println(ogrenciDevamEdiyorMu)

    var urun_id : Int = 3416
    var urun_adi : String = "Macbook Pro"
    var urun_adet : Int = 100
    var urun_fiyat : Double = 42999.99
    var urun_tedarikcisi : String = "Apple"

    println("ürün id: $urun_id")
    println("ürün adı: $urun_adi")
    println("ürün adedi: $urun_adet")
    println("ürün fiyatı: $urun_fiyat tl")
    println("ürün tedarikçisi: $urun_tedarikcisi")

    var a = 10
    var b = 20
    println("$a x $b : ${a * b}")

    // Bu bir yorum satırıdır !

    // Sabitler - Constant
    // val(kotlin) - let(swift) - final(java)

    var sayi = 30
    println(sayi)
    sayi = 100
    println(sayi)

    val numara = 40
    println(numara)
    // numara = 80 -> hatalı kullanım

    // Tür donüşümü - Type Casting
    // Android, iOS ve masaüstü uygulamalarda ekranda değer gösterilecekse bu string olmalıdır.
    // Tür dönüşümü işe en çok bu kısımda kullanılır.

    val i = 42
    val d = 78.95

    // 1 -> sayısaldan sayıla
    val sonuc1 = i.toDouble()
    val sonuc2 = d.toInt()
    println(sonuc1)
    println(sonuc2)

    // 2 -> sayısaldan metine
    val sonuc3 = i.toString()
    val sonuc4 = d.toString()
    println(sonuc3)
    println(sonuc4)

    // 3 -> metinden sayıla
    val yazi = "67.54"
    val sonuc5 = yazi.toDouble()
    println(sonuc5)

    val yazi2 = "67.54t"
    // bu sayı sayısala dönüşemez hata verir
    // hatayı çözmek  için şu yolu izleyebiliriz:
    val sonuc6 = yazi2.toDoubleOrNull()
    println(sonuc6)

    // if-else bloğu ile de kontrol edebiliriz
    if(sonuc6 != null){
        println(sonuc6)
    }else
        println("Tür dönüşümü sırasında hata oluştu! Sayıyı kontrol edin.")

    //let ile kullanımı
    sonuc6?.let {
        println(sonuc6)
    }

}