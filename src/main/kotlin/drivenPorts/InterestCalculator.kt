package com.mihailmunteanu.drivenPorts

import com.mihailmunteanu.core.LoanCalculationDomainRequest
import com.mihailmunteanu.core.LoanCalculationDomainResponse

interface InterestCalculator {

    fun calculateInterest(request: LoanCalculationDomainRequest): LoanCalculationDomainResponse

}