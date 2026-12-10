package androidx.compose.material;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\u00020\u000b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material/DrawerDefaults;", "", "<init>", "()V", "Landroidx/compose/animation/core/TweenSpec;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/TweenSpec;", "a", "()Landroidx/compose/animation/core/TweenSpec;", "AnimationSpec", "Landroidx/compose/ui/unit/Dp;", "c", "F", "()F", "Elevation", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Shape;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "scrimColor", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawerDefaults {

    /* JADX INFO: renamed from: a */
    public static final DrawerDefaults f13011a = new DrawerDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final TweenSpec AnimationSpec = new TweenSpec(256, 0, null, 6, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float Elevation = C1840Dp.m23553h(16);

    private DrawerDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final TweenSpec m9559a() {
        return AnimationSpec;
    }

    /* JADX INFO: renamed from: b */
    public final long m9560b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-788676020, i3, -1, "androidx.compose.material.DrawerDefaults.<get-backgroundColor> (Drawer.kt:758)");
        }
        long jM9420n = MaterialTheme.f13391a.m9756a(composer, 6).m9420n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM9420n;
    }

    /* JADX INFO: renamed from: c */
    public final float m9561c() {
        return Elevation;
    }

    /* JADX INFO: renamed from: d */
    public final long m9562d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(617225966, i3, -1, "androidx.compose.material.DrawerDefaults.<get-scrimColor> (Drawer.kt:777)");
        }
        long jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }

    /* JADX INFO: renamed from: e */
    public final Shape m9563e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2041803618, i3, -1, "androidx.compose.material.DrawerDefaults.<get-shape> (Drawer.kt:770)");
        }
        CornerBasedShape large = MaterialTheme.f13391a.m9757b(composer, 6).getLarge();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return large;
    }
}
