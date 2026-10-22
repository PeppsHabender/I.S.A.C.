package org.inquest.discord.isac.embed

import discord4j.core.event.domain.interaction.ChatInputInteractionEvent
import org.inquest.discord.support.CustomColors
import org.inquest.discord.support.withEmbed
import org.inquest.discord.support.withFile
import org.inquest.shared.reactor.errorLog
import org.slf4j.Logger
import reactor.core.publisher.Mono

/**
 * Contains all embeds related to error handling. Usually includes the stacktrace as an attachment
 */
object ErrorEmbeds {
    const val NO_LOGS_EXC_MSG = "**Are you sure there even was any dps to analyze? Because I.S.A.C. could not " +
        "extract any logs from your input!**\nDid you include 'https' in your dps.report links?"
    const val FETCHING_EXC_MSG = "**I.S.A.C. could not download one of your dps.report logs.**"
    const val PARSING_EXC_MSG = "**I.S.A.C. could not read the data in one of your dps.report logs.**"
    const val ANALYZE_EXC_MSG = "**Oups.. Looks like your dps might have been too low, I.S.A.C. failed to analyze your logs!**" +
        "\nMaybe this could help..."
    const val ANALYZE_WM_EXC_MSG = "**Oups.. Looks like wingman isnt too nice to us!**\nMaybe this could help..."
    const val ANALYZE_BOONS_EXC_MSG = "**Failed to analyze your boons...**"
    const val CHANNEL_CONFIG_EXC_MSG = "**I.S.A.C. failed to update/view channel configuration!**"
    const val MEMORIZE_EXC_MSG = "**I.S.A.C. failed to memorize account name!**\nGw2 api might be unavailable..."

    /**
     * Raises an exception on this interaction, by creating an error embed.
     */
    fun <T> ChatInputInteractionEvent.raiseException(
        logger: Logger,
        message: String,
        exc: Throwable? = null,
        withStackTrace: Boolean = false,
    ): Mono<T> {
        val editMono = editReply().withEmbed(message, color = CustomColors.RED_COLOR)

        return if (withStackTrace && exc != null) {
            editMono.withFile("stacktrace.log", exc.stackTraceToString())
        } else {
            editMono
        }.errorLog(logger, message, exc).then(Mono.empty())
    }
}
