package com.google.firebase.installations.local;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes9.dex */
@AutoValue
public abstract class PersistedInstallationEntry {

    /* JADX INFO: renamed from: a */
    public static PersistedInstallationEntry f91070a = m85160a().mo85138a();

    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract PersistedInstallationEntry mo85138a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo85139b(String str);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo85140c(long j3);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo85141d(String str);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo85142e(String str);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo85143f(String str);

        /* JADX INFO: renamed from: g */
        public abstract Builder mo85144g(PersistedInstallation.RegistrationStatus registrationStatus);

        /* JADX INFO: renamed from: h */
        public abstract Builder mo85145h(long j3);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m85160a() {
        return new AutoValue_PersistedInstallationEntry.Builder().mo85145h(0L).mo85144g(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).mo85140c(0L);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo85130b();

    /* JADX INFO: renamed from: c */
    public abstract long mo85131c();

    /* JADX INFO: renamed from: d */
    public abstract String mo85132d();

    /* JADX INFO: renamed from: e */
    public abstract String mo85133e();

    /* JADX INFO: renamed from: f */
    public abstract String mo85134f();

    /* JADX INFO: renamed from: g */
    public abstract PersistedInstallation.RegistrationStatus mo85135g();

    /* JADX INFO: renamed from: h */
    public abstract long mo85136h();

    /* JADX INFO: renamed from: i */
    public boolean m85161i() {
        return mo85135g() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85162j() {
        return mo85135g() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || mo85135g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85163k() {
        return mo85135g() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85164l() {
        return mo85135g() == PersistedInstallation.RegistrationStatus.UNREGISTERED;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85165m() {
        return mo85135g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    /* JADX INFO: renamed from: n */
    public abstract Builder mo85137n();

    /* JADX INFO: renamed from: o */
    public PersistedInstallationEntry m85166o(String str, long j3, long j4) {
        return mo85137n().mo85139b(str).mo85140c(j3).mo85145h(j4).mo85138a();
    }

    /* JADX INFO: renamed from: p */
    public PersistedInstallationEntry m85167p() {
        return mo85137n().mo85139b(null).mo85138a();
    }

    /* JADX INFO: renamed from: q */
    public PersistedInstallationEntry m85168q(String str) {
        return mo85137n().mo85142e(str).mo85144g(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).mo85138a();
    }

    /* JADX INFO: renamed from: r */
    public PersistedInstallationEntry m85169r() {
        return mo85137n().mo85144g(PersistedInstallation.RegistrationStatus.NOT_GENERATED).mo85138a();
    }

    /* JADX INFO: renamed from: s */
    public PersistedInstallationEntry m85170s(String str, String str2, long j3, String str3, long j4) {
        return mo85137n().mo85141d(str).mo85144g(PersistedInstallation.RegistrationStatus.REGISTERED).mo85139b(str3).mo85143f(str2).mo85140c(j4).mo85145h(j3).mo85138a();
    }

    /* JADX INFO: renamed from: t */
    public PersistedInstallationEntry m85171t(String str) {
        return mo85137n().mo85141d(str).mo85144g(PersistedInstallation.RegistrationStatus.UNREGISTERED).mo85138a();
    }
}
