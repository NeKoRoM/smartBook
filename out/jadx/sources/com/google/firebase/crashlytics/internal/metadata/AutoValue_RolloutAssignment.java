package com.google.firebase.crashlytics.internal.metadata;

/* JADX INFO: loaded from: classes7.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b */
    private final String f89338b;

    /* JADX INFO: renamed from: c */
    private final String f89339c;

    /* JADX INFO: renamed from: d */
    private final String f89340d;

    /* JADX INFO: renamed from: e */
    private final String f89341e;

    /* JADX INFO: renamed from: f */
    private final long f89342f;

    AutoValue_RolloutAssignment(String str, String str2, String str3, String str4, long j3) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f89338b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f89339c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f89340d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f89341e = str4;
        this.f89342f = j3;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    /* JADX INFO: renamed from: c */
    public String mo83036c() {
        return this.f89339c;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    /* JADX INFO: renamed from: d */
    public String mo83037d() {
        return this.f89340d;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    /* JADX INFO: renamed from: e */
    public String mo83038e() {
        return this.f89338b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RolloutAssignment)) {
            return false;
        }
        RolloutAssignment rolloutAssignment = (RolloutAssignment) obj;
        return this.f89338b.equals(rolloutAssignment.mo83038e()) && this.f89339c.equals(rolloutAssignment.mo83036c()) && this.f89340d.equals(rolloutAssignment.mo83037d()) && this.f89341e.equals(rolloutAssignment.mo83040g()) && this.f89342f == rolloutAssignment.mo83039f();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    /* JADX INFO: renamed from: f */
    public long mo83039f() {
        return this.f89342f;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    /* JADX INFO: renamed from: g */
    public String mo83040g() {
        return this.f89341e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f89338b.hashCode() ^ 1000003) * 1000003) ^ this.f89339c.hashCode()) * 1000003) ^ this.f89340d.hashCode()) * 1000003) ^ this.f89341e.hashCode()) * 1000003;
        long j3 = this.f89342f;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f89338b + ", parameterKey=" + this.f89339c + ", parameterValue=" + this.f89340d + ", variantId=" + this.f89341e + ", templateVersion=" + this.f89342f + "}";
    }
}
