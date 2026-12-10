package com.kursx.smartbook.trial.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.arkivanov.decompose.Child;
import com.kursx.smartbook.trial.TrialRootComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class TrialRootContentKt$TrialRootContent$1 implements Function3<Child.Created<? extends Object, ? extends TrialRootComponent.Child>, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f121173b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f121174c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function0 f121175d;

    /* JADX INFO: renamed from: b */
    public final void m110967b(Child.Created child, Composer composer, int i3) {
        Intrinsics.m151744j(child, "child");
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-226350230, i3, -1, "com.kursx.smartbook.trial.view.TrialRootContent.<anonymous> (TrialRootContent.kt:14)");
        }
        TrialRootComponent.Child child2 = (TrialRootComponent.Child) child.getInstance();
        if (!(child2 instanceof TrialRootComponent.Child.Trial)) {
            throw new NoWhenBranchMatchedException();
        }
        TrialScreenKt.m110979e(((TrialRootComponent.Child.Trial) child2).getComponent(), this.f121173b, this.f121174c, this.f121175d, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m110967b((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
