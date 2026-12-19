<script lang="ts">
  import type { PluginConfig } from "ftc-panels"
  import { Title, Paragraph, Image } from "ftc-panels/docs"
  let {
    info,
  }: {
    info: PluginConfig
  } = $props()

  import jellyTestPanelsImg from "./jellyTestPanels.png"
</script>

<Title level={2}>Panels Interface for JellyTest</Title>
<Paragraph>
  JellyTest is an integration testing framework that helps you make sure that every subsystem is working as it should. See <a href="https://docs.jellyfishbbhs.com/jellytest/intro">documentation</a> for more information.
</Paragraph>
<Image src={jellyTestPanelsImg}/>
<Paragraph>
We tried our best to make an intuitive visual interface that allows for monitoring each test. There are several parts to it:

1. TestSet overview&mdash;name of the test set, how many tests in that set are finished, and the numbers of passes and fails
2. Individual Test
    - In Telemetry, `[[ ]]` indicates that this test is selected, meaning (if it accepts it), you can manually pass or fail it
3. Test Results (thus far)&mdash;if a test repeats multiple times, there will be multiple circles/PASS-FAILs
4. Individual test progress&mdash;you can manually set this progress bar in your test, for more verbose telemetry
5. Individual test telemetry
6. Controls for manually passing or failing a test
    - This option will only appear/work when a test is accepting manual approval
    - In Telemetry, you use the gamepad buttons X/A to pass the test and Triangle/Y to fail the test, when it is selected
</Paragraph>

