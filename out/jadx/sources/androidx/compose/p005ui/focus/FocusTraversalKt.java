package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aF\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "focusDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/focus/FocusRequester;", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/focus/FocusRequester;", "Landroidx/compose/ui/geometry/Rect;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "c", "g", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "isEligibleForFocusSearch", "f", "activeChild", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusTraversalKt {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26347a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f26348b;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26347a = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[FocusStateImpl.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f26348b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final FocusRequester m17383a(FocusTargetNode focusTargetNode, int i3, LayoutDirection layoutDirection) {
        FocusRequester start;
        FocusProperties focusPropertiesM17349w2 = focusTargetNode.m17349w2();
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17209e())) {
            return focusPropertiesM17349w2.getNext();
        }
        if (FocusDirection.m17201l(i3, companion.m17210f())) {
            return focusPropertiesM17349w2.getPrevious();
        }
        if (FocusDirection.m17201l(i3, companion.m17212h())) {
            return focusPropertiesM17349w2.getUp();
        }
        if (FocusDirection.m17201l(i3, companion.m17205a())) {
            return focusPropertiesM17349w2.getDown();
        }
        if (FocusDirection.m17201l(i3, companion.m17208d())) {
            int i4 = WhenMappings.f26347a[layoutDirection.ordinal()];
            if (i4 == 1) {
                start = focusPropertiesM17349w2.getStart();
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = focusPropertiesM17349w2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String();
            }
            if (start == FocusRequester.INSTANCE.m17309b()) {
                start = null;
            }
            if (start == null) {
                return focusPropertiesM17349w2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
            }
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17211g())) {
                if (FocusDirection.m17201l(i3, companion.m17206b())) {
                    return (FocusRequester) focusPropertiesM17349w2.getEnter().invoke(FocusDirection.m17198i(i3));
                }
                if (FocusDirection.m17201l(i3, companion.m17207c())) {
                    return (FocusRequester) focusPropertiesM17349w2.getExit().invoke(FocusDirection.m17198i(i3));
                }
                throw new IllegalStateException("invalid FocusDirection");
            }
            int i5 = WhenMappings.f26347a[layoutDirection.ordinal()];
            if (i5 == 1) {
                start = focusPropertiesM17349w2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String();
            } else {
                if (i5 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = focusPropertiesM17349w2.getStart();
            }
            if (start == FocusRequester.INSTANCE.m17309b()) {
                start = null;
            }
            if (start == null) {
                return focusPropertiesM17349w2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
            }
        }
        return start;
    }

    /* JADX INFO: renamed from: b */
    public static final FocusTargetNode m17384b(FocusTargetNode focusTargetNode) {
        int i3 = WhenMappings.f26348b[focusTargetNode.m17351y2().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                int iM20631a = NodeKind.m20631a(1024);
                if (!focusTargetNode.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
                Modifier.Node child = focusTargetNode.getNode().getChild();
                if (child == null) {
                    DelegatableNodeKt.m19986c(mutableVector, focusTargetNode.getNode());
                } else {
                    mutableVector.m16059b(child);
                }
                while (mutableVector.m16074q()) {
                    Modifier.Node nodeM19990g = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
                    if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                        DelegatableNodeKt.m19986c(mutableVector, nodeM19990g);
                    } else {
                        while (nodeM19990g != null) {
                            if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                                MutableVector mutableVector2 = null;
                                while (nodeM19990g != null) {
                                    if (nodeM19990g instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNodeM17384b = m17384b((FocusTargetNode) nodeM19990g);
                                        if (focusTargetNodeM17384b != null) {
                                            return focusTargetNodeM17384b;
                                        }
                                    } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                        int i4 = 0;
                                        for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                            if ((delegate.getKindSet() & iM20631a) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    nodeM19990g = delegate;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                    }
                                                    if (nodeM19990g != null) {
                                                        mutableVector2.m16059b(nodeM19990g);
                                                        nodeM19990g = null;
                                                    }
                                                    mutableVector2.m16059b(delegate);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    nodeM19990g = DelegatableNodeKt.m19990g(mutableVector2);
                                }
                                break;
                            }
                            nodeM19990g = nodeM19990g.getChild();
                        }
                    }
                }
                return null;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return focusTargetNode;
    }

    /* JADX INFO: renamed from: c */
    private static final FocusTargetNode m17385c(FocusTargetNode focusTargetNode) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        Modifier.Node nodeM19990g = parent;
                        MutableVector mutableVector = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode2.m17349w2().getCanFocus()) {
                                    return focusTargetNode2;
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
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
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Rect m17386d(FocusTargetNode focusTargetNode) {
        Rect rectMo19655y;
        NodeCoordinator coordinator = focusTargetNode.getCoordinator();
        return (coordinator == null || (rectMo19655y = LayoutCoordinatesKt.m19659d(coordinator).mo19655y(coordinator, false)) == null) ? Rect.INSTANCE.m17508a() : rectMo19655y;
    }

    /* JADX INFO: renamed from: e */
    public static final Boolean m17387e(FocusTargetNode focusTargetNode, int i3, LayoutDirection layoutDirection, Rect rect, Function1 function1) {
        int iM17211g;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17209e()) ? true : FocusDirection.m17201l(i3, companion.m17210f())) {
            return Boolean.valueOf(OneDimensionalFocusSearchKt.m17397f(focusTargetNode, i3, function1));
        }
        if (FocusDirection.m17201l(i3, companion.m17208d()) ? true : FocusDirection.m17201l(i3, companion.m17211g()) ? true : FocusDirection.m17201l(i3, companion.m17212h()) ? true : FocusDirection.m17201l(i3, companion.m17205a())) {
            return TwoDimensionalFocusSearchKt.m17421t(focusTargetNode, i3, rect, function1);
        }
        if (!FocusDirection.m17201l(i3, companion.m17206b())) {
            if (FocusDirection.m17201l(i3, companion.m17207c())) {
                FocusTargetNode focusTargetNodeM17384b = m17384b(focusTargetNode);
                FocusTargetNode focusTargetNodeM17385c = focusTargetNodeM17384b != null ? m17385c(focusTargetNodeM17384b) : null;
                return Boolean.valueOf((focusTargetNodeM17385c == null || Intrinsics.m151739e(focusTargetNodeM17385c, focusTargetNode)) ? false : ((Boolean) function1.invoke(focusTargetNodeM17385c)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) FocusDirection.m17203n(i3))).toString());
        }
        int i4 = WhenMappings.f26347a[layoutDirection.ordinal()];
        if (i4 == 1) {
            iM17211g = companion.m17211g();
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iM17211g = companion.m17208d();
        }
        FocusTargetNode focusTargetNodeM17384b2 = m17384b(focusTargetNode);
        if (focusTargetNodeM17384b2 != null) {
            return TwoDimensionalFocusSearchKt.m17421t(focusTargetNodeM17384b2, iM17211g, rect, function1);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final FocusTargetNode m17388f(FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.getNode().getIsAttached()) {
            return null;
        }
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, focusTargetNode.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node nodeM19990g = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                DelegatableNodeKt.m19986c(mutableVector, nodeM19990g);
            } else {
                while (nodeM19990g != null) {
                    if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                        MutableVector mutableVector2 = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode2.getNode().getIsAttached()) {
                                    int i3 = WhenMappings.f26348b[focusTargetNode2.m17351y2().ordinal()];
                                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                                        return focusTargetNode2;
                                    }
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector2.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector2.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nodeM19990g = DelegatableNodeKt.m19990g(mutableVector2);
                        }
                        break;
                    }
                    nodeM19990g = nodeM19990g.getChild();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m17389g(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        NodeCoordinator coordinator;
        LayoutNode layoutNode2;
        NodeCoordinator coordinator2 = focusTargetNode.getCoordinator();
        return (coordinator2 == null || (layoutNode = coordinator2.getLayoutNode()) == null || !layoutNode.mo19670p() || (coordinator = focusTargetNode.getCoordinator()) == null || (layoutNode2 = coordinator.getLayoutNode()) == null || !layoutNode2.m20171L0()) ? false : true;
    }
}
