package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.PinnableContainer;
import androidx.compose.p005ui.layout.PinnableContainerKt;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/FocusablePinnableContainerNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "<init>", "()V", "Landroidx/compose/ui/layout/PinnableContainer;", "r2", "()Landroidx/compose/ui/layout/PinnableContainer;", "", "focused", "", "s2", "(Z)V", "d2", "Y0", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", TtmlNode.TAG_P, "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "pinnedHandle", CampaignEx.JSON_KEY_AD_Q, "Z", "isFocused", "r", "W1", "()Z", "shouldAutoInvalidate", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class FocusablePinnableContainerNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private PinnableContainer.PinnedHandle pinnedHandle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isFocused;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: r2 */
    private final PinnableContainer m4070r2() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.FocusablePinnableContainerNode$retrievePinnableContainer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168112invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168112invoke() {
                objectRef.f175969b = CompositionLocalConsumerModifierNodeKt.m19983a(this, PinnableContainerKt.m19777a());
            }
        });
        return (PinnableContainer) objectRef.f175969b;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        PinnableContainer pinnableContainerM4070r2 = m4070r2();
        if (this.isFocused) {
            PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
            if (pinnedHandle != null) {
                pinnedHandle.release();
            }
            this.pinnedHandle = pinnableContainerM4070r2 != null ? pinnableContainerM4070r2.mo6290a() : null;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: d2 */
    public void mo3005d2() {
        PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
        if (pinnedHandle != null) {
            pinnedHandle.release();
        }
        this.pinnedHandle = null;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m4071s2(boolean focused) {
        if (focused) {
            PinnableContainer pinnableContainerM4070r2 = m4070r2();
            this.pinnedHandle = pinnableContainerM4070r2 != null ? pinnableContainerM4070r2.mo6290a() : null;
        } else {
            PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
            if (pinnedHandle != null) {
                pinnedHandle.release();
            }
            this.pinnedHandle = null;
        }
        this.isFocused = focused;
    }
}
