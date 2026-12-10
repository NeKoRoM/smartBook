package com.google.mlkit.common.internal.model;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_ModelUtils_ModelLoggingInfo extends ModelUtils.ModelLoggingInfo {

    /* JADX INFO: renamed from: a */
    private final long f93272a;

    /* JADX INFO: renamed from: b */
    private final String f93273b;

    /* JADX INFO: renamed from: c */
    private final boolean f93274c;

    @Override // com.google.mlkit.common.internal.model.ModelUtils.ModelLoggingInfo
    /* JADX INFO: renamed from: a */
    public String mo87707a() {
        return this.f93273b;
    }

    @Override // com.google.mlkit.common.internal.model.ModelUtils.ModelLoggingInfo
    /* JADX INFO: renamed from: b */
    public long mo87708b() {
        return this.f93272a;
    }

    @Override // com.google.mlkit.common.internal.model.ModelUtils.ModelLoggingInfo
    /* JADX INFO: renamed from: c */
    public boolean mo87709c() {
        return this.f93274c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ModelUtils.ModelLoggingInfo) {
            ModelUtils.ModelLoggingInfo modelLoggingInfo = (ModelUtils.ModelLoggingInfo) obj;
            if (this.f93272a == modelLoggingInfo.mo87708b() && this.f93273b.equals(modelLoggingInfo.mo87707a()) && this.f93274c == modelLoggingInfo.mo87709c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f93272a;
        return ((this.f93273b.hashCode() ^ ((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003)) * 1000003) ^ (true != this.f93274c ? 1237 : 1231);
    }

    public final String toString() {
        return "ModelLoggingInfo{size=" + this.f93272a + ", hash=" + this.f93273b + ", manifestModel=" + this.f93274c + "}";
    }
}
