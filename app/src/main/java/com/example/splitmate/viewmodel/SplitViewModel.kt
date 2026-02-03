package com.example.splitmate.viewmodel

import androidx.lifecycle.ViewModel
import com.example.splitmate.data.Calculation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class SplitViewModel : ViewModel() {
    private val _calculations = MutableStateFlow<Map<String, Calculation>>(emptyMap())
    val calculations: StateFlow<Map<String, Calculation>> = _calculations.asStateFlow()
    
    private val _currentTotal = MutableStateFlow<String>("")
    val currentTotal: StateFlow<String> = _currentTotal.asStateFlow()
    
    private val _currentPeople = MutableStateFlow<String>("")
    val currentPeople: StateFlow<String> = _currentPeople.asStateFlow()
    
    val isInputValid: Boolean
        get() = try {
            val total = _currentTotal.value.toDoubleOrNull() ?: return false
            val people = _currentPeople.value.toIntOrNull() ?: return false
            total > 0 && people > 0
        } catch (e: Exception) {
            false
        }
    
    fun setTotal(value: String) {
        _currentTotal.value = value
    }
    
    fun setPeople(value: String) {
        _currentPeople.value = value
    }
    
    fun calculate(): String {
        val total = _currentTotal.value.toDoubleOrNull() ?: 0.0
        val people = _currentPeople.value.toIntOrNull() ?: 1
        
        if (total <= 0 || people <= 0) {
            return ""
        }
        
        val calcId = UUID.randomUUID().toString()
        val calculation = Calculation(
            id = calcId,
            total = total,
            people = people
        )
        
        _calculations.value = _calculations.value + (calcId to calculation)
        return calcId
    }
    
    fun getCalculation(calcId: String): Calculation? {
        return _calculations.value[calcId]
    }
    
    fun getLastCalculations(limit: Int = 5): List<Calculation> {
        return _calculations.value.values.toList().takeLast(limit).reversed()
    }
    
    fun resetInput() {
        _currentTotal.value = ""
        _currentPeople.value = ""
    }
}
