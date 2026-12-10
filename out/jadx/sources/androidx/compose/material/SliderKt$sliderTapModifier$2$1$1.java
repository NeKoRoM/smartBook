package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.GestureCancellationException;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1", m151441f = "Slider.kt", m151442l = {919}, m151443m = "invokeSuspend")
final class SliderKt$sliderTapModifier$2$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14328l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f14329m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f14330n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f14331o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableState f14332p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ State f14333q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ CoroutineScope f14334r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ DraggableState f14335s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ State f14336t;

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "pos", "Landroidx/compose/ui/geometry/Offset;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$1", m151441f = "Slider.kt", m151442l = {924}, m151443m = "invokeSuspend")
    static final class C10981 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f14337l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f14338m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ long f14339n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f14340o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ float f14341p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ MutableState f14342q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ State f14343r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10981(boolean z2, float f3, MutableState mutableState, State state, Continuation continuation) {
            super(3, continuation);
            this.f14340o = z2;
            this.f14341p = f3;
            this.f14342q = mutableState;
            this.f14343r = state;
        }

        /* JADX INFO: renamed from: g */
        public final Object m10104g(PressGestureScope pressGestureScope, long j3, Continuation continuation) {
            C10981 c10981 = new C10981(this.f14340o, this.f14341p, this.f14342q, this.f14343r, continuation);
            c10981.f14338m = pressGestureScope;
            c10981.f14339n = j3;
            return c10981.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m10104g((PressGestureScope) obj, ((Offset) obj2).getPackedValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f14337l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    PressGestureScope pressGestureScope = (PressGestureScope) this.f14338m;
                    long j3 = this.f14339n;
                    this.f14342q.setValue(Boxing.m151436d((this.f14340o ? this.f14341p - Offset.m17462m(j3) : Offset.m17462m(j3)) - ((Number) this.f14343r.getValue()).floatValue()));
                    this.f14337l = 1;
                    if (pressGestureScope.mo4708t1(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            } catch (GestureCancellationException unused) {
                this.f14342q.setValue(Boxing.m151436d(0.0f));
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$sliderTapModifier$2$1$1(boolean z2, float f3, MutableState mutableState, State state, CoroutineScope coroutineScope, DraggableState draggableState, State state2, Continuation continuation) {
        super(2, continuation);
        this.f14330n = z2;
        this.f14331o = f3;
        this.f14332p = mutableState;
        this.f14333q = state;
        this.f14334r = coroutineScope;
        this.f14335s = draggableState;
        this.f14336t = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SliderKt$sliderTapModifier$2$1$1 sliderKt$sliderTapModifier$2$1$1 = new SliderKt$sliderTapModifier$2$1$1(this.f14330n, this.f14331o, this.f14332p, this.f14333q, this.f14334r, this.f14335s, this.f14336t, continuation);
        sliderKt$sliderTapModifier$2$1$1.f14329m = obj;
        return sliderKt$sliderTapModifier$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((SliderKt$sliderTapModifier$2$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f14328l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f14329m;
            C10981 c10981 = new C10981(this.f14330n, this.f14331o, this.f14332p, this.f14333q, null);
            final CoroutineScope coroutineScope = this.f14334r;
            final DraggableState draggableState = this.f14335s;
            final State state = this.f14336t;
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1.2

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes2.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1", m151441f = "Slider.kt", m151442l = {931}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f14347l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ DraggableState f14348m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ State f14349n;

                    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: loaded from: classes4.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/DragScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1$1", m151441f = "Slider.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C282261 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f14350l;

                        /* JADX INFO: renamed from: m */
                        private /* synthetic */ Object f14351m;

                        C282261(Continuation continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            C282261 c282261 = new C282261(continuation);
                            c282261.f14351m = obj;
                            return c282261;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(DragScope dragScope, Continuation continuation) {
                            return ((C282261) create(dragScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f14350l != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                            ((DragScope) this.f14351m).mo4554a(0.0f);
                            return Unit.f175455a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(DraggableState draggableState, State state, Continuation continuation) {
                        super(2, continuation);
                        this.f14348m = draggableState;
                        this.f14349n = state;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.f14348m, this.f14349n, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f14347l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            DraggableState draggableState = this.f14348m;
                            MutatePriority mutatePriority = MutatePriority.UserInput;
                            C282261 c282261 = new C282261(null);
                            this.f14347l = 1;
                            if (draggableState.mo4552b(mutatePriority, c282261, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                        ((Function1) this.f14349n.getValue()).invoke(Boxing.m151436d(0.0f));
                        return Unit.f175455a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10105b(long j3) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AnonymousClass1(draggableState, state, null), 3, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m10105b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f14328l = 1;
            if (TapGestureDetectorKt.m4806j(pointerInputScope, null, null, c10981, function1, this, 3, null) == objF) {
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
