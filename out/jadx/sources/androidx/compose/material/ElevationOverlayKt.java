package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\"\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\r\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/unit/Dp;", "elevation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JFLandroidx/compose/runtime/Composer;I)J", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/ElevationOverlay;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalElevationOverlay", "c", "LocalAbsoluteElevation", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ElevationOverlayKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f13170a = CompositionLocalKt.m15174g(new Function0<ElevationOverlay>() { // from class: androidx.compose.material.ElevationOverlayKt$LocalElevationOverlay$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ElevationOverlay invoke() {
            return DefaultElevationOverlay.f12871a;
        }
    });

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f13171b = CompositionLocalKt.m15172e(null, new Function0<C1840Dp>() { // from class: androidx.compose.material.ElevationOverlayKt$LocalAbsoluteElevation$1
        /* JADX INFO: renamed from: b */
        public final float m9639b() {
            return C1840Dp.m23553h(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return C1840Dp.m23551d(m9639b());
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final long m9636b(long j3, float f3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1613340891, i3, -1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:86)");
        }
        long jM17826l = Color.m17826l(ColorsKt.m9434b(j3, composer, i3 & 14), ((((float) Math.log(f3 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }

    /* JADX INFO: renamed from: c */
    public static final ProvidableCompositionLocal m9637c() {
        return f13171b;
    }

    /* JADX INFO: renamed from: d */
    public static final ProvidableCompositionLocal m9638d() {
        return f13170a;
    }
}
