package com.kursx.smartbook.onboarding.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.arkivanov.decompose.Child;
import com.kursx.smartbook.onboarding.RootComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class OnboardingRootContentKt$OnboardingRootContent$1 implements Function3<Child.Created<? extends Object, ? extends RootComponent.Child>, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f112127b;

    /* JADX INFO: renamed from: b */
    public final void m104611b(Child.Created child, Composer composer, int i3) {
        Intrinsics.m151744j(child, "child");
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-511225698, i3, -1, "com.kursx.smartbook.onboarding.view.OnboardingRootContent.<anonymous> (OnboardingRootContent.kt:12)");
        }
        RootComponent.Child child2 = (RootComponent.Child) child.getInstance();
        if (!(child2 instanceof RootComponent.Child.Onboarding)) {
            throw new NoWhenBranchMatchedException();
        }
        OnboardingScreenKt.m104659b(((RootComponent.Child.Onboarding) child2).getComponent(), this.f112127b, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m104611b((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
