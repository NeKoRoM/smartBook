package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cf */
/* JADX INFO: loaded from: classes5.dex */
public final class C23395Cf {

    /* JADX INFO: renamed from: a */
    public final HashSet f163059a = new HashSet();

    /* JADX INFO: renamed from: b */
    public C23445Ef f163060b;

    /* JADX INFO: renamed from: c */
    public boolean f163061c;

    /* JADX INFO: renamed from: d */
    public final C24456sn f163062d;

    /* JADX INFO: renamed from: e */
    public final Context f163063e;

    public C23395Cf(Context context, C24456sn c24456sn) {
        this.f163063e = context;
        this.f163062d = c24456sn;
        this.f163060b = c24456sn.m145815b();
        this.f163061c = c24456sn.m145817c();
    }

    /* JADX INFO: renamed from: a */
    public final void m144027a() {
        if (this.f163061c) {
            return;
        }
        Context context = this.f163063e;
        InterfaceC23608La interfaceC23608LaM144388a = C23637Mf.m144388a(context, C24235ka.f165164C.f165170d.m145893a());
        InterfaceC23565Jf interfaceC23565Jf = (InterfaceC23565Jf) new C24474tf(this, new C23637Mf(interfaceC23608LaM144388a), new C24547wa(context), new C23661Nf(context)).f165776f.getValue();
        try {
            interfaceC23608LaM144388a.mo144347a(interfaceC23565Jf);
        } catch (Throwable th) {
            interfaceC23565Jf.mo144285a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144028a(C23445Ef c23445Ef) {
        Iterator it = this.f163059a.iterator();
        while (it.hasNext()) {
            ((C23493Gf) it.next()).m144196a(c23445Ef);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144029a(C23493Gf c23493Gf) {
        this.f163059a.add(c23493Gf);
        if (this.f163061c) {
            c23493Gf.m144196a(this.f163060b);
        }
    }
}
