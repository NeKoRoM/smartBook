package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Rect;", "rect1", "rect2", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLandroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)I", "rect", "", "a", "(JLandroidx/compose/ui/geometry/Rect;)F", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MathUtilsKt {
    /* JADX INFO: renamed from: a */
    private static final float m7820a(long j3, Rect rect) {
        if (SelectionManagerKt.m8872d(rect, j3)) {
            return 0.0f;
        }
        float fM17461l = Offset.m17461l(Offset.m17466q(rect.m17501t(), j3));
        if (fM17461l >= Float.MAX_VALUE) {
            fM17461l = Float.MAX_VALUE;
        }
        float fM17461l2 = Offset.m17461l(Offset.m17466q(rect.m17502u(), j3));
        if (fM17461l2 < fM17461l) {
            fM17461l = fM17461l2;
        }
        float fM17461l3 = Offset.m17461l(Offset.m17466q(rect.m17492k(), j3));
        if (fM17461l3 < fM17461l) {
            fM17461l = fM17461l3;
        }
        float fM17461l4 = Offset.m17461l(Offset.m17466q(rect.m17493l(), j3));
        return fM17461l4 < fM17461l ? fM17461l4 : fM17461l;
    }

    /* JADX INFO: renamed from: b */
    public static final int m7821b(long j3, Rect rect, Rect rect2) {
        float fM7820a = m7820a(j3, rect);
        float fM7820a2 = m7820a(j3, rect2);
        if (fM7820a == fM7820a2) {
            return 0;
        }
        return fM7820a < fM7820a2 ? -1 : 1;
    }
}
