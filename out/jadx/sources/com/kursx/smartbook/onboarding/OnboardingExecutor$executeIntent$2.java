package com.kursx.smartbook.onboarding;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.prefs.SBKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.onboarding.OnboardingExecutor$executeIntent$2", m151441f = "OnboardingExecutor.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
final class OnboardingExecutor$executeIntent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112017l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OnboardingExecutor f112018m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingExecutor$executeIntent$2(OnboardingExecutor onboardingExecutor, Continuation continuation) {
        super(2, continuation);
        this.f112018m = onboardingExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnboardingExecutor$executeIntent$2(this.f112018m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OnboardingExecutor$executeIntent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112017l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CommonRouter commonRouter = this.f112018m.commonRouter;
            List listM104955q = this.f112018m.preferences.m104955q(SBKey.PREFERRED_LANGUAGES.f112642c, "");
            this.f112017l = 1;
            if (commonRouter.mo101019b(listM104955q, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f112018m.m55285f(OnboardingStore.Effect.CloseScreen.f112039a);
        return Unit.f175455a;
    }
}
