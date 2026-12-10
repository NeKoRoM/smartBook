package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.runtime.collection.MutableVector;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a%\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u0003\u001a'\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001b\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0003\u001a\u0013\u0010\u0013\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0018\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u001e\u0010\u0019\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017\u001a\u001e\u0010\u001a\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "j", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "Landroidx/compose/ui/focus/FocusDirection;", "focusDirection", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/focus/FocusTargetNode;I)Ljava/lang/Boolean;", "i", "forced", "refreshFocusEvents", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;ZZ)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "childNode", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)Z", "m", C13832nb.f102296q, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/CustomDestinationResult;", "h", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Landroidx/compose/ui/focus/CustomDestinationResult;", "e", "f", "g", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusTransactionsKt {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26343a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f26344b;

        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[CustomDestinationResult.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomDestinationResult.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomDestinationResult.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26343a = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusStateImpl.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FocusStateImpl.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f26344b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final boolean m17369a(FocusTargetNode focusTargetNode, boolean z2, boolean z3) {
        FocusTargetNode focusTargetNodeM17388f = FocusTraversalKt.m17388f(focusTargetNode);
        if (focusTargetNodeM17388f != null) {
            return m17371c(focusTargetNodeM17388f, z2, z3);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ boolean m17370b(FocusTargetNode focusTargetNode, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        return m17369a(focusTargetNode, z2, z3);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m17371c(FocusTargetNode focusTargetNode, boolean z2, boolean z3) {
        int i3 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        if (i3 == 1) {
            focusTargetNode.m17346F2(FocusStateImpl.Inactive);
            if (z3) {
                FocusEventModifierNodeKt.m17218c(focusTargetNode);
            }
        } else {
            if (i3 == 2) {
                if (!z2) {
                    return z2;
                }
                focusTargetNode.m17346F2(FocusStateImpl.Inactive);
                if (!z3) {
                    return z2;
                }
                FocusEventModifierNodeKt.m17218c(focusTargetNode);
                return z2;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (!m17369a(focusTargetNode, z2, z3)) {
                    return false;
                }
                focusTargetNode.m17346F2(FocusStateImpl.Inactive);
                if (z3) {
                    FocusEventModifierNodeKt.m17218c(focusTargetNode);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m17372d(final FocusTargetNode focusTargetNode) {
        ObserverModifierNodeKt.m20657a(focusTargetNode, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168240invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168240invoke() {
                focusTargetNode.m17349w2();
            }
        });
        int i3 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        if (i3 != 3 && i3 != 4) {
            return true;
        }
        focusTargetNode.m17346F2(FocusStateImpl.Active);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final CustomDestinationResult m17373e(FocusTargetNode focusTargetNode, int i3) {
        int i4 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (i4 == 3) {
                CustomDestinationResult customDestinationResultM17373e = m17373e(m17382n(focusTargetNode), i3);
                if (customDestinationResultM17373e == CustomDestinationResult.None) {
                    customDestinationResultM17373e = null;
                }
                return customDestinationResultM17373e == null ? m17375g(focusTargetNode, i3) : customDestinationResultM17373e;
            }
            if (i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX INFO: renamed from: f */
    private static final CustomDestinationResult m17374f(FocusTargetNode focusTargetNode, int i3) {
        if (!focusTargetNode.isProcessingCustomEnter) {
            focusTargetNode.isProcessingCustomEnter = true;
            try {
                FocusRequester focusRequester = (FocusRequester) focusTargetNode.m17349w2().getEnter().invoke(FocusDirection.m17198i(i3));
                FocusRequester.Companion companion = FocusRequester.INSTANCE;
                if (focusRequester != companion.m17309b()) {
                    if (focusRequester == companion.m17308a()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return focusRequester.m17305d() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomEnter = false;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX INFO: renamed from: g */
    private static final CustomDestinationResult m17375g(FocusTargetNode focusTargetNode, int i3) {
        if (!focusTargetNode.isProcessingCustomExit) {
            focusTargetNode.isProcessingCustomExit = true;
            try {
                FocusRequester focusRequester = (FocusRequester) focusTargetNode.m17349w2().getExit().invoke(FocusDirection.m17198i(i3));
                FocusRequester.Companion companion = FocusRequester.INSTANCE;
                if (focusRequester != companion.m17309b()) {
                    if (focusRequester == companion.m17308a()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return focusRequester.m17305d() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomExit = false;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX INFO: renamed from: h */
    public static final CustomDestinationResult m17376h(FocusTargetNode focusTargetNode, int i3) {
        Modifier.Node nodeM19990g;
        NodeChain nodes;
        int i4 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        if (i4 == 1 || i4 == 2) {
            return CustomDestinationResult.None;
        }
        if (i4 == 3) {
            return m17373e(m17382n(focusTargetNode), i3);
        }
        if (i4 != 4) {
            throw new NoWhenBranchMatchedException();
        }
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
                                int i5 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i5++;
                                        if (i5 == 1) {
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
                                if (i5 == 1) {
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
        if (focusTargetNode2 == null) {
            return CustomDestinationResult.None;
        }
        int i6 = WhenMappings.f26344b[focusTargetNode2.m17351y2().ordinal()];
        if (i6 == 1) {
            return m17374f(focusTargetNode2, i3);
        }
        if (i6 == 2) {
            return CustomDestinationResult.Cancelled;
        }
        if (i6 == 3) {
            return m17376h(focusTargetNode2, i3);
        }
        if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        CustomDestinationResult customDestinationResultM17376h = m17376h(focusTargetNode2, i3);
        CustomDestinationResult customDestinationResult = customDestinationResultM17376h != CustomDestinationResult.None ? customDestinationResultM17376h : null;
        return customDestinationResult == null ? m17374f(focusTargetNode2, i3) : customDestinationResult;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX INFO: renamed from: i */
    public static final boolean m17377i(FocusTargetNode focusTargetNode) {
        NodeChain nodes;
        int i3 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        boolean zM17380l = true;
        if (i3 != 1 && i3 != 2) {
            Modifier.Node node = null;
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int iM20631a = NodeKind.m20631a(1024);
                if (!focusTargetNode.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node parent = focusTargetNode.getNode().getParent();
                LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
                loop0: while (layoutNodeM19996m != null) {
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
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
                if (focusTargetNode2 != null) {
                    FocusStateImpl focusStateImplM17351y2 = focusTargetNode2.m17351y2();
                    zM17380l = m17380l(focusTargetNode2, focusTargetNode);
                    if (zM17380l && focusStateImplM17351y2 != focusTargetNode2.m17351y2()) {
                        FocusEventModifierNodeKt.m17218c(focusTargetNode2);
                    }
                } else if (!m17381m(focusTargetNode) || !m17372d(focusTargetNode)) {
                    zM17380l = false;
                }
            } else if (!m17370b(focusTargetNode, false, false, 3, null) || !m17372d(focusTargetNode)) {
                zM17380l = false;
            }
        }
        if (zM17380l) {
            FocusEventModifierNodeKt.m17218c(focusTargetNode);
        }
        return zM17380l;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m17378j(FocusTargetNode focusTargetNode) {
        Boolean boolM17379k = m17379k(focusTargetNode, FocusDirection.INSTANCE.m17206b());
        if (boolM17379k != null) {
            return boolM17379k.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final Boolean m17379k(final FocusTargetNode focusTargetNode, int i3) {
        Boolean boolValueOf;
        FocusTransactionManager focusTransactionManagerM17358d = FocusTargetNodeKt.m17358d(focusTargetNode);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$requestFocus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168241invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168241invoke() {
                if (focusTargetNode.getNode().getIsAttached()) {
                    FocusEventModifierNodeKt.m17218c(focusTargetNode);
                }
            }
        };
        try {
            if (focusTransactionManagerM17358d.ongoingTransaction) {
                focusTransactionManagerM17358d.m17365g();
            }
            focusTransactionManagerM17358d.m17364f();
            focusTransactionManagerM17358d.cancellationListener.m16059b(function0);
            int i4 = WhenMappings.f26343a[m17376h(focusTargetNode, i3).ordinal()];
            if (i4 == 1) {
                boolValueOf = Boolean.valueOf(m17377i(focusTargetNode));
            } else if (i4 != 2) {
                if (i4 != 3 && i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.TRUE;
            }
            focusTransactionManagerM17358d.m17366h();
            return boolValueOf;
        } catch (Throwable th) {
            focusTransactionManagerM17358d.m17366h();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m17380l(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        Modifier.Node node;
        Modifier.Node nodeM19990g;
        NodeChain nodes;
        NodeChain nodes2;
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode2.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = focusTargetNode2.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode2);
        loop0: while (true) {
            node = null;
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
            parent = (layoutNodeM19996m == null || (nodes2 = layoutNodeM19996m.getNodes()) == null) ? null : nodes2.getTail();
        }
        if (!Intrinsics.m151739e(nodeM19990g, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i4 = WhenMappings.f26344b[focusTargetNode.m17351y2().ordinal()];
        if (i4 == 1) {
            boolean zM17372d = m17372d(focusTargetNode2);
            if (!zM17372d) {
                return zM17372d;
            }
            focusTargetNode.m17346F2(FocusStateImpl.ActiveParent);
            return zM17372d;
        }
        if (i4 != 2) {
            if (i4 == 3) {
                m17382n(focusTargetNode);
                if (m17370b(focusTargetNode, false, false, 3, null) && m17372d(focusTargetNode2)) {
                    return true;
                }
            } else {
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int iM20631a2 = NodeKind.m20631a(1024);
                if (!focusTargetNode.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node parent2 = focusTargetNode.getNode().getParent();
                LayoutNode layoutNodeM19996m2 = DelegatableNodeKt.m19996m(focusTargetNode);
                loop4: while (layoutNodeM19996m2 != null) {
                    if ((layoutNodeM19996m2.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & iM20631a2) != 0) {
                        while (parent2 != null) {
                            if ((parent2.getKindSet() & iM20631a2) != 0) {
                                Modifier.Node nodeM19990g2 = parent2;
                                MutableVector mutableVector2 = null;
                                while (nodeM19990g2 != null) {
                                    if (nodeM19990g2 instanceof FocusTargetNode) {
                                        node = nodeM19990g2;
                                        break loop4;
                                    }
                                    if ((nodeM19990g2.getKindSet() & iM20631a2) != 0 && (nodeM19990g2 instanceof DelegatingNode)) {
                                        int i5 = 0;
                                        for (Modifier.Node delegate2 = ((DelegatingNode) nodeM19990g2).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                            if ((delegate2.getKindSet() & iM20631a2) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    nodeM19990g2 = delegate2;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                    }
                                                    if (nodeM19990g2 != null) {
                                                        mutableVector2.m16059b(nodeM19990g2);
                                                        nodeM19990g2 = null;
                                                    }
                                                    mutableVector2.m16059b(delegate2);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    nodeM19990g2 = DelegatableNodeKt.m19990g(mutableVector2);
                                }
                            }
                            parent2 = parent2.getParent();
                        }
                    }
                    layoutNodeM19996m2 = layoutNodeM19996m2.m20224p0();
                    parent2 = (layoutNodeM19996m2 == null || (nodes = layoutNodeM19996m2.getNodes()) == null) ? null : nodes.getTail();
                }
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) node;
                if (focusTargetNode3 == null && m17381m(focusTargetNode)) {
                    boolean zM17372d2 = m17372d(focusTargetNode2);
                    if (!zM17372d2) {
                        return zM17372d2;
                    }
                    focusTargetNode.m17346F2(FocusStateImpl.ActiveParent);
                    return zM17372d2;
                }
                if (focusTargetNode3 != null && m17380l(focusTargetNode3, focusTargetNode)) {
                    boolean zM17380l = m17380l(focusTargetNode, focusTargetNode2);
                    if (focusTargetNode.m17351y2() != FocusStateImpl.ActiveParent) {
                        throw new IllegalStateException("Deactivated node is focused");
                    }
                    if (!zM17380l) {
                        return zM17380l;
                    }
                    FocusEventModifierNodeKt.m17218c(focusTargetNode3);
                    return zM17380l;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private static final boolean m17381m(FocusTargetNode focusTargetNode) {
        return DelegatableNodeKt.m19997n(focusTargetNode).getFocusOwner().mo17247f(null, null);
    }

    /* JADX INFO: renamed from: n */
    private static final FocusTargetNode m17382n(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeM17388f = FocusTraversalKt.m17388f(focusTargetNode);
        if (focusTargetNodeM17388f != null) {
            return focusTargetNodeM17388f;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
