package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes11.dex */
@AutoValue
public abstract class LogEvent {

    /* JADX INFO: loaded from: classes9.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract LogEvent mo66686a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66687b(ComplianceData complianceData);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66688c(Integer num);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo66689d(long j3);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo66690e(long j3);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo66691f(ExperimentIds experimentIds);

        /* JADX INFO: renamed from: g */
        public abstract Builder mo66692g(NetworkConnectionInfo networkConnectionInfo);

        /* JADX INFO: renamed from: h */
        abstract Builder mo66693h(byte[] bArr);

        /* JADX INFO: renamed from: i */
        abstract Builder mo66694i(String str);

        /* JADX INFO: renamed from: j */
        public abstract Builder mo66695j(long j3);
    }

    /* JADX INFO: renamed from: a */
    private static Builder m66724a() {
        return new AutoValue_LogEvent.Builder();
    }

    /* JADX INFO: renamed from: k */
    public static Builder m66725k(String str) {
        return m66724a().mo66694i(str);
    }

    /* JADX INFO: renamed from: l */
    public static Builder m66726l(byte[] bArr) {
        return m66724a().mo66693h(bArr);
    }

    /* JADX INFO: renamed from: b */
    public abstract ComplianceData mo66677b();

    /* JADX INFO: renamed from: c */
    public abstract Integer mo66678c();

    /* JADX INFO: renamed from: d */
    public abstract long mo66679d();

    /* JADX INFO: renamed from: e */
    public abstract long mo66680e();

    /* JADX INFO: renamed from: f */
    public abstract ExperimentIds mo66681f();

    /* JADX INFO: renamed from: g */
    public abstract NetworkConnectionInfo mo66682g();

    /* JADX INFO: renamed from: h */
    public abstract byte[] mo66683h();

    /* JADX INFO: renamed from: i */
    public abstract String mo66684i();

    /* JADX INFO: renamed from: j */
    public abstract long mo66685j();
}
