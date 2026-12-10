package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fe */
/* JADX INFO: loaded from: classes11.dex */
public class C20645fe {

    /* JADX INFO: renamed from: a */
    @NonNull
    private InterfaceC20591de f147395a;

    public C20645fe(@NonNull InterfaceC20591de interfaceC20591de) {
        this.f147395a = interfaceC20591de;
    }

    /* JADX INFO: renamed from: a */
    public void m132113a(@NonNull InterfaceC20591de interfaceC20591de) {
        this.f147395a = interfaceC20591de;
    }

    /* JADX INFO: renamed from: a */
    public boolean m132114a(@NonNull Context context) {
        if (this.f147395a.mo131861a("android.permission.ACCESS_COARSE_LOCATION")) {
            return C20563ce.m131886a(context, "android.permission.ACCESS_COARSE_LOCATION");
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m132115b(@NonNull Context context) {
        if (this.f147395a.mo131861a("android.permission.READ_PHONE_STATE")) {
            return C20563ce.m131886a(context, "android.permission.READ_PHONE_STATE");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m132116c(@NonNull Context context) {
        if (this.f147395a.mo131861a("android.permission.ACCESS_WIFI_STATE")) {
            return C20563ce.m131886a(context, "android.permission.ACCESS_WIFI_STATE");
        }
        return false;
    }
}
