package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class LogRequest {

    /* JADX INFO: loaded from: classes.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract LogRequest mo66703a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66704b(ClientInfo clientInfo);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66705c(List list);

        /* JADX INFO: renamed from: d */
        abstract Builder mo66706d(Integer num);

        /* JADX INFO: renamed from: e */
        abstract Builder mo66707e(String str);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo66708f(QosTier qosTier);

        /* JADX INFO: renamed from: g */
        public abstract Builder mo66709g(long j3);

        /* JADX INFO: renamed from: h */
        public abstract Builder mo66710h(long j3);

        /* JADX INFO: renamed from: i */
        public Builder m66728i(int i3) {
            return mo66706d(Integer.valueOf(i3));
        }

        /* JADX INFO: renamed from: j */
        public Builder m66729j(String str) {
            return mo66707e(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66727a() {
        return new AutoValue_LogRequest.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract ClientInfo mo66696b();

    /* JADX INFO: renamed from: c */
    public abstract List mo66697c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo66698d();

    /* JADX INFO: renamed from: e */
    public abstract String mo66699e();

    /* JADX INFO: renamed from: f */
    public abstract QosTier mo66700f();

    /* JADX INFO: renamed from: g */
    public abstract long mo66701g();

    /* JADX INFO: renamed from: h */
    public abstract long mo66702h();
}
