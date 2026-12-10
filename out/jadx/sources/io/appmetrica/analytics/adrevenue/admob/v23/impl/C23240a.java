package io.appmetrica.analytics.adrevenue.admob.v23.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.adrevenue.admob.v23.impl.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C23240a implements ModuleAdRevenueProcessor {

    /* JADX INFO: renamed from: a */
    public final ArrayList f162644a;

    public C23240a(@NonNull C23241b c23241b, @NonNull ClientContext clientContext) {
        ArrayList arrayList = new ArrayList();
        this.f162644a = arrayList;
        arrayList.add(new C23243d(c23241b, clientContext));
        arrayList.add(new C23245f(c23241b, clientContext));
        arrayList.add(new C23246g(c23241b, clientContext));
        arrayList.add(new C23247h(c23241b, clientContext));
        arrayList.add(new C23248i(c23241b, clientContext));
        arrayList.add(new C23242c(c23241b, clientContext));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    @NonNull
    public final String getDescription() {
        return "AdMob";
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final boolean process(Object... objArr) {
        Iterator it = this.f162644a.iterator();
        while (it.hasNext()) {
            if (((ModuleAdRevenueProcessor) it.next()).process(objArr)) {
                return true;
            }
        }
        return false;
    }
}
