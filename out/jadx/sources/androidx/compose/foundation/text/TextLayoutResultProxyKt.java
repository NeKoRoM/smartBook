package androidx.compose.foundation.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Rect;", "rect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLandroidx/compose/ui/geometry/Rect;)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextLayoutResultProxyKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final long m7353b(long j3, Rect rect) {
        float fM17497p;
        float fM17490i;
        if (Offset.m17462m(j3) < rect.m17496o()) {
            fM17497p = rect.m17496o();
        } else {
            fM17497p = Offset.m17462m(j3) > rect.m17497p() ? rect.m17497p() : Offset.m17462m(j3);
        }
        if (Offset.m17463n(j3) < rect.m17499r()) {
            fM17490i = rect.m17499r();
        } else {
            fM17490i = Offset.m17463n(j3) > rect.m17490i() ? rect.m17490i() : Offset.m17463n(j3);
        }
        return OffsetKt.m17475a(fM17497p, fM17490i);
    }
}
