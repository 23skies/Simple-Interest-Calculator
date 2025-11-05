package com.mihailmunteanu.core

class SimpleInterestCalculator : InterestCalculator {
    override fun calculateInterest(request: LoanCalculationDomainRequest): LoanCalculationDomainResponse {

        val dailyLoanCalculations = mutableListOf<DailyLoanCalculationResponse>()
        val baseInterestPerDay = request.loanAmount * (request.baseInterestRate / 100) / 365
        val totalInterestPerDay = request.loanAmount * (request.baseInterestRate + request.margin) / 100 / 365
        var days = 0L
        while (!request.startDate.plusDays(days).isAfter(request.endDate)) {

            dailyLoanCalculations.add(
                DailyLoanCalculationResponse(
                    dailyInterestAmountWithoutMargin = (days + 1) * baseInterestPerDay,
                    dailyInterestAmountAccrued = (days + 1) * totalInterestPerDay,
                    accrualDate = request.startDate.plusDays(days),
                    numberOfDaysElapsed = days + 1,
                    totalInterest = totalInterestPerDay,
                )
            )

            days++
        }
        return LoanCalculationDomainResponse(request.requestId, dailyLoanCalculations)
    }
}