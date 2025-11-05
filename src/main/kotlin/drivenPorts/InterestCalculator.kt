package com.mihailmunteanu.core

interface InterestCalculator {

    fun calculateInterest(request: LoanCalculationDomainRequest): LoanCalculationDomainResponse

}