package androidx.compose.foundation.layout;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017\u001a8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00182\b\b\u0002\u0010\u0013\u001a\u00020\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsets;", "insets", "i", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/layout/WindowInsets;)Landroidx/compose/foundation/layout/WindowInsets;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/WindowInsetsSides;", "sides", "h", "(Landroidx/compose/foundation/layout/WindowInsets;I)Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/foundation/layout/PaddingValues;", "f", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/unit/Density;)Landroidx/compose/foundation/layout/PaddingValues;", "e", "(Landroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/foundation/layout/WindowInsets;", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "a", "(IIII)Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFF)Landroidx/compose/foundation/layout/WindowInsets;", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WindowInsetsKt {
    /* JADX INFO: renamed from: a */
    public static final WindowInsets m5551a(int i3, int i4, int i5, int i6) {
        return new Insets(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public static final WindowInsets m5552b(float f3, float f4, float f5, float f6) {
        return new Insets(f3, f4, f5, f6, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ WindowInsets m5553c(float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.m23553h(0);
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.m23553h(0);
        }
        return m5552b(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: d */
    public static final WindowInsets m5554d(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new AddedInsets(windowInsets, windowInsets2);
    }

    /* JADX INFO: renamed from: e */
    public static final WindowInsets m5555e(PaddingValues paddingValues) {
        return new PaddingValues(paddingValues);
    }

    /* JADX INFO: renamed from: f */
    public static final PaddingValues m5556f(WindowInsets windowInsets, Density density) {
        return new InsetsPaddingValues(windowInsets, density);
    }

    /* JADX INFO: renamed from: g */
    public static final WindowInsets m5557g(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new ExcludeInsets(windowInsets, windowInsets2);
    }

    /* JADX INFO: renamed from: h */
    public static final WindowInsets m5558h(WindowInsets windowInsets, int i3) {
        return new LimitInsets(windowInsets, i3, null);
    }

    /* JADX INFO: renamed from: i */
    public static final WindowInsets m5559i(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new UnionInsets(windowInsets, windowInsets2);
    }
}
