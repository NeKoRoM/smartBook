package com.kursx.smartbook.faq;

import com.arkivanov.decompose.ComponentContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class FaqRootComponent$childStack$1 extends FunctionReferenceImpl implements Function2<FaqRootComponent.Configuration, ComponentContext, FaqRootComponent.Child> {
    FaqRootComponent$childStack$1(Object obj) {
        super(2, obj, FaqRootComponent.class, "createChild", "createChild(Lcom/kursx/smartbook/faq/FaqRootComponent$Configuration;Lcom/arkivanov/decompose/ComponentContext;)Lcom/kursx/smartbook/faq/FaqRootComponent$Child;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final FaqRootComponent.Child invoke(FaqRootComponent.Configuration p2, ComponentContext p3) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        return ((FaqRootComponent) this.receiver).m102831i(p2, p3);
    }
}
