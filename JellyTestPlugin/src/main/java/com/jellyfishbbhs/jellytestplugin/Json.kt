package com.jellyfishbbhs.jellytestplugin


data class OnBotTestTelemetry(
    var name: String,
    var amtDone : Int,
    var total : Int,
    var amtPassed : Int,
    var amtFailed : Int,
    var tests : List<IndividualTestTelemetry>,
    var isNewTestSet : Boolean
)

data class IndividualTestTelemetry(
    var name : String,
    var index : Int,
    var repeatIndex : Int,
    var totalRepeats : Int,
    var progress : Int,
    var results : String,
    var telemetry : String,
    var manualPassFail : Boolean
)