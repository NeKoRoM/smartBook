package com.facebook.ads.redexgen.core;

import com.json.C13832nb;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8199Iy {
    public static String[] A04 = {"VndfGBIDInq1AmGKWEXIYtH", "X1ufgR44W1Z84U", C13832nb.f102296q, "", "za8Aa", "xjBfTCMiG1bFh7NB9hwMlLVXQHNbTqdl", "vkDSrNK7CnANJUjGZxXcCXY", "njWPP"};
    public EnumC8196Iv A01 = EnumC8196Iv.A03;
    public EnumC8197Iw A02 = EnumC8197Iw.A06;
    public EnumC8198Ix A03 = EnumC8198Ix.A02;
    public EnumC8195Iu A00 = EnumC8195Iu.A02;

    public final void A00() {
        this.A00 = EnumC8195Iu.A03;
    }

    public final void A01() {
        this.A02 = EnumC8197Iw.A04;
    }

    public final void A02() {
        this.A02 = EnumC8197Iw.A05;
    }

    public final void A03() {
        this.A03 = EnumC8198Ix.A03;
    }

    public final boolean A04() {
        if (this.A02 != EnumC8197Iw.A06) {
            EnumC8197Iw enumC8197Iw = this.A02;
            String[] strArr = A04;
            if (strArr[6].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[6] = "r152EQyYeE04Ovy9QYMfnLx";
            strArr2[0] = "I6yTYbMajK96Zgvn6mn7gLC";
            if (enumC8197Iw != EnumC8197Iw.A02 && this.A02 != EnumC8197Iw.A05) {
                return false;
            }
        }
        return true;
    }

    public final boolean A05() {
        return this.A02 == EnumC8197Iw.A06 || this.A02 == EnumC8197Iw.A02;
    }

    public final boolean A06() {
        return this.A03 == EnumC8198Ix.A03;
    }

    public final boolean A07() {
        return this.A00 == EnumC8195Iu.A03;
    }
}
