package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoTrapecio
import com.example.triangulo4a.Modelo.TrapecioModelo

class TrapecioPresenter(private val vista: ContratoTrapecio.Vista): ContratoTrapecio.Presentador {
    private val modelo: ContratoTrapecio.Modelo= TrapecioModelo()

    override fun area(B: Float, b: Float, h: Float) {
        if(modelo.valida(B,b,h)==true){
            val a= modelo.area(B,b,h)
            vista.showArea(a)
        }else{
            vista.showError("Datos incorrectos")
        }
    }

    override fun perimetro(B: Float, b: Float, h: Float) {
        if(modelo.valida(B,b,h)){
            val p=modelo.perimetro(B,b,h)
            vista.showPerimetro(p)
        }else{
            vista.showError("Datos incorrectos")
        }
    }
}