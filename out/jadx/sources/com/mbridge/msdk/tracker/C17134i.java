package com.mbridge.msdk.tracker;

import java.io.Serializable;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.i */
/* JADX INFO: loaded from: classes7.dex */
public final class C17134i implements Serializable {

    /* JADX INFO: renamed from: a */
    static String f125498a = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_count INTEGER)";

    /* JADX INFO: renamed from: b */
    static String f125499b = "DROP TABLE IF EXISTS %s";

    /* JADX INFO: renamed from: c */
    private final C17130e f125500c;

    /* JADX INFO: renamed from: d */
    private int f125501d;

    /* JADX INFO: renamed from: e */
    private int f125502e;

    /* JADX INFO: renamed from: f */
    private final String f125503f;

    /* JADX INFO: renamed from: g */
    private long f125504g;

    /* JADX INFO: renamed from: h */
    private boolean f125505h = false;

    /* JADX INFO: renamed from: i */
    private boolean f125506i = false;

    public C17134i(C17130e c17130e) {
        this.f125500c = c17130e;
        this.f125503f = c17130e.m114580e();
    }

    /* JADX INFO: renamed from: a */
    public final void m114595a(int i3) {
        this.f125501d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114596a(long j3) {
        this.f125504g = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114597a(boolean z2) {
        this.f125505h = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114598a() {
        return this.f125505h;
    }

    /* JADX INFO: renamed from: b */
    public final void m114599b(int i3) {
        this.f125502e = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m114600b(boolean z2) {
        this.f125506i = z2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m114601b() {
        return this.f125506i;
    }

    /* JADX INFO: renamed from: c */
    public final C17130e m114602c() {
        return this.f125500c;
    }

    /* JADX INFO: renamed from: d */
    public final int m114603d() {
        return this.f125501d;
    }

    /* JADX INFO: renamed from: e */
    public final int m114604e() {
        return this.f125502e;
    }

    /* JADX INFO: renamed from: f */
    public final String m114605f() {
        return this.f125503f;
    }

    /* JADX INFO: renamed from: g */
    public final long m114606g() {
        return this.f125504g;
    }
}
