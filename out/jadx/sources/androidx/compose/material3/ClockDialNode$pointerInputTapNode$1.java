package androidx.compose.material3;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1", m151441f = "TimePicker.kt", m151442l = {1439}, m151443m = "invokeSuspend")
final class ClockDialNode$pointerInputTapNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f16883l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f16884m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ClockDialNode f16885n;

    /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1 */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", m151441f = "TimePicker.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C11611 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f16886l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ long f16887m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ClockDialNode f16888n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11611(ClockDialNode clockDialNode, Continuation continuation) {
            super(3, continuation);
            this.f16888n = clockDialNode;
        }

        /* JADX INFO: renamed from: g */
        public final Object m11125g(PressGestureScope pressGestureScope, long j3, Continuation continuation) {
            C11611 c11611 = new C11611(this.f16888n, continuation);
            c11611.f16887m = j3;
            return c11611.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m11125g((PressGestureScope) obj, ((Offset) obj2).getPackedValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f16886l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            long j3 = this.f16887m;
            this.f16888n.offsetX = Offset.m17462m(j3);
            this.f16888n.offsetY = Offset.m17463n(j3);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClockDialNode$pointerInputTapNode$1(ClockDialNode clockDialNode, Continuation continuation) {
        super(2, continuation);
        this.f16885n = clockDialNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClockDialNode$pointerInputTapNode$1 clockDialNode$pointerInputTapNode$1 = new ClockDialNode$pointerInputTapNode$1(this.f16885n, continuation);
        clockDialNode$pointerInputTapNode$1.f16884m = obj;
        return clockDialNode$pointerInputTapNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((ClockDialNode$pointerInputTapNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f16883l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f16884m;
            C11611 c11611 = new C11611(this.f16885n, null);
            final ClockDialNode clockDialNode = this.f16885n;
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.material3.ClockDialNode$pointerInputTapNode$1.2

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes4.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1", m151441f = "TimePicker.kt", m151442l = {1446}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f16890l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ ClockDialNode f16891m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ long f16892n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ClockDialNode clockDialNode, long j3, Continuation continuation) {
                        super(2, continuation);
                        this.f16891m = clockDialNode;
                        this.f16892n = j3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.f16891m, this.f16892n, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f16890l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            AnalogTimePickerState analogTimePickerState = this.f16891m.state;
                            float fM17462m = Offset.m17462m(this.f16892n);
                            float fM17463n = Offset.m17463n(this.f16892n);
                            float fM11117F2 = this.f16891m.m11117F2();
                            boolean z2 = this.f16891m.autoSwitchToMinute;
                            long j3 = this.f16891m.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER java.lang.String;
                            this.f16890l = 1;
                            if (TimePickerKt.m13271o0(analogTimePickerState, fM17462m, fM17463n, fM11117F2, z2, j3, this) == objF) {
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
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m11126b(long j3) {
                    BuildersKt__Builders_commonKt.m158294d(clockDialNode.m16944R1(), null, null, new AnonymousClass1(clockDialNode, j3, null), 3, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m11126b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f16883l = 1;
            if (TapGestureDetectorKt.m4806j(pointerInputScope, null, null, c11611, function1, this, 3, null) == objF) {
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
