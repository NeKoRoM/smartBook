package com.mbridge.msdk.tracker.network;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.ad */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17144ad extends Exception {

    /* JADX INFO: renamed from: a */
    public final C17162r f125546a;

    /* JADX INFO: renamed from: b */
    private long f125547b;

    /* JADX INFO: renamed from: c */
    private int f125548c;

    /* JADX INFO: renamed from: d */
    private String f125549d;

    public AbstractC17144ad() {
        this.f125548c = 0;
        this.f125549d = "";
        this.f125546a = null;
    }

    public AbstractC17144ad(C17162r c17162r) {
        this.f125548c = 0;
        this.f125549d = "";
        this.f125546a = c17162r;
    }

    public AbstractC17144ad(String str) {
        super(str);
        this.f125548c = 0;
        this.f125549d = "";
        this.f125546a = null;
    }

    public AbstractC17144ad(Throwable th) {
        super(th);
        this.f125548c = 0;
        this.f125549d = "";
        this.f125546a = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo114653a();

    /* JADX INFO: renamed from: a */
    public final void m114654a(int i3) {
        this.f125548c = i3;
    }

    /* JADX INFO: renamed from: a */
    final void m114655a(long j3) {
        this.f125547b = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114656a(String str) {
        this.f125549d = str;
    }

    /* JADX INFO: renamed from: b */
    public final int m114657b() {
        return this.f125548c;
    }

    /* JADX INFO: renamed from: c */
    public final String m114658c() {
        return this.f125549d;
    }
}
