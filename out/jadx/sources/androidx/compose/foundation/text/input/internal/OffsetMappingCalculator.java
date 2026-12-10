package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ=\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0017R\u001c\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "", "<init>", "()V", "", "offset", "", "fromSource", "Landroidx/compose/ui/text/TextRange;", "a", "(IZ)J", "opOffset", "untransformedLen", "transformedLen", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(IIIIZ)J", "sourceStart", "sourceEnd", "newLength", "", "e", "(III)V", "c", "(I)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/input/internal/OpArray;", "[I", "ops", "I", "opsSize", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OffsetMappingCalculator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] ops = OpArray.m7827a(10);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int opsSize;

    /* JADX INFO: renamed from: a */
    private final long m7822a(int offset, boolean fromSource) {
        int i3;
        int[] iArr = this.ops;
        int i4 = this.opsSize;
        if (i4 < 0) {
            i3 = offset;
        } else if (fromSource) {
            int i5 = 0;
            int iMin = offset;
            while (i5 < i4) {
                int i6 = i5 * 3;
                int i7 = iArr[i6];
                int i8 = iArr[i6 + 1];
                int i9 = iArr[i6 + 2];
                long jM7823d = m7823d(iMin, i7, i8, i9, fromSource);
                long jM7823d2 = m7823d(offset, i7, i8, i9, fromSource);
                i5++;
                iMin = Math.min(TextRange.m22395n(jM7823d), TextRange.m22395n(jM7823d2));
                offset = Math.max(TextRange.m22390i(jM7823d), TextRange.m22390i(jM7823d2));
            }
            i3 = offset;
            offset = iMin;
        } else {
            int i10 = i4 - 1;
            int iMin2 = offset;
            while (-1 < i10) {
                int i11 = i10 * 3;
                int i12 = iArr[i11];
                int i13 = iArr[i11 + 1];
                int i14 = iArr[i11 + 2];
                long jM7823d3 = m7823d(iMin2, i12, i13, i14, fromSource);
                long jM7823d4 = m7823d(offset, i12, i13, i14, fromSource);
                i10--;
                iMin2 = Math.min(TextRange.m22395n(jM7823d3), TextRange.m22395n(jM7823d4));
                offset = Math.max(TextRange.m22390i(jM7823d3), TextRange.m22390i(jM7823d4));
            }
            i3 = offset;
            offset = iMin2;
        }
        return TextRangeKt.m22402b(offset, i3);
    }

    /* JADX INFO: renamed from: d */
    private final long m7823d(int offset, int opOffset, int untransformedLen, int transformedLen, boolean fromSource) {
        int i3 = fromSource ? untransformedLen : transformedLen;
        if (fromSource) {
            untransformedLen = transformedLen;
        }
        if (offset < opOffset) {
            return TextRangeKt.m22401a(offset);
        }
        if (offset == opOffset) {
            return i3 == 0 ? TextRangeKt.m22402b(opOffset, untransformedLen + opOffset) : TextRangeKt.m22401a(opOffset);
        }
        if (offset < opOffset + i3) {
            return untransformedLen == 0 ? TextRangeKt.m22401a(opOffset) : TextRangeKt.m22402b(opOffset, untransformedLen + opOffset);
        }
        return TextRangeKt.m22401a((offset - i3) + untransformedLen);
    }

    /* JADX INFO: renamed from: b */
    public final long m7824b(int offset) {
        return m7822a(offset, false);
    }

    /* JADX INFO: renamed from: c */
    public final long m7825c(int offset) {
        return m7822a(offset, true);
    }

    /* JADX INFO: renamed from: e */
    public final void m7826e(int sourceStart, int sourceEnd, int newLength) {
        if (newLength < 0) {
            throw new IllegalArgumentException(("Expected newLen to be ≥ 0, was " + newLength).toString());
        }
        int iMin = Math.min(sourceStart, sourceEnd);
        int iMax = Math.max(iMin, sourceEnd) - iMin;
        if (iMax >= 2 || iMax != newLength) {
            int i3 = this.opsSize + 1;
            if (i3 > OpArray.m7831e(this.ops)) {
                this.ops = OpArray.m7829c(this.ops, Math.max(i3 * 2, OpArray.m7831e(this.ops) * 2));
            }
            OpArray.m7833g(this.ops, this.opsSize, iMin, iMax, newLength);
            this.opsSize = i3;
        }
    }
}
