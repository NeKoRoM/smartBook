package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zl */
/* JADX INFO: loaded from: classes7.dex */
public final class C23954Zl implements InterfaceC24378pn {
    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        return !TextUtils.isEmpty(c23558j8.f163435b) ? StringUtils.getUTF8Bytes(c23558j8.f163435b) : new byte[0];
    }
}
