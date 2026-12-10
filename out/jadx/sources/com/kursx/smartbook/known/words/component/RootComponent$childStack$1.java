package com.kursx.smartbook.known.words.component;

import com.arkivanov.decompose.ComponentContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class RootComponent$childStack$1 extends FunctionReferenceImpl implements Function2<RootComponent.Configuration, ComponentContext, RootComponent.Child> {
    RootComponent$childStack$1(Object obj) {
        super(2, obj, RootComponent.class, "createChild", "createChild(Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration;Lcom/arkivanov/decompose/ComponentContext;)Lcom/kursx/smartbook/known/words/component/RootComponent$Child;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final RootComponent.Child invoke(RootComponent.Configuration p2, ComponentContext p3) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        return ((RootComponent) this.receiver).m103790l(p2, p3);
    }
}
