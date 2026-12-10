package io.appmetrica.analytics.impl;

import p012b.AbstractC3742q;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24570x7 {

    /* JADX INFO: renamed from: a */
    public final long f165946a;

    /* JADX INFO: renamed from: b */
    public final int f165947b;

    public C24570x7(int i3, long j3) {
        this.f165946a = j3;
        this.f165947b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24570x7)) {
            return false;
        }
        C24570x7 c24570x7 = (C24570x7) obj;
        return this.f165946a == c24570x7.f165946a && this.f165947b == c24570x7.f165947b;
    }

    public final int hashCode() {
        return this.f165947b + (AbstractC3742q.m42684a(this.f165946a) * 31);
    }

    public final String toString() {
        return "DecimalProtoModel(mantissa=" + this.f165946a + ", exponent=" + this.f165947b + ')';
    }
}
