package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0007\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\t\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u001e\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Rect;", "rect", "a", "(JLandroidx/compose/ui/geometry/Rect;)J", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "offset", "c", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLayoutStateKt {
    /* JADX INFO: renamed from: a */
    public static final long m8040a(long j3, Rect rect) {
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

    /* JADX INFO: renamed from: b */
    public static final long m8041b(TextLayoutState textLayoutState, long j3) {
        Offset offsetM17453d;
        LayoutCoordinates layoutCoordinatesM8030j = textLayoutState.m8030j();
        if (layoutCoordinatesM8030j == null) {
            return j3;
        }
        LayoutCoordinates layoutCoordinatesM8026e = textLayoutState.m8026e();
        if (layoutCoordinatesM8026e != null) {
            offsetM17453d = Offset.m17453d((layoutCoordinatesM8030j.mo19647P() && layoutCoordinatesM8026e.mo19647P()) ? layoutCoordinatesM8030j.mo19645K(layoutCoordinatesM8026e, j3) : j3);
        } else {
            offsetM17453d = null;
        }
        return offsetM17453d != null ? offsetM17453d.getPackedValue() : j3;
    }

    /* JADX INFO: renamed from: c */
    public static final long m8042c(TextLayoutState textLayoutState, long j3) {
        LayoutCoordinates layoutCoordinatesM8030j = textLayoutState.m8030j();
        if (layoutCoordinatesM8030j == null) {
            return j3;
        }
        Offset offsetM17453d = null;
        if (!layoutCoordinatesM8030j.mo19647P()) {
            layoutCoordinatesM8030j = null;
        }
        if (layoutCoordinatesM8030j == null) {
            return j3;
        }
        LayoutCoordinates layoutCoordinatesM8025d = textLayoutState.m8025d();
        if (layoutCoordinatesM8025d != null) {
            if (!layoutCoordinatesM8025d.mo19647P()) {
                layoutCoordinatesM8025d = null;
            }
            if (layoutCoordinatesM8025d != null) {
                offsetM17453d = Offset.m17453d(layoutCoordinatesM8025d.mo19645K(layoutCoordinatesM8030j, j3));
            }
        }
        return offsetM17453d != null ? offsetM17453d.getPackedValue() : j3;
    }

    /* JADX INFO: renamed from: d */
    public static final long m8043d(TextLayoutState textLayoutState, long j3) {
        LayoutCoordinates layoutCoordinatesM8026e = textLayoutState.m8026e();
        return (layoutCoordinatesM8026e == null || !layoutCoordinatesM8026e.mo19647P()) ? j3 : layoutCoordinatesM8026e.mo19648Q(j3);
    }
}
