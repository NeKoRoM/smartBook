package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0016\u0010\u000b\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"", "x", "y", "Landroidx/compose/ui/unit/IntOffset;", "a", "(II)J", "Landroidx/compose/ui/geometry/Offset;", "offset", "c", "(JJ)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntOffsetKt {
    /* JADX INFO: renamed from: a */
    public static final long m23610a(int i3, int i4) {
        return IntOffset.m23596c((((long) i4) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: renamed from: b */
    public static final long m23611b(long j3, long j4) {
        return OffsetKt.m17475a(Offset.m17462m(j3) - IntOffset.m23601h(j4), Offset.m17463n(j3) - IntOffset.m23602i(j4));
    }

    /* JADX INFO: renamed from: c */
    public static final long m23612c(long j3, long j4) {
        return OffsetKt.m17475a(Offset.m17462m(j3) + IntOffset.m23601h(j4), Offset.m17463n(j3) + IntOffset.m23602i(j4));
    }

    /* JADX INFO: renamed from: d */
    public static final long m23613d(long j3) {
        int iRound = Math.round(Offset.m17462m(j3));
        return IntOffset.m23596c((((long) Math.round(Offset.m17463n(j3))) & 4294967295L) | (((long) iRound) << 32));
    }
}
