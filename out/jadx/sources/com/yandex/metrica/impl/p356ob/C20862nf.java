package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nf */
/* JADX INFO: loaded from: classes.dex */
public class C20862nf implements InterfaceC20835mf {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20407We f148274a;

    public C20862nf() {
        this(new C20407We());
    }

    @VisibleForTesting
    C20862nf(@NonNull C20407We c20407We) {
        this.f148274a = c20407We;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        if (!c20756jh.m132333U() && !TextUtils.isEmpty(c20432Xe.f146745b)) {
            try {
                JSONObject jSONObject = new JSONObject(c20432Xe.f146745b);
                jSONObject.remove("preloadInfo");
                c20432Xe.f146745b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.f148274a.mo131022a(c20432Xe, c20756jh);
    }
}
