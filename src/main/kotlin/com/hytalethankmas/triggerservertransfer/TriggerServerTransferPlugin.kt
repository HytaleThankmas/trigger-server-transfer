package com.hytalethankmas.triggerservertransfer

import com.hypixel.hytale.builtin.triggervolumes.TriggerVolumesPlugin
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit
import java.util.logging.Level


class TriggerServerTransferPlugin(init: JavaPluginInit) : JavaPlugin(init) {

    override fun setup() {
        TriggerVolumesPlugin.get()
            .registerEffectType(
                TransferServerEffect.TYPE_ID,
                TransferServerEffect::class.java,
                TransferServerEffect.CODEC,
            )
        logger.at(Level.INFO).log("Registered TriggerVolume effect type '%s'", TransferServerEffect.TYPE_ID)
    }
}
