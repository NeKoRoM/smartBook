package com.arkivanov.mvikotlin.core.binder;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class BinderExtKt$attachTo$5 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: M */
    public final void m55207M() {
        ((Binder) this.receiver).start();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m55207M();
        return Unit.f175455a;
    }
}
