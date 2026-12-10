package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.u2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C5154u2 {

    /* JADX INFO: renamed from: a */
    private long f59378a;

    /* JADX INFO: renamed from: b */
    private long f59379b;

    /* JADX INFO: renamed from: c */
    private boolean f59380c;

    /* JADX INFO: renamed from: d */
    private long f59381d;

    /* JADX INFO: renamed from: e */
    private long f59382e;

    /* JADX INFO: renamed from: f */
    private int f59383f;

    /* JADX INFO: renamed from: g */
    private Throwable f59384g;

    /* JADX INFO: renamed from: a */
    public Throwable m52812a() {
        return this.f59384g;
    }

    /* JADX INFO: renamed from: a */
    public void m52813a(int i3) {
        this.f59383f = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m52814a(long j3) {
        this.f59379b += j3;
    }

    /* JADX INFO: renamed from: a */
    public void m52815a(Throwable th) {
        this.f59384g = th;
    }

    /* JADX INFO: renamed from: b */
    public int m52816b() {
        return this.f59383f;
    }

    /* JADX INFO: renamed from: c */
    public void m52817c() {
        this.f59382e++;
    }

    /* JADX INFO: renamed from: d */
    public void m52818d() {
        this.f59381d++;
    }

    public String toString() {
        return "CacheStatsTracker{totalDownloadedBytes=" + this.f59378a + ", totalCachedBytes=" + this.f59379b + ", isHTMLCachingCancelled=" + this.f59380c + ", htmlResourceCacheSuccessCount=" + this.f59381d + ", htmlResourceCacheFailureCount=" + this.f59382e + '}';
    }
}
