package com.rvc.droid.ui.simple

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rvc.droid.ui.components.RvcButton
import com.rvc.droid.ui.components.RvcCard
import com.rvc.droid.ui.components.RvcEmptyState
import com.rvc.droid.ui.components.RvcPill
import com.rvc.droid.ui.components.formatDurationShort
import com.rvc.droid.ui.project.MixerTrackState
import com.rvc.droid.ui.project.RecordingClip
import com.rvc.droid.ui.theme.RVCColors
import com.rvc.droid.ui.theme.RvcRadius
import com.rvc.droid.ui.theme.RvcTypography
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class HomeTool(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Color,
    val onClick: () -> Unit,
)

/**
 * Home in stile editor audio moderno: griglia di strumenti sempre visibile,
 * stato della conversione sul PC e take recenti pronti da riaprire.
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    recordings: List<RecordingClip>,
    tracks: List<MixerTrackState>,
    dropboxConnected: Boolean,
    remoteProgress: Float,
    remoteProgressText: String,
    onOpenRecord: () -> Unit,
    onOpenTracks: () -> Unit,
    onOpenVoice: () -> Unit,
    onOpenCloud: () -> Unit,
    onOpenStudio: () -> Unit,
    onOpenMixer: () -> Unit,
    onOpenVideo: () -> Unit,
    onOpenGobbo: () -> Unit,
    onOpenClip: (RecordingClip) -> Unit,
) {
    val recent = recordings.sortedByDescending { it.createdAt }.take(6)
    val dateFormat = remember { SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()) }
    val tools = listOf(
        HomeTool("Registra", "Nuovo take vocale", Icons.Filled.Mic, RVCColors.accent, onOpenRecord),
        HomeTool("Tracce", "Multitrack e regioni", Icons.Filled.GraphicEq, RVCColors.accent, onOpenTracks),
        HomeTool("Voce RVC", "Converti sul PC", Icons.Filled.Tune, RVCColors.accent, onOpenVoice),
        HomeTool("Studio", "Timeline e montaggio", Icons.Filled.PlayArrow, RVCColors.accent, onOpenStudio),
        HomeTool("Mixer", "Volumi e mastering", Icons.Filled.VolumeUp, RVCColors.accent, onOpenMixer),
        HomeTool("Cloud", "Dropbox e sincronizza", Icons.Filled.Cloud, RVCColors.accent2, onOpenCloud),
        HomeTool("Video", "Riferimento doppiaggio", Icons.Filled.Movie, RVCColors.accent, onOpenVideo),
        HomeTool("Gobbo", "Teleprompter", Icons.Filled.Article, RVCColors.accent, onOpenGobbo),
    )

    LazyVerticalGrid(
        columns = GridCells.Adaptive(148.dp),
        modifier = modifier
            .fillMaxSize()
            .background(RVCColors.bg),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(Modifier.padding(top = 2.dp, bottom = 2.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "STUDIO VOCALE",
                            style = RvcTypography.labelSmall,
                            color = RVCColors.accentStrong,
                            letterSpacing = 1.5.sp,
                        )
                        Text(
                            "Cosa vuoi fare?",
                            style = RvcTypography.headlineMedium,
                            color = RVCColors.text,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    RvcPill(
                        if (dropboxConnected) "PC COLLEGATO" else "PC OFFLINE",
                        if (dropboxConnected) RVCColors.success else RVCColors.textMute,
                    )
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    "${tracks.size} tracce · ${recordings.size} take · conversione RVC sul PC",
                    style = RvcTypography.bodySmall,
                    color = RVCColors.textMute,
                )
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                "STRUMENTI",
                style = RvcTypography.labelSmall,
                color = RVCColors.textMute,
                letterSpacing = 1.4.sp,
                modifier = Modifier.padding(top = 2.dp),
            )
        }

        items(tools, key = { it.title }) { tool ->
            HomeToolTile(tool)
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            RvcCard(
                title = "Conversione PC",
                subtitle = "Dropbox · AudioIn → AudioOut",
                accent = if (dropboxConnected) RVCColors.accent2 else RVCColors.warning,
            ) {
                if (remoteProgress in 0f..1f) {
                    LinearProgressIndicator(
                        progress = { remoteProgress.coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth(),
                        color = RVCColors.accent2,
                    )
                    if (remoteProgressText.isNotBlank()) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            remoteProgressText,
                            style = RvcTypography.bodySmall,
                            color = RVCColors.accentStrong,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                } else {
                    Text(
                        if (dropboxConnected) {
                            "La clip scelta parte da AudioIn, il PC la converte e il risultato rientra da AudioOut dritto nella timeline."
                        } else {
                            "Collega Dropbox una volta sola: da lì passano clip, parametri e file convertiti."
                        },
                        style = RvcTypography.bodySmall,
                        color = RVCColors.textDim,
                    )
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RvcButton(
                        "APRI VOCE",
                        onOpenVoice,
                        icon = Icons.Filled.Tune,
                        primary = true,
                        modifier = Modifier.weight(1f),
                    )
                    RvcButton(
                        "CLOUD",
                        onOpenCloud,
                        icon = Icons.Filled.Cloud,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                "FILE RECENTI",
                style = RvcTypography.labelSmall,
                color = RVCColors.textMute,
                letterSpacing = 1.4.sp,
                modifier = Modifier.padding(top = 4.dp),
            )
        }

        if (recent.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Card(
                    shape = RoundedCornerShape(RvcRadius.md),
                    colors = CardDefaults.cardColors(containerColor = RVCColors.surface),
                    border = BorderStroke(1.dp, RVCColors.border),
                ) {
                    RvcEmptyState(
                        icon = Icons.Filled.MusicNote,
                        title = "Nessun take",
                        text = "Registra la prima voce: la trovi qui pronta per il montaggio.",
                        actionLabel = "REGISTRA",
                        onAction = onOpenRecord,
                    )
                }
            }
        } else {
            items(recent, key = { it.id }) { clip ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenClip(clip) },
                    shape = RoundedCornerShape(RvcRadius.md),
                    colors = CardDefaults.cardColors(containerColor = RVCColors.surface),
                    border = BorderStroke(1.dp, RVCColors.border),
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(RvcRadius.sm))
                                .background(RVCColors.accentSoft),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                Icons.Filled.MusicNote,
                                contentDescription = null,
                                tint = RVCColors.accentStrong,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                clip.name,
                                style = RvcTypography.bodyMedium,
                                color = RVCColors.text,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                "${formatDurationShort(clip.durationMs)} · ${dateFormat.format(Date(clip.createdAt))}",
                                style = RvcTypography.labelSmall,
                                color = RVCColors.textMute,
                            )
                        }
                        Icon(
                            Icons.Filled.ChevronRight,
                            contentDescription = null,
                            tint = RVCColors.textMute,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun HomeToolTile(tool: HomeTool) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 118.dp)
            .clickable { tool.onClick() },
        shape = RoundedCornerShape(RvcRadius.md),
        colors = CardDefaults.cardColors(containerColor = RVCColors.surface2),
        border = BorderStroke(1.dp, RVCColors.border),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 13.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(tool.tint),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    tool.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(25.dp),
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                tool.title,
                style = RvcTypography.titleMedium,
                color = RVCColors.text,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                tool.subtitle,
                style = RvcTypography.bodySmall,
                color = RVCColors.textMute,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
