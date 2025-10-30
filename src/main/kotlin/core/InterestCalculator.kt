package com.mihailmunteanu.core

import com.mihailmunteanu.LoanCalculationRequest
import com.mihailmunteanu.LoanCalculationResponse

interface InterestCalculator {

    fun calculateInterest(request: LoanCalculationRequest): LoanCalculationResponse

}