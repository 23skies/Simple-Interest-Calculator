package com.mihailmunteanu

import com.mihailmunteanu.core.CalculateInterestHandler
import com.mihailmunteanu.core.EditInterestCalculationHandler
import com.mihailmunteanu.core.HistoryHandler
import com.mihailmunteanu.core.LoanCalculationDomainRequest
import com.mihailmunteanu.core.asText
import com.mihailmunteanu.drivingPorts.Command
import com.mihailmunteanu.drivingPorts.CommandUserInput
import com.mihailmunteanu.drivingPorts.EditInterestCalculationUserInput
import com.mihailmunteanu.drivingPorts.InputOutputEnvironment
import com.mihailmunteanu.drivingPorts.InterestCalculationRequiredUserInput
import com.mihailmunteanu.drivingPorts.readInput
import java.util.UUID

class App(
    private val inputOutputEnvironment: InputOutputEnvironment,
    private val calculateInterestHandler: CalculateInterestHandler,
    private val editInterestCalculationHandler: EditInterestCalculationHandler,
    private val historyHandler: HistoryHandler,
) {

    fun start() {

        inputOutputEnvironment.outputString("Welcome to the interest calculator")
        inputOutputEnvironment.outputString("You can perform the following operations: ${Command.entries.joinToString(", ")}")

        var running = true
        val commandInput =
            CommandUserInput("Command", "You've entered an invalid command, please enter a valid command")
        while (running) {
            val command = commandInput.readInput(inputOutputEnvironment)
            when (command) {
                Command.CALCULATION -> inputOutputEnvironment.followCalculateInterestFlow(calculateInterestHandler)
                Command.EDIT -> inputOutputEnvironment.followEditCalculationFlow(editInterestCalculationHandler)
                Command.HISTORY -> inputOutputEnvironment.followDisplayHistoryFlow(historyHandler)
                Command.QUIT -> {
                    inputOutputEnvironment.followQuitApplicationFlow()
                    running = false
                }
            }
        }

    }

}

fun InputOutputEnvironment.followCalculateInterestFlow(calculateInterestHandler: CalculateInterestHandler) {
    outputString("Please input the fields required:")
    val input = InterestCalculationRequiredUserInput()
    val request = LoanCalculationDomainRequest(
        requestId = UUID.randomUUID().toString(),
        startDate = input.startDateInput.readInput(this),
        endDate = input.endDateInput.readInput(this),
        loanAmount = input.loanAmountInput.readInput(this),
        loanCurrency = input.currencyInput.readInput(this),
        baseInterestRate = input.baseInterestRateInput.readInput(this),
        margin = input.marginInput.readInput(this),
    )

    val result = calculateInterestHandler.handleInterestCalculationRequest(request)
    outputString(result.asText())
}

fun InputOutputEnvironment.followEditCalculationFlow(editInterestCalculationHandler: EditInterestCalculationHandler) {
    outputString("Please input the fields required:")
    val input = EditInterestCalculationUserInput()
    val request = LoanCalculationDomainRequest(
        requestId = input.interestCalculationId.readInput(this),
        startDate = input.interestCalculationUserInput.startDateInput.readInput(this),
        endDate = input.interestCalculationUserInput.endDateInput.readInput(this),
        loanAmount = input.interestCalculationUserInput.loanAmountInput.readInput(this),
        loanCurrency = input.interestCalculationUserInput.currencyInput.readInput(this),
        baseInterestRate = input.interestCalculationUserInput.baseInterestRateInput.readInput(this),
        margin = input.interestCalculationUserInput.marginInput.readInput(this),
    )

    val result = editInterestCalculationHandler.handleInterestCalculationEditRequest(request)
    outputString(result.asText())
}

fun InputOutputEnvironment.followDisplayHistoryFlow(historyHandler: HistoryHandler) {

    val calculations = historyHandler.getAllInterestCalculations()
    calculations.forEach { calculation ->
        outputString(calculation.asText())
    }

}

fun InputOutputEnvironment.followQuitApplicationFlow() {

    outputString("Quiting Application")
    stop()

}