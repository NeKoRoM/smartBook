package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z */
/* JADX INFO: loaded from: classes12.dex */
public final class C24614z extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24458t f166041a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24614z(C24458t c24458t) {
        super(1);
        this.f166041a = c24458t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f166041a.f165744j = (byte[]) obj;
        return Unit.f175455a;
    }
}
