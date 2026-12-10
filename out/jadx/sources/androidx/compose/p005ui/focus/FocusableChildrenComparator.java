package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusableChildrenComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Comparator;", "<init>", "()V", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/runtime/collection/MutableVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/runtime/collection/MutableVector;", "a", "", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class FocusableChildrenComparator implements Comparator<FocusTargetNode> {

    /* JADX INFO: renamed from: b */
    public static final FocusableChildrenComparator f26349b = new FocusableChildrenComparator();

    private FocusableChildrenComparator() {
    }

    /* JADX INFO: renamed from: b */
    private final MutableVector m17390b(LayoutNode layoutNode) {
        MutableVector mutableVector = new MutableVector(new LayoutNode[16], 0);
        while (layoutNode != null) {
            mutableVector.m16058a(0, layoutNode);
            layoutNode = layoutNode.m20224p0();
        }
        return mutableVector;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(FocusTargetNode a3, FocusTargetNode b3) {
        int i3 = 0;
        if (!FocusTraversalKt.m17389g(a3) || !FocusTraversalKt.m17389g(b3)) {
            if (FocusTraversalKt.m17389g(a3)) {
                return -1;
            }
            return FocusTraversalKt.m17389g(b3) ? 1 : 0;
        }
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(a3);
        LayoutNode layoutNodeM19996m2 = DelegatableNodeKt.m19996m(b3);
        if (Intrinsics.m151739e(layoutNodeM19996m, layoutNodeM19996m2)) {
            return 0;
        }
        MutableVector mutableVectorM17390b = m17390b(layoutNodeM19996m);
        MutableVector mutableVectorM17390b2 = m17390b(layoutNodeM19996m2);
        int iMin = Math.min(mutableVectorM17390b.getSize() - 1, mutableVectorM17390b2.getSize() - 1);
        if (iMin >= 0) {
            while (Intrinsics.m151739e(mutableVectorM17390b.getContent()[i3], mutableVectorM17390b2.getContent()[i3])) {
                if (i3 != iMin) {
                    i3++;
                }
            }
            return Intrinsics.m151746l(((LayoutNode) mutableVectorM17390b.getContent()[i3]).m20226q0(), ((LayoutNode) mutableVectorM17390b2.getContent()[i3]).m20226q0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
