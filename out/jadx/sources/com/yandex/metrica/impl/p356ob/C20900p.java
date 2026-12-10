package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p */
/* JADX INFO: loaded from: classes4.dex */
public class C20900p {

    /* JADX INFO: renamed from: a */
    public final int f148355a;

    /* JADX INFO: renamed from: b */
    public final int f148356b;

    public C20900p(int i3, int i4) {
        this.f148355a = i3;
        this.f148356b = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20900p.class != obj.getClass()) {
            return false;
        }
        C20900p c20900p = (C20900p) obj;
        return this.f148355a == c20900p.f148355a && this.f148356b == c20900p.f148356b;
    }

    public int hashCode() {
        return (this.f148355a * 31) + this.f148356b;
    }

    @NonNull
    public String toString() {
        return "BillingConfig{sendFrequencySeconds=" + this.f148355a + ", firstCollectingInappMaxAgeSeconds=" + this.f148356b + "}";
    }
}
