package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jc */
/* JADX INFO: loaded from: classes2.dex */
public class C20081Jc {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C21157yd f145507a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C20031Hc f145508b;

    public C20081Jc(@NonNull C21157yd c21157yd, @Nullable C20031Hc c20031Hc) {
        this.f145507a = c21157yd;
        this.f145508b = c20031Hc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20081Jc.class != obj.getClass()) {
            return false;
        }
        C20081Jc c20081Jc = (C20081Jc) obj;
        if (!this.f145507a.equals(c20081Jc.f145507a)) {
            return false;
        }
        C20031Hc c20031Hc = this.f145508b;
        C20031Hc c20031Hc2 = c20081Jc.f145508b;
        if (c20031Hc != null) {
            return c20031Hc.equals(c20031Hc2);
        }
        return c20031Hc2 == null;
    }

    public int hashCode() {
        int iHashCode = this.f145507a.hashCode() * 31;
        C20031Hc c20031Hc = this.f145508b;
        return iHashCode + (c20031Hc != null ? c20031Hc.hashCode() : 0);
    }

    public String toString() {
        return "GplCollectingConfig{providerAccessFlags=" + this.f145507a + ", arguments=" + this.f145508b + '}';
    }
}
