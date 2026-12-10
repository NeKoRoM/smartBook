package com.google.firebase.installations.local;

/* JADX INFO: loaded from: classes11.dex */
final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {

    /* JADX INFO: renamed from: b */
    private final String f91045b;

    /* JADX INFO: renamed from: c */
    private final PersistedInstallation.RegistrationStatus f91046c;

    /* JADX INFO: renamed from: d */
    private final String f91047d;

    /* JADX INFO: renamed from: e */
    private final String f91048e;

    /* JADX INFO: renamed from: f */
    private final long f91049f;

    /* JADX INFO: renamed from: g */
    private final long f91050g;

    /* JADX INFO: renamed from: h */
    private final String f91051h;

    /* JADX INFO: loaded from: classes7.dex */
    static final class Builder extends PersistedInstallationEntry.Builder {

        /* JADX INFO: renamed from: a */
        private String f91052a;

        /* JADX INFO: renamed from: b */
        private PersistedInstallation.RegistrationStatus f91053b;

        /* JADX INFO: renamed from: c */
        private String f91054c;

        /* JADX INFO: renamed from: d */
        private String f91055d;

        /* JADX INFO: renamed from: e */
        private Long f91056e;

        /* JADX INFO: renamed from: f */
        private Long f91057f;

        /* JADX INFO: renamed from: g */
        private String f91058g;

        Builder() {
        }

        private Builder(PersistedInstallationEntry persistedInstallationEntry) {
            this.f91052a = persistedInstallationEntry.mo85132d();
            this.f91053b = persistedInstallationEntry.mo85135g();
            this.f91054c = persistedInstallationEntry.mo85130b();
            this.f91055d = persistedInstallationEntry.mo85134f();
            this.f91056e = Long.valueOf(persistedInstallationEntry.mo85131c());
            this.f91057f = Long.valueOf(persistedInstallationEntry.mo85136h());
            this.f91058g = persistedInstallationEntry.mo85133e();
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: a */
        public PersistedInstallationEntry mo85138a() {
            String str = "";
            if (this.f91053b == null) {
                str = " registrationStatus";
            }
            if (this.f91056e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f91057f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new AutoValue_PersistedInstallationEntry(this.f91052a, this.f91053b, this.f91054c, this.f91055d, this.f91056e.longValue(), this.f91057f.longValue(), this.f91058g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: b */
        public PersistedInstallationEntry.Builder mo85139b(String str) {
            this.f91054c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: c */
        public PersistedInstallationEntry.Builder mo85140c(long j3) {
            this.f91056e = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: d */
        public PersistedInstallationEntry.Builder mo85141d(String str) {
            this.f91052a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: e */
        public PersistedInstallationEntry.Builder mo85142e(String str) {
            this.f91058g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: f */
        public PersistedInstallationEntry.Builder mo85143f(String str) {
            this.f91055d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: g */
        public PersistedInstallationEntry.Builder mo85144g(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f91053b = registrationStatus;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* JADX INFO: renamed from: h */
        public PersistedInstallationEntry.Builder mo85145h(long j3) {
            this.f91057f = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_PersistedInstallationEntry(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j3, long j4, String str4) {
        this.f91045b = str;
        this.f91046c = registrationStatus;
        this.f91047d = str2;
        this.f91048e = str3;
        this.f91049f = j3;
        this.f91050g = j4;
        this.f91051h = str4;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: b */
    public String mo85130b() {
        return this.f91047d;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: c */
    public long mo85131c() {
        return this.f91049f;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: d */
    public String mo85132d() {
        return this.f91045b;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: e */
    public String mo85133e() {
        return this.f91051h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedInstallationEntry)) {
            return false;
        }
        PersistedInstallationEntry persistedInstallationEntry = (PersistedInstallationEntry) obj;
        String str3 = this.f91045b;
        if (str3 != null ? str3.equals(persistedInstallationEntry.mo85132d()) : persistedInstallationEntry.mo85132d() == null) {
            if (this.f91046c.equals(persistedInstallationEntry.mo85135g()) && ((str = this.f91047d) != null ? str.equals(persistedInstallationEntry.mo85130b()) : persistedInstallationEntry.mo85130b() == null) && ((str2 = this.f91048e) != null ? str2.equals(persistedInstallationEntry.mo85134f()) : persistedInstallationEntry.mo85134f() == null) && this.f91049f == persistedInstallationEntry.mo85131c() && this.f91050g == persistedInstallationEntry.mo85136h()) {
                String str4 = this.f91051h;
                if (str4 == null) {
                    if (persistedInstallationEntry.mo85133e() == null) {
                        return true;
                    }
                } else if (str4.equals(persistedInstallationEntry.mo85133e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: f */
    public String mo85134f() {
        return this.f91048e;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: g */
    public PersistedInstallation.RegistrationStatus mo85135g() {
        return this.f91046c;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: h */
    public long mo85136h() {
        return this.f91050g;
    }

    public int hashCode() {
        String str = this.f91045b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f91046c.hashCode()) * 1000003;
        String str2 = this.f91047d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f91048e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j3 = this.f91049f;
        int i3 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f91050g;
        int i4 = (i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        String str4 = this.f91051h;
        return i4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* JADX INFO: renamed from: n */
    public PersistedInstallationEntry.Builder mo85137n() {
        return new Builder(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f91045b + ", registrationStatus=" + this.f91046c + ", authToken=" + this.f91047d + ", refreshToken=" + this.f91048e + ", expiresInSecs=" + this.f91049f + ", tokenCreationEpochInSecs=" + this.f91050g + ", fisError=" + this.f91051h + "}";
    }
}
