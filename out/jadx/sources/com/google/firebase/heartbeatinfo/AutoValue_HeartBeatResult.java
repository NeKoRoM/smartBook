package com.google.firebase.heartbeatinfo;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class AutoValue_HeartBeatResult extends HeartBeatResult {

    /* JADX INFO: renamed from: a */
    private final String f90971a;

    /* JADX INFO: renamed from: b */
    private final List f90972b;

    AutoValue_HeartBeatResult(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f90971a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f90972b = list;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    /* JADX INFO: renamed from: b */
    public List mo85030b() {
        return this.f90972b;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    /* JADX INFO: renamed from: c */
    public String mo85031c() {
        return this.f90971a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeartBeatResult)) {
            return false;
        }
        HeartBeatResult heartBeatResult = (HeartBeatResult) obj;
        return this.f90971a.equals(heartBeatResult.mo85031c()) && this.f90972b.equals(heartBeatResult.mo85030b());
    }

    public int hashCode() {
        return ((this.f90971a.hashCode() ^ 1000003) * 1000003) ^ this.f90972b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f90971a + ", usedDates=" + this.f90972b + "}";
    }
}
