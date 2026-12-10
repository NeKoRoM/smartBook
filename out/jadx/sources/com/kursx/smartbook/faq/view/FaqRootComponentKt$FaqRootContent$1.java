package com.kursx.smartbook.faq.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.arkivanov.decompose.Child;
import com.kursx.smartbook.faq.FaqRootComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FaqRootComponentKt$FaqRootContent$1 implements Function3<Child.Created<? extends Object, ? extends FaqRootComponent.Child>, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f109497b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function0 f109498c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function0 f109499d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Function1 f109500f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f109501g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function0 f109502h;

    /* JADX INFO: renamed from: b */
    public final void m102863b(Child.Created child, Composer composer, int i3) {
        Intrinsics.m151744j(child, "child");
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2098410558, i3, -1, "com.kursx.smartbook.faq.view.FaqRootContent.<anonymous> (FaqRootComponent.kt:17)");
        }
        FaqRootComponent.Child child2 = (FaqRootComponent.Child) child.getInstance();
        if (!(child2 instanceof FaqRootComponent.Child.Faq)) {
            throw new NoWhenBranchMatchedException();
        }
        FaqScreenKt.m102899l(((FaqRootComponent.Child.Faq) child2).getComponent(), this.f109497b, this.f109498c, this.f109499d, this.f109500f, this.f109501g, this.f109502h, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m102863b((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
