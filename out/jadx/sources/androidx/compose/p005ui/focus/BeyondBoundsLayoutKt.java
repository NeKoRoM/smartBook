package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.BeyondBoundsLayout;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0002\b\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "direction", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BeyondBoundsLayoutKt {
    /* JADX INFO: renamed from: a */
    public static final Object m17184a(FocusTargetNode focusTargetNode, int i3, Function1 function1) {
        Modifier.Node nodeM19990g;
        BeyondBoundsLayout beyondBoundsLayoutM17350x2;
        int iM19610c;
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
        loop0: while (true) {
            if (layoutNodeM19996m == null) {
                nodeM19990g = null;
                break;
            }
            if ((layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        nodeM19990g = parent;
                        MutableVector mutableVector = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nodeM19990g = DelegatableNodeKt.m19990g(mutableVector);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM19996m = layoutNodeM19996m.m20224p0();
            parent = (layoutNodeM19996m == null || (nodes = layoutNodeM19996m.getNodes()) == null) ? null : nodes.getTail();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
        if ((focusTargetNode2 != null && Intrinsics.m151739e(focusTargetNode2.m17350x2(), focusTargetNode.m17350x2())) || (beyondBoundsLayoutM17350x2 = focusTargetNode.m17350x2()) == null) {
            return null;
        }
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17212h())) {
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19608a();
        } else if (FocusDirection.m17201l(i3, companion.m17205a())) {
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19611d();
        } else if (FocusDirection.m17201l(i3, companion.m17208d())) {
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19612e();
        } else if (FocusDirection.m17201l(i3, companion.m17211g())) {
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19613f();
        } else if (FocusDirection.m17201l(i3, companion.m17209e())) {
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19609b();
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17210f())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iM19610c = BeyondBoundsLayout.LayoutDirection.INSTANCE.m19610c();
        }
        return beyondBoundsLayoutM17350x2.mo6155a(iM19610c, function1);
    }
}
