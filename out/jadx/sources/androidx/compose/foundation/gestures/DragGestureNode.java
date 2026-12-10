package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJO\u0010&\u001a\u00020\u000f2=\u0010%\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0#\u0012\u0006\u0012\u0004\u0018\u00010$0\u001eH¦@¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H&ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H&ø\u0001\u0000¢\u0006\u0004\b.\u0010+J\u000f\u0010/\u001a\u00020\u0006H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\u0011J*\u00108\u001a\u00020\u000f2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010\u0011J\r\u0010;\u001a\u00020\u000f¢\u0006\u0004\b;\u0010\u0011JO\u0010=\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R<\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u0010\b\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u00100R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010A\u001a\u0004\u0018\u00010\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010CR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010GR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006]"}, m150671d2 = {"Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "canDrag", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/gestures/Orientation;", "orientationLock", "<init>", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/Orientation;)V", "", "Q2", "()V", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "J2", "()Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", NotificationCompat.CATEGORY_EVENT, "N2", "(Landroidx/compose/foundation/gestures/DragEvent$DragStarted;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "O2", "(Landroidx/compose/foundation/gestures/DragEvent$DragStopped;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "G2", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "startedPosition", "K2", "(J)V", "Landroidx/compose/ui/unit/Velocity;", "velocity", "L2", "P2", "()Z", "c2", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "F2", "shouldResetPointerInputHandling", "R2", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/Orientation;Z)V", "r", "Landroidx/compose/foundation/gestures/Orientation;", "<set-?>", "s", "Lkotlin/jvm/functions/Function1;", "H2", "()Lkotlin/jvm/functions/Function1;", "t", "Z", "I2", "u", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "v", "_canDrag", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/DragEvent;", "w", "Lkotlinx/coroutines/channels/Channel;", "channel", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "x", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "dragInteraction", "y", "isListeningForEvents", "z", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pointerInputNode", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Orientation orientationLock;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function1 canDrag;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private MutableInteractionSource interactionSource;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Function1 _canDrag = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$_canDrag$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PointerInputChange pointerInputChange) {
            return (Boolean) this.f6593g.getCanDrag().invoke(pointerInputChange);
        }
    };

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Channel channel;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private DragInteraction.Start dragInteraction;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean isListeningForEvents;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private SuspendingPointerInputModifierNode pointerInputNode;

    public DragGestureNode(Function1 function1, boolean z2, MutableInteractionSource mutableInteractionSource, Orientation orientation) {
        this.orientationLock = orientation;
        this.canDrag = function1;
        this.enabled = z2;
        this.interactionSource = mutableInteractionSource;
    }

    /* JADX INFO: renamed from: J2 */
    private final SuspendingPointerInputModifierNode m4619J2() {
        return SuspendingPointerInputFilterKt.m19498a(new DragGestureNode$initializePointerInputNode$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: M2 */
    public final Object m4620M2(Continuation continuation) {
        DragGestureNode$processDragCancel$1 dragGestureNode$processDragCancel$1;
        DragGestureNode dragGestureNode;
        if (continuation instanceof DragGestureNode$processDragCancel$1) {
            dragGestureNode$processDragCancel$1 = (DragGestureNode$processDragCancel$1) continuation;
            int i3 = dragGestureNode$processDragCancel$1.f6617o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragCancel$1.f6617o = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragCancel$1 = new DragGestureNode$processDragCancel$1(this, continuation);
            }
        } else {
            dragGestureNode$processDragCancel$1 = new DragGestureNode$processDragCancel$1(this, continuation);
        }
        Object obj = dragGestureNode$processDragCancel$1.f6615m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dragGestureNode$processDragCancel$1.f6617o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            DragInteraction.Start start = this.dragInteraction;
            if (start != null) {
                MutableInteractionSource mutableInteractionSource = this.interactionSource;
                if (mutableInteractionSource != null) {
                    DragInteraction.Cancel cancel = new DragInteraction.Cancel(start);
                    dragGestureNode$processDragCancel$1.f6614l = this;
                    dragGestureNode$processDragCancel$1.f6617o = 1;
                    if (mutableInteractionSource.mo4970b(cancel, dragGestureNode$processDragCancel$1) == objF) {
                        return objF;
                    }
                }
                dragGestureNode = this;
            } else {
                dragGestureNode = this;
            }
            dragGestureNode.mo4452L2(Velocity.INSTANCE.m23699a());
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dragGestureNode = (DragGestureNode) dragGestureNode$processDragCancel$1.f6614l;
        ResultKt.m150695b(obj);
        dragGestureNode.dragInteraction = null;
        dragGestureNode.mo4452L2(Velocity.INSTANCE.m23699a());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N2 */
    public final Object m4621N2(DragEvent.DragStarted dragStarted, Continuation continuation) {
        DragGestureNode$processDragStart$1 dragGestureNode$processDragStart$1;
        DragGestureNode dragGestureNode;
        MutableInteractionSource mutableInteractionSource;
        DragInteraction.Start start;
        DragEvent.DragStarted dragStarted2;
        DragInteraction.Start start2;
        DragGestureNode dragGestureNode2;
        if (continuation instanceof DragGestureNode$processDragStart$1) {
            dragGestureNode$processDragStart$1 = (DragGestureNode$processDragStart$1) continuation;
            int i3 = dragGestureNode$processDragStart$1.f6623q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStart$1.f6623q = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragStart$1 = new DragGestureNode$processDragStart$1(this, continuation);
            }
        } else {
            dragGestureNode$processDragStart$1 = new DragGestureNode$processDragStart$1(this, continuation);
        }
        Object obj = dragGestureNode$processDragStart$1.f6621o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dragGestureNode$processDragStart$1.f6623q;
        if (i4 != 0) {
            if (i4 == 1) {
                dragStarted = (DragEvent.DragStarted) dragGestureNode$processDragStart$1.f6619m;
                dragGestureNode = (DragGestureNode) dragGestureNode$processDragStart$1.f6618l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                start2 = (DragInteraction.Start) dragGestureNode$processDragStart$1.f6620n;
                dragStarted2 = (DragEvent.DragStarted) dragGestureNode$processDragStart$1.f6619m;
                dragGestureNode2 = (DragGestureNode) dragGestureNode$processDragStart$1.f6618l;
                ResultKt.m150695b(obj);
            }
            start = start2;
            dragGestureNode = dragGestureNode2;
            dragStarted = dragStarted2;
            dragGestureNode.dragInteraction = start;
            dragGestureNode.mo4451K2(dragStarted.getStartPoint());
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        DragInteraction.Start start3 = this.dragInteraction;
        if (start3 != null && (mutableInteractionSource = this.interactionSource) != null) {
            DragInteraction.Cancel cancel = new DragInteraction.Cancel(start3);
            dragGestureNode$processDragStart$1.f6618l = this;
            dragGestureNode$processDragStart$1.f6619m = dragStarted;
            dragGestureNode$processDragStart$1.f6623q = 1;
            if (mutableInteractionSource.mo4970b(cancel, dragGestureNode$processDragStart$1) == objF) {
                return objF;
            }
        }
        dragGestureNode = this;
        start = new DragInteraction.Start();
        MutableInteractionSource mutableInteractionSource2 = dragGestureNode.interactionSource;
        if (mutableInteractionSource2 != null) {
            dragGestureNode$processDragStart$1.f6618l = dragGestureNode;
            dragGestureNode$processDragStart$1.f6619m = dragStarted;
            dragGestureNode$processDragStart$1.f6620n = start;
            dragGestureNode$processDragStart$1.f6623q = 2;
            if (mutableInteractionSource2.mo4970b(start, dragGestureNode$processDragStart$1) == objF) {
                return objF;
            }
            dragStarted2 = dragStarted;
            start2 = start;
            dragGestureNode2 = dragGestureNode;
            start = start2;
            dragGestureNode = dragGestureNode2;
            dragStarted = dragStarted2;
        }
        dragGestureNode.dragInteraction = start;
        dragGestureNode.mo4451K2(dragStarted.getStartPoint());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: O2 */
    public final Object m4622O2(DragEvent.DragStopped dragStopped, Continuation continuation) {
        DragGestureNode$processDragStop$1 dragGestureNode$processDragStop$1;
        DragGestureNode dragGestureNode;
        if (continuation instanceof DragGestureNode$processDragStop$1) {
            dragGestureNode$processDragStop$1 = (DragGestureNode$processDragStop$1) continuation;
            int i3 = dragGestureNode$processDragStop$1.f6628p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStop$1.f6628p = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureNode$processDragStop$1 = new DragGestureNode$processDragStop$1(this, continuation);
            }
        } else {
            dragGestureNode$processDragStop$1 = new DragGestureNode$processDragStop$1(this, continuation);
        }
        Object obj = dragGestureNode$processDragStop$1.f6626n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dragGestureNode$processDragStop$1.f6628p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            DragInteraction.Start start = this.dragInteraction;
            if (start != null) {
                MutableInteractionSource mutableInteractionSource = this.interactionSource;
                if (mutableInteractionSource != null) {
                    DragInteraction.Stop stop = new DragInteraction.Stop(start);
                    dragGestureNode$processDragStop$1.f6624l = this;
                    dragGestureNode$processDragStop$1.f6625m = dragStopped;
                    dragGestureNode$processDragStop$1.f6628p = 1;
                    if (mutableInteractionSource.mo4970b(stop, dragGestureNode$processDragStop$1) == objF) {
                        return objF;
                    }
                }
                dragGestureNode = this;
            } else {
                dragGestureNode = this;
            }
            dragGestureNode.mo4452L2(dragStopped.getVelocity());
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dragStopped = (DragEvent.DragStopped) dragGestureNode$processDragStop$1.f6625m;
        dragGestureNode = (DragGestureNode) dragGestureNode$processDragStop$1.f6624l;
        ResultKt.m150695b(obj);
        dragGestureNode.dragInteraction = null;
        dragGestureNode.mo4452L2(dragStopped.getVelocity());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q2 */
    public final void m4623Q2() {
        this.isListeningForEvents = true;
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new DragGestureNode$startListeningForEvents$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: S2 */
    public static /* synthetic */ void m4624S2(DragGestureNode dragGestureNode, Function1 function1, boolean z2, MutableInteractionSource mutableInteractionSource, Orientation orientation, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i3 & 1) != 0) {
            function1 = dragGestureNode.canDrag;
        }
        if ((i3 & 2) != 0) {
            z2 = dragGestureNode.enabled;
        }
        boolean z4 = z2;
        if ((i3 & 4) != 0) {
            mutableInteractionSource = dragGestureNode.interactionSource;
        }
        MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
        if ((i3 & 8) != 0) {
            orientation = dragGestureNode.orientationLock;
        }
        dragGestureNode.m4631R2(function1, z4, mutableInteractionSource2, orientation, (i3 & 16) != 0 ? false : z3);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    /* JADX INFO: renamed from: F2 */
    public final void m4628F2() {
        DragInteraction.Start start = this.dragInteraction;
        if (start != null) {
            MutableInteractionSource mutableInteractionSource = this.interactionSource;
            if (mutableInteractionSource != null) {
                mutableInteractionSource.mo4969a(new DragInteraction.Cancel(start));
            }
            this.dragInteraction = null;
        }
    }

    /* JADX INFO: renamed from: G2 */
    public abstract Object mo4450G2(Function2 function2, Continuation continuation);

    /* JADX INFO: renamed from: H2, reason: from getter */
    protected final Function1 getCanDrag() {
        return this.canDrag;
    }

    /* JADX INFO: renamed from: I2, reason: from getter */
    protected final boolean getEnabled() {
        return this.enabled;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: J1 */
    public /* synthetic */ boolean mo3780J1() {
        return AbstractC1644e.m20765d(this);
    }

    /* JADX INFO: renamed from: K2 */
    public abstract void mo4451K2(long startedPosition);

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: L1 */
    public /* synthetic */ void mo3783L1() {
        AbstractC1644e.m20764c(this);
    }

    /* JADX INFO: renamed from: L2 */
    public abstract void mo4452L2(long velocity);

    /* JADX INFO: renamed from: P2 */
    public abstract boolean mo4453P2();

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        if (this.enabled && this.pointerInputNode == null) {
            this.pointerInputNode = (SuspendingPointerInputModifierNode) m20001r2(m4619J2());
        }
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.pointerInputNode;
        if (suspendingPointerInputModifierNode != null) {
            suspendingPointerInputModifierNode.mo3789R0(pointerEvent, pass, bounds);
        }
    }

    /* JADX INFO: renamed from: R2 */
    public final void m4631R2(Function1 canDrag, boolean enabled, MutableInteractionSource interactionSource, Orientation orientationLock, boolean shouldResetPointerInputHandling) {
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode;
        this.canDrag = canDrag;
        boolean z2 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (!enabled) {
                m4628F2();
                SuspendingPointerInputModifierNode suspendingPointerInputModifierNode2 = this.pointerInputNode;
                if (suspendingPointerInputModifierNode2 != null) {
                    m20004u2(suspendingPointerInputModifierNode2);
                }
                this.pointerInputNode = null;
            }
            shouldResetPointerInputHandling = true;
        }
        if (!Intrinsics.m151739e(this.interactionSource, interactionSource)) {
            m4628F2();
            this.interactionSource = interactionSource;
        }
        if (this.orientationLock != orientationLock) {
            this.orientationLock = orientationLock;
        } else {
            z2 = shouldResetPointerInputHandling;
        }
        if (!z2 || (suspendingPointerInputModifierNode = this.pointerInputNode) == null) {
            return;
        }
        suspendingPointerInputModifierNode.mo19504i1();
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        this.isListeningForEvents = false;
        m4628F2();
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.pointerInputNode;
        if (suspendingPointerInputModifierNode != null) {
            suspendingPointerInputModifierNode.mo3794u0();
        }
    }
}
