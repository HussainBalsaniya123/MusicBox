package com.music.bitchord.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.music.bitchord.data.stats.ListeningStats
import com.music.bitchord.data.stats.ReplayPeriod
import com.music.bitchord.data.stats.ReplaySummary
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val WrappedShape = RoundedCornerShape(22.dp)
private val TileShape = RoundedCornerShape(16.dp)
private val WrappedInk = Color.White
private val WrappedMuted = Color.White.copy(alpha = 0.68f)
private val TileFill = Color.White.copy(alpha = 0.08f)

/**
 * Galaxy Wrapped: the listener's year (or month, or lifetime) in numbers,
 * worked out from the same on-device listening log Replay reads, so every
 * figure is real playback time rather than an estimate.
 */
@Composable
internal fun GalaxyWrapped(modifier: Modifier = Modifier) {
    var period by rememberSaveable { mutableStateOf(ReplayPeriod.THIS_YEAR) }
    val summary by produceState<ReplaySummary?>(null, period) {
        value = runCatching { ListeningStats.summary(period) }.getOrNull()
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(WrappedShape)
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF2B1466), Color(0xFF5B1A7A), Color(0xFF0F1B4D)),
                    start = Offset.Zero,
                    end = Offset(1000f, 1600f),
                ),
            )
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = "Galaxy Wrapped",
            color = WrappedInk,
            fontSize = 24.sp,
            fontWeight = FontWeight.Black,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ReplayPeriod.entries.forEach { option ->
                val selected = option == period
                Text(
                    text = option.chip,
                    color = if (selected) Color.Black else WrappedInk,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (selected) Color.White else TileFill)
                        .clickable { period = option }
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                )
            }
        }
        val current = summary
        when {
            current == null -> WrappedNote("Crunching your listening…")
            current.isEmpty -> WrappedNote("Play some music and your stats will show up here.")
            else -> WrappedBody(current)
        }
    }
}

@Composable
private fun WrappedNote(text: String) {
    Text(text = text, color = WrappedMuted, style = MaterialTheme.typography.bodyMedium)
}

@Composable
private fun WrappedBody(s: ReplaySummary) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Column {
            Text(
                text = formatListened(s.totalMs),
                color = WrappedInk,
                fontSize = 40.sp,
                fontWeight = FontWeight.Black,
            )
            Text(
                text = "listened · ${"%,d".format(s.minutes)} minutes · ${s.label}",
                color = WrappedMuted,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("Plays", "%,d".format(s.totalPlays), Modifier.weight(1f))
            StatTile("Songs", "%,d".format(s.distinctSongs), Modifier.weight(1f))
            StatTile("Artists", "%,d".format(s.distinctArtists), Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("Albums", "%,d".format(s.distinctAlbums), Modifier.weight(1f))
            StatTile("Peak hour", s.peakHour?.let(::formatHour) ?: "—", Modifier.weight(1f))
            StatTile(
                "Top genre",
                s.genres.firstOrNull()?.title ?: "—",
                Modifier.weight(1f),
            )
        }
        s.busiestDay?.let { day ->
            StatTile(
                "Biggest day",
                "${formatDay(day)} · ${formatListened(s.busiestDayMs)}",
                Modifier.fillMaxWidth(),
            )
        }
        s.songs.firstOrNull()?.let { top ->
            Highlight(
                label = "Most played song",
                title = top.song.title,
                subtitle = "${top.song.artist} · ${top.plays} plays · ${formatListened(top.ms)}",
                art = top.song.thumbnailUrl,
            )
        }
        s.artists.firstOrNull()?.let { top ->
            Highlight(
                label = "Top artist",
                title = top.title,
                subtitle = "${top.plays} plays · ${formatListened(top.ms)}",
                art = top.artworkUrl,
                round = true,
            )
        }
        s.albums.firstOrNull()?.let { top ->
            Highlight(
                label = "Top album",
                title = top.title,
                subtitle = listOfNotNull(top.subtitle, "${top.plays} plays").joinToString(" · "),
                art = top.artworkUrl,
            )
        }
        if (s.songs.size > 1) {
            RankedList(
                heading = "Top songs",
                rows = s.songs.take(5).map { Triple(it.song.title, it.song.artist, "${it.plays} plays") },
            )
        }
        if (s.artists.size > 1) {
            RankedList(
                heading = "Top artists",
                rows = s.artists.take(5).map { Triple(it.title, formatListened(it.ms), "${it.plays} plays") },
            )
        }
    }
}

@Composable
private fun StatTile(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(TileShape)
            .background(TileFill)
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Text(text = label, color = WrappedMuted, style = MaterialTheme.typography.labelMedium)
        Text(
            text = value,
            color = WrappedInk,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun Highlight(label: String, title: String, subtitle: String, art: String?, round: Boolean = false) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(TileShape)
            .background(TileFill)
            .padding(10.dp),
    ) {
        Box(
            Modifier
                .size(56.dp)
                .clip(if (round) CircleShape else RoundedCornerShape(10.dp))
                .background(Color.White.copy(alpha = 0.12f)),
        ) {
            if (art != null) {
                AsyncImage(
                    model = art,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(56.dp),
                )
            }
        }
        Column(Modifier.padding(start = 12.dp).weight(1f)) {
            Text(text = label, color = WrappedMuted, style = MaterialTheme.typography.labelMedium)
            Text(
                text = title,
                color = WrappedInk,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subtitle,
                color = WrappedMuted,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun RankedList(heading: String, rows: List<Triple<String, String, String>>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(TileShape)
            .background(TileFill)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(text = heading, color = WrappedInk, fontWeight = FontWeight.Bold)
        rows.forEachIndexed { index, (title, sub, trailing) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${index + 1}",
                    color = WrappedMuted,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.width(24.dp),
                )
                Column(Modifier.weight(1f)) {
                    Text(text = title, color = WrappedInk, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        text = sub,
                        color = WrappedMuted,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Text(text = trailing, color = WrappedMuted, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

private fun formatListened(ms: Long): String {
    val totalMinutes = ms / 60_000
    val hours = totalMinutes / 60
    val minutes = totalMinutes % 60
    return when {
        hours > 0 -> "${hours}h ${minutes}m"
        totalMinutes > 0 -> "${minutes}m"
        else -> "${ms / 1000}s"
    }
}

private fun formatHour(hour: Int): String = when {
    hour == 0 -> "12 AM"
    hour < 12 -> "$hour AM"
    hour == 12 -> "12 PM"
    else -> "${hour - 12} PM"
}

private fun formatDay(day: String): String = runCatching {
    LocalDate.parse(day).format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault()))
}.getOrDefault(day)
