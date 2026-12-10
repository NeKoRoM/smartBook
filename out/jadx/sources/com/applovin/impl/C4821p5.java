package com.applovin.impl;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.p5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4821p5 {

    /* JADX INFO: renamed from: a */
    public final String f57343a;

    /* JADX INFO: renamed from: b */
    public final C4318e9 f57344b;

    /* JADX INFO: renamed from: c */
    public final C4318e9 f57345c;

    /* JADX INFO: renamed from: d */
    public final int f57346d;

    /* JADX INFO: renamed from: e */
    public final int f57347e;

    public C4821p5(String str, C4318e9 c4318e9, C4318e9 c4318e10, int i3, int i4) {
        AbstractC4198b1.m46366a(i3 == 0 || i4 == 0);
        this.f57343a = AbstractC4198b1.m46365a(str);
        this.f57344b = (C4318e9) AbstractC4198b1.m46363a(c4318e9);
        this.f57345c = (C4318e9) AbstractC4198b1.m46363a(c4318e10);
        this.f57346d = i3;
        this.f57347e = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4821p5.class != obj.getClass()) {
            return false;
        }
        C4821p5 c4821p5 = (C4821p5) obj;
        return this.f57346d == c4821p5.f57346d && this.f57347e == c4821p5.f57347e && this.f57343a.equals(c4821p5.f57343a) && this.f57344b.equals(c4821p5.f57344b) && this.f57345c.equals(c4821p5.f57345c);
    }

    public int hashCode() {
        return ((((((((this.f57346d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f57347e) * 31) + this.f57343a.hashCode()) * 31) + this.f57344b.hashCode()) * 31) + this.f57345c.hashCode();
    }
}
