package com.applovin.impl;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.yd */
/* JADX INFO: loaded from: classes14.dex */
final class C5313yd {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4174ae.a f60647a;

    /* JADX INFO: renamed from: b */
    public final long f60648b;

    /* JADX INFO: renamed from: c */
    public final long f60649c;

    /* JADX INFO: renamed from: d */
    public final long f60650d;

    /* JADX INFO: renamed from: e */
    public final long f60651e;

    /* JADX INFO: renamed from: f */
    public final boolean f60652f;

    /* JADX INFO: renamed from: g */
    public final boolean f60653g;

    /* JADX INFO: renamed from: h */
    public final boolean f60654h;

    /* JADX INFO: renamed from: i */
    public final boolean f60655i;

    C5313yd(InterfaceC4174ae.a aVar, long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        AbstractC4198b1.m46366a(!z5 || z3);
        AbstractC4198b1.m46366a(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        AbstractC4198b1.m46366a(z6);
        this.f60647a = aVar;
        this.f60648b = j3;
        this.f60649c = j4;
        this.f60650d = j5;
        this.f60651e = j6;
        this.f60652f = z2;
        this.f60653g = z3;
        this.f60654h = z4;
        this.f60655i = z5;
    }

    /* JADX INFO: renamed from: a */
    public C5313yd m54150a(long j3) {
        return j3 == this.f60649c ? this : new C5313yd(this.f60647a, this.f60648b, j3, this.f60650d, this.f60651e, this.f60652f, this.f60653g, this.f60654h, this.f60655i);
    }

    /* JADX INFO: renamed from: b */
    public C5313yd m54151b(long j3) {
        return j3 == this.f60648b ? this : new C5313yd(this.f60647a, j3, this.f60649c, this.f60650d, this.f60651e, this.f60652f, this.f60653g, this.f60654h, this.f60655i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5313yd.class != obj.getClass()) {
            return false;
        }
        C5313yd c5313yd = (C5313yd) obj;
        return this.f60648b == c5313yd.f60648b && this.f60649c == c5313yd.f60649c && this.f60650d == c5313yd.f60650d && this.f60651e == c5313yd.f60651e && this.f60652f == c5313yd.f60652f && this.f60653g == c5313yd.f60653g && this.f60654h == c5313yd.f60654h && this.f60655i == c5313yd.f60655i && AbstractC5288xp.m53949a(this.f60647a, c5313yd.f60647a);
    }

    public int hashCode() {
        return ((((((((((((((((this.f60647a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.f60648b)) * 31) + ((int) this.f60649c)) * 31) + ((int) this.f60650d)) * 31) + ((int) this.f60651e)) * 31) + (this.f60652f ? 1 : 0)) * 31) + (this.f60653g ? 1 : 0)) * 31) + (this.f60654h ? 1 : 0)) * 31) + (this.f60655i ? 1 : 0);
    }
}
