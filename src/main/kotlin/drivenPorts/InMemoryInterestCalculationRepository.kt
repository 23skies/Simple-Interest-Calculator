package com.mihailmunteanu.drivenPorts

import com.mihailmunteanu.core.LoanCalculationDomainResponse

class InMemoryInterestCalculationRepository : InterestCalculationsRepository {

    private val repository = mutableMapOf<String, LoanCalculationDomainResponse>()

    override fun saveInterestCalculation(loanCalculationResponse: LoanCalculationDomainResponse): Result<Unit> {
        if (repository.containsKey(loanCalculationResponse.requestId))
            return Result.failure(Exception("There is already an interest calculation with id = ${loanCalculationResponse.requestId}"))
        repository[loanCalculationResponse.requestId] = loanCalculationResponse
        return Result.success(Unit)
    }

    override fun getAllInterestCalculations(): List<LoanCalculationDomainResponse> {
        return repository.values.toList()
    }
}