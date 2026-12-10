package io.appmetrica.analytics.impl;

import android.util.Base64;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I9 */
/* JADX INFO: loaded from: classes.dex */
public final class C23535I9 implements InterfaceC23388C8 {
    /* JADX INFO: renamed from: a */
    public final EnumC23438E8 m144247a() {
        return EnumC23438E8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23388C8
    /* JADX INFO: renamed from: a */
    public final C24545w8 mo144015a(C23794T5 c23794t5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23388C8
    /* JADX INFO: renamed from: a */
    public final byte[] mo144016a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
