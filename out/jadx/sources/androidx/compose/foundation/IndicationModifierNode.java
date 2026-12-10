package androidx.compose.foundation;

import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatingNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/IndicationModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/DelegatableNode;", "indicationNode", "<init>", "(Landroidx/compose/ui/node/DelegatableNode;)V", "", "x2", "r", "Landroidx/compose/ui/node/DelegatableNode;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class IndicationModifierNode extends DelegatingNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private DelegatableNode indicationNode;

    public IndicationModifierNode(DelegatableNode delegatableNode) {
        this.indicationNode = delegatableNode;
        m20001r2(delegatableNode);
    }

    /* JADX INFO: renamed from: x2 */
    public final void m4103x2(DelegatableNode indicationNode) {
        m20004u2(this.indicationNode);
        this.indicationNode = indicationNode;
        m20001r2(indicationNode);
    }
}
