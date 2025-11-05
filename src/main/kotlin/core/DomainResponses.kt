package com.mihailmunteanu.core

import java.time.LocalDate

interface DomainResponse

data class LoanCalculationDomainResponse(
    val requestId: String,
    val dailyInterestCalculations: List<DailyLoanCalculationResponse>
) : DomainResponse

data class DailyLoanCalculationResponse(
    val dailyInterestAmountWithoutMargin: Double,
    val dailyInterestAmountAccrued: Double,
    val accrualDate: LocalDate,
    val numberOfDaysElapsed: Long,
    val totalInterest: Double,
)
