package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.collection.MutableVector;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\n\u001a\u00020\t*\u00020\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\"\u0010\u000e\u001a\u00020\r*\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001d\u001a\u00020\u001c*\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0006¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u0001H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b%\u0010&\"\u0018\u0010)\u001a\u00020\t*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m150671d2 = {"Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Node;", "node", "", "c", "(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/node/NodeKind;", "type", "", "e", "(Landroidx/compose/ui/node/DelegatableNode;I)Z", "kind", "Landroidx/compose/ui/node/NodeCoordinator;", "h", "(Landroidx/compose/ui/node/DelegatableNode;I)Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "m", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/Owner;", C13832nb.f102296q, "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/unit/Density;", "i", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/GraphicsContext;", "j", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/graphics/GraphicsContext;", "Landroidx/compose/ui/unit/LayoutDirection;", "l", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/layout/LayoutCoordinates;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/LayoutModifierNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/node/LayoutModifierNode;", "g", "(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;", "f", "(Landroidx/compose/ui/node/DelegatableNode;)Z", "isDelegationRoot", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DelegatableNodeKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m19986c(MutableVector mutableVector, Modifier.Node node) {
        MutableVector mutableVectorM20238x0 = m19996m(node).m20238x0();
        int iM16071n = mutableVectorM20238x0.getSize();
        if (iM16071n > 0) {
            int i3 = iM16071n - 1;
            Object[] objArrM16070m = mutableVectorM20238x0.getContent();
            do {
                mutableVector.m16059b(((LayoutNode) objArrM16070m[i3]).getNodes().getHead());
                i3--;
            } while (i3 >= 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final LayoutModifierNode m19987d(Modifier.Node node) {
        if ((NodeKind.m20631a(2) & node.getKindSet()) != 0) {
            if (node instanceof LayoutModifierNode) {
                return (LayoutModifierNode) node;
            }
            if (node instanceof DelegatingNode) {
                Modifier.Node nodeM20002s2 = ((DelegatingNode) node).getDelegate();
                while (nodeM20002s2 != 0) {
                    if (nodeM20002s2 instanceof LayoutModifierNode) {
                        return (LayoutModifierNode) nodeM20002s2;
                    }
                    nodeM20002s2 = (!(nodeM20002s2 instanceof DelegatingNode) || (NodeKind.m20631a(2) & nodeM20002s2.getKindSet()) == 0) ? nodeM20002s2.getChild() : ((DelegatingNode) nodeM20002s2).getDelegate();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19988e(DelegatableNode delegatableNode, int i3) {
        return (delegatableNode.getNode().getAggregateChildKindSet() & i3) != 0;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19989f(DelegatableNode delegatableNode) {
        return delegatableNode.getNode() == delegatableNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Modifier.Node m19990g(MutableVector mutableVector) {
        if (mutableVector == null || mutableVector.m16073p()) {
            return null;
        }
        return (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
    }

    /* JADX INFO: renamed from: h */
    public static final NodeCoordinator m19991h(DelegatableNode delegatableNode, int i3) {
        NodeCoordinator coordinator = delegatableNode.getNode().getCoordinator();
        Intrinsics.m151741g(coordinator);
        if (coordinator.mo20070r2() != delegatableNode || !NodeKindKt.m20644i(i3)) {
            return coordinator;
        }
        NodeCoordinator nodeCoordinatorM20616s2 = coordinator.getWrapped();
        Intrinsics.m151741g(nodeCoordinatorM20616s2);
        return nodeCoordinatorM20616s2;
    }

    /* JADX INFO: renamed from: i */
    public static final Density m19992i(DelegatableNode delegatableNode) {
        return m19996m(delegatableNode).getDensity();
    }

    /* JADX INFO: renamed from: j */
    public static final GraphicsContext m19993j(DelegatableNode delegatableNode) {
        return m19997n(delegatableNode).getGraphicsContext();
    }

    /* JADX INFO: renamed from: k */
    public static final LayoutCoordinates m19994k(DelegatableNode delegatableNode) {
        if (!delegatableNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        LayoutCoordinates layoutCoordinatesMo20407Z0 = m19991h(delegatableNode, NodeKind.m20631a(2)).mo20407Z0();
        if (!layoutCoordinatesMo20407Z0.mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinates is not attached.");
        }
        return layoutCoordinatesMo20407Z0;
    }

    /* JADX INFO: renamed from: l */
    public static final LayoutDirection m19995l(DelegatableNode delegatableNode) {
        return m19996m(delegatableNode).getLayoutDirection();
    }

    /* JADX INFO: renamed from: m */
    public static final LayoutNode m19996m(DelegatableNode delegatableNode) {
        NodeCoordinator coordinator = delegatableNode.getNode().getCoordinator();
        if (coordinator != null) {
            return coordinator.getLayoutNode();
        }
        InlineClassHelperKt.m19570c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: n */
    public static final Owner m19997n(DelegatableNode delegatableNode) {
        Owner ownerM20222o0 = m19996m(delegatableNode).getOwner();
        if (ownerM20222o0 != null) {
            return ownerM20222o0;
        }
        InlineClassHelperKt.m19570c("This node does not have an owner.");
        throw new KotlinNothingValueException();
    }
}
