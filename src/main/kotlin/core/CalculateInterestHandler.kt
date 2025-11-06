package com.mihailmunteanu.core

import com.mihailmunteanu.drivenPorts.InterestCalculationsRepository
import com.mihailmunteanu.drivenPorts.SimpleInterestCalculator

class CalculateInterestHandler(
    private val simpleInterestCalculator: SimpleInterestCalculator,
    private val interestCalculationsRepository: InterestCalculationsRepository,
) {

    fun handleInterestCalculationRequest(loanCalculationDomainRequest: LoanCalculationDomainRequest): LoanCalculationDomainResponse {
        val result = simpleInterestCalculator.calculateInterest(loanCalculationDomainRequest)
        interestCalculationsRepository.saveInterestCalculation(result)
        return result
    }

}