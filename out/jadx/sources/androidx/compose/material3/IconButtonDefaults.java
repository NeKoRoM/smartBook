package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilledIconButtonTokens;
import androidx.compose.material3.tokens.FilledTonalIconButtonTokens;
import androidx.compose.material3.tokens.IconButtonTokens;
import androidx.compose.material3.tokens.OutlinedIconButtonTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0006J\u001e\u0010\u0016\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u001e\u0010\u0018\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0010J!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001f\u0010 R\u0011\u0010$\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010&\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0018\u0010)\u001a\u00020\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u00020\f*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0018\u0010.\u001a\u00020\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010(R\u0018\u00100\u001a\u00020\f*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, m150671d2 = {"Landroidx/compose/material3/IconButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/IconButtonColors;", "o", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "Landroidx/compose/material3/ColorScheme;", "Landroidx/compose/ui/graphics/Color;", "localContentColor", "a", "(Landroidx/compose/material3/ColorScheme;J)Landroidx/compose/material3/IconButtonColors;", "Landroidx/compose/material3/IconToggleButtonColors;", TtmlNode.TAG_P, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;J)Landroidx/compose/material3/IconToggleButtonColors;", "e", "f", "g", "h", "r", "c", "t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "enabled", "checked", "Landroidx/compose/foundation/BorderStroke;", "s", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", CampaignEx.JSON_KEY_AD_Q, "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "Landroidx/compose/ui/graphics/Shape;", "m", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "filledShape", C13832nb.f102296q, "outlinedShape", "i", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/IconButtonColors;", "defaultFilledIconButtonColors", "j", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/IconToggleButtonColors;", "defaultFilledIconToggleButtonColors", CampaignEx.JSON_KEY_AD_K, "defaultFilledTonalIconButtonColors", "l", "defaultFilledTonalIconToggleButtonColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final IconButtonDefaults f18164a = new IconButtonDefaults();

    private IconButtonDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final IconButtonColors m11840a(ColorScheme colorScheme, long j3) {
        IconButtonColors defaultIconButtonColorsCached = colorScheme.getDefaultIconButtonColorsCached();
        if (defaultIconButtonColorsCached != null) {
            return defaultIconButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        IconButtonColors iconButtonColors = new IconButtonColors(companion.m17841e(), j3, companion.m17841e(), Color.m17826l(j3, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11161Q0(iconButtonColors);
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: b */
    public final IconToggleButtonColors m11841b(ColorScheme colorScheme, long j3) {
        IconToggleButtonColors defaultIconToggleButtonColorsCached = colorScheme.getDefaultIconToggleButtonColorsCached();
        if (defaultIconToggleButtonColorsCached != null) {
            return defaultIconToggleButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(companion.m17841e(), j3, companion.m17841e(), Color.m17826l(j3, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), companion.m17841e(), ColorSchemeKt.m11249e(colorScheme, IconButtonTokens.f23435a.m14309b()), null);
        colorScheme.m11163R0(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: c */
    public final IconButtonColors m11842c(ColorScheme colorScheme, long j3) {
        IconButtonColors defaultOutlinedIconButtonColorsCached = colorScheme.getDefaultOutlinedIconButtonColorsCached();
        if (defaultOutlinedIconButtonColorsCached != null) {
            return defaultOutlinedIconButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        IconButtonColors iconButtonColors = new IconButtonColors(companion.m17841e(), j3, companion.m17841e(), Color.m17826l(j3, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11182a1(iconButtonColors);
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: d */
    public final IconToggleButtonColors m11843d(ColorScheme colorScheme, long j3) {
        IconToggleButtonColors defaultIconToggleButtonColorsCached = colorScheme.getDefaultIconToggleButtonColorsCached();
        if (defaultIconToggleButtonColorsCached != null) {
            return defaultIconToggleButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        long jM17841e2 = companion.m17841e();
        long jM17826l = Color.m17826l(j3, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.f23777a;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jM17841e, j3, jM17841e2, jM17826l, ColorSchemeKt.m11249e(colorScheme, outlinedIconButtonTokens.m14417c()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, outlinedIconButtonTokens.m14417c())), null);
        colorScheme.m11185b1(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: e */
    public final IconButtonColors m11844e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1857395287, i3, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButton.kt:719)");
        }
        IconButtonColors iconButtonColorsM11848i = m11848i(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iconButtonColorsM11848i;
    }

    /* JADX INFO: renamed from: f */
    public final IconToggleButtonColors m11845f(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1554706367, i3, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButton.kt:766)");
        }
        IconToggleButtonColors iconToggleButtonColorsM11849j = m11849j(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iconToggleButtonColorsM11849j;
    }

    /* JADX INFO: renamed from: g */
    public final IconButtonColors m11846g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1099140437, i3, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButton.kt:830)");
        }
        IconButtonColors iconButtonColorsM11850k = m11850k(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iconButtonColorsM11850k;
    }

    /* JADX INFO: renamed from: h */
    public final IconToggleButtonColors m11847h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(434219587, i3, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButton.kt:878)");
        }
        IconToggleButtonColors iconToggleButtonColorsM11851l = m11851l(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iconToggleButtonColorsM11851l;
    }

    /* JADX INFO: renamed from: i */
    public final IconButtonColors m11848i(ColorScheme colorScheme) {
        IconButtonColors defaultFilledIconButtonColorsCached = colorScheme.getDefaultFilledIconButtonColorsCached();
        if (defaultFilledIconButtonColorsCached != null) {
            return defaultFilledIconButtonColorsCached;
        }
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.f23228a;
        IconButtonColors iconButtonColors = new IconButtonColors(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14207a()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14207a())), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14212f()), filledIconButtonTokens.m14213g(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14211e()), filledIconButtonTokens.m14214h(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11149K0(iconButtonColors);
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: j */
    public final IconToggleButtonColors m11849j(ColorScheme colorScheme) {
        IconToggleButtonColors defaultFilledIconToggleButtonColorsCached = colorScheme.getDefaultFilledIconToggleButtonColorsCached();
        if (defaultFilledIconToggleButtonColorsCached != null) {
            return defaultFilledIconToggleButtonColorsCached;
        }
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.f23228a;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14217k()), ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14216j()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14212f()), filledIconButtonTokens.m14213g(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14211e()), filledIconButtonTokens.m14214h(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14215i()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledIconButtonTokens.m14215i())), null);
        colorScheme.m11151L0(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: k */
    public final IconButtonColors m11850k(ColorScheme colorScheme) {
        IconButtonColors defaultFilledTonalIconButtonColorsCached = colorScheme.getDefaultFilledTonalIconButtonColorsCached();
        if (defaultFilledTonalIconButtonColorsCached != null) {
            return defaultFilledTonalIconButtonColorsCached;
        }
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.f23342a;
        IconButtonColors iconButtonColors = new IconButtonColors(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14264a()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14264a())), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14268e()), filledTonalIconButtonTokens.m14269f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14267d()), filledTonalIconButtonTokens.m14270g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11155N0(iconButtonColors);
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: l */
    public final IconToggleButtonColors m11851l(ColorScheme colorScheme) {
        IconToggleButtonColors defaultFilledTonalIconToggleButtonColorsCached = colorScheme.getDefaultFilledTonalIconToggleButtonColorsCached();
        if (defaultFilledTonalIconToggleButtonColorsCached != null) {
            return defaultFilledTonalIconToggleButtonColorsCached;
        }
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.f23342a;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14273j()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14273j())), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14268e()), filledTonalIconButtonTokens.m14269f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14267d()), filledTonalIconButtonTokens.m14270g(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14271h()), ColorSchemeKt.m11249e(colorScheme, filledTonalIconButtonTokens.m14272i()), null);
        colorScheme.m11157O0(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: m */
    public final Shape m11852m(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1265841879, i3, -1, "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButton.kt:584)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(FilledIconButtonTokens.f23228a.m14209c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: n */
    public final Shape m11853n(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1327125527, i3, -1, "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButton.kt:588)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(OutlinedIconButtonTokens.f23777a.m14415a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: o */
    public final IconButtonColors m11854o(Composer composer, int i3) {
        composer.mo14936q(-1519621781);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1519621781, i3, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButton.kt:592)");
        }
        long value = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
        IconButtonColors iconButtonColorsM11840a = m11840a(MaterialTheme.f18408a.m12007a(composer, 6), value);
        if (Color.m17828n(iconButtonColorsM11840a.getContentColor(), value)) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return iconButtonColorsM11840a;
        }
        IconButtonColors iconButtonColorsM11838c = iconButtonColorsM11840a.m11838c((5 & 1) != 0 ? iconButtonColorsM11840a.containerColor : 0L, (5 & 2) != 0 ? iconButtonColorsM11840a.contentColor : value, (5 & 4) != 0 ? iconButtonColorsM11840a.disabledContainerColor : 0L, (5 & 8) != 0 ? iconButtonColorsM11840a.disabledContentColor : Color.m17826l(value, 0.38f, 0.0f, 0.0f, 0.0f, 14, null));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iconButtonColorsM11838c;
    }

    /* JADX INFO: renamed from: p */
    public final IconToggleButtonColors m11855p(Composer composer, int i3) {
        composer.mo14936q(-589987581);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-589987581, i3, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButton.kt:650)");
        }
        long value = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
        IconToggleButtonColors iconToggleButtonColorsM11841b = m11841b(MaterialTheme.f18408a.m12007a(composer, 6), value);
        if (Color.m17828n(iconToggleButtonColorsM11841b.getContentColor(), value)) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return iconToggleButtonColorsM11841b;
        }
        IconToggleButtonColors iconToggleButtonColorsM11907c = iconToggleButtonColorsM11841b.m11907c((53 & 1) != 0 ? iconToggleButtonColorsM11841b.containerColor : 0L, (53 & 2) != 0 ? iconToggleButtonColorsM11841b.contentColor : value, (53 & 4) != 0 ? iconToggleButtonColorsM11841b.disabledContainerColor : 0L, (53 & 8) != 0 ? iconToggleButtonColorsM11841b.disabledContentColor : Color.m17826l(value, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), (53 & 16) != 0 ? iconToggleButtonColorsM11841b.checkedContainerColor : 0L, (53 & 32) != 0 ? iconToggleButtonColorsM11841b.checkedContentColor : 0L);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iconToggleButtonColorsM11907c;
    }

    /* JADX INFO: renamed from: q */
    public final BorderStroke m11856q(boolean z2, Composer composer, int i3) {
        long jM17826l;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-511461558, i3, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButton.kt:1091)");
        }
        if (z2) {
            composer.mo14936q(1186104514);
            jM17826l = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
            composer.mo14933n();
        } else {
            composer.mo14936q(1186170420);
            jM17826l = Color.m17826l(((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            composer.mo14933n();
        }
        boolean zMo14941v = composer.mo14941v(jM17826l);
        Object objMo14909L = composer.mo14909L();
        if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = BorderStrokeKt.m3936a(OutlinedIconButtonTokens.f23777a.m14418d(), jM17826l);
            composer.mo14902E(objMo14909L);
        }
        BorderStroke borderStroke = (BorderStroke) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStroke;
    }

    /* JADX INFO: renamed from: r */
    public final IconButtonColors m11857r(Composer composer, int i3) {
        composer.mo14936q(389287465);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(389287465, i3, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButton.kt:938)");
        }
        IconButtonColors iconButtonColorsM11842c = m11842c(MaterialTheme.f18408a.m12007a(composer, 6), ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue());
        long value = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
        if (Color.m17828n(iconButtonColorsM11842c.getContentColor(), value)) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return iconButtonColorsM11842c;
        }
        IconButtonColors iconButtonColorsM11838c = iconButtonColorsM11842c.m11838c((5 & 1) != 0 ? iconButtonColorsM11842c.containerColor : 0L, (5 & 2) != 0 ? iconButtonColorsM11842c.contentColor : value, (5 & 4) != 0 ? iconButtonColorsM11842c.disabledContainerColor : 0L, (5 & 8) != 0 ? iconButtonColorsM11842c.disabledContentColor : Color.m17826l(value, 0.38f, 0.0f, 0.0f, 0.0f, 14, null));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iconButtonColorsM11838c;
    }

    /* JADX INFO: renamed from: s */
    public final BorderStroke m11858s(boolean z2, boolean z3, Composer composer, int i3) {
        composer.mo14936q(1244729690);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1244729690, i3, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButton.kt:1078)");
        }
        if (z3) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return null;
        }
        BorderStroke borderStrokeM11856q = m11856q(z2, composer, (i3 & 14) | ((i3 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return borderStrokeM11856q;
    }

    /* JADX INFO: renamed from: t */
    public final IconToggleButtonColors m11859t(Composer composer, int i3) {
        composer.mo14936q(-779749183);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-779749183, i3, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButton.kt:1000)");
        }
        long value = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
        IconToggleButtonColors iconToggleButtonColorsM11843d = m11843d(MaterialTheme.f18408a.m12007a(composer, 6), value);
        if (Color.m17828n(iconToggleButtonColorsM11843d.getContentColor(), value)) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return iconToggleButtonColorsM11843d;
        }
        IconToggleButtonColors iconToggleButtonColorsM11907c = iconToggleButtonColorsM11843d.m11907c((53 & 1) != 0 ? iconToggleButtonColorsM11843d.containerColor : 0L, (53 & 2) != 0 ? iconToggleButtonColorsM11843d.contentColor : value, (53 & 4) != 0 ? iconToggleButtonColorsM11843d.disabledContainerColor : 0L, (53 & 8) != 0 ? iconToggleButtonColorsM11843d.disabledContentColor : Color.m17826l(value, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), (53 & 16) != 0 ? iconToggleButtonColorsM11843d.checkedContainerColor : 0L, (53 & 32) != 0 ? iconToggleButtonColorsM11843d.checkedContentColor : 0L);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iconToggleButtonColorsM11907c;
    }
}
