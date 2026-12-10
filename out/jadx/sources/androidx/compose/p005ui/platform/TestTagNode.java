package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/platform/TestTagNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "", "tag", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", TtmlNode.TAG_P, "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "r2", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class TestTagNode extends Modifier.Node implements SemanticsModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String tag;

    public TestTagNode(String str) {
        this.tag = str;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.m21911s0(semanticsPropertyReceiver, this.tag);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m21407r2(String str) {
        this.tag = str;
    }
}
