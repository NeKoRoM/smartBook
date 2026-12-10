package com.yandex.metrica.impl.p356ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qe */
/* JADX INFO: loaded from: classes2.dex */
public class C20258Qe implements InterfaceC20835mf {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20816ln f145970a;

    public C20258Qe() {
        this(new C20816ln());
    }

    @VisibleForTesting
    C20258Qe(@NonNull C20816ln c20816ln) {
        this.f145970a = c20816ln;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        byte[] bArrDecode = new byte[0];
        String str = c20432Xe.f146745b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        return this.f145970a.m132610a(c20432Xe.f146761r).mo132132a(bArrDecode);
    }
}
