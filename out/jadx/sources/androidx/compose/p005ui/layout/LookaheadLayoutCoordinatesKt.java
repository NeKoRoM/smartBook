package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.LookaheadDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "a", "(Landroidx/compose/ui/node/LookaheadDelegate;)Landroidx/compose/ui/node/LookaheadDelegate;", "rootLookaheadDelegate", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LookaheadLayoutCoordinatesKt {
    /* JADX INFO: renamed from: a */
    public static final LookaheadDelegate m19747a(LookaheadDelegate lookaheadDelegate) {
        LayoutNode layoutNode = lookaheadDelegate.getLayoutNode();
        while (true) {
            LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
            if ((layoutNodeM20224p0 != null ? layoutNodeM20224p0.getLookaheadRoot() : null) == null) {
                LookaheadDelegate lookaheadDelegate2 = layoutNode.m20220n0().getLookaheadDelegate();
                Intrinsics.m151741g(lookaheadDelegate2);
                return lookaheadDelegate2;
            }
            LayoutNode layoutNodeM20224p1 = layoutNode.m20224p0();
            LayoutNode lookaheadRoot = layoutNodeM20224p1 != null ? layoutNodeM20224p1.getLookaheadRoot() : null;
            Intrinsics.m151741g(lookaheadRoot);
            if (lookaheadRoot.getIsVirtualLookaheadRoot()) {
                layoutNode = layoutNode.m20224p0();
                Intrinsics.m151741g(layoutNode);
            } else {
                LayoutNode layoutNodeM20224p2 = layoutNode.m20224p0();
                Intrinsics.m151741g(layoutNodeM20224p2);
                layoutNode = layoutNodeM20224p2.getLookaheadRoot();
                Intrinsics.m151741g(layoutNode);
            }
        }
    }
}
