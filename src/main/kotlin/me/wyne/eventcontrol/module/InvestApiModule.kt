package me.wyne.eventcontrol.module

import com.google.inject.AbstractModule
import me.wyne.eventcontrol.queue.InvestModifier
import me.wyne.eventcontrol.queue.LiveInvestModifier

internal object InvestApiModule : AbstractModule() {
    override fun configure() {
        bind(InvestModifier::class.java).to(LiveInvestModifier::class.java)
    }
}
