package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H */
/* JADX INFO: loaded from: classes9.dex */
public class C20018H {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final a f145284a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Boolean f145285b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H$a */
    /* JADX INFO: loaded from: classes13.dex */
    public enum a {
        ACTIVE,
        WORKING_SET,
        FREQUENT,
        RARE,
        RESTRICTED
    }

    public C20018H(@Nullable a aVar, @Nullable Boolean bool) {
        this.f145284a = aVar;
        this.f145285b = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20018H.class != obj.getClass()) {
            return false;
        }
        C20018H c20018h = (C20018H) obj;
        if (this.f145284a != c20018h.f145284a) {
            return false;
        }
        Boolean bool = this.f145285b;
        if (bool != null) {
            return bool.equals(c20018h.f145285b);
        }
        return c20018h.f145285b == null;
    }

    public int hashCode() {
        a aVar = this.f145284a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Boolean bool = this.f145285b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }
}
