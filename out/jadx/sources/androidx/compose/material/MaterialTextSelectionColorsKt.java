package androidx.compose.material;

import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a2\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/material/Colors;", "colors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "e", "(Landroidx/compose/material/Colors;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "Landroidx/compose/ui/graphics/Color;", "selectionColor", "textColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JJJ)J", "", "a", "(JJJ)F", "selectionColorAlpha", "c", "(JFJJ)F", "foreground", C23480G2.f163257g, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJ)F", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MaterialTextSelectionColorsKt {
    /* JADX INFO: renamed from: a */
    private static final float m9751a(long j3, long j4, long j5) {
        float f3 = 0.2f;
        float f4 = 0.4f;
        float f5 = 0.4f;
        for (int i3 = 0; i3 < 7; i3++) {
            float fM9753c = (m9753c(j3, f4, j4, j5) / 4.5f) - 1.0f;
            if (0.0f <= fM9753c && fM9753c <= 0.01f) {
                break;
            }
            if (fM9753c < 0.0f) {
                f5 = f4;
            } else {
                f3 = f4;
            }
            f4 = (f5 + f3) / 2.0f;
        }
        return f4;
    }

    /* JADX INFO: renamed from: b */
    public static final float m9752b(long j3, long j4) {
        float fM17855i = ColorKt.m17855i(j3) + 0.05f;
        float fM17855i2 = ColorKt.m17855i(j4) + 0.05f;
        return Math.max(fM17855i, fM17855i2) / Math.min(fM17855i, fM17855i2);
    }

    /* JADX INFO: renamed from: c */
    private static final float m9753c(long j3, float f3, long j4, long j5) {
        long jM17853g = ColorKt.m17853g(Color.m17826l(j3, f3, 0.0f, 0.0f, 0.0f, 14, null), j5);
        return m9752b(ColorKt.m17853g(j4, jM17853g), jM17853g);
    }

    /* JADX INFO: renamed from: d */
    public static final long m9754d(long j3, long j4, long j5) {
        float fM9751a;
        float fM9753c = m9753c(j3, 0.4f, j4, j5);
        float fM9753c2 = m9753c(j3, 0.2f, j4, j5);
        if (fM9753c >= 4.5f) {
            fM9751a = 0.4f;
        } else {
            fM9751a = fM9753c2 < 4.5f ? 0.2f : m9751a(j3, j4, j5);
        }
        return Color.m17826l(j3, fM9751a, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: renamed from: e */
    public static final SelectionColors m9755e(Colors colors, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-721696685, i3, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long jM9416j = colors.m9416j();
        long jM9409c = colors.m9409c();
        composer.mo14936q(1102762072);
        long jM9433a = ColorsKt.m9433a(colors, jM9409c);
        if (jM9433a == 16) {
            jM9433a = ((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue();
        }
        long j3 = jM9433a;
        composer.mo14933n();
        long jM17826l = Color.m17826l(j3, ContentAlpha.f12829a.m9480d(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zMo14941v = composer.mo14941v(jM9416j) | composer.mo14941v(jM9409c) | composer.mo14941v(jM17826l);
        Object objMo14909L = composer.mo14909L();
        if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new SelectionColors(colors.m9416j(), m9754d(jM9416j, jM17826l, jM9409c), null);
            composer.mo14902E(objMo14909L);
        }
        SelectionColors selectionColors = (SelectionColors) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectionColors;
    }
}
