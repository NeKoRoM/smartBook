package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes3.dex */
final class as0 {

    /* JADX INFO: renamed from: a */
    public final ds0.C21498b f150056a;

    /* JADX INFO: renamed from: b */
    public final long f150057b;

    /* JADX INFO: renamed from: c */
    public final long f150058c;

    /* JADX INFO: renamed from: d */
    public final long f150059d;

    /* JADX INFO: renamed from: e */
    public final long f150060e;

    /* JADX INFO: renamed from: f */
    public final boolean f150061f;

    /* JADX INFO: renamed from: g */
    public final boolean f150062g;

    /* JADX INFO: renamed from: h */
    public final boolean f150063h;

    /* JADX INFO: renamed from: i */
    public final boolean f150064i;

    as0(ds0.C21498b c21498b, long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        C21988le.m138531a(!z5 || z3);
        C21988le.m138531a(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        C21988le.m138531a(z6);
        this.f150056a = c21498b;
        this.f150057b = j3;
        this.f150058c = j4;
        this.f150059d = j5;
        this.f150060e = j6;
        this.f150061f = z2;
        this.f150062g = z3;
        this.f150063h = z4;
        this.f150064i = z5;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || as0.class != obj.getClass()) {
            return false;
        }
        as0 as0Var = (as0) obj;
        return this.f150057b == as0Var.f150057b && this.f150058c == as0Var.f150058c && this.f150059d == as0Var.f150059d && this.f150060e == as0Var.f150060e && this.f150061f == as0Var.f150061f && this.f150062g == as0Var.f150062g && this.f150063h == as0Var.f150063h && this.f150064i == as0Var.f150064i && u12.m141302a(this.f150056a, as0Var.f150056a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.f150056a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.f150057b)) * 31) + ((int) this.f150058c)) * 31) + ((int) this.f150059d)) * 31) + ((int) this.f150060e)) * 31) + (this.f150061f ? 1 : 0)) * 31) + (this.f150062g ? 1 : 0)) * 31) + (this.f150063h ? 1 : 0)) * 31) + (this.f150064i ? 1 : 0);
    }
}
