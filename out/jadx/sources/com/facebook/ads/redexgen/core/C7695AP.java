package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7695AP {
    public static String[] A02 = {"z5cWhBKwyfDPSiydbjddEPZfwt53ja0x", "cRtyb", "3nl2uEmm3Y6v2r6DUjAJFGqyxF5bM8Tl", "Xh7r", "szA3L8LMw85djaignONCiRG8", "IkzVIE", "xrsAK", "aL7FDs2Gv9osoDuKJqGKfwNkNHCE1i97"};
    public final int A00;
    public final C7952Et A01;

    public C7695AP(int i3, C7952Et c7952Et) {
        this.A00 = i3;
        this.A01 = c7952Et;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7695AP c7695ap = (C7695AP) obj;
        String[] strArr = A02;
        if (strArr[5].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[2] = "kxld16OEBNgi84xJjJHT7I1GCW5BWB1v";
        strArr2[0] = "YhTGjjkd4nQlp6zPvBFYrrZ7l65Vw2gm";
        if (this.A00 == c7695ap.A00) {
            C7952Et c7952Et = this.A01;
            if (A02[7].charAt(9) != '6') {
                String[] strArr3 = A02;
                strArr3[5] = "HGjNL7";
                strArr3[3] = "NcRh";
                if (c7952Et.equals(c7695ap.A01)) {
                    return true;
                }
            } else {
                String[] strArr4 = A02;
                strArr4[6] = "oEAqE";
                strArr4[1] = "ZR52c";
                if (c7952Et.equals(c7695ap.A01)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }
}
