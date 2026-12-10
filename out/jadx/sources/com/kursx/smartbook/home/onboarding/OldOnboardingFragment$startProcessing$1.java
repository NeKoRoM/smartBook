package com.kursx.smartbook.home.onboarding;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.onboarding.OldOnboardingFragment$startProcessing$1", m151441f = "OldOnboardingFragment.kt", m151442l = {123}, m151443m = "invokeSuspend")
final class OldOnboardingFragment$startProcessing$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110043l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OldOnboardingFragment f110044m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f110045n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldOnboardingFragment$startProcessing$1(OldOnboardingFragment oldOnboardingFragment, List list, Continuation continuation) {
        super(2, continuation);
        this.f110044m = oldOnboardingFragment;
        this.f110045n = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldOnboardingFragment$startProcessing$1(this.f110044m, this.f110045n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((OldOnboardingFragment$startProcessing$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110043l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OnboardingViewModel onboardingViewModelM103293o0 = this.f110044m.m103293o0();
            List list = this.f110045n;
            this.f110043l = 1;
            if (onboardingViewModelM103293o0.m103320g(list, this) == objF) {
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
