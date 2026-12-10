package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackDispatcher;
import com.arkivanov.essenty.backhandler.BackEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultChildBackHandler$parentCallback$1 extends AdaptedFunctionReference implements Function1<BackEvent, Unit> {
    DefaultChildBackHandler$parentCallback$1(Object obj) {
        super(1, obj, BackDispatcher.class, "startPredictiveBack", "startPredictiveBack(Lcom/arkivanov/essenty/backhandler/BackEvent;)Z", 8);
    }

    /* JADX INFO: renamed from: b */
    public final void m54653b(BackEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((BackDispatcher) this.receiver).mo55097g(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m54653b((BackEvent) obj);
        return Unit.f175455a;
    }
}
