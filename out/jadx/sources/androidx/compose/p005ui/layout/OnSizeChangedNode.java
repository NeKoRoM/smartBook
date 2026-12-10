package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/layout/OnSizeChangedNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "", "onSizeChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "r2", "size", "C", "(J)V", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "", CampaignEx.JSON_KEY_AD_Q, "Z", "W1", "()Z", "shouldAutoInvalidate", "r", "J", "previousSize", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class OnSizeChangedNode extends Modifier.Node implements LayoutAwareModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function1 onSizeChanged;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate = true;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private long previousSize = IntSizeKt.m23642a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public OnSizeChangedNode(Function1 function1) {
        this.onSizeChanged = function1;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public void mo4376C(long size) {
        if (IntSize.m23635e(this.previousSize, size)) {
            return;
        }
        this.onSizeChanged.invoke(IntSize.m23632b(size));
        this.previousSize = size;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m19776r2(Function1 onSizeChanged) {
        this.onSizeChanged = onSizeChanged;
        this.previousSize = IntSizeKt.m23642a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
