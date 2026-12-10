package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0002*\u00020\u0003\"\b\b\u0003\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "C", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimation$Handler$onBack$1", m151441f = "PredictiveBackAnimation.kt", m151442l = {183}, m151443m = "invokeSuspend")
final class PredictiveBackAnimation$Handler$onBack$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61456l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PredictiveBackAnimation.Handler f61457m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredictiveBackAnimation$Handler$onBack$1(PredictiveBackAnimation.Handler handler, Continuation continuation) {
        super(2, continuation);
        this.f61457m = handler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PredictiveBackAnimation$Handler$onBack$1(this.f61457m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PredictiveBackAnimation$Handler$onBack$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61456l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PredictiveBackAnimatable predictiveBackAnimatable = this.f61457m.animatable;
            if (predictiveBackAnimatable != null) {
                this.f61456l = 1;
                if (predictiveBackAnimatable.mo54769c(this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f61457m.animatable = null;
        this.f61457m.onBack.invoke();
        return Unit.f175455a;
    }
}
