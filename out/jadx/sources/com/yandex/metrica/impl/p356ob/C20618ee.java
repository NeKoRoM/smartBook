package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ee */
/* JADX INFO: loaded from: classes2.dex */
class C20618ee implements InterfaceC20591de {

    /* JADX INFO: renamed from: a */
    private final boolean f147318a;

    C20618ee(boolean z2) {
        this.f147318a = z2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20591de
    /* JADX INFO: renamed from: a */
    public boolean mo131861a(@NonNull String str) {
        if ("android.permission.ACCESS_FINE_LOCATION".equals(str) || "android.permission.ACCESS_COARSE_LOCATION".equals(str)) {
            return this.f147318a;
        }
        return true;
    }

    public String toString() {
        return "LocationFlagStrategy{mEnabled=" + this.f147318a + '}';
    }
}
