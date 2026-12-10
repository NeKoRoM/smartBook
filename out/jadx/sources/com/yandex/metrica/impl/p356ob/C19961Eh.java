package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Eh */
/* JADX INFO: loaded from: classes3.dex */
public class C19961Eh {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final List<C20036Hh> f145075a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f145076b;

    /* JADX INFO: renamed from: c */
    public final long f145077c;

    /* JADX INFO: renamed from: d */
    public final boolean f145078d;

    /* JADX INFO: renamed from: e */
    public final boolean f145079e;

    public C19961Eh(@NonNull List<C20036Hh> list, @NonNull String str, long j3, boolean z2, boolean z3) {
        this.f145075a = Collections.unmodifiableList(list);
        this.f145076b = str;
        this.f145077c = j3;
        this.f145078d = z2;
        this.f145079e = z3;
    }

    public String toString() {
        return "SdkFingerprintingState{sdkItemList=" + this.f145075a + ", etag='" + this.f145076b + "', lastAttemptTime=" + this.f145077c + ", hasFirstCollectionOccurred=" + this.f145078d + ", shouldRetry=" + this.f145079e + '}';
    }
}
