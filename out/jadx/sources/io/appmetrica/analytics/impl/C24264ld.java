package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ld */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C24264ld extends FunctionReferenceImpl implements Function1 {
    public C24264ld(C24290md c24290md) {
        super(1, c24290md, C24290md.class, "markCrashCompletedAndDeleteCompletedCrashes", "markCrashCompletedAndDeleteCompletedCrashes(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C24290md c24290md = (C24290md) this.receiver;
        c24290md.f165328a.markCrashCompleted((String) obj);
        c24290md.f165328a.deleteCompletedCrashes();
        return Unit.f175455a;
    }
}
