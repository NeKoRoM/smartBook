package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.p389io.Base64Utils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Lm */
/* JADX INFO: loaded from: classes6.dex */
public final class C23620Lm implements InterfaceC24378pn {

    /* JADX INFO: renamed from: a */
    public final C23413D8 f163550a;

    public C23620Lm() {
        this(new C23413D8());
    }

    public C23620Lm(C23413D8 c23413d8) {
        this.f163550a = c23413d8;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final C23413D8 m144355a() {
        return this.f163550a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24378pn
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144356a(@NonNull C23558J8 c23558j8, @NonNull C23446Eg c23446Eg) {
        byte[] bArrDecompressBase64GzipAsBytes = new byte[0];
        try {
            bArrDecompressBase64GzipAsBytes = Base64Utils.decompressBase64GzipAsBytes(c23558j8.f163435b);
        } catch (Throwable unused) {
        }
        byte[] bArrMo144016a = ((InterfaceC23388C8) this.f163550a.f163106a.m145616a(c23558j8.f163448o)).mo144016a(bArrDecompressBase64GzipAsBytes);
        return bArrMo144016a == null ? new byte[0] : bArrMo144016a;
    }
}
