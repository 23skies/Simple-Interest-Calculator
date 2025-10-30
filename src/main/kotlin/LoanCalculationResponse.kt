package com.mihailmunteanu

import java.util.Date

data class LoanCalculationResponse(
    val dailyInterestCalculations: DailyLoanCalculationResponse
)

data class DailyLoanCalculationResponse(
    val dailyInterestAmountWithoutMargin: Double,
    val dailyInterestAmountAccrued: Double,
    val accrualDate: Date,
    val numberOfDaysElapsed: Int,
    val totalInterest: Double,
)
