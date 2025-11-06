package com.mihailmunteanu

import com.mihailmunteanu.core.CalculateInterestHandler
import com.mihailmunteanu.core.EditInterestCalculationHandler
import com.mihailmunteanu.core.HistoryHandler
import com.mihailmunteanu.drivenPorts.SimpleInterestCalculator
import com.mihailmunteanu.drivenPorts.InMemoryInterestCalculationRepository
import com.mihailmunteanu.drivingPorts.ConsoleInputOutput

fun main() {

    val inputOutputEnvironment = ConsoleInputOutput()
    val simpleInterestCalculator = SimpleInterestCalculator()
    val interestCalculationsRepository = InMemoryInterestCalculationRepository()
    val calculateInterestHandler = CalculateInterestHandler(simpleInterestCalculator, interestCalculationsRepository)
    val editInterestCalculationHandler =
        EditInterestCalculationHandler(simpleInterestCalculator, interestCalculationsRepository)
    val historyHandler = HistoryHandler(interestCalculationsRepository)

    App(
        inputOutputEnvironment,
        calculateInterestHandler,
        editInterestCalculationHandler,
        historyHandler
    ).start()

}