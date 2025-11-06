package com.mihailmunteanu.core

import java.time.LocalDate
import java.util.Currency

interface DomainRequest

data class LoanCalculationDomainRequest(
    val requestId: String,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val loanAmount: Double,
    val loanCurrency: Currency,
    val baseInterestRate: Double,
    val margin: Double,
) : DomainRequest