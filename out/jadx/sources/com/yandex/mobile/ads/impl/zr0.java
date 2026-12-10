package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
public class zr0 {

    /* JADX INFO: renamed from: a */
    public final Object f161997a;

    /* JADX INFO: renamed from: b */
    public final int f161998b;

    /* JADX INFO: renamed from: c */
    public final int f161999c;

    /* JADX INFO: renamed from: d */
    public final long f162000d;

    /* JADX INFO: renamed from: e */
    public final int f162001e;

    public zr0(int i3, long j3, Object obj) {
        this(obj, -1, -1, j3, i3);
    }

    protected zr0(zr0 zr0Var) {
        this.f161997a = zr0Var.f161997a;
        this.f161998b = zr0Var.f161998b;
        this.f161999c = zr0Var.f161999c;
        this.f162000d = zr0Var.f162000d;
        this.f162001e = zr0Var.f162001e;
    }

    public zr0(Object obj) {
        this(obj, -1L);
    }

    public zr0(Object obj, int i3, int i4, long j3) {
        this(obj, i3, i4, j3, -1);
    }

    private zr0(Object obj, int i3, int i4, long j3, int i5) {
        this.f161997a = obj;
        this.f161998b = i3;
        this.f161999c = i4;
        this.f162000d = j3;
        this.f162001e = i5;
    }

    public zr0(Object obj, long j3) {
        this(obj, -1, -1, j3, -1);
    }

    /* JADX INFO: renamed from: a */
    public final zr0 m143604a(Object obj) {
        return this.f161997a.equals(obj) ? this : new zr0(obj, this.f161998b, this.f161999c, this.f162000d, this.f162001e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m143605a() {
        return this.f161998b != -1;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr0)) {
            return false;
        }
        zr0 zr0Var = (zr0) obj;
        return this.f161997a.equals(zr0Var.f161997a) && this.f161998b == zr0Var.f161998b && this.f161999c == zr0Var.f161999c && this.f162000d == zr0Var.f162000d && this.f162001e == zr0Var.f162001e;
    }

    public final int hashCode() {
        return ((((((((this.f161997a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f161998b) * 31) + this.f161999c) * 31) + ((int) this.f162000d)) * 31) + this.f162001e;
    }
}
