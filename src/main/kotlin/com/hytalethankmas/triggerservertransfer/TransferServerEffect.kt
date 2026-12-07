package com.hytalethankmas.triggerservertransfer

import com.hypixel.hytale.builtin.triggervolumes.effect.TriggerContext
import com.hypixel.hytale.builtin.triggervolumes.effect.TriggerEffect
import com.hypixel.hytale.codec.Codec
import com.hypixel.hytale.codec.KeyedCodec
import com.hypixel.hytale.codec.builder.BuilderCodec
import com.hypixel.hytale.logger.HytaleLogger
import com.hypixel.hytale.server.core.universe.PlayerRef
import java.util.logging.Level


class TransferServerEffect : TriggerEffect() {

    var address: String? = ""

    override fun execute(context: TriggerContext) {
        val entityRef = context.entityRef ?: return
        if (!entityRef.isValid) return

        val store = context.store
        val playerRef = store.getComponent(entityRef, PlayerRef.getComponentType()) ?: return

        val target = parseServerAddress(address)
        if (target == null) {
            LOGGER.at(Level.WARNING).log(
                "Skipping server transfer for %s: invalid server address '%s'",
                playerRef.username,
                address ?: "",
            )
            return
        }

        playerRef.referToServer(target.host, target.port)
    }

    companion object {
        const val TYPE_ID = "TransferServer"

        private val LOGGER = HytaleLogger.forEnclosingClass()

        @JvmField
        val CODEC: BuilderCodec<TransferServerEffect> =
            BuilderCodec.builder(TransferServerEffect::class.java, ::TransferServerEffect, BASE_CODEC)
                .append(
                    KeyedCodec("Address", Codec.STRING),
                    { effect, value -> effect.address = value },
                    { effect -> effect.address },
                )
                .add()
                .build()
    }
}
