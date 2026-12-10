package androidx.compose.p005ui.semantics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/semantics/CollectionItemInfo;", "", "", "a", "I", "c", "()I", "rowIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "rowSpan", "columnIndex", "columnSpan", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CollectionItemInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int rowIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int rowSpan;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int columnIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int columnSpan;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getColumnIndex() {
        return this.columnIndex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getColumnSpan() {
        return this.columnSpan;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getRowIndex() {
        return this.rowIndex;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getRowSpan() {
        return this.rowSpan;
    }
}
