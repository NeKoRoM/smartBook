package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.PinnableContainer;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\tR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u0012\u0004\b \u0010\u0010¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/focus/FocusRestorerNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "onRestoreFailed", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/FocusProperties;", "focusProperties", "", "r1", "(Landroidx/compose/ui/focus/FocusProperties;)V", "c2", "()V", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function0;", "t2", "()Lkotlin/jvm/functions/Function0;", "u2", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "pinnedHandle", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "r", "Lkotlin/jvm/functions/Function1;", "onExit", "s", "getOnEnter$annotations", "onEnter", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusRestorerNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, FocusRequesterModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function0 onRestoreFailed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private PinnableContainer.PinnedHandle pinnedHandle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Function1 onExit = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onExit$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final FocusRequester m17332b(int i3) {
            FocusRequesterModifierNodeKt.m17318d(this.f26324g);
            PinnableContainer.PinnedHandle pinnedHandle = this.f26324g.pinnedHandle;
            if (pinnedHandle != null) {
                pinnedHandle.release();
            }
            FocusRestorerNode focusRestorerNode = this.f26324g;
            focusRestorerNode.pinnedHandle = FocusRequesterModifierNodeKt.m17315a(focusRestorerNode);
            return FocusRequester.INSTANCE.m17309b();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m17332b(((FocusDirection) obj).getValue());
        }
    };

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Function1 onEnter = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final FocusRequester m17331b(int i3) {
            FocusRequester focusRequesterM17308a;
            if (FocusRequesterModifierNodeKt.m17317c(this.f26323g)) {
                focusRequesterM17308a = FocusRequester.INSTANCE.m17308a();
            } else {
                Function0 onRestoreFailed = this.f26323g.getOnRestoreFailed();
                focusRequesterM17308a = onRestoreFailed != null ? (FocusRequester) onRestoreFailed.invoke() : null;
            }
            PinnableContainer.PinnedHandle pinnedHandle = this.f26323g.pinnedHandle;
            if (pinnedHandle != null) {
                pinnedHandle.release();
            }
            this.f26323g.pinnedHandle = null;
            return focusRequesterM17308a == null ? FocusRequester.INSTANCE.m17309b() : focusRequesterM17308a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m17331b(((FocusDirection) obj).getValue());
        }
    };

    public FocusRestorerNode(Function0 function0) {
        this.onRestoreFailed = function0;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
        if (pinnedHandle != null) {
            pinnedHandle.release();
        }
        this.pinnedHandle = null;
        super.mo2965c2();
    }

    @Override // androidx.compose.p005ui.focus.FocusPropertiesModifierNode
    /* JADX INFO: renamed from: r1 */
    public void mo4057r1(FocusProperties focusProperties) {
        focusProperties.mo17280j(this.onEnter);
        focusProperties.mo17277g(this.onExit);
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final Function0 getOnRestoreFailed() {
        return this.onRestoreFailed;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m17330u2(Function0 function0) {
        this.onRestoreFailed = function0;
    }
}
