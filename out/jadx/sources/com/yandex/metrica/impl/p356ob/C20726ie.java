package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ie */
/* JADX INFO: loaded from: classes9.dex */
public class C20726ie {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f147605a;

    /* JADX INFO: renamed from: b */
    public final boolean f147606b;

    public C20726ie(@NonNull String str, boolean z2) {
        this.f147605a = str;
        this.f147606b = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20726ie.class != obj.getClass()) {
            return false;
        }
        C20726ie c20726ie = (C20726ie) obj;
        if (this.f147606b != c20726ie.f147606b) {
            return false;
        }
        return this.f147605a.equals(c20726ie.f147605a);
    }

    public int hashCode() {
        return (this.f147605a.hashCode() * 31) + (this.f147606b ? 1 : 0);
    }

    public String toString() {
        return "PermissionState{name='" + this.f147605a + "', granted=" + this.f147606b + '}';
    }
}
