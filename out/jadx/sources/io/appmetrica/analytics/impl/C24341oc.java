package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oc */
/* JADX INFO: loaded from: classes2.dex */
public class C24341oc {

    /* JADX INFO: renamed from: a */
    public final Map f165471a;

    /* JADX INFO: renamed from: b */
    public final Object f165472b;

    public C24341oc(Object obj) {
        this(new HashMap(), obj);
    }

    public C24341oc(HashMap map, Object obj) {
        this.f165471a = map;
        this.f165472b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m145616a(Object obj) {
        Object obj2 = this.f165471a.get(obj);
        return obj2 == null ? this.f165472b : obj2;
    }

    /* JADX INFO: renamed from: a */
    public final void m145617a(Object obj, Object obj2) {
        this.f165471a.put(obj, obj2);
    }
}
