package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ba */
/* JADX INFO: loaded from: classes4.dex */
public final class C23994ba {

    /* JADX INFO: renamed from: d */
    public static final C23994ba f164417d = new C23994ba();

    /* JADX INFO: renamed from: a */
    public final C23873Wc f164418a = new C23873Wc();

    /* JADX INFO: renamed from: b */
    public final ServiceComponentsInitializer f164419b = AbstractC24296mj.m145511a();

    /* JADX INFO: renamed from: c */
    public boolean f164420c = false;

    /* JADX INFO: renamed from: a */
    public final void m144918a(Context context) {
        C24235ka.m145366a(context);
        this.f164419b.onCreate(context);
        this.f164418a.getClass();
        Iterator it = C24235ka.f165164C.f165185s.m144019a().iterator();
        while (it.hasNext()) {
            Object objLoadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor((String) it.next(), ModuleServiceEntryPoint.class);
            if (objLoadAndInstantiateClassWithDefaultConstructor != null) {
                C24235ka.f165164C.m145381m().m143956a((ModuleServiceEntryPoint<Object>) objLoadAndInstantiateClassWithDefaultConstructor);
            }
        }
        new C24556wj(C24235ka.m145367h().m145368A().m145945b()).m145884a(context);
        C24235ka.f165164C.m145382n().m144785a();
    }

    /* JADX INFO: renamed from: b */
    public final void m144919b(Context context) {
        if (this.f164420c) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f164420c) {
                    m144918a(context);
                    this.f164420c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
