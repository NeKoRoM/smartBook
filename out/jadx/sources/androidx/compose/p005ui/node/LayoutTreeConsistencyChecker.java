package androidx.compose.p005ui.node;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "relayoutNodes", "", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "postponedMeasureRequests", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;Ljava/util/List;)V", "node", "", "c", "(Landroidx/compose/ui/node/LayoutNode;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "f", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "", "a", "()V", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "Ljava/util/List;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutTreeConsistencyChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode root;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DepthSortedSetsForDifferentPasses relayoutNodes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List postponedMeasureRequests;

    public LayoutTreeConsistencyChecker(LayoutNode layoutNode, DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses, List list) {
        this.root = layoutNode;
        this.relayoutNodes = depthSortedSetsForDifferentPasses;
        this.postponedMeasureRequests = list;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m20392b(LayoutNode layoutNode) {
        Object obj;
        LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
        Object obj2 = null;
        LayoutNode.LayoutState layoutStateM20194X = layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20194X() : null;
        if (layoutNode.mo19670p() || (layoutNode.m20226q0() != Integer.MAX_VALUE && layoutNodeM20224p0 != null && layoutNodeM20224p0.mo19670p())) {
            if (layoutNode.m20208e0()) {
                List list = this.postponedMeasureRequests;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    MeasureAndLayoutDelegate.PostponedRequest postponedRequest = (MeasureAndLayoutDelegate.PostponedRequest) obj;
                    if (Intrinsics.m151739e(postponedRequest.getNode(), layoutNode) && !postponedRequest.getIsLookahead()) {
                        break;
                    }
                    i3++;
                }
                if (obj != null) {
                    return true;
                }
            }
            if (layoutNode.m20208e0()) {
                return this.relayoutNodes.m20016d(layoutNode) || layoutNode.m20194X() == LayoutNode.LayoutState.LookaheadMeasuring || (layoutNodeM20224p0 != null && layoutNodeM20224p0.m20208e0()) || ((layoutNodeM20224p0 != null && layoutNodeM20224p0.m20198Z()) || layoutStateM20194X == LayoutNode.LayoutState.Measuring);
            }
            if (layoutNode.m20192W()) {
                return this.relayoutNodes.m20016d(layoutNode) || layoutNodeM20224p0 == null || layoutNodeM20224p0.m20208e0() || layoutNodeM20224p0.m20192W() || layoutStateM20194X == LayoutNode.LayoutState.Measuring || layoutStateM20194X == LayoutNode.LayoutState.LayingOut;
            }
        }
        if (Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE)) {
            if (layoutNode.m20198Z()) {
                List list2 = this.postponedMeasureRequests;
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj3 = list2.get(i4);
                    MeasureAndLayoutDelegate.PostponedRequest postponedRequest2 = (MeasureAndLayoutDelegate.PostponedRequest) obj3;
                    if (Intrinsics.m151739e(postponedRequest2.getNode(), layoutNode) && postponedRequest2.getIsLookahead()) {
                        obj2 = obj3;
                        break;
                    }
                }
                if (obj2 != null) {
                    return true;
                }
            }
            if (layoutNode.m20198Z()) {
                return this.relayoutNodes.m20017e(layoutNode, true) || (layoutNodeM20224p0 != null && layoutNodeM20224p0.m20198Z()) || layoutStateM20194X == LayoutNode.LayoutState.LookaheadMeasuring || (layoutNodeM20224p0 != null && layoutNodeM20224p0.m20208e0() && Intrinsics.m151739e(layoutNode.getLookaheadRoot(), layoutNode));
            }
            return !layoutNode.m20196Y() || this.relayoutNodes.m20017e(layoutNode, true) || layoutNodeM20224p0 == null || layoutNodeM20224p0.m20198Z() || layoutNodeM20224p0.m20196Y() || layoutStateM20194X == LayoutNode.LayoutState.LookaheadMeasuring || layoutStateM20194X == LayoutNode.LayoutState.LookaheadLayingOut || (layoutNodeM20224p0.m20192W() && Intrinsics.m151739e(layoutNode.getLookaheadRoot(), layoutNode));
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m20393c(LayoutNode node) {
        if (!m20392b(node)) {
            return false;
        }
        List listM20159H = node.m20159H();
        int size = listM20159H.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!m20393c((LayoutNode) listM20159H.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private final String m20394d() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tree state:");
        Intrinsics.m151743i(sb, "append(value)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append('\\n')");
        m20395e(this, sb, this.root, 0);
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private static final void m20395e(LayoutTreeConsistencyChecker layoutTreeConsistencyChecker, StringBuilder sb, LayoutNode layoutNode, int i3) {
        String strM20396f = layoutTreeConsistencyChecker.m20396f(layoutNode);
        if (strM20396f.length() > 0) {
            for (int i4 = 0; i4 < i3; i4++) {
                sb.append("..");
            }
            sb.append(strM20396f);
            Intrinsics.m151743i(sb, "append(value)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append('\\n')");
            i3++;
        }
        List listM20159H = layoutNode.m20159H();
        int size = listM20159H.size();
        for (int i5 = 0; i5 < size; i5++) {
            m20395e(layoutTreeConsistencyChecker, sb, (LayoutNode) listM20159H.get(i5), i3);
        }
    }

    /* JADX INFO: renamed from: f */
    private final String m20396f(LayoutNode node) {
        StringBuilder sb = new StringBuilder();
        sb.append(node);
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(node.m20194X());
        sb2.append(']');
        sb.append(sb2.toString());
        if (!node.mo19670p()) {
            sb.append("[!isPlaced]");
        }
        sb.append("[measuredByParent=" + node.m20212g0() + ']');
        if (!m20392b(node)) {
            sb.append("[INCONSISTENT]");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m20397a() {
        if (m20393c(this.root)) {
            return;
        }
        System.out.println((Object) m20394d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
