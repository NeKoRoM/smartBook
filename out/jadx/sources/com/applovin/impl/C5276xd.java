package com.applovin.impl;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.xd */
/* JADX INFO: loaded from: classes6.dex */
public class C5276xd {

    /* JADX INFO: renamed from: a */
    public final Object f60422a;

    /* JADX INFO: renamed from: b */
    public final int f60423b;

    /* JADX INFO: renamed from: c */
    public final int f60424c;

    /* JADX INFO: renamed from: d */
    public final long f60425d;

    /* JADX INFO: renamed from: e */
    public final int f60426e;

    protected C5276xd(C5276xd c5276xd) {
        this.f60422a = c5276xd.f60422a;
        this.f60423b = c5276xd.f60423b;
        this.f60424c = c5276xd.f60424c;
        this.f60425d = c5276xd.f60425d;
        this.f60426e = c5276xd.f60426e;
    }

    public C5276xd(Object obj) {
        this(obj, -1L);
    }

    public C5276xd(Object obj, int i3, int i4, long j3) {
        this(obj, i3, i4, j3, -1);
    }

    private C5276xd(Object obj, int i3, int i4, long j3, int i5) {
        this.f60422a = obj;
        this.f60423b = i3;
        this.f60424c = i4;
        this.f60425d = j3;
        this.f60426e = i5;
    }

    public C5276xd(Object obj, long j3) {
        this(obj, -1, -1, j3, -1);
    }

    public C5276xd(Object obj, long j3, int i3) {
        this(obj, -1, -1, j3, i3);
    }

    /* JADX INFO: renamed from: a */
    public C5276xd m53831a(Object obj) {
        return this.f60422a.equals(obj) ? this : new C5276xd(obj, this.f60423b, this.f60424c, this.f60425d, this.f60426e);
    }

    /* JADX INFO: renamed from: a */
    public boolean m53832a() {
        return this.f60423b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5276xd)) {
            return false;
        }
        C5276xd c5276xd = (C5276xd) obj;
        return this.f60422a.equals(c5276xd.f60422a) && this.f60423b == c5276xd.f60423b && this.f60424c == c5276xd.f60424c && this.f60425d == c5276xd.f60425d && this.f60426e == c5276xd.f60426e;
    }

    public int hashCode() {
        return ((((((((this.f60422a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f60423b) * 31) + this.f60424c) * 31) + ((int) this.f60425d)) * 31) + this.f60426e;
    }
}
