package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/material/ModalBottomSheetDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "Elevation", "Landroidx/compose/animation/core/AnimationSpec;", "", "c", "Landroidx/compose/animation/core/AnimationSpec;", "a", "()Landroidx/compose/animation/core/AnimationSpec;", "AnimationSpec", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", "scrimColor", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModalBottomSheetDefaults {

    /* JADX INFO: renamed from: a */
    public static final ModalBottomSheetDefaults f13448a = new ModalBottomSheetDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Elevation = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final AnimationSpec AnimationSpec = AnimationSpecKt.m3258n(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: d */
    public static final int f13451d = 8;

    private ModalBottomSheetDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final AnimationSpec m9788a() {
        return AnimationSpec;
    }

    /* JADX INFO: renamed from: b */
    public final float m9789b() {
        return Elevation;
    }

    /* JADX INFO: renamed from: c */
    public final long m9790c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-112572414, i3, -1, "androidx.compose.material.ModalBottomSheetDefaults.<get-scrimColor> (ModalBottomSheet.kt:539)");
        }
        long jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }
}
