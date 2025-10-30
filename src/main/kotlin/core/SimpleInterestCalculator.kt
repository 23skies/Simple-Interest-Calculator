package com.mihailmunteanu.core

import com.mihailmunteanu.DailyLoanCalculationResponse
import com.mihailmunteanu.LoanCalculationRequest
import com.mihailmunteanu.LoanCalculationResponse
import java.util.Date

class SimpleInterestCalculator: InterestCalculator {
    override fun calculateInterest(request: LoanCalculationRequest): LoanCalculationResponse {
        return LoanCalculationResponse(
            listOf(
                DailyLoanCalculationResponse(
                    dailyInterestAmountWithoutMargin = 1.2,
                    dailyInterestAmountAccrued = 1.5,
                    accrualDate = Date(),
                    numberOfDaysElapsed = 1,
                    totalInterest = 1.8,
                )
            )
        )
    }
}