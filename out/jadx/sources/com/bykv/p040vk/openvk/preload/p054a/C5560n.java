package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5539h;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.n */
/* JADX INFO: loaded from: classes8.dex */
public final class C5560n extends AbstractC5557k {

    /* JADX INFO: renamed from: a */
    public final C5539h<String, AbstractC5557k> f62638a = new C5539h<>();

    /* JADX INFO: renamed from: a */
    public final void m55966a(String str, AbstractC5557k abstractC5557k) {
        C5539h<String, AbstractC5557k> c5539h = this.f62638a;
        if (abstractC5557k == null) {
            abstractC5557k = C5559m.f62637a;
        }
        c5539h.put(str, abstractC5557k);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5560n) && ((C5560n) obj).f62638a.equals(this.f62638a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f62638a.hashCode();
    }
}
