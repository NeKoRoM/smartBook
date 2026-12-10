package com.kursx.smartbook.trial;

import com.arkivanov.decompose.ComponentContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class TrialRootComponent$childStack$1 extends FunctionReferenceImpl implements Function2<TrialRootComponent.Configuration, ComponentContext, TrialRootComponent.Child> {
    TrialRootComponent$childStack$1(Object obj) {
        super(2, obj, TrialRootComponent.class, "createChild", "createChild(Lcom/kursx/smartbook/trial/TrialRootComponent$Configuration;Lcom/arkivanov/decompose/ComponentContext;)Lcom/kursx/smartbook/trial/TrialRootComponent$Child;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final TrialRootComponent.Child invoke(TrialRootComponent.Configuration p2, ComponentContext p3) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        return ((TrialRootComponent) this.receiver).m110938i(p2, p3);
    }
}
