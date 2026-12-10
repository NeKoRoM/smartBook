package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y */
/* JADX INFO: loaded from: classes12.dex */
public final class C24588y extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24458t f165975a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24588y(C24458t c24458t) {
        super(1);
        this.f165975a = c24458t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f165975a.f165741g = (byte[]) obj;
        return Unit.f175455a;
    }
}
