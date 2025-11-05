package com.mihailmunteanu.core

import java.time.LocalDate
import java.util.Currency
import java.util.Date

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

class HistoryDomainRequest() : DomainRequest

data class EditCalculationDomainRequest(
    val requestId: String,
    val startDate: Date,
    val endDate: Date,
    val loanAmount: Double,
    val loanCurrency: Currency,
    val baseInterestRate: Double,
    val margin: Double,
) : DomainRequest

class InvalidDomainRequest() : DomainRequest