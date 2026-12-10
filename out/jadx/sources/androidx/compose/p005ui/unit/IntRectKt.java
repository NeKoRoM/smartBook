package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.geometry.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/unit/IntOffset;", "offset", "Landroidx/compose/ui/unit/IntSize;", "size", "Landroidx/compose/ui/unit/IntRect;", "a", "(JJ)Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/unit/IntRect;", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntRectKt {
    /* JADX INFO: renamed from: a */
    public static final IntRect m23629a(long j3, long j4) {
        return new IntRect(IntOffset.m23601h(j3), IntOffset.m23602i(j3), IntOffset.m23601h(j3) + IntSize.m23637g(j4), IntOffset.m23602i(j3) + IntSize.m23636f(j4));
    }

    /* JADX INFO: renamed from: b */
    public static final IntRect m23630b(Rect rect) {
        return new IntRect(Math.round(rect.m17496o()), Math.round(rect.m17499r()), Math.round(rect.m17497p()), Math.round(rect.m17490i()));
    }
}
