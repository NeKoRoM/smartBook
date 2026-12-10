package com.kursx.smartbook.onboarding;

import com.arkivanov.essenty.backhandler.AndroidBackHandlerKt;
import com.arkivanov.essenty.backhandler.BackCallbackKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1$1$1$1$1", m151441f = "OnboardingFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class OnboardingFragment$onCreateView$1$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112027l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OnboardingFragment f112028m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RootComponent.Child f112029n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingFragment$onCreateView$1$1$1$1$1$1(OnboardingFragment onboardingFragment, RootComponent.Child child, Continuation continuation) {
        super(2, continuation);
        this.f112028m = onboardingFragment;
        this.f112029n = child;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m104541i(RootComponent.Child child) {
        ((RootComponent.Child.Onboarding) child).getComponent().m104513i(OnboardingStore.Intent.Previous.f112048a);
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnboardingFragment$onCreateView$1$1$1$1$1$1(this.f112028m, this.f112029n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OnboardingFragment$onCreateView$1$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f112027l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        BackHandler backHandlerM55083a = AndroidBackHandlerKt.m55083a(this.f112028m.m104529X());
        final RootComponent.Child child = this.f112029n;
        backHandlerM55083a.mo54649b(BackCallbackKt.m55092a((31 & 1) != 0, (31 & 2) != 0 ? 0 : 0, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? null : null, new Function0() { // from class: com.kursx.smartbook.onboarding.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OnboardingFragment$onCreateView$1$1$1$1$1$1.m104541i(child);
            }
        }));
        return Unit.f175455a;
    }
}
