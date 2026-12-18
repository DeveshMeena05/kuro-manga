package eu.kanade.tachiyomi.util.lang

import android.content.Context
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toInstant
import kotlinx.datetime.toJavaLocalDate
import kotlinx.datetime.toJavaLocalDateTime
import kotlinx.datetime.toLocalDateTime
import tachiyomi.core.common.i18n.pluralStringResource
import tachiyomi.core.common.i18n.stringResource
import tachiyomi.i18n.MR
import java.time.format.DateTimeFormatter
import kotlin.math.absoluteValue
import kotlin.time.Clock
import kotlin.time.Instant

fun LocalDateTime.toDateTimestampString(dateTimeFormatter: DateTimeFormatter): String {
    val javaLocalDateTime = this.toJavaLocalDateTime()
    return dateTimeFormatter.format(javaLocalDateTime)
}

fun Instant.toTimestampString(timeFormatter: DateTimeFormatter): String =
    timeFormatter.format(toLocalDateTime(TimeZone.currentSystemDefault()).toJavaLocalDateTime())

fun Long.convertEpochMillisZone(
    from: TimeZone,
    to: TimeZone,
): Long =
    Instant
        .fromEpochMilliseconds(this)
        .toLocalDateTime(from)
        .toInstant(to)
        .toEpochMilliseconds()

fun Long.toLocalDate(): LocalDate = Instant.fromEpochMilliseconds(this).toLocalDate()

fun Instant.toLocalDate(): LocalDate = toLocalDateTime(TimeZone.currentSystemDefault()).date

fun Instant.toJavaLocalDate(): java.time.LocalDate = this.toLocalDate().toJavaLocalDate()

fun LocalDate.toRelativeString(
    context: Context,
    relative: Boolean = true,
    dateFormat: DateTimeFormatter,
): String {
    if (!relative) {
        return dateFormat.format(this.toJavaLocalDate())
    }
    val today =
        Clock.System
            .now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date
    val difference = this.daysUntil(today)
    return when {
        difference < -7 -> {
            dateFormat.format(this.toJavaLocalDate())
        }

        difference < 0 -> {
            context.pluralStringResource(
                MR.plurals.upcoming_relative_time,
                difference.absoluteValue,
                difference.absoluteValue,
            )
        }

        difference < 1 -> {
            context.stringResource(MR.strings.relative_time_today)
        }

        difference < 7 -> {
            context.pluralStringResource(
                MR.plurals.relative_time,
                difference,
                difference,
            )
        }

        else -> {
            dateFormat.format(this.toJavaLocalDate())
        }
    }
}
