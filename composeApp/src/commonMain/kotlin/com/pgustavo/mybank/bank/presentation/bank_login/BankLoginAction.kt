package com.pgustavo.mybank.bank.presentation.bank_login

sealed class BankLoginAction {
    data class Login(val password: String) : BankLoginAction()

    data object InvalidPassword : BankLoginAction()
}
