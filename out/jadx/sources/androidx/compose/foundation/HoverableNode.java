package androidx.compose.foundation;

import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerEventType;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J*\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/foundation/HoverableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "", "t2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u2", "v2", "()V", "w2", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "c2", TtmlNode.TAG_P, "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "hoverInteraction", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class HoverableNode extends Modifier.Node implements PointerInputModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private MutableInteractionSource interactionSource;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private HoverInteraction.Enter hoverInteraction;

    public HoverableNode(MutableInteractionSource mutableInteractionSource) {
        this.interactionSource = mutableInteractionSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t2 */
    public final Object m4087t2(Continuation continuation) {
        HoverableNode$emitEnter$1 hoverableNode$emitEnter$1;
        HoverableNode hoverableNode;
        HoverInteraction.Enter enter;
        if (continuation instanceof HoverableNode$emitEnter$1) {
            hoverableNode$emitEnter$1 = (HoverableNode$emitEnter$1) continuation;
            int i3 = hoverableNode$emitEnter$1.f5832p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitEnter$1.f5832p = i3 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuation);
            }
        } else {
            hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuation);
        }
        Object obj = hoverableNode$emitEnter$1.f5830n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = hoverableNode$emitEnter$1.f5832p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.hoverInteraction == null) {
                HoverInteraction.Enter enter2 = new HoverInteraction.Enter();
                MutableInteractionSource mutableInteractionSource = this.interactionSource;
                hoverableNode$emitEnter$1.f5828l = this;
                hoverableNode$emitEnter$1.f5829m = enter2;
                hoverableNode$emitEnter$1.f5832p = 1;
                if (mutableInteractionSource.mo4970b(enter2, hoverableNode$emitEnter$1) == objF) {
                    return objF;
                }
                hoverableNode = this;
                enter = enter2;
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        enter = (HoverInteraction.Enter) hoverableNode$emitEnter$1.f5829m;
        hoverableNode = (HoverableNode) hoverableNode$emitEnter$1.f5828l;
        ResultKt.m150695b(obj);
        hoverableNode.hoverInteraction = enter;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u2 */
    public final Object m4088u2(Continuation continuation) {
        HoverableNode$emitExit$1 hoverableNode$emitExit$1;
        HoverableNode hoverableNode;
        if (continuation instanceof HoverableNode$emitExit$1) {
            hoverableNode$emitExit$1 = (HoverableNode$emitExit$1) continuation;
            int i3 = hoverableNode$emitExit$1.f5836o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitExit$1.f5836o = i3 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuation);
            }
        } else {
            hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuation);
        }
        Object obj = hoverableNode$emitExit$1.f5834m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = hoverableNode$emitExit$1.f5836o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            HoverInteraction.Enter enter = this.hoverInteraction;
            if (enter != null) {
                HoverInteraction.Exit exit = new HoverInteraction.Exit(enter);
                MutableInteractionSource mutableInteractionSource = this.interactionSource;
                hoverableNode$emitExit$1.f5833l = this;
                hoverableNode$emitExit$1.f5836o = 1;
                if (mutableInteractionSource.mo4970b(exit, hoverableNode$emitExit$1) == objF) {
                    return objF;
                }
                hoverableNode = this;
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hoverableNode = (HoverableNode) hoverableNode$emitExit$1.f5833l;
        ResultKt.m150695b(obj);
        hoverableNode.hoverInteraction = null;
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: v2 */
    private final void m4089v2() {
        HoverInteraction.Enter enter = this.hoverInteraction;
        if (enter != null) {
            this.interactionSource.mo4969a(new HoverInteraction.Exit(enter));
            this.hoverInteraction = null;
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: J1 */
    public /* synthetic */ boolean mo3780J1() {
        return AbstractC1644e.m20765d(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: L1 */
    public /* synthetic */ void mo3783L1() {
        AbstractC1644e.m20764c(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        if (pass == PointerEventPass.Main) {
            int type = pointerEvent.getType();
            PointerEventType.Companion companion = PointerEventType.INSTANCE;
            if (PointerEventType.m19343j(type, companion.m19347a())) {
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3, null);
            } else if (PointerEventType.m19343j(type, companion.m19348b())) {
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3, null);
            }
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        m4089v2();
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        m4089v2();
    }

    /* JADX INFO: renamed from: w2 */
    public final void m4090w2(MutableInteractionSource interactionSource) {
        if (Intrinsics.m151739e(this.interactionSource, interactionSource)) {
            return;
        }
        m4089v2();
        this.interactionSource = interactionSource;
    }
}
