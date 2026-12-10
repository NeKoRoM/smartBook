package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7952Et {
    public static String[] A04 = {"QJblDe3wVK6feXal4ldrY3QcOGG4UkHt", "2zepy1PmZTCf4jSxyWiaVOuG1uYDUhxq", "yYSZkIRTXInaVK1F9QQ9YZR4hxi7L96x", "9Bt0bU", "BsbuUwvwQ1kbtWiwTekQfziPaSue0dsw", "yLqexVAazno3TL8TDAW38tYF3t4XrW", "8DUKE7RXBSYmkSj7feSXhV2S4GEg6t2h", "8s5VPXlVl4Lwrm8gOC5ZhnLqGhthAU"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;

    public C7952Et(int i3) {
        this(i3, -1L);
    }

    public C7952Et(int i3, int i4, int i5, long j3) {
        this.A02 = i3;
        this.A00 = i4;
        this.A01 = i5;
        this.A03 = j3;
    }

    public C7952Et(int i3, long j3) {
        this(i3, -1, -1, j3);
    }

    public final C7952Et A00(int i3) {
        if (this.A02 == i3) {
            return this;
        }
        return new C7952Et(i3, this.A00, this.A01, this.A03);
    }

    public final boolean A01() {
        return this.A00 != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7952Et c7952Et = (C7952Et) obj;
        if (this.A02 == c7952Et.A02 && this.A00 == c7952Et.A00) {
            int i3 = this.A01;
            String[] strArr = A04;
            if (strArr[2].charAt(6) != strArr[6].charAt(6)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[7] = "3akbSKdkYbqYqb8XM8EoWhMtdFIZ3n";
            strArr2[5] = "92eUK6p4zC0e1AjStm6aKeEHBLYU05";
            if (i3 == c7952Et.A01 && this.A03 == c7952Et.A03) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result3 = this.A01;
        return ((result2 + result3) * 31) + ((int) this.A03);
    }
}
