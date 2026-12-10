package androidx.compose.p005ui.text.android.selection;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinder;", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "<init>", "()V", "", "offset", "f", "(I)I", "e", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class GraphemeClusterSegmentFinder implements SegmentFinder {
    @Override // androidx.compose.p005ui.text.android.selection.SegmentFinder
    /* JADX INFO: renamed from: a */
    public int mo22667a(int offset) {
        int iMo22672f = mo22672f(offset);
        if (iMo22672f == -1 || mo22672f(iMo22672f) == -1) {
            return -1;
        }
        return iMo22672f;
    }

    @Override // androidx.compose.p005ui.text.android.selection.SegmentFinder
    /* JADX INFO: renamed from: b */
    public int mo22668b(int offset) {
        int iMo22671e = mo22671e(offset);
        if (iMo22671e == -1 || mo22671e(iMo22671e) == -1) {
            return -1;
        }
        return iMo22671e;
    }

    @Override // androidx.compose.p005ui.text.android.selection.SegmentFinder
    /* JADX INFO: renamed from: c */
    public int mo22669c(int offset) {
        return mo22672f(offset);
    }

    @Override // androidx.compose.p005ui.text.android.selection.SegmentFinder
    /* JADX INFO: renamed from: d */
    public int mo22670d(int offset) {
        return mo22671e(offset);
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo22671e(int offset);

    /* JADX INFO: renamed from: f */
    public abstract int mo22672f(int offset);
}
