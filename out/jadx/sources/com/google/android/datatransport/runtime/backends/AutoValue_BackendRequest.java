package com.google.android.datatransport.runtime.backends;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_BackendRequest extends BackendRequest {

    /* JADX INFO: renamed from: a */
    private final Iterable f73053a;

    /* JADX INFO: renamed from: b */
    private final byte[] f73054b;

    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends BackendRequest.Builder {

        /* JADX INFO: renamed from: a */
        private Iterable f73055a;

        /* JADX INFO: renamed from: b */
        private byte[] f73056b;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* JADX INFO: renamed from: a */
        public BackendRequest mo66829a() {
            String str = "";
            if (this.f73055a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new AutoValue_BackendRequest(this.f73055a, this.f73056b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* JADX INFO: renamed from: b */
        public BackendRequest.Builder mo66830b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f73055a = iterable;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* JADX INFO: renamed from: c */
        public BackendRequest.Builder mo66831c(byte[] bArr) {
            this.f73056b = bArr;
            return this;
        }
    }

    private AutoValue_BackendRequest(Iterable iterable, byte[] bArr) {
        this.f73053a = iterable;
        this.f73054b = bArr;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    /* JADX INFO: renamed from: b */
    public Iterable mo66827b() {
        return this.f73053a;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    /* JADX INFO: renamed from: c */
    public byte[] mo66828c() {
        return this.f73054b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendRequest)) {
            return false;
        }
        BackendRequest backendRequest = (BackendRequest) obj;
        if (this.f73053a.equals(backendRequest.mo66827b())) {
            if (Arrays.equals(this.f73054b, backendRequest instanceof AutoValue_BackendRequest ? ((AutoValue_BackendRequest) backendRequest).f73054b : backendRequest.mo66828c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f73053a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f73054b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f73053a + ", extras=" + Arrays.toString(this.f73054b) + "}";
    }
}
