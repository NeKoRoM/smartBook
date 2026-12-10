package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cf */
/* JADX INFO: loaded from: classes7.dex */
public final class C24026cf implements InterfaceC24378pn {
    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(C23558J8 c23558j8, C23446Eg c23446Eg) {
        if (!TextUtils.isEmpty(c23558j8.f163435b)) {
            try {
                byte[] bArrDecode = Base64.decode(c23558j8.f163435b, 0);
                C23445Ef c23445Ef = (bArrDecode == null || bArrDecode.length == 0) ? null : new C23445Ef(bArrDecode);
                C24240kf c24240kf = new C24240kf();
                String str = c23445Ef.f163173a;
                c24240kf.f165199a = str == null ? new byte[0] : str.getBytes();
                c24240kf.f165201c = c23445Ef.f163174b;
                c24240kf.f165200b = c23445Ef.f163175c;
                int iOrdinal = c23445Ef.f163176d.ordinal();
                int i3 = 1;
                if (iOrdinal != 1) {
                    i3 = 2;
                    if (iOrdinal != 2) {
                        i3 = 0;
                    }
                }
                c24240kf.f165202d = i3;
                return MessageNano.toByteArray(c24240kf);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }
}
