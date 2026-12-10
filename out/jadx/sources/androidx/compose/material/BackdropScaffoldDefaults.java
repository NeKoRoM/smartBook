package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00188Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/material/BackdropScaffoldDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "f", "()F", "PeekHeight", "c", "e", "HeaderHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "FrontLayerElevation", "Landroidx/compose/animation/core/AnimationSpec;", "", "Landroidx/compose/animation/core/AnimationSpec;", "a", "()Landroidx/compose/animation/core/AnimationSpec;", "AnimationSpec", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "frontLayerShape", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", "frontLayerScrimColor", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BackdropScaffoldDefaults {

    /* JADX INFO: renamed from: a */
    public static final BackdropScaffoldDefaults f12206a = new BackdropScaffoldDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float PeekHeight = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float HeaderHeight = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float FrontLayerElevation = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final AnimationSpec AnimationSpec = AnimationSpecKt.m3258n(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: f */
    public static final int f12211f = 8;

    private BackdropScaffoldDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final AnimationSpec m9153a() {
        return AnimationSpec;
    }

    /* JADX INFO: renamed from: b */
    public final float m9154b() {
        return FrontLayerElevation;
    }

    /* JADX INFO: renamed from: c */
    public final long m9155c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1806270648, i3, -1, "androidx.compose.material.BackdropScaffoldDefaults.<get-frontLayerScrimColor> (BackdropScaffold.kt:663)");
        }
        long jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9420n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }

    /* JADX INFO: renamed from: d */
    public final Shape m9156d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1580588700, i3, -1, "androidx.compose.material.BackdropScaffoldDefaults.<get-frontLayerShape> (BackdropScaffold.kt:651)");
        }
        CornerBasedShape large = MaterialTheme.f13391a.m9757b(composer, 6).getLarge();
        float f3 = 16;
        CornerBasedShape cornerBasedShapeM6864d = CornerBasedShape.m6864d(large, CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), CornerSizeKt.m6872b(C1840Dp.m23553h(f3)), null, null, 12, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cornerBasedShapeM6864d;
    }

    /* JADX INFO: renamed from: e */
    public final float m9157e() {
        return HeaderHeight;
    }

    /* JADX INFO: renamed from: f */
    public final float m9158f() {
        return PeekHeight;
    }
}
