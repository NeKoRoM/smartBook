package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v */
/* JADX INFO: loaded from: classes13.dex */
public final class C24510v extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24458t f165854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24510v(C24458t c24458t) {
        super(1);
        this.f165854a = c24458t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f165854a.f165742h = (byte[]) obj;
        return Unit.f175455a;
    }
}
