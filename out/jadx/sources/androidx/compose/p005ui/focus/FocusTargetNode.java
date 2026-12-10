package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.BeyondBoundsLayout;
import androidx.compose.p005ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.p005ui.modifier.AbstractC1633a;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalMap;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00012B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010-\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b,\u0010\u0007\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0013\u00101\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusTargetModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "", "A2", "Y0", "c2", "Landroidx/compose/ui/focus/FocusProperties;", "w2", "()Landroidx/compose/ui/focus/FocusProperties;", "v2", "E2", "", TtmlNode.TAG_P, "Z", "isProcessingCustomExit", CampaignEx.JSON_KEY_AD_Q, "isProcessingCustomEnter", "Landroidx/compose/ui/focus/FocusStateImpl;", "r", "Landroidx/compose/ui/focus/FocusStateImpl;", "committedFocusState", "s", "W1", "()Z", "shouldAutoInvalidate", "", "t", "I", "z2", "()I", "G2", "(I)V", "previouslyFocusedChildHash", "value", "y2", "()Landroidx/compose/ui/focus/FocusStateImpl;", "F2", "(Landroidx/compose/ui/focus/FocusStateImpl;)V", "getFocusState$annotations", "focusState", "Landroidx/compose/ui/layout/BeyondBoundsLayout;", "x2", "()Landroidx/compose/ui/layout/BeyondBoundsLayout;", "beyondBoundsLayoutParent", "FocusTargetElement", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusTargetNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusTargetModifierNode, ObserverModifierNode, ModifierLocalModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isProcessingCustomExit;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isProcessingCustomEnter;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private FocusStateImpl committedFocusState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int previouslyFocusedChildHash;

    /* JADX INFO: loaded from: classes5.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusTargetNode;", "<init>", "()V", "c", "()Landroidx/compose/ui/focus/FocusTargetNode;", "node", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class FocusTargetElement extends ModifierNodeElement<FocusTargetNode> {

        /* JADX INFO: renamed from: b */
        public static final FocusTargetElement f26336b = new FocusTargetElement();

        private FocusTargetElement() {
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FocusTargetNode mo2836a() {
            return new FocusTargetNode();
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo2837b(FocusTargetNode node) {
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return 1739042953;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26337a;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26337a = iArr;
        }
    }

    /* JADX INFO: renamed from: A2 */
    private final void m17337A2() {
        if (m17340D2(this)) {
            throw new IllegalStateException("Re-initializing focus target node.");
        }
        FocusTransactionManager focusTransactionManagerM17358d = FocusTargetNodeKt.m17358d(this);
        try {
            if (focusTransactionManagerM17358d.ongoingTransaction) {
                focusTransactionManagerM17358d.m17365g();
            }
            focusTransactionManagerM17358d.m17364f();
            m17346F2((m17339C2(this) && m17338B2(this)) ? FocusStateImpl.ActiveParent : FocusStateImpl.Inactive);
            Unit unit = Unit.f175455a;
        } finally {
            focusTransactionManagerM17358d.m17366h();
        }
    }

    /* JADX INFO: renamed from: B2 */
    private static final boolean m17338B2(FocusTargetNode focusTargetNode) {
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, focusTargetNode.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node node = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
                for (Modifier.Node child2 = node; child2 != null; child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iM20631a) != 0) {
                        Modifier.Node nodeM19990g = child2;
                        MutableVector mutableVector2 = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (m17340D2(focusTargetNode2)) {
                                    int i3 = WhenMappings.f26337a[focusTargetNode2.m17351y2().ordinal()];
                                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                                        return true;
                                    }
                                    if (i3 == 4) {
                                        return false;
                                    }
                                    throw new NoWhenBranchMatchedException();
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
                    }
                }
            }
            DelegatableNodeKt.m19986c(mutableVector, node);
        }
        return false;
    }

    /* JADX INFO: renamed from: C2 */
    private static final boolean m17339C2(FocusTargetNode focusTargetNode) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        Modifier.Node nodeM19990g = parent;
                        MutableVector mutableVector = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (m17340D2(focusTargetNode2)) {
                                    int i3 = WhenMappings.f26337a[focusTargetNode2.m17351y2().ordinal()];
                                    if (i3 == 1 || i3 == 2) {
                                        return false;
                                    }
                                    if (i3 == 3) {
                                        return true;
                                    }
                                    if (i3 == 4) {
                                        return false;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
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
        return false;
    }

    /* JADX INFO: renamed from: D2 */
    private static final boolean m17340D2(FocusTargetNode focusTargetNode) {
        return focusTargetNode.committedFocusState != null;
    }

    /* JADX INFO: renamed from: E2 */
    public final void m17345E2() {
        FocusProperties focusProperties;
        if (this.committedFocusState == null) {
            m17337A2();
        }
        int i3 = WhenMappings.f26337a[m17351y2().ordinal()];
        if (i3 == 1 || i3 == 2) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168239invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168239invoke() {
                    objectRef.f175969b = this.m17349w2();
                }
            });
            Object obj = objectRef.f175969b;
            if (obj == null) {
                Intrinsics.m151734B("focusProperties");
                focusProperties = null;
            } else {
                focusProperties = (FocusProperties) obj;
            }
            if (focusProperties.getCanFocus()) {
                return;
            }
            DelegatableNodeKt.m19997n(this).getFocusOwner().mo17236p(true);
        }
    }

    /* JADX INFO: renamed from: F2 */
    public void m17346F2(FocusStateImpl focusStateImpl) {
        FocusTargetNodeKt.m17358d(this).m17368j(this, focusStateImpl);
    }

    /* JADX INFO: renamed from: G2 */
    public final void m17347G2(int i3) {
        this.previouslyFocusedChildHash = i3;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        FocusStateImpl focusStateImplM17351y2 = m17351y2();
        m17345E2();
        if (focusStateImplM17351y2 != m17351y2()) {
            FocusEventModifierNodeKt.m17218c(this);
        }
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ ModifierLocalMap mo2964Z() {
        return AbstractC1633a.m19901b(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        int i3 = WhenMappings.f26337a[m17351y2().ordinal()];
        if (i3 == 1 || i3 == 2) {
            DelegatableNodeKt.m19997n(this).getFocusOwner().mo17246e(true, true, false, FocusDirection.INSTANCE.m17207c());
            FocusTargetNodeKt.m17357c(this);
        } else if (i3 == 3) {
            FocusTransactionManager focusTransactionManagerM17358d = FocusTargetNodeKt.m17358d(this);
            try {
                if (focusTransactionManagerM17358d.ongoingTransaction) {
                    focusTransactionManagerM17358d.m17365g();
                }
                focusTransactionManagerM17358d.m17364f();
                m17346F2(FocusStateImpl.Inactive);
                Unit unit = Unit.f175455a;
                focusTransactionManagerM17358d.m17366h();
            } catch (Throwable th) {
                focusTransactionManagerM17358d.m17366h();
                throw th;
            }
        }
        this.committedFocusState = null;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode, androidx.compose.p005ui.modifier.ModifierLocalReadScope
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo2966p(ModifierLocal modifierLocal) {
        return AbstractC1633a.m19900a(this, modifierLocal);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m17348v2() {
        FocusStateImpl focusStateImplM17367i = FocusTargetNodeKt.m17358d(this).m17367i(this);
        if (focusStateImplM17367i != null) {
            this.committedFocusState = focusStateImplM17367i;
        } else {
            InlineClassHelperKt.m19570c("committing a node that was not updated in the current transaction");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: w2 */
    public final FocusProperties m17349w2() {
        NodeChain nodes;
        FocusPropertiesImpl focusPropertiesImpl = new FocusPropertiesImpl();
        int iM20631a = NodeKind.m20631a(C13781a.f101803n);
        int iM20631a2 = NodeKind.m20631a(1024);
        Modifier.Node node = getNode();
        int i3 = iM20631a | iM20631a2;
        if (!getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node2 = getNode();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(this);
        loop0: while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & i3) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i3) != 0) {
                        if (node2 != node && (node2.getKindSet() & iM20631a2) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = node2;
                            ?? mutableVector = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof FocusPropertiesModifierNode) {
                                    ((FocusPropertiesModifierNode) M19990g).mo4057r1(focusPropertiesImpl);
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
        return focusPropertiesImpl;
    }

    /* JADX INFO: renamed from: x2 */
    public final BeyondBoundsLayout m17350x2() {
        return (BeyondBoundsLayout) mo2966p(BeyondBoundsLayoutKt.m19614a());
    }

    /* JADX INFO: renamed from: y2 */
    public FocusStateImpl m17351y2() {
        FocusStateImpl focusStateImplM17367i;
        FocusTransactionManager focusTransactionManagerM17356b = FocusTargetNodeKt.m17356b(this);
        if (focusTransactionManagerM17356b != null && (focusStateImplM17367i = focusTransactionManagerM17356b.m17367i(this)) != null) {
            return focusStateImplM17367i;
        }
        FocusStateImpl focusStateImpl = this.committedFocusState;
        return focusStateImpl == null ? FocusStateImpl.Inactive : focusStateImpl;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public final int getPreviouslyFocusedChildHash() {
        return this.previouslyFocusedChildHash;
    }
}
