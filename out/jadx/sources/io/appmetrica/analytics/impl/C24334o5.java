package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24334o5 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C24334o5 f165448a = new C24334o5();

    public C24334o5() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ModuleAdRevenueProcessor) obj).getDescription();
    }
}
