package androidx.compose.p005ui.unit;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001!J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0013\u001a\u00020\f8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0017\u001a\u00020\f8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R&\u0010\u001b\u001a\u00020\f8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010R&\u0010\u001f\u001a\u00020\f8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001d\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/unit/DpRect;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Dp;", "a", "F", "getLeft-D9Ej5fM", "()F", "getLeft-D9Ej5fM$annotations", "()V", TtmlNode.LEFT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTop-D9Ej5fM", "getTop-D9Ej5fM$annotations", "top", "c", "getRight-D9Ej5fM", "getRight-D9Ej5fM$annotations", TtmlNode.RIGHT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBottom-D9Ej5fM", "getBottom-D9Ej5fM$annotations", "bottom", "e", "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class DpRect {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float left;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float top;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float right;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float bottom;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DpRect)) {
            return false;
        }
        DpRect dpRect = (DpRect) other;
        return C1840Dp.m23555j(this.left, dpRect.left) && C1840Dp.m23555j(this.top, dpRect.top) && C1840Dp.m23555j(this.right, dpRect.right) && C1840Dp.m23555j(this.bottom, dpRect.bottom);
    }

    public int hashCode() {
        return (((((C1840Dp.m23556k(this.left) * 31) + C1840Dp.m23556k(this.top)) * 31) + C1840Dp.m23556k(this.right)) * 31) + C1840Dp.m23556k(this.bottom);
    }

    public String toString() {
        return "DpRect(left=" + ((Object) C1840Dp.m23557l(this.left)) + ", top=" + ((Object) C1840Dp.m23557l(this.top)) + ", right=" + ((Object) C1840Dp.m23557l(this.right)) + ", bottom=" + ((Object) C1840Dp.m23557l(this.bottom)) + ')';
    }
}
