package com.yandex.metrica.impl.p356ob;

import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nn */
/* JADX INFO: loaded from: classes2.dex */
public class C20870nn implements InterfaceC20789kn {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20789kn
    /* JADX INFO: renamed from: a */
    public C20762jn mo132131a(C20766k0 c20766k0) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20789kn
    /* JADX INFO: renamed from: a */
    public byte[] mo132132a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
