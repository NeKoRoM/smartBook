package com.dynatrace.android.agent.metrics;

/* JADX INFO: loaded from: classes3.dex */
public class AppVersion {

    /* JADX INFO: renamed from: a */
    private final long f68906a;

    /* JADX INFO: renamed from: b */
    private final String f68907b;

    private AppVersion(long j3, String str) {
        this.f68906a = j3;
        this.f68907b = str;
    }

    /* JADX INFO: renamed from: a */
    public static AppVersion m61481a(long j3, String str) {
        if (j3 < 1) {
            return null;
        }
        return new AppVersion(j3, str);
    }

    /* JADX INFO: renamed from: b */
    public long m61482b() {
        return this.f68906a;
    }

    /* JADX INFO: renamed from: c */
    public String m61483c() {
        return this.f68907b;
    }
}
