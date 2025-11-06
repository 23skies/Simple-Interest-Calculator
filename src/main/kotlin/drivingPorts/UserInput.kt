package com.mihailmunteanu.drivingPorts

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Currency

interface UserInput<T> {

    val inputName: String
    val errorMessage: String
    fun validate(unparsedInput: String): Result<T>

}

class DateUserInput(
    override val inputName: String,
    override val errorMessage: String,
) : UserInput<LocalDate> {

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    override fun validate(unparsedInput: String) = runCatching {
        LocalDate.parse(unparsedInput, formatter)
    }
}

class DoubleUserInput(
    override val inputName: String,
    override val errorMessage: String,
) : UserInput<Double> {
    override fun validate(unparsedInput: String) = runCatching {
        unparsedInput.toDouble()
    }
}

class StringUserInput(
    override val inputName: String,
    override val errorMessage: String
) : UserInput<String> {

    override fun validate(unparsedInput: String) = runCatching {
        unparsedInput
    }

}

class CurrencyUserInput(
    override val inputName: String,
    override val errorMessage: String,
) : UserInput<Currency> {
    override fun validate(unparsedInput: String) = runCatching {
        Currency.getInstance(unparsedInput)
    }
}

class CommandUserInput(
    override val inputName: String,
    override val errorMessage: String,
) : UserInput<Command> {

    override fun validate(unparsedInput: String) = runCatching {
        Command.valueOf(unparsedInput.uppercase())
    }

}

data class InterestCalculationRequiredUserInput(
    val startDateInput: DateUserInput = DateUserInput("Start Date (YYYY-MM-DD)", "You've entered an invalid date, please try again."),
    val endDateInput: DateUserInput = DateUserInput("End Date (YYYY-MM-DD)", "You've entered an invalid date, please try again."),
    val loanAmountInput: DoubleUserInput = DoubleUserInput("Loan amount", "You've entered an invalid number, please try again."),
    val currencyInput: CurrencyUserInput = CurrencyUserInput("Currency", "You've entered an invalid currency, please try again."),
    val baseInterestRateInput: DoubleUserInput = DoubleUserInput("Base interest rate", "You've entered an invalid number, please try again."),
    val marginInput: DoubleUserInput = DoubleUserInput("Margin", "You've entered an invalid number, please try again."),
)

data class EditInterestCalculationUserInput(
    val interestCalculationId: StringUserInput = StringUserInput("Id of the calculation to edit", "You've entered an invalid id, please try again."),
    val interestCalculationUserInput: InterestCalculationRequiredUserInput = InterestCalculationRequiredUserInput(),
)

fun <T> UserInput<T>.readInput(inputOutputEnvironment: InputOutputEnvironment): T {
    inputOutputEnvironment.outputString("$inputName: ")
    var x = validate(inputOutputEnvironment.readInput())
    while (x.isFailure) {
        inputOutputEnvironment.outputString(errorMessage)
        x = validate(inputOutputEnvironment.readInput())
    }
    return x.getOrNull()!!
}