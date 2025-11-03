package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama

class Odev2 {

    fun milDonusturucu(km: Int): Double{
        val mil = km * 0.621
        return mil
    }

    fun dikdortgenAlani(sayi: Int, sayi2: Int){
        val alan = sayi * sayi2
        println("Dikdortgen alnı: $alan")
    }

    fun faktoriyelHesapla(sayi: Int): Int {
        var sonuc = 1
        for (i in sayi downTo 1) {
           sonuc = sonuc * i
        }
        return sonuc
    }

    fun eHarfBulucu(kelime: String){
        var sayac = 0
        for (harf in kelime){
            if(harf == 'e')
            sayac ++
        }
        println(sayac)
    }

    fun icAciHesaplama(kenarSayisi: Int): Int{
        val icAci = ((kenarSayisi-2) * 180) / kenarSayisi
        return icAci
    }

    fun maasHesabi(gun: Int): Int{
        var maas = 0
        val calismaSaati = gun*8
        if(calismaSaati < 150){
            maas = gun * 8 * 40
        }else{
            maas = 150 * 8 * 40 + (calismaSaati-150) * 80
        }
        return maas
    }

    fun otoparkUcretiHesapla(saat: Int): Int{
        var ucret = 50
        if(saat > 1){
            ucret = 50 +  10 * (saat-1)
        }
        return ucret
    }
}