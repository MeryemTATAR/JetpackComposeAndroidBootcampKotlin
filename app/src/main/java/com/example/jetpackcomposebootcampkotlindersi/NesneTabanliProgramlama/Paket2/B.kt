package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Paket2

import com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Paket1.A

class B : A() { // burada b sınıfı a sınıfından kalıtılır


    fun fonksiyon(){
        // A sınıfını import etme
        //val nesne = A() // Artık bu satırı kaldırabiliriz

        println(varsayilanDegisken) // nesne.varsayilanDegisken yapısına gerek kalmadı
        println(publicDegisken)
        println(internalDegisken)
        println(protectedDegisken) // kalıtım işleminden sonra bu değişkene ulaşabildik

    }
}