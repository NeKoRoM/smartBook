package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.Constraints;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a2\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/unit/Constraints;", "constraints", "", "softWrap", "Landroidx/compose/ui/text/style/TextOverflow;", "overflow", "", "maxIntrinsicWidth", "a", "(JZIF)J", "", "c", "(JZIF)I", "maxLinesIn", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZII)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LayoutUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final long m8389a(long j3, boolean z2, int i3, float f3) {
        return Constraints.INSTANCE.m23526b(0, m8391c(j3, z2, i3, f3), 0, Constraints.m23517k(j3));
    }

    /* JADX INFO: renamed from: b */
    public static final int m8390b(boolean z2, int i3, int i4) {
        if (z2 || !TextOverflow.m23497f(i3, TextOverflow.INSTANCE.m23502b())) {
            return RangesKt.m151903d(i4, 1);
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m8391c(long j3, boolean z2, int i3, float f3) {
        int iM23518l = ((z2 || TextOverflow.m23497f(i3, TextOverflow.INSTANCE.m23502b())) && Constraints.m23514h(j3)) ? Constraints.m23518l(j3) : Integer.MAX_VALUE;
        return Constraints.m23520n(j3) == iM23518l ? iM23518l : RangesKt.m151912m(TextDelegateKt.m7245a(f3), Constraints.m23520n(j3), iM23518l);
    }
}
