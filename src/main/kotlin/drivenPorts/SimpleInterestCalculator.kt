package com.mihailmunteanu.drivenPorts

import com.mihailmunteanu.core.DailyLoanCalculationResponse
import com.mihailmunteanu.core.LoanCalculationDomainRequest
import com.mihailmunteanu.core.LoanCalculationDomainResponse
import java.time.temporal.ChronoUnit

class SimpleInterestCalculator : InterestCalculator {
    override fun calculateInterest(request: LoanCalculationDomainRequest): LoanCalculationDomainResponse {

        val dailyLoanCalculations = mutableListOf<DailyLoanCalculationResponse>()
        val baseInterestPerDay = request.loanAmount * (request.baseInterestRate / 100) / 365
        val totalInterestPerDay = request.loanAmount * (request.baseInterestRate + request.margin) / 100 / 365
        val totalInterest =
            totalInterestPerDay * ChronoUnit.DAYS.between(request.startDate.minusDays(1), request.endDate)
        var days = 0L
        while (!request.startDate.plusDays(days).isAfter(request.endDate)) {

            dailyLoanCalculations.add(
                DailyLoanCalculationResponse(
                    dailyInterestAmountWithoutMargin = (days + 1) * baseInterestPerDay,
                    dailyInterestAmountAccrued = (days + 1) * totalInterestPerDay,
                    accrualDate = request.startDate.plusDays(days),
                    numberOfDaysElapsed = days + 1,
                    totalInterest = totalInterest,
                )
            )

            days++
        }
        return LoanCalculationDomainResponse(request.requestId, dailyLoanCalculations)
    }
}