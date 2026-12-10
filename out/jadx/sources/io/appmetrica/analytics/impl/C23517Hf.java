package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Hf */
/* JADX INFO: loaded from: classes5.dex */
public final class C23517Hf implements InterfaceC23370Bf {

    /* JADX INFO: renamed from: a */
    public final HashSet f163353a;

    /* JADX INFO: renamed from: b */
    public boolean f163354b;

    /* JADX INFO: renamed from: c */
    public C23445Ef f163355c;

    public C23517Hf() {
        this(C24235ka.m145367h().m145386r());
    }

    public C23517Hf(C23395Cf c23395Cf) {
        this.f163353a = new HashSet();
        c23395Cf.m144029a(new C24609yk(this));
        c23395Cf.m144027a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23370Bf
    /* JADX INFO: renamed from: a */
    public final synchronized void mo143986a(@Nullable C23445Ef c23445Ef) {
        try {
            this.f163355c = c23445Ef;
            this.f163354b = true;
            Iterator it = this.f163353a.iterator();
            while (it.hasNext()) {
                ((InterfaceC24500uf) it.next()).mo143952a(this.f163355c);
            }
            this.f163353a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144224a(@NonNull InterfaceC24500uf interfaceC24500uf) {
        this.f163353a.add(interfaceC24500uf);
        if (this.f163354b) {
            interfaceC24500uf.mo143952a(this.f163355c);
            this.f163353a.remove(interfaceC24500uf);
        }
    }
}
