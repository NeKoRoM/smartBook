package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Of */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8547Of {
    public static float A00(C71461F c71461f) {
        int height = c71461f.A0E().A01();
        int width = c71461f.A0E().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d3) {
        int availableWidth = (int) (((double) (AbstractC8344LO.A00().widthPixels - (AbstractC8550Oi.A07 * 2))) / d3);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = AbstractC8385M3.A01(16);
        int ctaTextHeight = AbstractC8527OL.A0B;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC8550Oi.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = AbstractC8344LO.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC8546Oe A03(ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui, String str) {
        return new ViewOnClickListenerC8546Oe(viewOnClickListenerC8921Ui, str);
    }

    public static boolean A04(double d3) {
        return d3 < 0.9d;
    }

    public static boolean A05(double d3, int i3) {
        return A02(i3) < A01(d3);
    }

    public static boolean A06(int i3, int i4, double d3) {
        return i3 == 2 || A05(d3, i4);
    }
}
