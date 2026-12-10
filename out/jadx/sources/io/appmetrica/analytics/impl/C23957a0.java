package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23957a0 {

    /* JADX INFO: renamed from: a */
    public final String f164330a;

    /* JADX INFO: renamed from: b */
    public final long f164331b;

    public C23957a0(String str, long j3) {
        this.f164330a = str;
        this.f164331b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C23957a0.class != obj.getClass()) {
            return false;
        }
        C23957a0 c23957a0 = (C23957a0) obj;
        if (this.f164331b != c23957a0.f164331b) {
            return false;
        }
        String str = this.f164330a;
        String str2 = c23957a0.f164330a;
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
        } else if (str2 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f164330a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j3 = this.f164331b;
        return (iHashCode * 31) + ((int) (j3 ^ (j3 >>> 32)));
    }
}
