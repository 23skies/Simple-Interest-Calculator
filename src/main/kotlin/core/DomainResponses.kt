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

fun LoanCalculationDomainResponse.asText(): String {

    val builder = StringBuilder()
    builder
        .append("Id: ${requestId}\n")
        .append("----------------------------------------\n")
    dailyInterestCalculations.forEach { dailyInterestCalculation ->
        builder
            .append("Daily interest without margin: ${dailyInterestCalculation.dailyInterestAmountWithoutMargin}\n")
            .append("Daily interest accrued: ${dailyInterestCalculation.dailyInterestAmountAccrued}\n")
            .append("Accrual date: ${dailyInterestCalculation.accrualDate}\n")
            .append("Number of days elapsed: ${dailyInterestCalculation.numberOfDaysElapsed}\n")
            .append("Total interest amount: ${dailyInterestCalculation.totalInterest}\n")
            .append("----------------------------------------\n")
    }

    return builder.toString()

}