package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24462t3 implements InterfaceC24378pn {

    /* JADX INFO: renamed from: a */
    public final C23413D8 f165754a;

    public C24462t3() {
        this(new C23413D8());
    }

    public C24462t3(C23413D8 c23413d8) {
        this.f165754a = c23413d8;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        byte[] bArrDecode = new byte[0];
        String str = c23558j8.f163435b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        C23413D8 c23413d8 = this.f165754a;
        return ((InterfaceC23388C8) c23413d8.f163106a.m145616a(c23558j8.f163448o)).mo144016a(bArrDecode);
    }
}
