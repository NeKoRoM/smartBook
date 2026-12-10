package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O */
/* JADX INFO: loaded from: classes7.dex */
public class C20193O<T> {

    /* JADX INFO: renamed from: e */
    public static final C20782kg.c f145789e = new C20782kg.c();

    /* JADX INFO: renamed from: a */
    private volatile long f145790a;

    /* JADX INFO: renamed from: b */
    private volatile long f145791b;

    /* JADX INFO: renamed from: c */
    private long f145792c = 0;

    /* JADX INFO: renamed from: d */
    @Nullable
    private T f145793d = null;

    public C20193O(long j3, long j4) {
        this.f145790a = j3;
        this.f145791b = j4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T m130853a() {
        return this.f145793d;
    }

    /* JADX INFO: renamed from: a */
    public void m130854a(long j3, long j4) {
        this.f145790a = j3;
        this.f145791b = j4;
    }

    /* JADX INFO: renamed from: a */
    public void m130855a(@Nullable T t2) {
        this.f145793d = t2;
        this.f145792c = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m130856b() {
        return this.f145793d == null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m130857c() {
        if (this.f145792c == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f145792c;
        return jCurrentTimeMillis > this.f145791b || jCurrentTimeMillis < 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m130858d() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f145792c;
        return jCurrentTimeMillis > this.f145790a || jCurrentTimeMillis < 0;
    }

    public String toString() {
        return "CachedData{refreshTime=" + this.f145790a + ", mCachedTime=" + this.f145792c + ", expiryTime=" + this.f145791b + ", mCachedData=" + this.f145793d + '}';
    }
}
