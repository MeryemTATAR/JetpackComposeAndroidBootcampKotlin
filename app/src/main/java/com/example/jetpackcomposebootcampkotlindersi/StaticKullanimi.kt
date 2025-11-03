package com.example.jetpackcomposebootcampkotlindersi

import com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.ASinifi

fun main(){

    val a = ASinifi()

    /*
    println(a.x)
    a.metod()

    // Virtual Object - Sanal Nesne - İsimsiz Nesne
    println(ASinifi().x) // ismi olmayan nesne
    ASinifi().metod()
    */

    // static yani sanal nesne tanımlamasında parantez olmaz
    println(ASinifi.x)
    ASinifi.metod()

}