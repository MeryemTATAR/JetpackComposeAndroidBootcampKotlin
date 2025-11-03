package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main(){

    // Nullable - Null Safety
    var x = "Merhaba"

    // Tanımlama
    var str : String? = null // ? işareti str nin null olabileceğini  belirtir

    // Yontem 1 - ? operatörü ile kullanılır
    // guvenli yaklaşımdır
    // Trim fonksiyonu : Metinin başındaki sonundaki boşlukları kaldırır
    //println("Yontem 1: ${str.trim()}") // bu kullanım hata verir
    println("Yontem 1: ${str?.trim()}") // str nin null olduğunu belirtmiş olsak bile trim fonksiyonunu kullanırken yine belirtmemmiz gerekir
    // burada null değer null döner ama sonuç olarak uygulamamız çökmez

    // Yontem 2 - !! opreratorü ile kullanılır
    //"Ben bu değişkenin null OLMADIĞINDAN eminim" anlamı taşır null olduğunda hata fırlatır
    println("Yontem 2: ${str!!.trim()}")

    // Yontem 3 - if else yapısı ile kontrol
    if(str != null){
        println("Yontem 3: Sonuc null değil")
    }else{
        println("Yontem 3: Sonuc null")
    }

    str = "merhaba"

    // Yontem 4- scope function
    // içindeki kodu sadece null değilse çalıştırır.
    str?.let{
        println("Yontem 4: ${str.trim()}")
    }

    //lateinit kullanımı
    //bir değişkenin değerini sonradan atamak için kullanılan bir özelliktir.
    // Normalde Kotlin'de non-null değişkenler hemen initialize edilmeli, ama lateinit ile bunu erteleyebiliriz.
    // lateinit val ile kullanılmaz int, double gibi primitive tiplerlede kullanılmaz!
    lateinit var str2:String
    str2 = "Meryem"

}