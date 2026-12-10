package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreutils.internal.services.FirstExecutionConditionServiceImpl;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C23296k extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UtilityServiceProvider f162796a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23296k(UtilityServiceProvider utilityServiceProvider) {
        super(0);
        this.f162796a = utilityServiceProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new FirstExecutionConditionServiceImpl(this.f162796a);
    }
}
