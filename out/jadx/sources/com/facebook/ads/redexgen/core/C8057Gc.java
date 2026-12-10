package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8057Gc implements Comparable<C8057Gc> {
    public static String[] A07 = {"Pg1hszkiSUaQ1Q3zUSDOGcwj", "XShA8NFwXMYGNPNQ1BnInLPPJxqL39cw", "4AD4jwCbTLaGqX9NncWpOLB6kKpQgghq", "doOTHA4oEA3dklajbgRwWhS1FJUNjIcN", "kRAYWFoIfk1tahKyvQkcWyD9", "v3c98y91ZIbNDnVgLScu", "QZvUGrumLzA7euHuZCA08HkLf7D5kSmU", "3DTCIPMv7b0hO08Etp6WfnPKrfF9T0Ka"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final DefaultTrackSelector$Parameters A06;

    public C8057Gc(Format format, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, int i3) {
        this.A06 = defaultTrackSelector$Parameters;
        this.A05 = C7855D1.A0H(i3, false) ? 1 : 0;
        this.A03 = C7855D1.A0K(format, defaultTrackSelector$Parameters.A07) ? 1 : 0;
        this.A02 = (format.A0D & 1) != 0 ? 1 : 0;
        this.A01 = format.A05;
        this.A04 = format.A0C;
        this.A00 = format.A04;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C8057Gc c8057Gc) {
        if (this.A05 != c8057Gc.A05) {
            return C7855D1.A01(this.A05, c8057Gc.A05);
        }
        if (this.A03 != c8057Gc.A03) {
            return C7855D1.A01(this.A03, c8057Gc.A03);
        }
        if (this.A02 != c8057Gc.A02) {
            return C7855D1.A01(this.A02, c8057Gc.A02);
        }
        if (this.A06.A0D) {
            int i3 = c8057Gc.A00;
            if (A07[3].charAt(16) == 'v') {
                throw new RuntimeException();
            }
            A07[1] = "Pc63tSmZUGJUTTfLdPyCZoSTnPj3qyRn";
            return C7855D1.A01(i3, this.A00);
        }
        int i4 = this.A05 != 1 ? -1 : 1;
        int i5 = this.A01;
        int resultSign = c8057Gc.A01;
        if (i5 != resultSign) {
            int i6 = this.A01;
            int resultSign2 = c8057Gc.A01;
            return C7855D1.A01(i6, resultSign2) * i4;
        }
        int i7 = this.A04;
        int resultSign3 = c8057Gc.A04;
        if (i7 != resultSign3) {
            int i8 = this.A04;
            int resultSign4 = c8057Gc.A04;
            return C7855D1.A01(i8, resultSign4) * i4;
        }
        int i9 = this.A00;
        int resultSign5 = c8057Gc.A00;
        return C7855D1.A01(i9, resultSign5) * i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C8057Gc c8057Gc = (C8057Gc) obj;
        return this.A05 == c8057Gc.A05 && this.A03 == c8057Gc.A03 && this.A02 == c8057Gc.A02 && this.A01 == c8057Gc.A01 && this.A04 == c8057Gc.A04 && this.A00 == c8057Gc.A00;
    }

    public final int hashCode() {
        int result = this.A05;
        int i3 = result * 31;
        int result2 = this.A03;
        int result3 = (((i3 + result2) * 31) + this.A02) * 31;
        int result4 = this.A01;
        int result5 = (((result3 + result4) * 31) + this.A04) * 31;
        int result6 = this.A00;
        return result5 + result6;
    }
}
