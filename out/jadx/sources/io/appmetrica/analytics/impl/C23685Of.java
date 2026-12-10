package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceReferrer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Of */
/* JADX INFO: loaded from: classes14.dex */
public final class C23685Of {

    /* JADX INFO: renamed from: a */
    public final String f163654a;

    /* JADX INFO: renamed from: b */
    public final String f163655b;

    /* JADX INFO: renamed from: c */
    public final C24451si f163656c;

    public C23685Of(ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new C24451si(eCommerceReferrer.getScreen()));
    }

    public C23685Of(String str, String str2, C24451si c24451si) {
        this.f163654a = str;
        this.f163655b = str2;
        this.f163656c = c24451si;
    }

    public final String toString() {
        return "ReferrerWrapper{type='" + this.f163654a + "', identifier='" + this.f163655b + "', screen=" + this.f163656c + '}';
    }
}
