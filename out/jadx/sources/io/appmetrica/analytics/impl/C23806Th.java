package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Th */
/* JADX INFO: loaded from: classes14.dex */
public final class C23806Th implements InterfaceC24436s3 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Object f163885a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final InterfaceC24436s3 f163886b;

    public C23806Th(@NonNull Object obj, @NonNull InterfaceC24436s3 interfaceC24436s3) {
        this.f163885a = obj;
        this.f163886b = interfaceC24436s3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24436s3
    public final int getBytesTruncated() {
        return this.f163886b.getBytesTruncated();
    }

    @NonNull
    public final String toString() {
        return "Result{result=" + this.f163885a + ", metaInfo=" + this.f163886b + '}';
    }
}
