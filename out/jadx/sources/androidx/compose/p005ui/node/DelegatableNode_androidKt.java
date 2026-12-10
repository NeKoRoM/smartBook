package androidx.compose.p005ui.node;

import android.view.View;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "Landroid/view/View;", "a", "(Landroidx/compose/ui/node/DelegatableNode;)Landroid/view/View;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DelegatableNode_androidKt {
    /* JADX INFO: renamed from: a */
    public static final View m19998a(DelegatableNode delegatableNode) {
        if (!delegatableNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objM20266b = LayoutNodeKt.m20266b(DelegatableNodeKt.m19996m(delegatableNode));
        Intrinsics.m151742h(objM20266b, "null cannot be cast to non-null type android.view.View");
        return (View) objM20266b;
    }
}
