package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c4 */
/* JADX INFO: loaded from: classes2.dex */
public class C20553c4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f147130a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f147131b;

    public C20553c4(@NonNull String str, @Nullable String str2) {
        this.f147130a = str;
        this.f147131b = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m131878a() {
        return this.f147131b;
    }

    /* JADX INFO: renamed from: b */
    public String m131879b() {
        return this.f147130a;
    }

    /* JADX INFO: renamed from: c */
    public String mo131880c() {
        return this.f147130a + "_" + C20345U2.m131405a(this.f147131b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C20553c4 c20553c4 = (C20553c4) obj;
        String str = this.f147130a;
        if (str == null ? c20553c4.f147130a != null : !str.equals(c20553c4.f147130a)) {
            return false;
        }
        String str2 = this.f147131b;
        String str3 = c20553c4.f147131b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        String str = this.f147130a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f147131b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f147130a + "_" + this.f147131b;
    }
}
