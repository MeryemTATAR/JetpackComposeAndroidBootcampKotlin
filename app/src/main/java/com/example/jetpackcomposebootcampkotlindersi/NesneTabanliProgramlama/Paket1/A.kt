package com.example.jetpackcomposebootcampkotlindersi.NesneTabanliProgramlama.Paket1

open class A {

    var varsayilanDegisken = 1 // heryerden erişilebilir public ile aynıdır
    public var publicDegisken = 2 // public: heryerden erişilebilir
    private var privateDegisken = 3 // private: sadece sınıfta erişilir
    internal var internalDegisken = 4 // modul olan yapılarda kullanılır
    protected var protectedDegisken = 5 // kalıtım ile ulaşılabilir

    //protected ile tanımlanmış değişkenin başka sınıflardan ulaşılabilmesi için open kullanırız
    //buda ben bu ssınıfta kalıtım yapacağım anlamı taşır
/*
    fun fonksiyon(){
        println(privateDegisken) //sadece sınıftan erişilir
    }

 */
}