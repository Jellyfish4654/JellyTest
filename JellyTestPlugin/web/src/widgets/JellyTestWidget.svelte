<script lang="ts">
    import TestCard from "./TestCard.svelte";
    import Manager from "../manager.js"
    import { onMount } from "svelte"
    import type {OnBotTestTelemetry, IndividualTestTelemetry} from "../types.js"

    let {
        manager,
    }: {
        manager: Manager
    } = $props();

    let currentTestSetTelemetry : OnBotTestTelemetry = $state({
        name: "",
        amtDone: 0,
        total: 0,
        amtPassed: 0,
        amtFailed: 0,
        tests: [],
        isNewTestSet: false
    });

    let running : Boolean = $state(false);
    //let displayingResults : Boolean = $state(false);

    onMount(()=>{
        manager.state.onChange(manager.STATE_KEY, (value)=>{
            switch(value){
                case "notRunning":
                    running = false;
                    //displayingResults = false;
                    break;
                case "runningTests":
                    running = true;
                    break;
                /*(case "displayingResultss":
                    running = false;
                    displayingResults = true;
                    break;*/
            }
        })

        manager.state.onChange(manager.ACTIVE_TEST_SET_KEY, (value)=>{
            currentTestSetTelemetry = value;
        })
    })
</script>
{#if running}
<div class="top title"><strong>TestSet {currentTestSetTelemetry.name}</strong> -- {currentTestSetTelemetry.amtDone}/{currentTestSetTelemetry.total} -- {currentTestSetTelemetry.amtPassed} PASSED | {currentTestSetTelemetry.amtFailed} FAILED</div>
<div class="flex">
    {#each currentTestSetTelemetry.tests as test}
        <TestCard 
            name={test.name}
            index={test.index}
            repeatIndex={test.repeatIndex}
            totalRepeats={test.totalRepeats}
            progress={test.progress}
            results={test.results}
            telemetry={test.telemetry}
            manualPassFail={test.manualPassFail}
            manager={manager}>
        </TestCard>
    {/each}
</div>

{:else}
<span class="title">No tests running</span>
{/if}

<style>
    .title {
        font-size: 1.25rem;
        text-align: center;
        position: relative;
        margin: 0;
        margin-bottom: 1rem;
    }
    .top {
        width: 100%;
        background-color: --var(bgLight);
        padding: --var(padding);
    }
    .flex {
        display:flex;
        flex-wrap: wrap;
        flex-direction: row;
        width: 100%;
        height: 100%;
    }
</style>