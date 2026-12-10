package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class mq1 {

    /* JADX INFO: renamed from: c */
    public static final mq1 f155620c;

    /* JADX INFO: renamed from: a */
    public final long f155621a;

    /* JADX INFO: renamed from: b */
    public final long f155622b;

    static {
        mq1 mq1Var = new mq1(0L, 0L);
        new mq1(Long.MAX_VALUE, Long.MAX_VALUE);
        new mq1(Long.MAX_VALUE, 0L);
        new mq1(0L, Long.MAX_VALUE);
        f155620c = mq1Var;
    }

    public mq1(long j3, long j4) {
        C21988le.m138531a(j3 >= 0);
        C21988le.m138531a(j4 >= 0);
        this.f155621a = j3;
        this.f155622b = j4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mq1.class != obj.getClass()) {
            return false;
        }
        mq1 mq1Var = (mq1) obj;
        return this.f155621a == mq1Var.f155621a && this.f155622b == mq1Var.f155622b;
    }

    public final int hashCode() {
        return (((int) this.f155621a) * 31) + ((int) this.f155622b);
    }
}
