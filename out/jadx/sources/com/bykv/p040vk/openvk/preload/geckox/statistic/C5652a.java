package com.bykv.p040vk.openvk.preload.geckox.statistic;

import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5655a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.statistic.a */
/* JADX INFO: loaded from: classes4.dex */
final class C5652a {

    /* JADX INFO: renamed from: a */
    private static final Map<Long, C5652a> f62837a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map<String, C5655a> f62838b = new HashMap();

    C5652a() {
    }

    /* JADX INFO: renamed from: a */
    static C5652a m56091a(long j3) {
        C5652a c5652a;
        Map<Long, C5652a> map = f62837a;
        synchronized (map) {
            try {
                c5652a = map.get(Long.valueOf(j3));
                if (c5652a == null) {
                    c5652a = new C5652a();
                    map.put(Long.valueOf(j3), c5652a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5652a;
    }

    /* JADX INFO: renamed from: a */
    final C5655a m56092a(String str) {
        C5655a c5655a;
        synchronized (this.f62838b) {
            try {
                c5655a = this.f62838b.get(str);
                if (c5655a == null) {
                    c5655a = new C5655a();
                    this.f62838b.put(str, c5655a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5655a;
    }

    /* JADX INFO: renamed from: a */
    final List<C5655a> m56093a() {
        ArrayList arrayList;
        synchronized (this.f62838b) {
            arrayList = new ArrayList(this.f62838b.values());
        }
        return arrayList;
    }
}
