package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.57 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC738357 {
    public static String[] A00 = {"X094Ff6hX91n4UOeNZ5q6xBODyRF", "3SZuvdCuB3BE6lfK5qku2XxobaMEdUie", "GC5CoEiK4nrbG2wHW0FtwppW4DiO", "wga3z1tjiA3hov6SpIvZwMukezgQNZlv", "3xUgR2JHsSdawQ9thG1dfHrpvR", "GYcoMrIBN4ZdBxcuGgG7c5lcAAiSjlKe", "4bECUaOSHZBdJ", ""};

    public static int A00(C737953 c737953, AbstractC73484Y abstractC73484Y, View view, View view2, AbstractC73644o abstractC73644o, boolean z2) {
        if (abstractC73644o.A0W() == 0) {
            return 0;
        }
        int iA03 = c737953.A03();
        if (A00[0].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[1] = "A1oAKfZoAPhZUsftVBl6ZIJw4txQWtbe";
        strArr[5] = "SaLVqq6GZrXjANh28rEV2dsKSTV0teZe";
        if (iA03 == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(abstractC73644o.A0p(view) - abstractC73644o.A0p(view2)) + 1;
        }
        int iA0C = abstractC73484Y.A0C(view2) - abstractC73484Y.A0F(view);
        int extend = abstractC73484Y.A0B();
        return Math.min(extend, iA0C);
    }

    public static int A01(C737953 c737953, AbstractC73484Y abstractC73484Y, View view, View view2, AbstractC73644o abstractC73644o, boolean z2) {
        if (abstractC73644o.A0W() == 0 || c737953.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return c737953.A03();
        }
        int iA0C = abstractC73484Y.A0C(view2) - abstractC73484Y.A0F(view);
        int iA0p = abstractC73644o.A0p(view);
        int laidOutArea = abstractC73644o.A0p(view2);
        float fAbs = iA0C / (Math.abs(iA0p - laidOutArea) + 1);
        int laidOutArea2 = c737953.A03();
        return (int) (fAbs * laidOutArea2);
    }

    public static int A02(C737953 c737953, AbstractC73484Y abstractC73484Y, View view, View view2, AbstractC73644o abstractC73644o, boolean z2, boolean z3) {
        int laidOutArea;
        if (abstractC73644o.A0W() == 0 || c737953.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        int maxPosition = Math.min(abstractC73644o.A0p(view), abstractC73644o.A0p(view2));
        int iA0p = abstractC73644o.A0p(view);
        int minPosition = abstractC73644o.A0p(view2);
        int iMax = Math.max(iA0p, minPosition);
        if (z3) {
            int minPosition2 = c737953.A03();
            laidOutArea = Math.max(0, (minPosition2 - iMax) - 1);
        } else {
            laidOutArea = Math.max(0, maxPosition);
        }
        if (!z2) {
            return laidOutArea;
        }
        int itemsBefore = abstractC73484Y.A0C(view2);
        int minPosition3 = abstractC73484Y.A0F(view);
        int maxPosition2 = Math.abs(itemsBefore - minPosition3);
        int itemsBefore2 = abstractC73644o.A0p(view);
        int minPosition4 = abstractC73644o.A0p(view2);
        float fAbs = laidOutArea * (maxPosition2 / (Math.abs(itemsBefore2 - minPosition4) + 1));
        int itemsBefore3 = abstractC73484Y.A0A();
        int minPosition5 = abstractC73484Y.A0F(view);
        return Math.round(fAbs + (itemsBefore3 - minPosition5));
    }
}
