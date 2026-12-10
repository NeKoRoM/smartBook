package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.A */
/* JADX INFO: loaded from: classes14.dex */
public final class C23329A extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24458t f162932a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23329A(C24458t c24458t) {
        super(1);
        this.f162932a = c24458t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f162932a.f165737c = (byte[]) obj;
        return Unit.f175455a;
    }
}
