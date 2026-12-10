package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gk */
/* JADX INFO: loaded from: classes10.dex */
public final class C23498Gk {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23546Ik f163297a;

    public C23498Gk(C23546Ik c23546Ik) {
        this.f163297a = c23546Ik;
    }

    /* JADX INFO: renamed from: a */
    public final void m144204a(String str, EnumC23594Kk enumC23594Kk, C24139gl c24139gl) {
        ArrayList arrayList;
        synchronized (this.f163297a.f163416b) {
            try {
                Collection collection = (Collection) this.f163297a.f163415a.f165318a.get(str);
                arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC23761Rk) it.next()).mo144321a(enumC23594Kk, c24139gl);
        }
    }
}
