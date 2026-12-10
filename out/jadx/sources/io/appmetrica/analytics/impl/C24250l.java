package io.appmetrica.analytics.impl;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C24250l implements InterfaceC24302n {

    /* JADX INFO: renamed from: a */
    public final HashSet f165241a = new HashSet();

    public C24250l(@NonNull C24354p c24354p) {
        c24354p.m145648a(this, new EnumC24276m[0]);
    }

    /* JADX INFO: renamed from: a */
    public final void m145414a(@NonNull Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f165241a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C24425ri) ((InterfaceC24224k) it.next())).m145772a(activity);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24302n
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo144576a(@NonNull Activity activity, @NonNull EnumC24276m enumC24276m) {
        C24385q4.m145682i().f165552c.m145160a().execute(new RunnableC24198j(this, activity));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145415a(@NonNull InterfaceC24224k interfaceC24224k) {
        this.f165241a.add(interfaceC24224k);
    }
}
