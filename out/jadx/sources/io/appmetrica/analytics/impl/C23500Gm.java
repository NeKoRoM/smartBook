package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gm */
/* JADX INFO: loaded from: classes8.dex */
public final class C23500Gm {

    /* JADX INFO: renamed from: a */
    public final C23840V3 f163299a;

    /* JADX INFO: renamed from: b */
    public final C24612yn f163300b;

    /* JADX INFO: renamed from: c */
    public final ConjunctiveCompositeThreadSafeToggle f163301c;

    public C23500Gm(Toggle toggle) {
        C23840V3 c23840v3 = new C23840V3(C24235ka.m145367h().m145391w());
        this.f163299a = c23840v3;
        C24612yn c24612yn = new C24612yn();
        this.f163300b = c24612yn;
        this.f163301c = new ConjunctiveCompositeThreadSafeToggle(CollectionsKt.m151045q(c23840v3, c24612yn, toggle == null ? new C24430rn() : toggle), "loc-def");
    }
}
