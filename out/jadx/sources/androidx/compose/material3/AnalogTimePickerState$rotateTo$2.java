package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", m151441f = "TimePicker.kt", m151442l = {803, 806}, m151443m = "invokeSuspend")
final class AnalogTimePickerState$rotateTo$2 extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f15837l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnalogTimePickerState f15838m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f15839n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f15840o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnalogTimePickerState$rotateTo$2(AnalogTimePickerState analogTimePickerState, float f3, boolean z2, Continuation continuation) {
        super(1, continuation);
        this.f15838m = analogTimePickerState;
        this.f15839n = f3;
        this.f15840o = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new AnalogTimePickerState$rotateTo$2(this.f15838m, this.f15839n, this.f15840o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((AnalogTimePickerState$rotateTo$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f15837l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (TimePickerSelectionMode.m13357f(this.f15838m.mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a())) {
                AnalogTimePickerState analogTimePickerState = this.f15838m;
                analogTimePickerState.hourAngle = (analogTimePickerState.m10729D(this.f15839n) % 12) * 0.5235988f;
                TimePickerState state = this.f15838m.getState();
                AnalogTimePickerState analogTimePickerState2 = this.f15838m;
                state.mo10752f((analogTimePickerState2.m10729D(analogTimePickerState2.hourAngle) % 12) + (this.f15838m.mo10748b() ? 12 : 0));
            } else {
                AnalogTimePickerState analogTimePickerState3 = this.f15838m;
                analogTimePickerState3.minuteAngle = analogTimePickerState3.m10730E(this.f15839n) * 0.10471976f;
                TimePickerState state2 = this.f15838m.getState();
                AnalogTimePickerState analogTimePickerState4 = this.f15838m;
                state2.mo10753g(analogTimePickerState4.m10730E(analogTimePickerState4.minuteAngle));
            }
            if (this.f15840o) {
                AnalogTimePickerState analogTimePickerState5 = this.f15838m;
                float fM10741t = analogTimePickerState5.m10741t(analogTimePickerState5.m10744z(this.f15839n));
                Animatable animatable = this.f15838m.anim;
                Float fM151436d = Boxing.m151436d(fM10741t);
                SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(1.0f, 700.0f, null, 4, null);
                this.f15837l = 2;
                Object objM3181f = Animatable.m3181f(animatable, fM151436d, springSpecM3256l, null, null, this, 12, null);
                return objM3181f == objF ? objF : objM3181f;
            }
            Animatable animatable2 = this.f15838m.anim;
            Float fM151436d2 = Boxing.m151436d(this.f15838m.m10744z(this.f15839n));
            this.f15837l = 1;
            if (animatable2.m3196t(fM151436d2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                return obj;
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
