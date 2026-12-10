package com.kursx.smartbook.onboarding;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class RootComponent$createChild$1 extends FunctionReferenceImpl implements Function1<OnboardingComponent.Output, Unit> {
    RootComponent$createChild$1(Object obj) {
        super(1, obj, RootComponent.class, "onKnownWordsOutput", "onKnownWordsOutput(Lcom/kursx/smartbook/onboarding/OnboardingComponent$Output;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m104600M(OnboardingComponent.Output p2) {
        Intrinsics.m151744j(p2, "p0");
        ((RootComponent) this.receiver).m104589k(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m104600M((OnboardingComponent.Output) obj);
        return Unit.f175455a;
    }
}
