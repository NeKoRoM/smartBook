package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BK\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0016\u0010\u0017\u001a\u00020\u0011*\u00020\u0015H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0011*\u00020\u0012H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0018J\u0016\u0010\u001a\u001a\u00020\u0015*\u00020\u0015H\u0002ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u0012*\u00020\u0012H\u0002ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001bJO\u0010'\u001a\u00020#2=\u0010&\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0$\u0012\u0006\u0012\u0004\u0018\u00010%0\u001dH\u0096@¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0012H\u0016ø\u0001\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0015H\u0016ø\u0001\u0001¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/JQ\u00100\u001a\u00020#2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0010R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006="}, m150671d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableNode;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "startDragImmediately", "<init>", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/OverscrollEffect;Z)V", "", "Landroidx/compose/ui/geometry/Offset;", "g3", "(F)J", "Landroidx/compose/ui/unit/Velocity;", "h3", "e3", "(J)F", "f3", "c3", "(J)J", "d3", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "G2", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "K2", "(J)V", "velocity", "L2", "P2", "()Z", "i3", "A", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "B", "Landroidx/compose/foundation/gestures/Orientation;", "C", "Ljava/lang/Boolean;", "D", "Landroidx/compose/foundation/OverscrollEffect;", "E", "Z", "b3", "isReverseDirection", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class AnchoredDraggableNode<T> extends DragGestureNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private AnchoredDraggableState state;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Orientation orientation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Boolean reverseDirection;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean startDragImmediately;

    public AnchoredDraggableNode(AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z2, Boolean bool, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, boolean z3) {
        super(AnchoredDraggableKt.f6208a, z2, mutableInteractionSource, orientation);
        this.state = anchoredDraggableState;
        this.orientation = orientation;
        this.reverseDirection = bool;
        this.overscrollEffect = overscrollEffect;
        this.startDragImmediately = z3;
    }

    /* JADX INFO: renamed from: b3 */
    private final boolean m4443b3() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return DelegatableNodeKt.m19995l(this) == LayoutDirection.Rtl && this.orientation == Orientation.Horizontal;
        }
        Intrinsics.m151741g(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c3 */
    public final long m4444c3(long j3) {
        return Velocity.m23696m(j3, m4443b3() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d3 */
    public final long m4445d3(long j3) {
        return Offset.m17468s(j3, m4443b3() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e3 */
    public final float m4446e3(long j3) {
        return this.orientation == Orientation.Vertical ? Velocity.m23692i(j3) : Velocity.m23691h(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f3 */
    public final float m4447f3(long j3) {
        return this.orientation == Orientation.Vertical ? Offset.m17463n(j3) : Offset.m17462m(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g3 */
    public final long m4448g3(float f3) {
        Orientation orientation = this.orientation;
        float f4 = orientation == Orientation.Horizontal ? f3 : 0.0f;
        if (orientation != Orientation.Vertical) {
            f3 = 0.0f;
        }
        return OffsetKt.m17475a(f4, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h3 */
    public final long m4449h3(float f3) {
        Orientation orientation = this.orientation;
        float f4 = orientation == Orientation.Horizontal ? f3 : 0.0f;
        if (orientation != Orientation.Vertical) {
            f3 = 0.0f;
        }
        return VelocityKt.m23700a(f4, f3);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: G2 */
    public Object mo4450G2(Function2 function2, Continuation continuation) {
        Object objM4469j = AnchoredDraggableState.m4469j(this.state, null, new AnchoredDraggableNode$drag$2(function2, this, null), continuation, 1, null);
        return objM4469j == IntrinsicsKt.m151432f() ? objM4469j : Unit.f175455a;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: K2 */
    public void mo4451K2(long startedPosition) {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: L2 */
    public void mo4452L2(long velocity) {
        if (getIsAttached()) {
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new AnchoredDraggableNode$onDragStopped$1(this, velocity, null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: P2, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    /* JADX INFO: renamed from: i3 */
    public final void m4454i3(AnchoredDraggableState state, Orientation orientation, boolean enabled, Boolean reverseDirection, MutableInteractionSource interactionSource, OverscrollEffect overscrollEffect, boolean startDragImmediately) {
        boolean z2;
        boolean z3;
        if (Intrinsics.m151739e(this.state, state)) {
            z2 = false;
        } else {
            this.state = state;
            z2 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z2 = true;
        }
        if (Intrinsics.m151739e(this.reverseDirection, reverseDirection)) {
            z3 = z2;
        } else {
            this.reverseDirection = reverseDirection;
            z3 = true;
        }
        this.startDragImmediately = startDragImmediately;
        this.overscrollEffect = overscrollEffect;
        DragGestureNode.m4624S2(this, null, enabled, interactionSource, orientation, z3, 1, null);
    }
}
