package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.collection.MutableVector;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "", "itemIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/collection/MutableVector;I)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntervalListKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m6122b(MutableVector mutableVector, int i3) {
        int size = mutableVector.getSize() - 1;
        int i4 = 0;
        while (i4 < size) {
            int i5 = ((size - i4) / 2) + i4;
            int startIndex = ((IntervalList.Interval) mutableVector.getContent()[i5]).getStartIndex();
            if (startIndex == i3) {
                return i5;
            }
            if (startIndex < i3) {
                i4 = i5 + 1;
                if (i3 < ((IntervalList.Interval) mutableVector.getContent()[i4]).getStartIndex()) {
                    return i5;
                }
            } else {
                size = i5 - 1;
            }
        }
        return i4;
    }
}
