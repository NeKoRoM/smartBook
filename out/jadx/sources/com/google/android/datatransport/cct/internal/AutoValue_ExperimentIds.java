package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_ExperimentIds extends ExperimentIds {

    /* JADX INFO: renamed from: a */
    private final byte[] f72847a;

    /* JADX INFO: renamed from: b */
    private final byte[] f72848b;

    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends ExperimentIds.Builder {

        /* JADX INFO: renamed from: a */
        private byte[] f72849a;

        /* JADX INFO: renamed from: b */
        private byte[] f72850b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        /* JADX INFO: renamed from: a */
        public ExperimentIds mo66668a() {
            return new AutoValue_ExperimentIds(this.f72849a, this.f72850b);
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        /* JADX INFO: renamed from: b */
        public ExperimentIds.Builder mo66669b(byte[] bArr) {
            this.f72849a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        /* JADX INFO: renamed from: c */
        public ExperimentIds.Builder mo66670c(byte[] bArr) {
            this.f72850b = bArr;
            return this;
        }
    }

    private AutoValue_ExperimentIds(byte[] bArr, byte[] bArr2) {
        this.f72847a = bArr;
        this.f72848b = bArr2;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    /* JADX INFO: renamed from: b */
    public byte[] mo66666b() {
        return this.f72847a;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    /* JADX INFO: renamed from: c */
    public byte[] mo66667c() {
        return this.f72848b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExperimentIds)) {
            return false;
        }
        ExperimentIds experimentIds = (ExperimentIds) obj;
        boolean z2 = experimentIds instanceof AutoValue_ExperimentIds;
        if (Arrays.equals(this.f72847a, z2 ? ((AutoValue_ExperimentIds) experimentIds).f72847a : experimentIds.mo66666b())) {
            if (Arrays.equals(this.f72848b, z2 ? ((AutoValue_ExperimentIds) experimentIds).f72848b : experimentIds.mo66667c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f72847a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f72848b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f72847a) + ", encryptedBlob=" + Arrays.toString(this.f72848b) + "}";
    }
}
