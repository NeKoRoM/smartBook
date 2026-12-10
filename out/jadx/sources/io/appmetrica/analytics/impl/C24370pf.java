package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pf */
/* JADX INFO: loaded from: classes9.dex */
public final class C24370pf implements InterfaceC24266lf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24474tf f165529a;

    public C24370pf(C24474tf c24474tf) {
        this.f165529a = c24474tf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24266lf
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145447a() {
        C24474tf c24474tf = this.f165529a;
        ArrayList arrayList = c24474tf.f165777g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C23445Ef c23445Ef = (C23445Ef) obj;
            c24474tf.f165773c.getClass();
            String str = c23445Ef != null ? c23445Ef.f163173a : null;
            if (!(str == null || str.length() == 0)) {
                arrayList2.add(obj);
            }
        }
        c24474tf.m145837a(c24474tf.f165773c.m144409a(CollectionsKt.m151142r0(arrayList2)));
    }
}
