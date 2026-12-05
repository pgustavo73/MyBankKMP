package com.pgustavo.mybank.bank.presentation.bank_home

import com.pgustavo.mybank.bank.domain.Moviment

data class BankHomeState(
    val statement: List<Moviment> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)