package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.xe */
/* JADX INFO: loaded from: classes14.dex */
public final class C5277xe {

    /* JADX INFO: renamed from: b */
    private static final HashMap f60427b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final HashMap f60428c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static final HashMap f60429d = new HashMap();

    /* JADX INFO: renamed from: a */
    private final C5018j f60430a;

    public C5277xe(C5018j c5018j) {
        this.f60430a = c5018j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Long m53833a(Long l2) {
        return Long.valueOf(l2 != null ? 1 + l2.longValue() : 1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Long m53834a(Long l2, Long l3) {
        return l2;
    }

    /* JADX INFO: renamed from: a */
    private HashMap m53835a(C5240we.a aVar) {
        if (aVar == C5240we.a.AD_UNIT_ID) {
            return f60427b;
        }
        return aVar == C5240we.a.AD_FORMAT ? f60428c : f60429d;
    }

    /* JADX INFO: renamed from: a */
    private boolean m53836a(C5203ve c5203ve, C5240we c5240we, C5203ve.a aVar) {
        if (c5203ve == null) {
            this.f60430a.m52003I();
            if (C5030n.m52216a()) {
                this.f60430a.m52003I().m52230b("MediationStatsManager", "Failed to update stat, no stat provided");
            }
            return false;
        }
        if (c5240we == null) {
            this.f60430a.m52003I();
            if (C5030n.m52216a()) {
                this.f60430a.m52003I().m52230b("MediationStatsManager", "Failed to update stat, no dimension key provided");
            }
            return false;
        }
        if (aVar != null) {
            return true;
        }
        this.f60430a.m52003I();
        if (C5030n.m52216a()) {
            this.f60430a.m52003I().m52230b("MediationStatsManager", "Failed to update stat, no stat updater provided");
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m53838b(C5203ve c5203ve, C5240we c5240we, C5203ve.a aVar) {
        HashMap map;
        if (m53836a(c5203ve, c5240we, aVar)) {
            String strM53491b = c5240we.m53491b();
            HashMap mapM53835a = m53835a(c5240we.m53490a());
            synchronized (mapM53835a) {
                try {
                    if (mapM53835a.containsKey(strM53491b)) {
                        map = (HashMap) mapM53835a.get(strM53491b);
                    } else {
                        HashMap map2 = new HashMap();
                        mapM53835a.put(strM53491b, map2);
                        map = map2;
                    }
                    map.put(c5203ve, aVar.mo49235a(map.get(c5203ve)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m53840a(C5203ve c5203ve, C5240we.a aVar) {
        HashMap mapM53835a = m53835a(aVar);
        HashMap map = new HashMap();
        synchronized (mapM53835a) {
            try {
                for (String str : mapM53835a.keySet()) {
                    map.put(str, ((HashMap) mapM53835a.get(str)).get(c5203ve));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m53841a(C5203ve c5203ve, C5240we c5240we) {
        m53838b(c5203ve, c5240we, new C5203ve.a() { // from class: com.applovin.impl.l90
            @Override // com.applovin.impl.C5203ve.a
            /* JADX INFO: renamed from: a */
            public final Object mo49235a(Object obj) {
                return C5277xe.m53833a((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m53842a(C5203ve c5203ve, C5240we c5240we, final Long l2) {
        m53838b(c5203ve, c5240we, new C5203ve.a() { // from class: com.applovin.impl.k90
            @Override // com.applovin.impl.C5203ve.a
            /* JADX INFO: renamed from: a */
            public final Object mo49235a(Object obj) {
                return C5277xe.m53834a(l2, (Long) obj);
            }
        });
    }
}
