package androidx.compose.p005ui.input.pointer;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Deprecated
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\b\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\b\u0012\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0007\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/ConsumedData;", "", "", "positionChange", "downChange", "<init>", "(ZZ)V", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "getPositionChange$annotations", "()V", "c", "getDownChange$annotations", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ConsumedData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean positionChange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean downChange;

    public ConsumedData(boolean z2, boolean z3) {
        this.positionChange = z2;
        this.downChange = z3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDownChange() {
        return this.downChange;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getPositionChange() {
        return this.positionChange;
    }

    /* JADX INFO: renamed from: c */
    public final void m19271c(boolean z2) {
        this.downChange = z2;
    }

    /* JADX INFO: renamed from: d */
    public final void m19272d(boolean z2) {
        this.positionChange = z2;
    }
}
