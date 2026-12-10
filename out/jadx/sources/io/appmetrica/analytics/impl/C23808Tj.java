package io.appmetrica.analytics.impl;

import okhttp3.internal.connection.RealConnection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Tj */
/* JADX INFO: loaded from: classes13.dex */
public final class C23808Tj {

    /* JADX INFO: renamed from: a */
    public final C24482tn f163890a;

    public C23808Tj(C24482tn c24482tn) {
        this.f163890a = c24482tn;
    }

    /* JADX INFO: renamed from: a */
    public final long m144630a() {
        long jOptLong;
        C24482tn c24482tn = this.f163890a;
        synchronized (c24482tn) {
            jOptLong = c24482tn.f165794a.m145906a().optLong("session_id", -1L);
        }
        long j3 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
        if (jOptLong >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
            j3 = 1 + jOptLong;
        }
        this.f163890a.m145858c(j3);
        return j3;
    }
}
