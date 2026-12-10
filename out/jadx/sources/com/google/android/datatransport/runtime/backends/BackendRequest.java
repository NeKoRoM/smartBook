package com.google.android.datatransport.runtime.backends;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class BackendRequest {

    /* JADX INFO: loaded from: classes7.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract BackendRequest mo66829a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66830b(Iterable iterable);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66831c(byte[] bArr);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66838a() {
        return new AutoValue_BackendRequest.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract Iterable mo66827b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo66828c();
}
