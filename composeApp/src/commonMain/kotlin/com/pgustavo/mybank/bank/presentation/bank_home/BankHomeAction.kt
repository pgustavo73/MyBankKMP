package com.pgustavo.mybank.bank.presentation.bank_home

sealed interface BankHomeAction {
    data class Load(val accountId: Int) : BankHomeAction
}