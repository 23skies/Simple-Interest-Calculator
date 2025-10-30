package com.mihailmunteanu

import com.mihailmunteanu.core.InterestCalculator
import com.mihailmunteanu.core.SimpleInterestCalculator

fun main() {

    val interestCalculator: InterestCalculator = SimpleInterestCalculator()
    val drivingPort: DrivingPort = ConsoleDrivingPort()

    drivingPort.start()
    var x = 2
    while (x > 0) {

        val request = drivingPort.getRequest()
        val response = interestCalculator.calculateInterest(request)
        drivingPort.publishResponse(response)
        x--

    }
    drivingPort.stop()

}