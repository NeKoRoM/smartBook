package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ci */
/* JADX INFO: loaded from: classes8.dex */
public class C19912Ci {

    /* JADX INFO: renamed from: a */
    public final int f144942a;

    /* JADX INFO: renamed from: b */
    public final int f144943b;

    public C19912Ci(int i3, int i4) {
        this.f144942a = i3;
        this.f144943b = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19912Ci.class != obj.getClass()) {
            return false;
        }
        C19912Ci c19912Ci = (C19912Ci) obj;
        return this.f144942a == c19912Ci.f144942a && this.f144943b == c19912Ci.f144943b;
    }

    public int hashCode() {
        return (this.f144942a * 31) + this.f144943b;
    }

    public String toString() {
        return "RetryPolicyConfig{maxIntervalSeconds=" + this.f144942a + ", exponentialMultiplier=" + this.f144943b + '}';
    }
}
