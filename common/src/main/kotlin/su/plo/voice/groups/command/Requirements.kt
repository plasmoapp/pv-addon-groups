package su.plo.voice.groups.command

import su.plo.slib.api.command.brigadier.McBrigadierSource
import su.plo.slib.api.command.brigadier.McRequirements
import java.util.function.Predicate

fun addonPermission(permission: String): Predicate<McBrigadierSource> = McRequirements.permission("pv.addon.groups.$permission")
