package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hf */
/* JADX INFO: loaded from: classes2.dex */
public class C20700hf implements InterfaceC20835mf, InterfaceC20382Ve {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20382Ve
    /* JADX INFO: renamed from: a */
    public int mo131482a(@NonNull EnumC20843mn enumC20843mn) {
        return 2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        return TextUtils.isEmpty(c20432Xe.f146745b) ? new byte[0] : Base64.decode(c20432Xe.f146745b, 0);
    }
}
