package com.google.firebase.remoteconfig.interop.rollouts;

/* JADX INFO: loaded from: classes13.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b */
    private final String f92061b;

    /* JADX INFO: renamed from: c */
    private final String f92062c;

    /* JADX INFO: renamed from: d */
    private final String f92063d;

    /* JADX INFO: renamed from: e */
    private final String f92064e;

    /* JADX INFO: renamed from: f */
    private final long f92065f;

    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends RolloutAssignment.Builder {

        /* JADX INFO: renamed from: a */
        private String f92066a;

        /* JADX INFO: renamed from: b */
        private String f92067b;

        /* JADX INFO: renamed from: c */
        private String f92068c;

        /* JADX INFO: renamed from: d */
        private String f92069d;

        /* JADX INFO: renamed from: e */
        private long f92070e;

        /* JADX INFO: renamed from: f */
        private byte f92071f;

        Builder() {
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: a */
        public RolloutAssignment mo86650a() {
            if (this.f92071f == 1 && this.f92066a != null && this.f92067b != null && this.f92068c != null && this.f92069d != null) {
                return new AutoValue_RolloutAssignment(this.f92066a, this.f92067b, this.f92068c, this.f92069d, this.f92070e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f92066a == null) {
                sb.append(" rolloutId");
            }
            if (this.f92067b == null) {
                sb.append(" variantId");
            }
            if (this.f92068c == null) {
                sb.append(" parameterKey");
            }
            if (this.f92069d == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f92071f) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: b */
        public RolloutAssignment.Builder mo86651b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f92068c = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: c */
        public RolloutAssignment.Builder mo86652c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f92069d = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: d */
        public RolloutAssignment.Builder mo86653d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f92066a = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: e */
        public RolloutAssignment.Builder mo86654e(long j3) {
            this.f92070e = j3;
            this.f92071f = (byte) (this.f92071f | 1);
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        /* JADX INFO: renamed from: f */
        public RolloutAssignment.Builder mo86655f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f92067b = str;
            return this;
        }
    }

    private AutoValue_RolloutAssignment(String str, String str2, String str3, String str4, long j3) {
        this.f92061b = str;
        this.f92062c = str2;
        this.f92063d = str3;
        this.f92064e = str4;
        this.f92065f = j3;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    /* JADX INFO: renamed from: b */
    public String mo86645b() {
        return this.f92063d;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    /* JADX INFO: renamed from: c */
    public String mo86646c() {
        return this.f92064e;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    /* JADX INFO: renamed from: d */
    public String mo86647d() {
        return this.f92061b;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    /* JADX INFO: renamed from: e */
    public long mo86648e() {
        return this.f92065f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RolloutAssignment)) {
            return false;
        }
        RolloutAssignment rolloutAssignment = (RolloutAssignment) obj;
        return this.f92061b.equals(rolloutAssignment.mo86647d()) && this.f92062c.equals(rolloutAssignment.mo86649f()) && this.f92063d.equals(rolloutAssignment.mo86645b()) && this.f92064e.equals(rolloutAssignment.mo86646c()) && this.f92065f == rolloutAssignment.mo86648e();
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    /* JADX INFO: renamed from: f */
    public String mo86649f() {
        return this.f92062c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f92061b.hashCode() ^ 1000003) * 1000003) ^ this.f92062c.hashCode()) * 1000003) ^ this.f92063d.hashCode()) * 1000003) ^ this.f92064e.hashCode()) * 1000003;
        long j3 = this.f92065f;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f92061b + ", variantId=" + this.f92062c + ", parameterKey=" + this.f92063d + ", parameterValue=" + this.f92064e + ", templateVersion=" + this.f92065f + "}";
    }
}
