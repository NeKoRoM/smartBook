package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wj */
/* JADX INFO: loaded from: classes14.dex */
public final class C24556wj extends AbstractC24497uc {

    /* JADX INFO: renamed from: a */
    public final C24456sn f165918a;

    public C24556wj() {
        this(C24235ka.m145367h().m145368A().m145945b());
    }

    public C24556wj(C24456sn c24456sn) {
        this.f165918a = c24456sn;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: a */
    public final void mo145355a(int i3) {
        C24456sn c24456sn = this.f165918a;
        synchronized (c24456sn) {
            C24508un c24508un = c24456sn.f165723a;
            c24508un.m145907a(c24508un.m145906a().put("last_migration_api_level", i3));
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: b */
    public final int mo145356b() {
        int iOptInt;
        C24456sn c24456sn = this.f165918a;
        synchronized (c24456sn) {
            iOptInt = c24456sn.f165723a.m145906a().optInt("last_migration_api_level", -1);
        }
        return iOptInt;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24497uc
    /* JADX INFO: renamed from: c */
    public final SparseArray<InterfaceC24471tc> mo145357c() {
        SparseArray<InterfaceC24471tc> sparseArray = new SparseArray<>(1);
        sparseArray.put(InterfaceC13347c3.d.b.INSTANCE_DESTROYED, new C24582xj(this.f165918a));
        sparseArray.put(BuildConfig.API_LEVEL, new C24608yj());
        return sparseArray;
    }
}
