package androidx.compose.foundation.lazy.staggeredgrid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "gridSize", "slotCount", "spacing", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(III)[I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LazyStaggeredGridCellsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int[] m6405b(int i3, int i4, int i5) {
        int i6;
        int i7 = i3 - (i5 * (i4 - 1));
        int i8 = i7 / i4;
        int i9 = i7 % i4;
        int[] iArr = new int[i4];
        int i10 = 0;
        while (i10 < i4) {
            if (i8 < 0) {
                i6 = 0;
            } else {
                i6 = (i10 < i9 ? 1 : 0) + i8;
            }
            iArr[i10] = i6;
            i10++;
        }
        return iArr;
    }
}
