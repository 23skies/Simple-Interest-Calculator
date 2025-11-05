package com.mihailmunteanu.drivenPorts

import com.mihailmunteanu.core.LoanCalculationDomainResponse

interface InterestCalculationsRepository {

    fun saveInterestCalculation(loanCalculationResponse: LoanCalculationDomainResponse): Result<Unit>

    fun getAllInterestCalculations(): List<LoanCalculationDomainResponse>

}