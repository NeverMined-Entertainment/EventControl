package me.wyne.eventcontrol.queue

import com.google.inject.Inject
import com.google.inject.Provider
import com.google.inject.Singleton
import me.wyne.eventcontrol.EventControl
import me.wyne.wutils.config.Config
import me.wyne.wutils.config.ConfigEntry
import org.bigcraft.invest.api.InvestApi
import org.bigcraft.invest.api.event.RouteLevelChangeEvent
import org.bukkit.Bukkit
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener

@Singleton
class LiveInvestModifier @Inject constructor(
    plugin: EventControl,
    private val queues: Provider<QueueService>
) : InvestModifier, Listener {

    @ConfigEntry(section = "invest")
    override var route: String = "voting"

    init {
        Config.global.registerConfigObject(this)
        Bukkit.getPluginManager().registerEvents(this, plugin)
    }

    override fun multiplier(route: String): Double {
        if (route.isBlank()) return 1.0
        val provider = InvestApi.getProvider() ?: return 1.0
        return provider.getModifier(route, 1.0).coerceAtLeast(0.0)
    }

    @EventHandler
    private fun onRouteLevelChange(event: RouteLevelChangeEvent) {
        queues.get().onRouteChanged(event.route.key())
    }
}
