package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.do */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20601do<T> {

    /* JADX INFO: renamed from: a */
    public final T f147240a;

    public AbstractC20601do(T t2) {
        this.f147240a = t2;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo131694a(AbstractC20601do<T> abstractC20601do);

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC20601do) {
            try {
                return mo131694a((AbstractC20601do) obj);
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }
}
