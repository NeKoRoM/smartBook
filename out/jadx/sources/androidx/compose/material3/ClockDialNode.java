package androidx.compose.material3;

import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u001c\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00105\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, m150671d2 = {"Landroidx/compose/material3/ClockDialNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/material3/AnalogTimePickerState;", "state", "", "autoSwitchToMinute", "Landroidx/compose/material3/TimePickerSelectionMode;", "selection", "<init>", "(Landroidx/compose/material3/AnalogTimePickerState;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/IntSize;", "size", "", "C", "(J)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "()V", "G2", "(Landroidx/compose/material3/AnalogTimePickerState;ZI)V", "r", "Landroidx/compose/material3/AnalogTimePickerState;", "s", "Z", "t", "I", "", "u", "F", "offsetX", "v", "offsetY", "Landroidx/compose/ui/unit/IntOffset;", "w", "J", TtmlNode.CENTER, "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "x", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pointerInputTapNode", "y", "pointerInputDragNode", "F2", "()F", "maxDist", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ClockDialNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode, LayoutAwareModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private AnalogTimePickerState state;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean autoSwitchToMinute;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int selection;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private float offsetX;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float offsetY;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private long center;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode pointerInputTapNode;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode pointerInputDragNode;

    private ClockDialNode(AnalogTimePickerState analogTimePickerState, boolean z2, int i3) {
        this.state = analogTimePickerState;
        this.autoSwitchToMinute = z2;
        this.selection = i3;
        this.center = IntOffset.INSTANCE.m23609a();
        this.pointerInputTapNode = (SuspendingPointerInputModifierNode) m20001r2(SuspendingPointerInputFilterKt.m19498a(new ClockDialNode$pointerInputTapNode$1(this, null)));
        this.pointerInputDragNode = (SuspendingPointerInputModifierNode) m20001r2(SuspendingPointerInputFilterKt.m19498a(new ClockDialNode$pointerInputDragNode$1(this, null)));
    }

    public /* synthetic */ ClockDialNode(AnalogTimePickerState analogTimePickerState, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(analogTimePickerState, z2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F2 */
    public final float m11117F2() {
        return DelegatableNodeKt.m19992i(this).mo4383D1(TimePickerKt.f21521h);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public void mo4376C(long size) {
        this.center = IntSizeKt.m23643b(size);
    }

    /* JADX INFO: renamed from: G2 */
    public final void m11121G2(AnalogTimePickerState state, boolean autoSwitchToMinute, int selection) {
        this.state = state;
        this.autoSwitchToMinute = autoSwitchToMinute;
        if (TimePickerSelectionMode.m13357f(this.selection, selection)) {
            return;
        }
        this.selection = selection;
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ClockDialNode$updateNode$1(state, null), 3, null);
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
        this.pointerInputTapNode.mo3789R0(pointerEvent, pass, bounds);
        this.pointerInputDragNode.mo3789R0(pointerEvent, pass, bounds);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        this.pointerInputTapNode.mo3794u0();
        this.pointerInputDragNode.mo3794u0();
    }
}
