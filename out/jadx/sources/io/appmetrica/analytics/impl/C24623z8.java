package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z8 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24623z8 implements InterfaceC24378pn {

    /* JADX INFO: renamed from: a */
    public final C23413D8 f166059a;

    public C24623z8() {
        this(new C23413D8());
    }

    public C24623z8(C23413D8 c23413d8) {
        this.f166059a = c23413d8;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        String str = c23558j8.f163435b;
        return ((InterfaceC23388C8) this.f166059a.f163106a.m145616a(c23558j8.f163448o)).mo144016a(str != null ? StringUtils.getUTF8Bytes(str) : new byte[0]);
    }
}
