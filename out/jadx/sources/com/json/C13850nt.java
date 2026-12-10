package com.json;

/* JADX INFO: renamed from: com.ironsource.nt */
/* JADX INFO: loaded from: classes13.dex */
public class C13850nt {

    /* JADX INFO: renamed from: a */
    protected long f102354a;

    /* JADX INFO: renamed from: b */
    protected long f102355b;

    /* JADX INFO: renamed from: c */
    protected long f102356c;

    /* JADX INFO: renamed from: a */
    public long m97164a() {
        return Math.max(0L, this.f102354a - System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m97165a(long j3) {
        this.f102354a = System.currentTimeMillis() + j3;
    }

    /* JADX INFO: renamed from: b */
    public void m97166b() {
        this.f102354a = 0L;
        this.f102355b = 0L;
        this.f102356c = 0L;
    }

    /* JADX INFO: renamed from: b */
    public void m97167b(long j3) {
        this.f102356c = j3;
        this.f102354a += j3 - this.f102355b;
    }

    /* JADX INFO: renamed from: c */
    public void m97168c(long j3) {
        this.f102355b = j3;
        this.f102356c = 0L;
    }
}
