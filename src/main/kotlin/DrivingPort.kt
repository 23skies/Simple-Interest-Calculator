package com.mihailmunteanu

import java.util.Currency
import java.util.Date
import java.util.Scanner
import java.util.UUID

//TODO Think of better name
interface DrivingPort {

    fun start()

    fun getRequest() : LoanCalculationRequest

    fun publishResponse(response: LoanCalculationResponse)

    fun stop()

}

class ConsoleDrivingPort : DrivingPort {

    val scanner = Scanner(System.`in`)

    override fun start() {

        println("Welcome")

    }

    override fun getRequest(): LoanCalculationRequest {
        return LoanCalculationRequest(
            requestId = UUID.randomUUID().toString(),
            startDate = Date(),
            endDate = Date(),
            loanAmount = 123.0,
            loanCurrency = Currency.getInstance("USD"),
            baseInterestRate = 0.01,
            margin = 0.01
        )
    }

    override fun publishResponse(response: LoanCalculationResponse) {
        println(response.toString())
    }

    override fun stop() {
        println("Thank you for using the tool")
        scanner.close()
    }
}