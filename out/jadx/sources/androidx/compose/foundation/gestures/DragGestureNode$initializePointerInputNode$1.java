package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.util.VelocityTracker;
import androidx.compose.p005ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.unit.VelocityKt;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1", m151441f = "Draggable.kt", m151442l = {IronSourceError.ERROR_PLACEMENT_CAPPED}, m151443m = "invokeSuspend")
final class DragGestureNode$initializePointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6594l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6595m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DragGestureNode f6596n;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", m151441f = "Draggable.kt", m151442l = {IronSourceError.ERROR_CAPPED_PER_SESSION}, m151443m = "invokeSuspend")
    static final class C06301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6597l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6598m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DragGestureNode f6599n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ PointerInputScope f6600o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Function3 f6601p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Function1 f6602q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ Function0 f6603r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ Function0 f6604s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ Function2 f6605t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06301(DragGestureNode dragGestureNode, PointerInputScope pointerInputScope, Function3 function3, Function1 function1, Function0 function0, Function0 function2, Function2 function4, Continuation continuation) {
            super(2, continuation);
            this.f6599n = dragGestureNode;
            this.f6600o = pointerInputScope;
            this.f6601p = function3;
            this.f6602q = function1;
            this.f6603r = function0;
            this.f6604s = function2;
            this.f6605t = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06301 c06301 = new C06301(this.f6599n, this.f6600o, this.f6601p, this.f6602q, this.f6603r, this.f6604s, this.f6605t, continuation);
            c06301.f6598m = obj;
            return c06301;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C06301) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004e  */
        /* JADX WARN: Code duplicated, block: B:25:0x0060  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            CancellationException e3;
            Channel channel;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6597l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f6598m;
                try {
                    Orientation orientation = this.f6599n.orientationLock;
                    PointerInputScope pointerInputScope = this.f6600o;
                    Function3 function3 = this.f6601p;
                    Function1 function1 = this.f6602q;
                    Function0 function0 = this.f6603r;
                    Function0 function2 = this.f6604s;
                    Function2 function4 = this.f6605t;
                    this.f6598m = coroutineScope2;
                    this.f6597l = 1;
                    if (DragGestureDetectorKt.m4590l(pointerInputScope, function3, function1, function0, function2, orientation, function4, this) == objF) {
                        return objF;
                    }
                } catch (CancellationException e4) {
                    coroutineScope = coroutineScope2;
                    e3 = e4;
                    channel = this.f6599n.channel;
                    if (channel != null) {
                        ChannelResult.m158893b(channel.mo147629A(DragEvent.DragCancelled.f6432a));
                    }
                    if (!CoroutineScopeKt.m158415i(coroutineScope)) {
                        throw e3;
                    }
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.f6598m;
                try {
                    ResultKt.m150695b(obj);
                } catch (CancellationException e5) {
                    e3 = e5;
                    channel = this.f6599n.channel;
                    if (channel != null) {
                        ChannelResult.m158893b(channel.mo147629A(DragEvent.DragCancelled.f6432a));
                    }
                    if (!CoroutineScopeKt.m158415i(coroutineScope)) {
                        throw e3;
                    }
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureNode$initializePointerInputNode$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.f6596n = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureNode$initializePointerInputNode$1 dragGestureNode$initializePointerInputNode$1 = new DragGestureNode$initializePointerInputNode$1(this.f6596n, continuation);
        dragGestureNode$initializePointerInputNode$1.f6595m = obj;
        return dragGestureNode$initializePointerInputNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((DragGestureNode$initializePointerInputNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6594l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f6595m;
            final VelocityTracker velocityTracker = new VelocityTracker();
            final DragGestureNode dragGestureNode = this.f6596n;
            Function3<PointerInputChange, PointerInputChange, Offset, Unit> function3 = new Function3<PointerInputChange, PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragStart$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m4636b(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, long j3) {
                    if (((Boolean) dragGestureNode.getCanDrag().invoke(pointerInputChange)).booleanValue()) {
                        if (!dragGestureNode.isListeningForEvents) {
                            if (dragGestureNode.channel == null) {
                                dragGestureNode.channel = ChannelKt.m158891b(Integer.MAX_VALUE, null, null, 6, null);
                            }
                            dragGestureNode.m4623Q2();
                        }
                        VelocityTrackerKt.m19553c(velocityTracker, pointerInputChange);
                        long jM17466q = Offset.m17466q(pointerInputChange2.getPosition(), j3);
                        Channel channel = dragGestureNode.channel;
                        if (channel != null) {
                            ChannelResult.m158893b(channel.mo147629A(new DragEvent.DragStarted(jM17466q, null)));
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    m4636b((PointerInputChange) obj2, (PointerInputChange) obj3, ((Offset) obj4).getPackedValue());
                    return Unit.f175455a;
                }
            };
            final DragGestureNode dragGestureNode2 = this.f6596n;
            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragEnd$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4635b(PointerInputChange pointerInputChange) {
                    VelocityTrackerKt.m19553c(velocityTracker, pointerInputChange);
                    float fMo20252h = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.m19983a(dragGestureNode2, CompositionLocalsKt.m21172r())).mo20252h();
                    long jM19539c = velocityTracker.m19539c(VelocityKt.m23700a(fMo20252h, fMo20252h));
                    velocityTracker.m19542f();
                    Channel channel = dragGestureNode2.channel;
                    if (channel != null) {
                        ChannelResult.m158893b(channel.mo147629A(new DragEvent.DragStopped(DraggableKt.m4683l(jM19539c), null)));
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4635b((PointerInputChange) obj2);
                    return Unit.f175455a;
                }
            };
            final DragGestureNode dragGestureNode3 = this.f6596n;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragCancel$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168124invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168124invoke() {
                    Channel channel = dragGestureNode3.channel;
                    if (channel != null) {
                        ChannelResult.m158893b(channel.mo147629A(DragEvent.DragCancelled.f6432a));
                    }
                }
            };
            final DragGestureNode dragGestureNode4 = this.f6596n;
            Function0<Boolean> function2 = new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$shouldAwaitTouchSlop$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(!dragGestureNode4.getStartDragImmediately());
                }
            };
            final DragGestureNode dragGestureNode5 = this.f6596n;
            C06301 c06301 = new C06301(this.f6596n, pointerInputScope, function3, function1, function0, function2, new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDrag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4634b(PointerInputChange pointerInputChange, long j3) {
                    VelocityTrackerKt.m19553c(velocityTracker, pointerInputChange);
                    Channel channel = dragGestureNode5.channel;
                    if (channel != null) {
                        ChannelResult.m158893b(channel.mo147629A(new DragEvent.DragDelta(j3, null)));
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m4634b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                    return Unit.f175455a;
                }
            }, null);
            this.f6594l = 1;
            if (CoroutineScopeKt.m158413g(c06301, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
