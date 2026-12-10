package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.af */
/* JADX INFO: loaded from: classes.dex */
public final class C23972af implements InterfaceC24378pn, InterfaceC24519v8 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24519v8
    /* JADX INFO: renamed from: a */
    public final int mo144875a(@NonNull EnumC23438E8 enumC23438E8) {
        return 2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        return TextUtils.isEmpty(c23558j8.f163435b) ? new byte[0] : Base64.decode(c23558j8.f163435b, 0);
    }
}
