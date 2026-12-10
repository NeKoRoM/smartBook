package com.json;

/* JADX INFO: renamed from: com.ironsource.h2 */
/* JADX INFO: loaded from: classes10.dex */
public class C13538h2 {

    /* JADX INFO: renamed from: e */
    public static final int f100443e = -1;

    /* JADX INFO: renamed from: a */
    private final a f100444a;

    /* JADX INFO: renamed from: b */
    private final long f100445b;

    /* JADX INFO: renamed from: c */
    private final long f100446c;

    /* JADX INFO: renamed from: d */
    private final long f100447d;

    /* JADX INFO: renamed from: com.ironsource.h2$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public C13538h2(a aVar, long j3, long j4, long j5) {
        this.f100444a = aVar;
        this.f100445b = j3;
        this.f100446c = j4;
        this.f100447d = j5;
    }

    /* JADX INFO: renamed from: a */
    public a m94967a() {
        return this.f100444a;
    }

    /* JADX INFO: renamed from: b */
    public long m94968b() {
        return this.f100447d;
    }

    /* JADX INFO: renamed from: c */
    public long m94969c() {
        return this.f100446c;
    }

    /* JADX INFO: renamed from: d */
    public long m94970d() {
        return this.f100445b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m94971e() {
        a aVar = this.f100444a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    /* JADX INFO: renamed from: f */
    public boolean m94972f() {
        a aVar = this.f100444a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD;
    }
}
