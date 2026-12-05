package com.pgustavo.mybank.bank.presentation.bank_login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pgustavo.mybank.bank.data.repository.BankRepository
import com.pgustavo.mybank.bank.presentation.bank_home.BankHomeState
import com.pgustavo.mybank.core.domain.Result
import com.pgustavo.mybank.core.domain.onError
import com.pgustavo.mybank.core.domain.onSuccess
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BankLoginViewModel(private val repository: BankRepository) : ViewModel() {


    private val _accountHolder = MutableStateFlow(BankLoginState())
    val accountHolder: StateFlow<BankLoginState> = _accountHolder


    fun onAction(action: BankLoginAction) {
        when (action) {
            is BankLoginAction.Login -> getAccountHolder(action.password)
            is BankLoginAction.InvalidPassword -> clearAccountHolderData()
        }
    }

    private fun getAccountHolder(passWord: String) {
        viewModelScope.launch {
            repository.getAccountHolder(passWord)
                .onSuccess { fetchedAccountHolder ->
                    println("Success")
                    _accountHolder.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            accountHolder = fetchedAccountHolder,
                            error = currentState.error
                        )
                    }
                }
                .onError {
                    _accountHolder.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            accountHolder = null,
                            error = "Invalid cpf or password"
                        )
                    }
                }
        }
    }

    fun clearAccountHolderData() {
        viewModelScope.launch {
            _accountHolder.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    accountHolder = null,
                    error = null
                )
            }
        }
    }
}
