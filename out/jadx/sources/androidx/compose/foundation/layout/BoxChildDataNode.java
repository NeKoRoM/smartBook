package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.ParentDataModifierNode;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u0000*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/Alignment;", "alignment", "", "matchParentSize", "<init>", "(Landroidx/compose/ui/Alignment;Z)V", "Landroidx/compose/ui/unit/Density;", "", "parentData", "t2", "(Landroidx/compose/ui/unit/Density;Ljava/lang/Object;)Landroidx/compose/foundation/layout/BoxChildDataNode;", TtmlNode.TAG_P, "Landroidx/compose/ui/Alignment;", "r2", "()Landroidx/compose/ui/Alignment;", "u2", "(Landroidx/compose/ui/Alignment;)V", CampaignEx.JSON_KEY_AD_Q, "Z", "s2", "()Z", "v2", "(Z)V", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class BoxChildDataNode extends Modifier.Node implements ParentDataModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Alignment alignment;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean matchParentSize;

    public BoxChildDataNode(Alignment alignment, boolean z2) {
        this.alignment = alignment;
        this.matchParentSize = z2;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    @Override // androidx.compose.p005ui.node.ParentDataModifierNode
    /* JADX INFO: renamed from: t2, reason: merged with bridge method [inline-methods] */
    public BoxChildDataNode mo5072x(Density density, Object obj) {
        return this;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m5070u2(Alignment alignment) {
        this.alignment = alignment;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m5071v2(boolean z2) {
        this.matchParentSize = z2;
    }
}
