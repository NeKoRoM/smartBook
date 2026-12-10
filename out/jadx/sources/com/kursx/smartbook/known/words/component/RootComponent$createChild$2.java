package com.kursx.smartbook.known.words.component;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class RootComponent$createChild$2 extends FunctionReferenceImpl implements Function1<AddKnownWordsComponent.Output, Unit> {
    RootComponent$createChild$2(Object obj) {
        super(1, obj, RootComponent.class, "onAddKnownWordsOutput", "onAddKnownWordsOutput(Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m103811M(AddKnownWordsComponent.Output p2) {
        Intrinsics.m151744j(p2, "p0");
        ((RootComponent) this.receiver).m103791n(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m103811M((AddKnownWordsComponent.Output) obj);
        return Unit.f175455a;
    }
}
