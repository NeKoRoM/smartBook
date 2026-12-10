package com.arkivanov.mvikotlin.core.binder;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class BinderExtKt$attachTo$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: M */
    public final void m55203M() {
        ((Binder) this.receiver).start();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m55203M();
        return Unit.f175455a;
    }
}
