package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoTrapecio

class TrapecioModelo: ContratoTrapecio.Modelo {
    override fun area(B: Float, b: Float, h: Float): Float {
        val s=((B+b)*h)/2
        return s
    }

    override fun perimetro(B: Float, b: Float, h: Float): Float {
        return B+b+(h*2)
    }

    override fun valida(B: Float, b: Float, h: Float): Boolean {
        if (B > 0 && b > 0 && h > 0)
            return true
        else
            return false
    }
}