package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material/BottomSheetScaffoldDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "SheetElevation", "c", "SheetPeekHeight", "Landroidx/compose/animation/core/AnimationSpec;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/animation/core/AnimationSpec;", "a", "()Landroidx/compose/animation/core/AnimationSpec;", "AnimationSpec", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomSheetScaffoldDefaults {

    /* JADX INFO: renamed from: a */
    public static final BottomSheetScaffoldDefaults f12484a = new BottomSheetScaffoldDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float SheetElevation = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float SheetPeekHeight = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final AnimationSpec AnimationSpec = AnimationSpecKt.m3258n(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: e */
    public static final int f12488e = 8;

    private BottomSheetScaffoldDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final AnimationSpec m9278a() {
        return AnimationSpec;
    }

    /* JADX INFO: renamed from: b */
    public final float m9279b() {
        return SheetElevation;
    }

    /* JADX INFO: renamed from: c */
    public final float m9280c() {
        return SheetPeekHeight;
    }
}
