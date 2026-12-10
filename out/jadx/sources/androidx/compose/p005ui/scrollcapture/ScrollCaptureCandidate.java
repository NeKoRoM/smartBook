package androidx.compose.p005ui.scrollcapture;

import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.unit.IntRect;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/scrollcapture/ScrollCaptureCandidate;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "node", "", "depth", "Landroidx/compose/ui/unit/IntRect;", "viewportBoundsInWindow", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;ILandroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/layout/LayoutCoordinates;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/semantics/SemanticsNode;", "c", "()Landroidx/compose/ui/semantics/SemanticsNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "Landroidx/compose/ui/unit/IntRect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ScrollCaptureCandidate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final SemanticsNode node;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int depth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final IntRect viewportBoundsInWindow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final LayoutCoordinates coordinates;

    public ScrollCaptureCandidate(SemanticsNode semanticsNode, int i3, IntRect intRect, LayoutCoordinates layoutCoordinates) {
        this.node = semanticsNode;
        this.depth = i3;
        this.viewportBoundsInWindow = intRect;
        this.coordinates = layoutCoordinates;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LayoutCoordinates getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SemanticsNode getNode() {
        return this.node;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final IntRect getViewportBoundsInWindow() {
        return this.viewportBoundsInWindow;
    }

    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.node + ", depth=" + this.depth + ", viewportBoundsInWindow=" + this.viewportBoundsInWindow + ", coordinates=" + this.coordinates + ')';
    }
}
