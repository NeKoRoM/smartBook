package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SliderState$drag$2", m151441f = "Slider.kt", m151442l = {1972}, m151443m = "invokeSuspend")
final class SliderState$drag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f20527l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SliderState f20528m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f20529n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f20530o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderState$drag$2(SliderState sliderState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f20528m = sliderState;
        this.f20529n = mutatePriority;
        this.f20530o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderState$drag$2(this.f20528m, this.f20529n, this.f20530o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SliderState$drag$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f20527l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f20528m.m12860y(true);
            MutatorMutex mutatorMutex = this.f20528m.scrollMutex;
            DragScope dragScope = this.f20528m.dragScope;
            MutatePriority mutatePriority = this.f20529n;
            Function2 function2 = this.f20530o;
            this.f20527l = 1;
            if (mutatorMutex.m4178f(dragScope, mutatePriority, function2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f20528m.m12860y(false);
        return Unit.f175455a;
    }
}
