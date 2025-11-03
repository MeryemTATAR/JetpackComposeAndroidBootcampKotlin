package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

fun main() {

    val o = Odev2()

    val mil = o.milDonusturucu(15)
    println("Mil: $mil")

    o.dikdortgenAlani(2,5)

    val sonuc = o.faktoriyelHesapla(5)
    println("Faktöriyel sonucu: $sonuc")

    print("e harfi sayısı: ")
    val kelime = o.eHarfBulucu("Meryem")

    val aci = o.icAciHesaplama(720)
    println("ic Aci: $aci")

    val maas = o.maasHesabi(9)
    println("Maas: $maas")

    val ucret = o.otoparkUcretiHesapla(1)
    println("Otopark Ucreti: $ucret")
}
