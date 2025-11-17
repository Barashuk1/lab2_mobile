package com.example.myapplication


import kotlin.math.pow

class EmissionCalculator {

    data class EmissionResults(
        val ktvCoal: Double,
        val etvCoal: Double,
        val ktvMazut: Double,
        val etvMazut: Double,
        val ktvGas: Double,
        val etvGas: Double
    )

    fun calculateEmissions(
        coalData: Double,
        mazutData: Double,
        gasData: Double
    ): EmissionResults {
        val Q_coal = 20.47
        val A_coal = 25.20
        val Gvun_coal = 1.5
        val W_mazut = 2.0
        val A_mazut = 0.15
        val Q_mazut = 40.40
        val nzu = 0.985
        val ktvs = 0.0
        val avun_coal = 0.8
        val avun_mazut = 1.0
        val ktv_gas = 0.0
        val Etv_gas = 0.0

        val Qmazut_rob = Q_mazut * (100 - W_mazut - A_mazut) / 100 - 0.025 * W_mazut

        val ktv_coal = (10.0.pow(6.0) / Q_coal) * avun_coal *
                (A_coal / (100 - Gvun_coal)) * (1 - nzu) + ktvs
        val Etv_coal = 10.0.pow(-6.0) * ktv_coal * Q_coal * coalData

        val ktv_mazut = (10.0.pow(6.0) / Qmazut_rob) * avun_mazut *
                (A_mazut / (100 - 0.0)) * (1 - nzu) + ktvs
        val Etv_mazut = 10.0.pow(-6.0) * ktv_mazut * Q_mazut * mazutData

        return EmissionResults(
            ktvCoal = ktv_coal,
            etvCoal = Etv_coal,
            ktvMazut = ktv_mazut,
            etvMazut = Etv_mazut,
            ktvGas = ktv_gas,
            etvGas = Etv_gas
        )
    }

    fun formatResults(results: EmissionResults): String {
        return """
            Вугілля = ${"%.2f".format(results.ktvCoal)} г/Гдж
            
            Валові викиди шкідливих речовин при спалюванні вугілля = ${"%.2f".format(results.etvCoal)} т
            
            Мазут = ${"%.2f".format(results.ktvMazut)} г/Гдж
            
            Валові викиди шкідливих речовин при спалюванні мазуту = ${"%.2f".format(results.etvMazut)} т
            
            Природний газ = ${"%.2f".format(results.ktvGas)} г/Гдж
            
            Валові викиди шкідливих речовин при спалюванні природного газу = ${"%.2f".format(results.etvGas)} т
        """.trimIndent()
    }
}