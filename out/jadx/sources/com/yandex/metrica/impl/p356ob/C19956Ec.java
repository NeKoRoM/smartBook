package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ec */
/* JADX INFO: loaded from: classes2.dex */
public class C19956Ec {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C21157yd f145069a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C19931Dc f145070b;

    public C19956Ec(@NonNull C21157yd c21157yd, @Nullable C19931Dc c19931Dc) {
        this.f145069a = c21157yd;
        this.f145070b = c19931Dc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19956Ec.class != obj.getClass()) {
            return false;
        }
        C19956Ec c19956Ec = (C19956Ec) obj;
        if (!this.f145069a.equals(c19956Ec.f145069a)) {
            return false;
        }
        C19931Dc c19931Dc = this.f145070b;
        C19931Dc c19931Dc2 = c19956Ec.f145070b;
        if (c19931Dc != null) {
            return c19931Dc.equals(c19931Dc2);
        }
        return c19931Dc2 == null;
    }

    public int hashCode() {
        int iHashCode = this.f145069a.hashCode() * 31;
        C19931Dc c19931Dc = this.f145070b;
        return iHashCode + (c19931Dc != null ? c19931Dc.hashCode() : 0);
    }

    public String toString() {
        return "ForcedCollectingConfig{providerAccessFlags=" + this.f145069a + ", arguments=" + this.f145070b + '}';
    }
}
