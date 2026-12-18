import { PluginManager, genericGitHubMavenVersionFetcher } from "ftc-panels"
import { config } from "../config"

export default class Manager extends PluginManager {
  STATE_KEY = "state"
  ACTIVE_TEST_SET_KEY = "activeTestSet"
  override onInit(): void {
    this.state.update(this.STATE_KEY, "notRunning")
    this.state.update(this.ACTIVE_TEST_SET_KEY, {
        name: "",
        amtDone: 0,
        total: 0,
        amtPassed: 0,
        amtFailed: 0,
        tests: [],
        isNewTestSet: false
    })
    this.socket.addMessageHandler("notRunning", (data) => {
      this.state.update(this.STATE_KEY, "notRunning")
    })

    this.socket.addMessageHandler("testsPacket", (data) =>{
      if(this.state.get(this.STATE_KEY)!="runningTests"){
        this.state.update(this.STATE_KEY, "runningTests")
      }
      this.state.update(this.ACTIVE_TEST_SET_KEY, data)
    })

    //TODO: display results

    /*this.socket.addMessageHandler("testsDone",  (data) =>{
      this.state.update(this.STATE_KEY, "displayingResultss")
    })*/
  }

  static async getNewVersion(): Promise<string> {
    return await genericGitHubMavenVersionFetcher("Jellyfish4654","jellyfish-maven","releases","com.jellyfishbbhs.jellytestplugin")//await getLazarPackageLatestVersion(config.id)
  }
}
