package io.appmetrica.analytics.billingv6.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.m */
/* JADX INFO: loaded from: classes10.dex */
public final class C23275m extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f162698a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f162699b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23278p f162700c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23275m(LinkedHashMap linkedHashMap, Map map, C23278p c23278p) {
        super(0);
        this.f162698a = linkedHashMap;
        this.f162699b = map;
        this.f162700c = c23278p;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map map = this.f162698a;
        Map map2 = this.f162699b;
        C23278p c23278p = this.f162700c;
        C23282t.m143902a(map, map2, c23278p.f162709d, c23278p.f162708c.getBillingInfoManager());
        return Unit.f175455a;
    }
}
