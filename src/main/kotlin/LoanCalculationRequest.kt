package com.mihailmunteanu

import java.util.Currency
import java.util.Date

data class LoanCalculationRequest(
    val requestId: String,
    val startDate: Date,
    val endDate: Date,
    val loanAmount: Double,
    val loanCurrency: Currency,
    val baseInterestRate: Double,
    val margin: Double,
)
