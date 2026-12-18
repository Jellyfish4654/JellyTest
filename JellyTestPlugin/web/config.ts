import type { PluginConfig } from "ftc-panels"

export const config: PluginConfig = {
  id: "com.jellyfishbbhs.jellytestplugin",
  name: "Jelly Test",
  letterName: "JT",
  description: "Jelly Test UI for JellyTest integration testing",
  websiteURL: "",
  mavenURL: "",
  packageString: "com.jellyfishbbhs:jellytestplugin:<VERSION>",
  version: "0.0.1",
  pluginsCoreVersion: "1.1.44",
  author: "Team 4654 Jellyfish",
  manager: "src/manager.ts",
  components: [
    {
      type: "widget",
      id: "Jelly Test",
      filepath: "src/widgets/JellyTestWidget.svelte",
    },
    {
      type: "docs",
      id: "Homepage",
      filepath: "src/docs/Homepage.svelte",
    },
  ],
  templates: [],
  includedPluginsIDs: [],
  changelog: [
    {
      version: "0.0.1",
      release_date: "24.11.2026",
      changes: [
        {
          type: "other",
          description: "First release",
          upgrading: "",
        },
      ],
    },
  ],
}
