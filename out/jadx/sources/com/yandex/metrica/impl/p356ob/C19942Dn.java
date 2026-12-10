package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dn */
/* JADX INFO: loaded from: classes13.dex */
public class C19942Dn extends AbstractC19917Cn<byte[]> {
    public C19942Dn(int i3, @NonNull String str, @NonNull C20066Im c20066Im) {
        super(i3, str, c20066Im);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20242Pn
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo130191a(@Nullable Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length <= super.m130149b()) {
            return bArr;
        }
        byte[] bArr2 = new byte[super.m130149b()];
        System.arraycopy(bArr, 0, bArr2, 0, super.m130149b());
        if (this.f144948c.m133570c()) {
            this.f144948c.m133569c("\"%s\" %s exceeded limit of %d bytes", super.m130148a(), bArr, Integer.valueOf(super.m130149b()));
        }
        return bArr2;
    }
}
