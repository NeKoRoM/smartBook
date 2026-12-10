package com.google.firebase.crashlytics.internal.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_FilesPayload_File extends CrashlyticsReport.FilesPayload.File {

    /* JADX INFO: renamed from: a */
    private final String f89604a;

    /* JADX INFO: renamed from: b */
    private final byte[] f89605b;

    /* JADX INFO: loaded from: classes8.dex */
    static final class Builder extends CrashlyticsReport.FilesPayload.File.Builder {

        /* JADX INFO: renamed from: a */
        private String f89606a;

        /* JADX INFO: renamed from: b */
        private byte[] f89607b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.FilesPayload.File mo83229a() {
            byte[] bArr;
            String str = this.f89606a;
            if (str != null && (bArr = this.f89607b) != null) {
                return new AutoValue_CrashlyticsReport_FilesPayload_File(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89606a == null) {
                sb.append(" filename");
            }
            if (this.f89607b == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.FilesPayload.File.Builder mo83230b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f89607b = bArr;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.FilesPayload.File.Builder mo83231c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f89606a = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_FilesPayload_File(String str, byte[] bArr) {
        this.f89604a = str;
        this.f89605b = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    /* JADX INFO: renamed from: b */
    public byte[] mo83227b() {
        return this.f89605b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    /* JADX INFO: renamed from: c */
    public String mo83228c() {
        return this.f89604a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.FilesPayload.File)) {
            return false;
        }
        CrashlyticsReport.FilesPayload.File file = (CrashlyticsReport.FilesPayload.File) obj;
        if (this.f89604a.equals(file.mo83228c())) {
            if (Arrays.equals(this.f89605b, file instanceof AutoValue_CrashlyticsReport_FilesPayload_File ? ((AutoValue_CrashlyticsReport_FilesPayload_File) file).f89605b : file.mo83227b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f89604a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f89605b);
    }

    public String toString() {
        return "File{filename=" + this.f89604a + ", contents=" + Arrays.toString(this.f89605b) + "}";
    }
}
