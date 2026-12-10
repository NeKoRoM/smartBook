package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes14.dex */
public final class nq1 {

    /* JADX INFO: renamed from: c */
    public static final nq1 f155986c = new nq1(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f155987a;

    /* JADX INFO: renamed from: b */
    public final long f155988b;

    public nq1(long j3, long j4) {
        this.f155987a = j3;
        this.f155988b = j4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nq1.class != obj.getClass()) {
            return false;
        }
        nq1 nq1Var = (nq1) obj;
        return this.f155987a == nq1Var.f155987a && this.f155988b == nq1Var.f155988b;
    }

    public final int hashCode() {
        return (((int) this.f155987a) * 31) + ((int) this.f155988b);
    }

    public final String toString() {
        return "[timeUs=" + this.f155987a + ", position=" + this.f155988b + C14170v8.i.f104248e;
    }
}
