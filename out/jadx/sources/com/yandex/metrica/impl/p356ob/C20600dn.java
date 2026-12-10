package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dn */
/* JADX INFO: loaded from: classes4.dex */
public class C20600dn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147239a;

    public C20600dn(@NonNull Context context) {
        this.f147239a = context;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m131986a() {
        try {
            return C21166ym.m133490b(new StringBuilder(this.f147239a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m131987b() {
        try {
            return C21166ym.m133490b(this.f147239a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
