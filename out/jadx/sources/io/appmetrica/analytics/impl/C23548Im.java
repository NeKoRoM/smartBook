package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Im */
/* JADX INFO: loaded from: classes10.dex */
public final class C23548Im implements InterfaceC24436s3 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final Object f163420a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final InterfaceC24436s3 f163421b;

    public C23548Im(@Nullable Object obj, @NonNull InterfaceC24436s3 interfaceC24436s3) {
        this.f163420a = obj;
        this.f163421b = interfaceC24436s3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24436s3
    public final int getBytesTruncated() {
        return this.f163421b.getBytesTruncated();
    }

    @NonNull
    public final String toString() {
        return "TrimmingResult{value=" + this.f163420a + ", metaInfo=" + this.f163421b + '}';
    }
}
