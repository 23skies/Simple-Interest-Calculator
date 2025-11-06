package com.mihailmunteanu.core

import com.mihailmunteanu.drivenPorts.InterestCalculationsRepository
import com.mihailmunteanu.drivenPorts.SimpleInterestCalculator

class EditInterestCalculationHandler(
    private val simpleInterestCalculator: SimpleInterestCalculator,
    private val interestCalculationsRepository: InterestCalculationsRepository,
) {

    fun handleInterestCalculationEditRequest(request: LoanCalculationDomainRequest): LoanCalculationDomainResponse {
        val result = simpleInterestCalculator.calculateInterest(request)
        interestCalculationsRepository.saveInterestCalculation(result)
        return result
    }

}