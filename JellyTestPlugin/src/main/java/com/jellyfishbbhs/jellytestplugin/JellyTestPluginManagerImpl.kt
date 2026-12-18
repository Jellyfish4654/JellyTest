package com.jellyfishbbhs.jellytestplugin

import com.jellyfishbbhs.jellytest.JellyTestPluginManager
import com.jellyfishbbhs.jellytest.TestResults
import com.jellyfishbbhs.jellytest.TestSet
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class JellyTestPluginManagerImpl(private val sendTests : (testInfo: OnBotTestTelemetry) -> Unit) : JellyTestPluginManager {
    var serverUpdates : HashMap<Int, Boolean> = HashMap<Int, Boolean>()

    override fun updateClient(set : TestSet, results: TestResults, isNewTestSet : Boolean){
        val individualTestInfo : ArrayList<IndividualTestTelemetry> =
            ArrayList<IndividualTestTelemetry>();
        val testInfo : OnBotTestTelemetry = OnBotTestTelemetry(
            amtDone = set.amountDone,
            total = set.size,
            amtPassed = set.amountPassed,
            amtFailed = set.amountFailed,
            tests = individualTestInfo,
            isNewTestSet = isNewTestSet,
            name = set.name
        )

        for(i in 0..<set.size){
            val t = set.getTest(i)
            var tTelemetry = ""
            synchronized(t.telemetry.lines){
                for(l in t.telemetry.lines){
                    tTelemetry += l+"\n";
                }
            }

            val tInfo = IndividualTestTelemetry(
                name = t.name,
                index = i,
                repeatIndex = t.telemetry.repeatIndex,
                totalRepeats = t.repeats,
                progress = t.telemetry.progress,
                results = results.getTestResultString(set.name, t.name),
                telemetry = tTelemetry,
                manualPassFail = t.acceptingManualApproval
            )
            individualTestInfo.add(tInfo)
        }
        sendTests(testInfo)
    }

}