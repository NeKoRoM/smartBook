package com.facebook.ads.redexgen.core;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8056Gb {
    public final int A00;
    public final int A01;
    public final String A02;

    public C8056Gb(int i3, int i4, String str) {
        this.A00 = i3;
        this.A01 = i4;
        this.A02 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C8056Gb c8056Gb = (C8056Gb) obj;
        if (this.A00 == c8056Gb.A00 && this.A01 == c8056Gb.A01 && TextUtils.equals(this.A02, c8056Gb.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A00;
        int i3 = result * 31;
        int result2 = this.A01;
        int result3 = (i3 + result2) * 31;
        int result4 = this.A02 != null ? this.A02.hashCode() : 0;
        return result3 + result4;
    }
}
