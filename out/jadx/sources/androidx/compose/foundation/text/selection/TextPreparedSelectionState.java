package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Ljava/lang/Float;", "()Ljava/lang/Float;", "c", "(Ljava/lang/Float;)V", "cachedX", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextPreparedSelectionState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Float cachedX;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Float getCachedX() {
        return this.cachedX;
    }

    /* JADX INFO: renamed from: b */
    public final void m9019b() {
        this.cachedX = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m9020c(Float f3) {
        this.cachedX = f3;
    }
}
