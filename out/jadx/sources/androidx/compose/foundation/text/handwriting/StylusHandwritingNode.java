package androidx.compose.foundation.text.handwriting;

import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\bR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m150671d2 = {"Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/FocusState;", "focusState", "", "B", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "()V", "i1", "r", "Lkotlin/jvm/functions/Function0;", "y2", "()Lkotlin/jvm/functions/Function0;", "z2", "s", "Z", "focused", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "t", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "suspendingPointerInputModifierNode", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public class StylusHandwritingNode extends DelegatingNode implements PointerInputModifierNode, FocusEventModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Function0 onHandwritingSlopExceeded;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean focused;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = (SuspendingPointerInputModifierNode) m20001r2(SuspendingPointerInputFilterKt.m19498a(new StylusHandwritingNode$suspendingPointerInputModifierNode$1(this, null)));

    public StylusHandwritingNode(Function0 function0) {
        this.onHandwritingSlopExceeded = function0;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusEventModifierNode
    /* JADX INFO: renamed from: B */
    public void mo3775B(FocusState focusState) {
        this.focused = focusState.mo17333a();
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
        this.suspendingPointerInputModifierNode.mo3789R0(pointerEvent, pass, bounds);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m7440i1() {
        this.suspendingPointerInputModifierNode.mo19504i1();
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        this.suspendingPointerInputModifierNode.mo3794u0();
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final Function0 getOnHandwritingSlopExceeded() {
        return this.onHandwritingSlopExceeded;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m7442z2(Function0 function0) {
        this.onHandwritingSlopExceeded = function0;
    }
}
