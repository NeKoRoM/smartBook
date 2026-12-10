package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Wc */
/* JADX INFO: loaded from: classes4.dex */
public final class C23873Wc {
    /* JADX INFO: renamed from: a */
    public static void m144701a() {
        Iterator it = C24385q4.m145682i().f165562m.m144019a().iterator();
        while (it.hasNext()) {
            Object objLoadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor((String) it.next(), ModuleClientEntryPoint.class);
            if (objLoadAndInstantiateClassWithDefaultConstructor != null) {
                C24385q4.m145682i().m145694k().f165370b.add((ModuleClientEntryPoint) objLoadAndInstantiateClassWithDefaultConstructor);
            }
        }
    }
}
