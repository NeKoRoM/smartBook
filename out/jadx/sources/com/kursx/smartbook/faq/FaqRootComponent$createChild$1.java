package com.kursx.smartbook.faq;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class FaqRootComponent$createChild$1 extends FunctionReferenceImpl implements Function1<FaqComponent.Output, Unit> {
    FaqRootComponent$createChild$1(Object obj) {
        super(1, obj, FaqRootComponent.class, "onKnownWordsOutput", "onKnownWordsOutput(Lcom/kursx/smartbook/faq/FaqComponent$Output;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m102843M(FaqComponent.Output p2) {
        Intrinsics.m151744j(p2, "p0");
        ((FaqRootComponent) this.receiver).m102832k(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m102843M((FaqComponent.Output) obj);
        return Unit.f175455a;
    }
}
