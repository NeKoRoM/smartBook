package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusEventModifierNode;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusState;", "a", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)Landroidx/compose/ui/focus/FocusState;", "Landroidx/compose/ui/focus/FocusTargetNode;", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusEventModifierNodeKt {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26255a;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26255a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final FocusState m17216a(FocusEventModifierNode focusEventModifierNode) {
        int iM20631a = NodeKind.m20631a(1024);
        Modifier.Node node = focusEventModifierNode.getNode();
        MutableVector mutableVector = null;
        while (node != null) {
            if (node instanceof FocusTargetNode) {
                FocusStateImpl focusStateImplM17351y2 = ((FocusTargetNode) node).m17351y2();
                int i3 = WhenMappings.f26255a[focusStateImplM17351y2.ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    return focusStateImplM17351y2;
                }
            } else if ((node.getKindSet() & iM20631a) != 0 && (node instanceof DelegatingNode)) {
                int i4 = 0;
                for (Modifier.Node delegate = ((DelegatingNode) node).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iM20631a) != 0) {
                        i4++;
                        if (i4 == 1) {
                            node = delegate;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (node != null) {
                                mutableVector.m16059b(node);
                                node = null;
                            }
                            mutableVector.m16059b(delegate);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            node = DelegatableNodeKt.m19990g(mutableVector);
        }
        if (!focusEventModifierNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusEventModifierNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, focusEventModifierNode.getNode());
        } else {
            mutableVector2.m16059b(child);
        }
        while (mutableVector2.m16074q()) {
            Modifier.Node nodeM19990g = (Modifier.Node) mutableVector2.m16079v(mutableVector2.getSize() - 1);
            if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                DelegatableNodeKt.m19986c(mutableVector2, nodeM19990g);
            } else {
                while (nodeM19990g != null) {
                    if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusStateImpl focusStateImplM17351y3 = ((FocusTargetNode) nodeM19990g).m17351y2();
                                int i5 = WhenMappings.f26255a[focusStateImplM17351y3.ordinal()];
                                if (i5 == 1 || i5 == 2 || i5 == 3) {
                                    return focusStateImplM17351y3;
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i6 = 0;
                                for (Modifier.Node delegate2 = ((DelegatingNode) nodeM19990g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                    if ((delegate2.getKindSet() & iM20631a) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            nodeM19990g = delegate2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate2);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            nodeM19990g = DelegatableNodeKt.m19990g(mutableVector3);
                        }
                        break;
                    }
                    nodeM19990g = nodeM19990g.getChild();
                }
            }
        }
        return FocusStateImpl.Inactive;
    }

    /* JADX INFO: renamed from: b */
    public static final void m17217b(FocusEventModifierNode focusEventModifierNode) {
        DelegatableNodeKt.m19997n(focusEventModifierNode).getFocusOwner().mo17249h(focusEventModifierNode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: c */
    public static final void m17218c(FocusTargetNode focusTargetNode) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(4096);
        int iM20631a2 = NodeKind.m20631a(1024);
        Modifier.Node node = focusTargetNode.getNode();
        int i3 = iM20631a | iM20631a2;
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node2 = focusTargetNode.getNode();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & i3) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i3) != 0) {
                        if (node2 != node && (node2.getKindSet() & iM20631a2) != 0) {
                            return;
                        }
                        if ((node2.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = node2;
                            ?? mutableVector = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof FocusEventModifierNode) {
                                    FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) M19990g;
                                    focusEventModifierNode.mo3775B(m17216a(focusEventModifierNode));
                                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i4 = 0;
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i4++;
                                            mutableVector = mutableVector;
                                            if (i4 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector = mutableVector;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector);
                            }
                        }
                    }
                    node2 = node2.getParent();
                }
            }
            layoutNodeM19996m = layoutNodeM19996m.m20224p0();
            node2 = (layoutNodeM19996m == null || (nodes = layoutNodeM19996m.getNodes()) == null) ? null : nodes.getTail();
        }
    }
}
