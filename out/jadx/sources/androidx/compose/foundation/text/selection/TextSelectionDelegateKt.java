package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "", "offset", "", "isStart", "areHandlesCrossed", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/TextLayoutResult;IZZ)J", "", "a", "(Landroidx/compose/ui/text/TextLayoutResult;IZZ)F", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextSelectionDelegateKt {
    /* JADX INFO: renamed from: a */
    public static final float m9026a(TextLayoutResult textLayoutResult, int i3, boolean z2, boolean z3) {
        return textLayoutResult.m22357j(i3, textLayoutResult.m22350c(((!z2 || z3) && (z2 || !z3)) ? Math.max(i3 + (-1), 0) : i3) == textLayoutResult.m22371y(i3));
    }

    /* JADX INFO: renamed from: b */
    public static final long m9027b(TextLayoutResult textLayoutResult, int i3, boolean z2, boolean z3) {
        int iM22363q = textLayoutResult.m22363q(i3);
        return iM22363q >= textLayoutResult.m22361n() ? Offset.INSTANCE.m17473b() : OffsetKt.m17475a(RangesKt.m151911l(m9026a(textLayoutResult, i3, z2, z3), 0.0f, IntSize.m23637g(textLayoutResult.getSize())), RangesKt.m151911l(textLayoutResult.m22360m(iM22363q), 0.0f, IntSize.m23636f(textLayoutResult.getSize())));
    }
}
