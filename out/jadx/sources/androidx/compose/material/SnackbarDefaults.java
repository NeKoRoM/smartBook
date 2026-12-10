package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m150671d2 = {"Landroidx/compose/material/SnackbarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "a", "(Landroidx/compose/runtime/Composer;I)J", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "primaryActionColor", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SnackbarDefaults {

    /* JADX INFO: renamed from: a */
    public static final SnackbarDefaults f14352a = new SnackbarDefaults();

    private SnackbarDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final long m10109a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1630911716, i3, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:204)");
        }
        MaterialTheme materialTheme = MaterialTheme.f13391a;
        long jM17853g = ColorKt.m17853g(Color.m17826l(materialTheme.m9756a(composer, 6).m9415i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.m9756a(composer, 6).m9420n());
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17853g;
    }

    /* JADX INFO: renamed from: b */
    public final long m10110b(Composer composer, int i3) {
        long jM9417k;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-810329402, i3, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:224)");
        }
        Colors colorsM9756a = MaterialTheme.f13391a.m9756a(composer, 6);
        if (colorsM9756a.m9421o()) {
            jM9417k = ColorKt.m17853g(Color.m17826l(colorsM9756a.m9420n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), colorsM9756a.m9416j());
        } else {
            jM9417k = colorsM9756a.m9417k();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM9417k;
    }
}
