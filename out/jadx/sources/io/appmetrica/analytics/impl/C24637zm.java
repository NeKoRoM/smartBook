package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.BiFunction;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zm */
/* JADX INFO: loaded from: classes11.dex */
public final class C24637zm {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24611ym f166081a;

    /* JADX INFO: renamed from: b */
    public final BiFunction f166082b;

    /* JADX INFO: renamed from: c */
    public final C23824Ub f166083c;

    public C24637zm() {
        this(new C24559wm(), new C24182ia(), C24385q4.m145682i().m145695l());
    }

    public C24637zm(C24559wm c24559wm, C24182ia c24182ia, C23824Ub c23824Ub) {
        this.f166081a = c24559wm;
        this.f166082b = c24182ia;
        this.f166083c = c23824Ub;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m146004a(Thread thread, Thread thread2) {
        Map<Thread, StackTraceElement[]> allStackTraces;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new C24585xm());
        try {
            ((C24559wm) this.f166081a).getClass();
            allStackTraces = Thread.getAllStackTraces();
        } catch (SecurityException unused) {
            allStackTraces = null;
        }
        if (allStackTraces != null) {
            treeMap.putAll(allStackTraces);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add((C24455sm) this.f166082b.apply(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }
}
