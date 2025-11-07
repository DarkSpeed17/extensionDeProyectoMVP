package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoRectangulo
import kotlin.math.sqrt

class RectanguloModelo: ContratoRectangulo.Modelo {

    override fun area(base: Float, altura: Float): Float {
        return base*altura
    }

    override fun perimetro(base: Float, altura: Float): Float {
        return (base+altura)*2
    }

    override fun tipo(base: Float, altura: Float): String {
        if(base==altura ){
            return "Rectangulo Cuadrado"
        }else{
            return "Rectangulo"
        }
    }
    override fun valida(base: Float, altura: Float): Boolean {
        if (base > 0 && altura > 0)
            return true
        else
            return false
    }
}