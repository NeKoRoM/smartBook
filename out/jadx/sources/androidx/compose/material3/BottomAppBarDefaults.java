package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.BottomAppBarTokens;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material3/BottomAppBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "ContainerElevation", "Landroidx/compose/foundation/layout/PaddingValues;", "c", "Landroidx/compose/foundation/layout/PaddingValues;", "()Landroidx/compose/foundation/layout/PaddingValues;", "ContentPadding", "Landroidx/compose/ui/graphics/Color;", "a", "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "Landroidx/compose/foundation/layout/WindowInsets;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomAppBarDefaults {

    /* JADX INFO: renamed from: a */
    public static final BottomAppBarDefaults f16215a = new BottomAppBarDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ContainerElevation = C1840Dp.m23553h(0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final PaddingValues ContentPadding = PaddingKt.m5387e(AppBarKt.f15913a, AppBarKt.m10773B(), AppBarKt.f15913a, 0.0f, 8, null);

    private BottomAppBarDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final long m10888a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-368340078, i3, -1, "androidx.compose.material3.BottomAppBarDefaults.<get-containerColor> (AppBar.kt:1534)");
        }
        long jM11251g = ColorSchemeKt.m11251g(BottomAppBarTokens.f22705a.m14052a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: b */
    public final float m10889b() {
        return ContainerElevation;
    }

    /* JADX INFO: renamed from: c */
    public final PaddingValues m10890c() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: d */
    public final WindowInsets m10891d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(688896409, i3, -1, "androidx.compose.material3.BottomAppBarDefaults.<get-windowInsets> (AppBar.kt:1553)");
        }
        WindowInsets windowInsetsM13857a = SystemBarsDefaultInsets_androidKt.m13857a(WindowInsets.INSTANCE, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsM5558h = WindowInsetsKt.m5558h(windowInsetsM13857a, WindowInsetsSides.m5632r(companion.m5643g(), companion.m5641e()));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5558h;
    }
}
