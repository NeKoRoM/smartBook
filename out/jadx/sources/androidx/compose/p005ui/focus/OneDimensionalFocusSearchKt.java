package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.BeyondBoundsLayout;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a2\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a:\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a'\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a'\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "direction", "Lkotlin/Function1;", "", "onFound", "f", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;Lkotlin/jvm/functions/Function1;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "focusedItem", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "i", "h", "g", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OneDimensionalFocusSearchKt {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26350a;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 2;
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
            f26350a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m17393b(FocusTargetNode focusTargetNode, Function1 function1) {
        FocusStateImpl focusStateImplM17351y2 = focusTargetNode.m17351y2();
        int[] iArr = WhenMappings.f26350a;
        int i3 = iArr[focusStateImplM17351y2.ordinal()];
        if (i3 == 1) {
            FocusTargetNode focusTargetNodeM17388f = FocusTraversalKt.m17388f(focusTargetNode);
            if (focusTargetNodeM17388f == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            int i4 = iArr[focusTargetNodeM17388f.m17351y2().ordinal()];
            if (i4 != 1) {
                if (i4 == 2 || i4 == 3) {
                    return m17395d(focusTargetNode, focusTargetNodeM17388f, FocusDirection.INSTANCE.m17210f(), function1);
                }
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (!m17393b(focusTargetNodeM17388f, function1) && !m17395d(focusTargetNode, focusTargetNodeM17388f, FocusDirection.INSTANCE.m17210f(), function1) && (!focusTargetNodeM17388f.m17349w2().getCanFocus() || !((Boolean) function1.invoke(focusTargetNodeM17388f)).booleanValue())) {
                return false;
            }
        } else {
            if (i3 == 2 || i3 == 3) {
                return m17398g(focusTargetNode, function1);
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!m17398g(focusTargetNode, function1)) {
                if (!(focusTargetNode.m17349w2().getCanFocus() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : false)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m17394c(FocusTargetNode focusTargetNode, Function1 function1) {
        int i3 = WhenMappings.f26350a[focusTargetNode.m17351y2().ordinal()];
        if (i3 == 1) {
            FocusTargetNode focusTargetNodeM17388f = FocusTraversalKt.m17388f(focusTargetNode);
            if (focusTargetNodeM17388f != null) {
                return m17394c(focusTargetNodeM17388f, function1) || m17395d(focusTargetNode, focusTargetNodeM17388f, FocusDirection.INSTANCE.m17209e(), function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i3 == 2 || i3 == 3) {
            return m17399h(focusTargetNode, function1);
        }
        if (i3 == 4) {
            return focusTargetNode.m17349w2().getCanFocus() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : m17399h(focusTargetNode, function1);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m17395d(final FocusTargetNode focusTargetNode, final FocusTargetNode focusTargetNode2, final int i3, final Function1 function1) {
        if (m17400i(focusTargetNode, focusTargetNode2, i3, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.m17184a(focusTargetNode, i3, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope) {
                boolean zM17400i = OneDimensionalFocusSearchKt.m17400i(focusTargetNode, focusTargetNode2, i3, function1);
                Boolean boolValueOf = Boolean.valueOf(zM17400i);
                if (zM17400i || !beyondBoundsScope.getHasMoreContent()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m17396e(FocusTargetNode focusTargetNode) {
        Modifier.Node node;
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
        loop0: while (true) {
            node = null;
            if (layoutNodeM19996m == null) {
                break;
            }
            if ((layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        Modifier.Node nodeM19990g = parent;
                        MutableVector mutableVector = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                node = nodeM19990g;
                                break loop0;
                            }
                            if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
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
                                if (i3 == 1) {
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
        return node == null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m17397f(FocusTargetNode focusTargetNode, int i3, Function1 function1) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17209e())) {
            return m17394c(focusTargetNode, function1);
        }
        if (FocusDirection.m17201l(i3, companion.m17210f())) {
            return m17393b(focusTargetNode, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m17398g(FocusTargetNode focusTargetNode, Function1 function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, focusTargetNode.getNode());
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
                                mutableVector.m16059b((FocusTargetNode) nodeM19990g);
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i3 == 1) {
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
        mutableVector.m16057A(FocusableChildrenComparator.f26349b);
        int size = mutableVector.getSize();
        if (size > 0) {
            int i4 = size - 1;
            Object[] content = mutableVector.getContent();
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) content[i4];
                if (FocusTraversalKt.m17389g(focusTargetNode2) && m17393b(focusTargetNode2, function1)) {
                    return true;
                }
                i4--;
            } while (i4 >= 0);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m17399h(FocusTargetNode focusTargetNode, Function1 function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, focusTargetNode.getNode());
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
                                mutableVector.m16059b((FocusTargetNode) nodeM19990g);
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i3 == 1) {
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
        mutableVector.m16057A(FocusableChildrenComparator.f26349b);
        int size = mutableVector.getSize();
        if (size <= 0) {
            return false;
        }
        Object[] content = mutableVector.getContent();
        int i4 = 0;
        do {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) content[i4];
            if (FocusTraversalKt.m17389g(focusTargetNode2) && m17394c(focusTargetNode2, function1)) {
                return true;
            }
            i4++;
        } while (i4 < size);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m17400i(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i3, Function1 function1) {
        if (focusTargetNode.m17351y2() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, focusTargetNode.getNode());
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
                                mutableVector.m16059b((FocusTargetNode) nodeM19990g);
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i4 == 1) {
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
        mutableVector.m16057A(FocusableChildrenComparator.f26349b);
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17209e())) {
            IntRange intRange = new IntRange(0, mutableVector.getSize() - 1);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) mutableVector.getContent()[first];
                        if (FocusTraversalKt.m17389g(focusTargetNode3) && m17394c(focusTargetNode3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.m151739e(mutableVector.getContent()[first], focusTargetNode2)) {
                        z2 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17210f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            IntRange intRange2 = new IntRange(0, mutableVector.getSize() - 1);
            int first2 = intRange2.getFirst();
            int last2 = intRange2.getLast();
            if (first2 <= last2) {
                boolean z3 = false;
                while (true) {
                    if (z3) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) mutableVector.getContent()[last2];
                        if (FocusTraversalKt.m17389g(focusTargetNode4) && m17393b(focusTargetNode4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.m151739e(mutableVector.getContent()[last2], focusTargetNode2)) {
                        z3 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (FocusDirection.m17201l(i3, FocusDirection.INSTANCE.m17209e()) || !focusTargetNode.m17349w2().getCanFocus() || m17396e(focusTargetNode)) {
            return false;
        }
        return ((Boolean) function1.invoke(focusTargetNode)).booleanValue();
    }
}
