package com.mihailmunteanu.core

import com.mihailmunteanu.drivenPorts.InterestCalculationsRepository

class HistoryHandler(
    private val interestCalculationsRepository: InterestCalculationsRepository,
) {

    fun getAllInterestCalculations(): List<LoanCalculationDomainResponse> =
        interestCalculationsRepository.getAllInterestCalculations()

}