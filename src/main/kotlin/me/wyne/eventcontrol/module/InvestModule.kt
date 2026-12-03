package me.wyne.eventcontrol.module

import com.google.inject.AbstractModule
import me.wyne.eventcontrol.EventControl
import me.wyne.eventcontrol.queue.InvestModifier
import me.wyne.eventcontrol.queue.LocalInvestModifier

object InvestModule : AbstractModule() {
    override fun configure() {
        try {
            Class.forName("org.bigcraft.invest.api.InvestApi")
            install(InvestApiModule)
        } catch (_: ClassNotFoundException) {
            EventControl.logger.info("Invest not found, interval multiplier disabled")
            bind(InvestModifier::class.java).to(LocalInvestModifier::class.java)
        }
    }
}
