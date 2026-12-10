package com.json;

/* JADX INFO: renamed from: com.ironsource.g2 */
/* JADX INFO: loaded from: classes2.dex */
public class C13501g2 {

    /* JADX INFO: renamed from: e */
    public static final int f100280e = -1;

    /* JADX INFO: renamed from: a */
    private final a f100281a;

    /* JADX INFO: renamed from: b */
    private final long f100282b;

    /* JADX INFO: renamed from: c */
    private final long f100283c;

    /* JADX INFO: renamed from: d */
    private final long f100284d;

    /* JADX INFO: renamed from: com.ironsource.g2$a */
    /* JADX INFO: loaded from: classes4.dex */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        MANUAL_WITH_LOAD_ON_SHOW,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public C13501g2(a aVar, long j3, long j4, long j5) {
        this.f100281a = aVar;
        this.f100282b = j3;
        this.f100283c = j4;
        this.f100284d = j5;
    }

    /* JADX INFO: renamed from: a */
    public a m94770a() {
        return this.f100281a;
    }

    /* JADX INFO: renamed from: b */
    public long m94771b() {
        return this.f100284d;
    }

    /* JADX INFO: renamed from: c */
    public long m94772c() {
        return this.f100283c;
    }

    /* JADX INFO: renamed from: d */
    public long m94773d() {
        return this.f100282b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m94774e() {
        a aVar = this.f100281a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    /* JADX INFO: renamed from: f */
    public boolean m94775f() {
        a aVar = this.f100281a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD || aVar == a.MANUAL_WITH_LOAD_ON_SHOW;
    }
}
