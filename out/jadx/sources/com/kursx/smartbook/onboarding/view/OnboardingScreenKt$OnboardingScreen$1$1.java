package com.kursx.smartbook.onboarding.view;

import com.kursx.smartbook.onboarding.OnboardingComponent;
import com.kursx.smartbook.onboarding.OnboardingStore;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.onboarding.view.OnboardingScreenKt$OnboardingScreen$1$1", m151441f = "OnboardingScreen.kt", m151442l = {21}, m151443m = "invokeSuspend")
final class OnboardingScreenKt$OnboardingScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112150l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OnboardingComponent f112151m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f112152n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingScreenKt$OnboardingScreen$1$1(OnboardingComponent onboardingComponent, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f112151m = onboardingComponent;
        this.f112152n = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnboardingScreenKt$OnboardingScreen$1$1(this.f112151m, this.f112152n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OnboardingScreenKt$OnboardingScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112150l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow labels = this.f112151m.getLabels();
            final Function0 function0 = this.f112152n;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenKt$OnboardingScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(OnboardingStore.Effect effect, Continuation continuation) {
                    if (!Intrinsics.m151739e(effect, OnboardingStore.Effect.CloseScreen.f112039a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    function0.invoke();
                    return Unit.f175455a;
                }
            };
            this.f112150l = 1;
            if (labels.collect(flowCollector, this) == objF) {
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
