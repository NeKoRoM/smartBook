package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yd */
/* JADX INFO: loaded from: classes12.dex */
public class C21157yd {

    /* JADX INFO: renamed from: a */
    public final boolean f149264a;

    /* JADX INFO: renamed from: b */
    public final boolean f149265b;

    public C21157yd(boolean z2, boolean z3) {
        this.f149264a = z2;
        this.f149265b = z3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21157yd.class != obj.getClass()) {
            return false;
        }
        C21157yd c21157yd = (C21157yd) obj;
        return this.f149264a == c21157yd.f149264a && this.f149265b == c21157yd.f149265b;
    }

    public int hashCode() {
        return ((this.f149264a ? 1 : 0) * 31) + (this.f149265b ? 1 : 0);
    }

    public String toString() {
        return "ProviderAccessFlags{lastKnownEnabled=" + this.f149264a + ", scanningEnabled=" + this.f149265b + '}';
    }
}
