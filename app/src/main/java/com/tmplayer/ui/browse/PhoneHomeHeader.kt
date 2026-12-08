package com.tmplayer.ui.browse

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.CompositionLocalProvider
import com.tmplayer.R
import com.tmplayer.ui.components.BrandLayout
import com.tmplayer.ui.components.BrandLockup
import com.tmplayer.ui.components.BrandSize
import com.tmplayer.ui.components.LocalBrandFamily
import com.tmplayer.ui.icons.TmIcons
import com.tmplayer.ui.theme.Tone

/** The bar's height under the status bar. */
internal val HEADER_HEIGHT = 56.dp

/**
 * The wordmark the header is set in: the app's own font, as the launcher's mark is drawn in it.
 * Null outside this bar, which is the only place that carries it.
 */
@Composable
private fun BrandFont(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalBrandFamily provides FontFamily(
            Font(
                R.font.space_grotesk,
                weight = FontWeight.Bold,
                variationSettings = FontVariation.Settings(FontVariation.weight(700)),
            ),
        ),
    ) { content() }
}

/**
 * A phone's Home header: the menu at the start, the wordmark beside it, search and the bell at the
 * end, and the room the account's picture takes past them. It stays put while the page scrolls.
 */
@Composable
internal fun PhoneHomeHeader(
    onMenu: () -> Unit,
    onSearch: () -> Unit,
    onBell: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth().background(Tone.background).statusBarsPadding()) {
        Row(
            Modifier.fillMaxWidth().height(HEADER_HEIGHT).padding(start = 4.dp, end = ACCOUNT_ROOM - 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            HeaderGlyph(TmIcons.Menu, onMenu)
            BrandFont {
                BrandLockup(
                    Modifier.padding(start = 4.dp),
                    size = BrandSize(0.dp, 22.sp, 0.dp),
                    layout = BrandLayout.Row,
                    color = Tone.text,
                    badge = false,
                    // The bar's wordmark is the word alone: the mark is the launcher's.
                    mark = {},
                )
            }
            androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))
            HeaderGlyph(TmIcons.Search, onSearch)
            HeaderGlyph(TmIcons.Bell, onBell)
        }
    }
}

/** One 48 dp round target of the bar, its glyph 24 dp in the text's colour. */
@Composable
private fun HeaderGlyph(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    androidx.compose.foundation.layout.Box(
        Modifier
            .size(48.dp)
            .clip(CircleShape)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, tint = Tone.text, modifier = Modifier.size(24.dp))
    }
}

/** The wordmark alone at the top of a phone's Home, in the colours for art over the carousel. */
@Composable
internal fun PhoneHomeBrand(modifier: Modifier, onArt: Boolean, fade: () -> Float = { 1f }) {
    CompositionLocalProvider(
        LocalBrandFamily provides FontFamily(
            Font(
                R.font.space_grotesk,
                weight = FontWeight.Bold,
                variationSettings = FontVariation.Settings(FontVariation.weight(700)),
            ),
        ),
    ) {
        BrandLockup(
            modifier.graphicsLayer { alpha = fade() },
            layout = BrandLayout.Row,
            color = if (onArt) Tone.onArt else Tone.text,
            // Home's header is the word alone: the mark would only repeat the dot.
            mark = {},
        )
    }
}
