package androidx.compose.p005ui.node;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/node/DrawModifierNode;", "", "a", "(Landroidx/compose/ui/node/DrawModifierNode;)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawModifierNodeKt {
    /* JADX INFO: renamed from: a */
    public static final void m20034a(DrawModifierNode drawModifierNode) {
        if (drawModifierNode.getNode().getIsAttached()) {
            DelegatableNodeKt.m19991h(drawModifierNode, NodeKind.m20631a(1)).m20579C2();
        }
    }
}
