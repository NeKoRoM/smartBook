package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", m151441f = "FloatingActionButton.kt", m151442l = {538}, m151443m = "invokeSuspend")
final class FloatingActionButtonElevation$animateElevation$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f18063l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FloatingActionButtonElevationAnimatable f18064m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FloatingActionButtonElevation f18065n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevation$animateElevation$1$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, FloatingActionButtonElevation floatingActionButtonElevation, Continuation continuation) {
        super(2, continuation);
        this.f18064m = floatingActionButtonElevationAnimatable;
        this.f18065n = floatingActionButtonElevation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FloatingActionButtonElevation$animateElevation$1$1(this.f18064m, this.f18065n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FloatingActionButtonElevation$animateElevation$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f18063l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = this.f18064m;
            float f3 = this.f18065n.defaultElevation;
            float f4 = this.f18065n.pressedElevation;
            float f5 = this.f18065n.hoveredElevation;
            float f6 = this.f18065n.focusedElevation;
            this.f18063l = 1;
            if (floatingActionButtonElevationAnimatable.m11811f(f3, f4, f5, f6, this) == objF) {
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
