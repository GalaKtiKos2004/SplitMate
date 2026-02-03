package com.example.splitmate.data

data class Calculation(
    val id: String,
    val total: Double,
    val people: Int,
    val tipPercent: Double = 15.0
) {
    val tipAmount: Double
        get() = total * (tipPercent / 100.0)
    
    val totalWithTip: Double
        get() = total + tipAmount
    
    val perPerson: Double
        get() = if (people > 0) totalWithTip / people else 0.0
}
