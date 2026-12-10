package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TransportContext extends TransportContext {

    /* JADX INFO: renamed from: a */
    private final String f73008a;

    /* JADX INFO: renamed from: b */
    private final byte[] f73009b;

    /* JADX INFO: renamed from: c */
    private final Priority f73010c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class Builder extends TransportContext.Builder {

        /* JADX INFO: renamed from: a */
        private String f73011a;

        /* JADX INFO: renamed from: b */
        private byte[] f73012b;

        /* JADX INFO: renamed from: c */
        private Priority f73013c;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* JADX INFO: renamed from: a */
        public TransportContext mo66780a() {
            String str = "";
            if (this.f73011a == null) {
                str = " backendName";
            }
            if (this.f73013c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new AutoValue_TransportContext(this.f73011a, this.f73012b, this.f73013c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* JADX INFO: renamed from: b */
        public TransportContext.Builder mo66781b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f73011a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* JADX INFO: renamed from: c */
        public TransportContext.Builder mo66782c(byte[] bArr) {
            this.f73012b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* JADX INFO: renamed from: d */
        public TransportContext.Builder mo66783d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f73013c = priority;
            return this;
        }
    }

    private AutoValue_TransportContext(String str, byte[] bArr, Priority priority) {
        this.f73008a = str;
        this.f73009b = bArr;
        this.f73010c = priority;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    /* JADX INFO: renamed from: b */
    public String mo66777b() {
        return this.f73008a;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    /* JADX INFO: renamed from: c */
    public byte[] mo66778c() {
        return this.f73009b;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    /* JADX INFO: renamed from: d */
    public Priority mo66779d() {
        return this.f73010c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransportContext)) {
            return false;
        }
        TransportContext transportContext = (TransportContext) obj;
        if (this.f73008a.equals(transportContext.mo66777b())) {
            if (Arrays.equals(this.f73009b, transportContext instanceof AutoValue_TransportContext ? ((AutoValue_TransportContext) transportContext).f73009b : transportContext.mo66778c()) && this.f73010c.equals(transportContext.mo66779d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f73008a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f73009b)) * 1000003) ^ this.f73010c.hashCode();
    }
}
