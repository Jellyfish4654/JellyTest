<script lang="ts">
    import { parseJsonSourceFileConfigFileContent } from "typescript";
    import type Manager from "../manager.ts";

    let {
        name,
        index,
        repeatIndex,
        totalRepeats,
        progress,
        results,
        telemetry,
        manualPassFail,
        manager
    } : {
        name : string,
        index : number,
        repeatIndex : number,
        totalRepeats : number,
        progress : number,
        results : string,
        telemetry : string,
        manualPassFail : boolean
        manager : Manager
    }  = $props();

    let resultsArr = $derived(results.length>=1 ? results.split("-") : []);
    let disabled = $derived(resultsArr.length==totalRepeats);

    function sendTestResult(passed : boolean){
        manager.socket.sendMessage(passed ? "passTest" : "failTest",index);
    }
    

</script>

<div class="darkRound">
    <div class="heading">
        <div class="headingSection">
            <strong style="padding-right: 1rem;flex-shrink: 0;">{name}</strong>
            <div class="repeatView">
                {#each {length:totalRepeats}, n}
                    <div class="circle {n < resultsArr.length ? (resultsArr[n] == "PASS" ? "pass" : "fail") : ""}"></div>
                {/each}
            </div>
        </div>
        <div class="headingSection">
            <div class="progressBar">
                <div class="progress" style="width: {progress}%;"></div>
            </div>
            <span style="padding-right: 0.5em;">{progress}%</span>
            {#if manualPassFail && !disabled}
                <button onclick={()=>sendTestResult(true)} type="button" class="circle btn pass" style="flex-basis:1.75em;height:1.75em">&check;</button>
                <button onclick={()=>sendTestResult(false)} type="button" class="circle btn fail" style="flex-basis:1.75em;height:1.75em">&cross;</button>
            {/if}
        </div>
    </div>
    <div class="telemetry">{telemetry}</div>
</div>

<style>
    .darkRound{
        display: flex;
        flex-direction: column;
        min-width: 10em;
        flex-grow: 1;
        height: 10em;
        flex-basis: 10em;
        border-radius: 20px;
        border: 3px solid var(--bgDark);
        background-color: var(--bgMedium);
        padding-bottom: var(--padding)
    }
    .heading{
        border-radius: 1em 1em 0em 0em;
        padding: 1em;
        width: calc(100%-2em);
        height: 4m;
        background-color: var(--bgLight);
        color: var(--text)
    }
    .headingSection{
        display: flex;
        flex-direction: row;
        width: 100%;
        flex-wrap: nowrap;
        align-items: center;
        height: 50%;
    }
    .repeatView{
        display: flex;
        flex-wrap: nowrap;
        flex-grow: 1;
        align-items: center;
        width: 100%;
    }
    .circle
    {
        height: 1em;
        width: 1em;
        flex-basis: 1em;
        border-radius: 50%;
        border: 2px solid white;
        padding:0;
    }

    .progressBar{
        flex-grow: 1;
        background-color: var(--bgDark);
        width: 4em;
        height: 0.5em;
        border-radius: 20px;
        margin-right: 0.5em;
    }
    .progress{
        height: 100%;
        border-radius: 20px;
        background-color: rgb(38, 206, 236);
    }
    .btn{
        padding: 0;
        margin: 0;
        border-width: 3px;
        color: white;
        font-weight: bold;
    }
    .fail{background-color: rgb(167, 6, 6);}
    button.fail:hover{border-width: 0;background-color: rgb(203, 10, 10);}

    .pass{background-color: rgb(116, 226, 49);}
    button.pass:hover{border-width: 0;background-color: rgb(164, 250, 111);}
    
    .telemetry{
        margin: 0.5em 1.5em 1.5em 1.5em;
        font-family: monospace;
        background-color: var(--bgMedium);
        overflow-y: auto;
        scrollbar-width: none;
        max-height: 6.5em;
        white-space: pre-wrap;
    }
    
</style>