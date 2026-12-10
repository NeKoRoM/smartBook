package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", m151441f = "TimePicker.kt", m151442l = {1456}, m151443m = "invokeSuspend")
final class ClockDialNode$pointerInputDragNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f16873l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f16874m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ClockDialNode f16875n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClockDialNode$pointerInputDragNode$1(ClockDialNode clockDialNode, Continuation continuation) {
        super(2, continuation);
        this.f16875n = clockDialNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClockDialNode$pointerInputDragNode$1 clockDialNode$pointerInputDragNode$1 = new ClockDialNode$pointerInputDragNode$1(this.f16875n, continuation);
        clockDialNode$pointerInputDragNode$1.f16874m = obj;
        return clockDialNode$pointerInputDragNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((ClockDialNode$pointerInputDragNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f16873l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f16874m;
            final ClockDialNode clockDialNode = this.f16875n;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.1

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes5.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", m151441f = "TimePicker.kt", m151442l = {1462}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f16877l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ ClockDialNode f16878m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ClockDialNode clockDialNode, Continuation continuation) {
                        super(2, continuation);
                        this.f16878m = clockDialNode;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.f16878m, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f16877l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            if (this.f16878m.autoSwitchToMinute) {
                                this.f16878m.state.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
                            }
                            AnalogTimePickerState analogTimePickerState = this.f16878m.state;
                            this.f16877l = 1;
                            if (analogTimePickerState.m10745A(this) == objF) {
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

                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168198invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168198invoke() {
                    BuildersKt__Builders_commonKt.m158294d(clockDialNode.m16944R1(), null, null, new AnonymousClass1(clockDialNode, null), 3, null);
                }
            };
            final ClockDialNode clockDialNode2 = this.f16875n;
            Function2<PointerInputChange, Offset, Unit> function2 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.2

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes10.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", m151441f = "TimePicker.kt", m151442l = {1469}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f16880l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ ClockDialNode f16881m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ long f16882n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ClockDialNode clockDialNode, long j3, Continuation continuation) {
                        super(2, continuation);
                        this.f16881m = clockDialNode;
                        this.f16882n = j3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.f16881m, this.f16882n, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f16880l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            this.f16881m.offsetX += Offset.m17462m(this.f16882n);
                            this.f16881m.offsetY += Offset.m17463n(this.f16882n);
                            AnalogTimePickerState analogTimePickerState = this.f16881m.state;
                            float fM13257h0 = TimePickerKt.m13257h0(this.f16881m.offsetY - IntOffset.m23602i(this.f16881m.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER java.lang.String), this.f16881m.offsetX - IntOffset.m23601h(this.f16881m.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER java.lang.String));
                            this.f16880l = 1;
                            if (AnalogTimePickerState.m10728C(analogTimePickerState, fM13257h0, false, this, 2, null) == objF) {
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

                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11123b(PointerInputChange pointerInputChange, long j3) {
                    BuildersKt__Builders_commonKt.m158294d(clockDialNode2.m16944R1(), null, null, new AnonymousClass1(clockDialNode2, j3, null), 3, null);
                    TimePickerKt.m13267m0(clockDialNode2.state, clockDialNode2.offsetX, clockDialNode2.offsetY, clockDialNode2.m11117F2(), clockDialNode2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER java.lang.String);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m11123b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f16873l = 1;
            if (DragGestureDetectorKt.m4591m(pointerInputScope, null, function0, null, function2, this, 5, null) == objF) {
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
