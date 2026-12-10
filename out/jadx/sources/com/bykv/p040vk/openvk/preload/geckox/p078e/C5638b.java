package com.bykv.p040vk.openvk.preload.geckox.p078e;

import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import com.bykv.p040vk.openvk.preload.p062b.p064b.C5572b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.e.b */
/* JADX INFO: loaded from: classes10.dex */
public final class C5638b {

    /* JADX INFO: renamed from: a */
    private final Map<Class<? extends AbstractC5574d<?, ?>>, C5572b> f62794a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final AbstractC5571a m56059a(Class<? extends AbstractC5574d<?, ?>> cls) {
        C5572b c5572b;
        synchronized (this.f62794a) {
            c5572b = this.f62794a.get(cls);
        }
        return c5572b;
    }

    /* JADX INFO: renamed from: a */
    public final void m56060a(Class<? extends AbstractC5574d<?, ?>> cls, AbstractC5571a abstractC5571a) {
        synchronized (this.f62794a) {
            try {
                C5572b c5572b = this.f62794a.get(cls);
                if (c5572b == null) {
                    c5572b = new C5572b(new AbstractC5571a[0]);
                    this.f62794a.put(cls, c5572b);
                }
                c5572b.m55983a(abstractC5571a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
