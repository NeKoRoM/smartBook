package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.core.Animatable;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$animate$2", m151441f = "AndroidPredictiveBackAnimatable.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "invokeSuspend")
final class AndroidPredictiveBackAnimatable$animate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61350l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AndroidPredictiveBackAnimatable f61351m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BackEvent f61352n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidPredictiveBackAnimatable$animate$2(AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable, BackEvent backEvent, Continuation continuation) {
        super(2, continuation);
        this.f61351m = androidPredictiveBackAnimatable;
        this.f61352n = backEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidPredictiveBackAnimatable$animate$2(this.f61351m, this.f61352n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AndroidPredictiveBackAnimatable$animate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61350l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Animatable animatable = this.f61351m.exitProgressAnimatable;
            Float fM151436d = Boxing.m151436d(this.f61351m.m54759q(this.f61352n.getProgress()));
            this.f61350l = 1;
            if (Animatable.m3181f(animatable, fM151436d, null, null, null, this, 14, null) == objF) {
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
