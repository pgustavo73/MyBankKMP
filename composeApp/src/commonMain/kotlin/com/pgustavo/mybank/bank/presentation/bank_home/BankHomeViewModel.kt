package com.pgustavo.mybank.bank.presentation.bank_home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pgustavo.mybank.bank.data.repository.BankRepository
import com.pgustavo.mybank.core.domain.onError
import com.pgustavo.mybank.core.domain.onSuccess
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BankHomeViewModel(private val repository: BankRepository) : ViewModel() {

    private val _state = MutableStateFlow(BankHomeState())
    val state: StateFlow<BankHomeState> = _state

    private var hasInitialized = false

    fun onAction(action: BankHomeAction) {
        when (action) {
            is BankHomeAction.Load -> {
                if (hasInitialized) return
                hasInitialized = true
                loadBankStatement(action.accountId)
            }
        }
    }


    private fun loadBankStatement(accountId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            repository.findBankStatement(accountId)
                .onSuccess { list ->
                    _state.update { it.copy(statement = list, isLoading = false) }
                }
                .onError {
                    _state.update { it.copy(isLoading = false, error = "Could not load statement") }
                }
        }
    }
}
