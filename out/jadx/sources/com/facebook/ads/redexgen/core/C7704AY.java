package com.facebook.ads.redexgen.core;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7704AY {
    public static final C7704AY A04 = new C7703AX().A00();
    public AudioAttributes A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C7704AY(int i3, int i4, int i5) {
        this.A01 = i3;
        this.A02 = i4;
        this.A03 = i5;
    }

    public final AudioAttributes A00() {
        if (this.A00 == null) {
            this.A00 = new AudioAttributes.Builder().setContentType(this.A01).setFlags(this.A02).setUsage(this.A03).build();
        }
        return this.A00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7704AY c7704ay = (C7704AY) obj;
        return this.A01 == c7704ay.A01 && this.A02 == c7704ay.A02 && this.A03 == c7704ay.A03;
    }

    public final int hashCode() {
        int result = this.A01;
        int result2 = ((((17 * 31) + result) * 31) + this.A02) * 31;
        int result3 = this.A03;
        return result2 + result3;
    }
}
