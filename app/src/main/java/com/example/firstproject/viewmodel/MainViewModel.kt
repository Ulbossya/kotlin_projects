package com.example.firstproject.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firstproject.model.UiState

class MainViewModel : ViewModel() {

    private val _state = MutableLiveData(UiState())
    val state: LiveData<UiState> = _state

    fun calculate(amountStr: String, discountStr: String) {
        val amount = amountStr.toDoubleOrNull()
        val discount = discountStr.toDoubleOrNull()

        when {
            amountStr.isEmpty() || discountStr.isEmpty() ->
                _state.value = UiState(errorText = "Барлық өрістерді толтырыңыз")
            amount == null || discount == null ->
                _state.value = UiState(errorText = "Тек сан енгізіңіз")
            amount < 0 || discount < 0 ->
                _state.value = UiState(errorText = "Теріс мәндерге рұқсат жоқ")
            discount > 90 ->
                _state.value = UiState(errorText = "Жеңілдік 0–90% аралығында болуы керек")
            else -> {
                val finalAmount = amount * (1 - discount / 100)
                _state.value = UiState(
                    resultText = "Соңғы сома: %.2f ₸".format(finalAmount),
                    errorText = "",
                    isValid = true
                )
            }
        }
    }
}
