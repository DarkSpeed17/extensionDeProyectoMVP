package com.example.triangulo4a.Contratos

interface ContratoTrapecio {
    interface Modelo{
        fun area(B: Float,b: Float,h: Float): Float
        fun perimetro(B: Float,b: Float,h: Float): Float
        fun valida(B: Float,b: Float,h: Float): Boolean
    }
    interface Vista{
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }
    interface Presentador{
        fun area(B: Float,b: Float,h: Float)
        fun perimetro(B: Float,b: Float,h: Float)
    }
}