package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import com.json.C13832nb;
import com.json.C14207w8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/layout/OnPlacedNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", C14207w8.COORDINATES, C13832nb.f102296q, "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "r2", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class OnPlacedNode extends Modifier.Node implements LayoutAwareModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function1 callback;

    public OnPlacedNode(Function1 function1) {
        this.callback = function1;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void mo4376C(long j3) {
        AbstractC1641b.m20756b(this, j3);
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public void mo4377n(LayoutCoordinates coordinates) {
        this.callback.invoke(coordinates);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m19771r2(Function1 function1) {
        this.callback = function1;
    }
}
