package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackDispatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultChildBackHandler$parentCallback$4 extends AdaptedFunctionReference implements Function0<Unit> {
    DefaultChildBackHandler$parentCallback$4(Object obj) {
        super(0, obj, BackDispatcher.class, "back", "back()Z", 8);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168327invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168327invoke() {
        ((BackDispatcher) this.receiver).mo55095c();
    }
}
