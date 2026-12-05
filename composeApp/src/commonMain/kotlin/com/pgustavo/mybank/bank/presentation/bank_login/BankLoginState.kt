package com.pgustavo.mybank.bank.presentation.bank_login

import com.pgustavo.mybank.bank.domain.AccountHolder

data class BankLoginState(
    val isLoading: Boolean = false,
    val accountHolder: AccountHolder? = null,
    val error: String? = null
)