package androidx.compose.material;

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
@DebugMetadata(m151440c = "androidx.compose.material.SliderDraggableState$drag$2", m151441f = "Slider.kt", m151442l = {1192}, m151443m = "invokeSuspend")
final class SliderDraggableState$drag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14063l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SliderDraggableState f14064m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f14065n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f14066o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderDraggableState$drag$2(SliderDraggableState sliderDraggableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f14064m = sliderDraggableState;
        this.f14065n = mutatePriority;
        this.f14066o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderDraggableState$drag$2(this.f14064m, this.f14065n, this.f14066o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SliderDraggableState$drag$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f14063l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f14064m.m10025h(true);
            MutatorMutex mutatorMutex = this.f14064m.scrollMutex;
            DragScope dragScope = this.f14064m.dragScope;
            MutatePriority mutatePriority = this.f14065n;
            Function2 function2 = this.f14066o;
            this.f14063l = 1;
            if (mutatorMutex.m4178f(dragScope, mutatePriority, function2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f14064m.m10025h(false);
        return Unit.f175455a;
    }
}
