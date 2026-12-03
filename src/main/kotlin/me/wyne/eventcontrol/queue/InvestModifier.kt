package me.wyne.eventcontrol.queue

import com.google.inject.Singleton
import me.wyne.wutils.config.Config
import me.wyne.wutils.config.ConfigEntry

interface InvestModifier {
    val route: String
    fun multiplier(route: String): Double
}

@Singleton
class LocalInvestModifier : InvestModifier {

    @ConfigEntry(section = "invest")
    override var route: String = "voting"

    init {
        Config.global.registerConfigObject(this)
    }

    override fun multiplier(route: String): Double = 1.0
}
