package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class AutoValue_BatchedLogRequest extends BatchedLogRequest {

    /* JADX INFO: renamed from: a */
    private final List f72838a;

    AutoValue_BatchedLogRequest(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f72838a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.BatchedLogRequest
    /* JADX INFO: renamed from: c */
    public List mo66655c() {
        return this.f72838a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BatchedLogRequest) {
            return this.f72838a.equals(((BatchedLogRequest) obj).mo66655c());
        }
        return false;
    }

    public int hashCode() {
        return this.f72838a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f72838a + "}";
    }
}
