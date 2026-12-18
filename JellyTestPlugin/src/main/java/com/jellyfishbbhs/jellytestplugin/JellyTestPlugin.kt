package com.jellyfishbbhs.jellytestplugin
import android.content.Context
import com.bylazar.panels.plugins.BasePluginConfig
import com.bylazar.panels.plugins.Plugin
import com.bylazar.panels.Panels
import com.bylazar.panels.server.Socket
import com.qualcomm.ftccommon.FtcEventLoop
import com.qualcomm.robotcore.eventloop.opmode.OpMode
import com.qualcomm.robotcore.eventloop.opmode.OpModeManagerImpl

open class JellyTestPluginConfig : BasePluginConfig() {}

object Plugin : Plugin<BasePluginConfig>(JellyTestPluginConfig()){
    val manager = JellyTestPluginManagerImpl({ testInfo -> send("testsPacket", testInfo) })

    override fun onNewClient(client: Socket.ClientSocket) {
        sendClient(client, "notRunning", "")
    }

    override fun onMessage(client: Socket.ClientSocket, type: String, data: Any?) {
        log("Got message of type $type with data $data")
        if(data !is java.lang.Double){return;}
        when (type) {
            "passTest" -> {
                manager.serverUpdates.put(data.toInt(), true)
            }
            "failTest" -> {
                manager.serverUpdates.put(data.toInt(), false)
            }
        }
    }

    override fun onRegister(
        panelsInstance: Panels, context: Context
    ) {

    }

    override fun onAttachEventLoop(eventLoop: FtcEventLoop) {
    }

    override fun onOpModeManager(o: OpModeManagerImpl) {
    }

    override fun onOpModePreInit(opMode: OpMode) {

    }

    override fun onOpModePreStart(opMode: OpMode) {

    }

    override fun onOpModePostStop(opMode: OpMode) {
        send("notRunning","")
    }


    override fun onEnablePanels() {
    }

    override fun onDisablePanels() {
    }
}