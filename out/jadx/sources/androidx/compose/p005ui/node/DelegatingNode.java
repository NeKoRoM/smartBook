package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0010¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0007H\u0010¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\"\u0010\u0003R \u0010(\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0015¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "", "delegateKindSet", "delegateNode", "", "w2", "(ILandroidx/compose/ui/Modifier$Node;)V", "newKindSet", "", "recalculateOwner", "v2", "(IZ)V", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "q2", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "owner", "i2", "(Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/ui/node/DelegatableNode;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "delegatableNode", "r2", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/DelegatableNode;", C13467f5.f100128o, "u2", "(Landroidx/compose/ui/node/DelegatableNode;)V", "Z1", "f2", "g2", "a2", "e2", TtmlNode.TAG_P, "I", "t2", "()I", "getSelfKindSet$ui_release$annotations", "selfKindSet", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/Modifier$Node;", "s2", "()Landroidx/compose/ui/Modifier$Node;", "setDelegate$ui_release", "delegate", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class DelegatingNode extends Modifier.Node {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int selfKindSet = NodeKindKt.m20642g(this);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Modifier.Node delegate;

    /* JADX INFO: renamed from: v2 */
    private final void m19999v2(int newKindSet, boolean recalculateOwner) {
        Modifier.Node child;
        int kindSet = getKindSet();
        m16961l2(newKindSet);
        if (kindSet != newKindSet) {
            if (DelegatableNodeKt.m19989f(this)) {
                m16957h2(newKindSet);
            }
            if (getIsAttached()) {
                Modifier.Node node = getNode();
                Modifier.Node parent = this;
                while (parent != null) {
                    newKindSet |= parent.getKindSet();
                    parent.m16961l2(newKindSet);
                    if (parent == node) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (recalculateOwner && parent == node) {
                    newKindSet = NodeKindKt.m20643h(node);
                    node.m16961l2(newKindSet);
                }
                int aggregateChildKindSet = newKindSet | ((parent == null || (child = parent.getChild()) == null) ? 0 : child.getAggregateChildKindSet());
                while (parent != null) {
                    aggregateChildKindSet |= parent.getKindSet();
                    parent.m16957h2(aggregateChildKindSet);
                    parent = parent.getParent();
                }
            }
        }
    }

    /* JADX INFO: renamed from: w2 */
    private final void m20000w2(int delegateKindSet, Modifier.Node delegateNode) {
        int kindSet = getKindSet();
        if ((delegateKindSet & NodeKind.m20631a(2)) == 0 || (NodeKind.m20631a(2) & kindSet) == 0 || (this instanceof LayoutModifierNode)) {
            return;
        }
        InlineClassHelperKt.m19569b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + delegateNode);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: Z1 */
    public void mo16952Z1() {
        super.mo16952Z1();
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16966q2(getCoordinator());
            if (!delegate.getIsAttached()) {
                delegate.mo16952Z1();
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: a2 */
    public void mo16953a2() {
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16953a2();
        }
        super.mo16953a2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: e2 */
    public void mo16954e2() {
        super.mo16954e2();
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16954e2();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: f2 */
    public void mo16955f2() {
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16955f2();
        }
        super.mo16955f2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: g2 */
    public void mo16956g2() {
        super.mo16956g2();
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16956g2();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: i2 */
    public void mo16958i2(Modifier.Node owner) {
        super.mo16958i2(owner);
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16958i2(owner);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: q2 */
    public void mo16966q2(NodeCoordinator coordinator) {
        super.mo16966q2(coordinator);
        for (Modifier.Node delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.mo16966q2(coordinator);
        }
    }

    /* JADX INFO: renamed from: r2 */
    protected final DelegatableNode m20001r2(DelegatableNode delegatableNode) {
        Modifier.Node node = delegatableNode.getNode();
        if (node != delegatableNode) {
            Modifier.Node node2 = delegatableNode instanceof Modifier.Node ? (Modifier.Node) delegatableNode : null;
            Modifier.Node parent = node2 != null ? node2.getParent() : null;
            if (node == getNode() && Intrinsics.m151739e(parent, this)) {
                return delegatableNode;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (node.getIsAttached()) {
            InlineClassHelperKt.m19569b("Cannot delegate to an already attached node");
        }
        node.mo16958i2(getNode());
        int kindSet = getKindSet();
        int iM20643h = NodeKindKt.m20643h(node);
        node.m16961l2(iM20643h);
        m20000w2(iM20643h, node);
        node.m16959j2(this.delegate);
        this.delegate = node;
        node.m16963n2(this);
        m19999v2(getKindSet() | iM20643h, false);
        if (getIsAttached()) {
            if ((iM20643h & NodeKind.m20631a(2)) == 0 || (kindSet & NodeKind.m20631a(2)) != 0) {
                mo16966q2(getCoordinator());
            } else {
                NodeChain nodes = DelegatableNodeKt.m19996m(this).getNodes();
                getNode().mo16966q2(null);
                nodes.m20512C();
            }
            node.mo16952Z1();
            node.mo16955f2();
            NodeKindKt.m20636a(node);
        }
        return delegatableNode;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final Modifier.Node getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final int getSelfKindSet() {
        return this.selfKindSet;
    }

    /* JADX INFO: renamed from: u2 */
    protected final void m20004u2(DelegatableNode instance) {
        Modifier.Node node = null;
        for (Modifier.Node child = this.delegate; child != null; child = child.getChild()) {
            if (child == instance) {
                if (child.getIsAttached()) {
                    NodeKindKt.m20639d(child);
                    child.mo16956g2();
                    child.mo16953a2();
                }
                child.mo16958i2(child);
                child.m16957h2(0);
                if (node == null) {
                    this.delegate = child.getChild();
                } else {
                    node.m16959j2(child.getChild());
                }
                child.m16959j2(null);
                child.m16963n2(null);
                int kindSet = getKindSet();
                int iM20643h = NodeKindKt.m20643h(this);
                m19999v2(iM20643h, true);
                if (getIsAttached() && (kindSet & NodeKind.m20631a(2)) != 0 && (NodeKind.m20631a(2) & iM20643h) == 0) {
                    NodeChain nodes = DelegatableNodeKt.m19996m(this).getNodes();
                    getNode().mo16966q2(null);
                    nodes.m20512C();
                    return;
                }
                return;
            }
            node = child;
        }
        throw new IllegalStateException(("Could not find delegate: " + instance).toString());
    }
}
