package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ma */
/* JADX INFO: loaded from: classes13.dex */
public final class C24287ma {

    /* JADX INFO: renamed from: a */
    public final HashMap f165318a;

    /* JADX INFO: renamed from: b */
    public final boolean f165319b;

    public C24287ma() {
        this(false);
    }

    public C24287ma(boolean z2) {
        this.f165318a = new HashMap();
        this.f165319b = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m145459a(Object obj, Object obj2) {
        Collection collection = (Collection) this.f165318a.get(obj);
        ArrayList arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        arrayList.add(obj2);
    }

    public final String toString() {
        return this.f165318a.toString();
    }
}
