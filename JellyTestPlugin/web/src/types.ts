export type OnBotTestTelemetry = {
    name: string
    amtDone: number
    total: number
    amtPassed: number
    amtFailed: number
    tests: IndividualTestTelemetry[]
    isNewTestSet: boolean
}
export type IndividualTestTelemetry = {
    name: string,
    index: number,
    repeatIndex: number,
    totalRepeats: number,
    progress: number,
    results: string,
    telemetry: string,
    manualPassFail: boolean
}