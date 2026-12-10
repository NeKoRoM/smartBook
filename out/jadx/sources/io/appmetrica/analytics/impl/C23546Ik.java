package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ik */
/* JADX INFO: loaded from: classes7.dex */
public final class C23546Ik {

    /* JADX INFO: renamed from: a */
    public final C24287ma f163415a = new C24287ma();

    /* JADX INFO: renamed from: b */
    public final HashMap f163416b = new HashMap();

    /* JADX INFO: renamed from: c */
    public C24139gl f163417c = null;

    /* JADX INFO: renamed from: d */
    public final C23498Gk f163418d = new C23498Gk(this);

    /* JADX INFO: renamed from: a */
    public static final C23546Ik m144266a() {
        return AbstractC23522Hk.f163359a;
    }

    /* JADX INFO: renamed from: a */
    public final C23401Cl m144267a(Context context, C23937Z4 c23937z4, C23978al c23978al) {
        C23401Cl c23401Cl = (C23401Cl) this.f163416b.get(c23937z4.f164241a);
        boolean z2 = true;
        if (c23401Cl == null) {
            synchronized (this.f163416b) {
                try {
                    c23401Cl = (C23401Cl) this.f163416b.get(c23937z4.f164241a);
                    if (c23401Cl == null) {
                        c23401Cl = new C23401Cl(new C23426Dl(context, c23937z4.f164241a, c23978al, this.f163418d));
                        c23401Cl.m144050f();
                        this.f163416b.put(c23937z4.f164241a, c23401Cl);
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            c23401Cl.m144041a(c23978al);
        }
        return c23401Cl;
    }

    /* JADX INFO: renamed from: a */
    public final void m144268a(C23937Z4 c23937z4, InterfaceC23761Rk interfaceC23761Rk) {
        synchronized (this.f163416b) {
            try {
                this.f163415a.m145459a(c23937z4.f164241a, interfaceC23761Rk);
                C24139gl c24139gl = this.f163417c;
                if (c24139gl != null) {
                    interfaceC23761Rk.mo144324a(c24139gl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
