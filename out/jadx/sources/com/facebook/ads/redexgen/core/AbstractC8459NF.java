package com.facebook.ads.redexgen.core;

import android.view.View;
import com.facebook.ads.NativeAdLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8459NF {
    public static String[] A00 = {"B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "N7Y4O4Xp0bXRpwQYmrnUbbD5XPNn0nfl", "PsTgqcCc8jcMoxm2RXWy1mA6rhf59", "zMLnehec4ICfDGOtTSDp3symXOGZpaRx", "AnvCnC9uV", "JoTWE5M61fQkMjrwCjPz5KG5vu8cqeKb", "O6aKPphMSjoWO4xDWlhiQ7T2kp0fs"};
    public static final int A01 = (int) (AbstractC8345LP.A02 * 200.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 200.0f);
    public static final int A02 = (int) (AbstractC8345LP.A02 * 50.0f);

    public static EnumC713413 A00(NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return EnumC713413.A04;
        }
        if (A03(nativeAdLayout)) {
            return EnumC713413.A05;
        }
        return EnumC713413.A03;
    }

    public static AbstractC8458NE A01(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, View view) {
        if (view == null) {
            return null;
        }
        int w2 = view.getWidth();
        int height = view.getHeight();
        if (w2 >= A01 && height >= A01) {
            return new C8940V1(c9237Zs, interfaceC8208J7, str);
        }
        if (w2 >= A03) {
            int i3 = A02;
            String[] strArr = A00;
            if (strArr[6].charAt(28) == strArr[4].charAt(28)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[7] = "MXaU9iKOIfaGo19ccmM4SYJQh1BEv";
            strArr2[3] = "urarsFS1owFx4szCeqq2cq67A77KP";
            if (height >= i3) {
                return new C8941V2(c9237Zs, interfaceC8208J7, str);
            }
        }
        return null;
    }

    public static C8942V3 A02(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, C71661Z c71661z, InterfaceC8410MS interfaceC8410MS, InterfaceC8409MR interfaceC8409MR) {
        return new C8942V3(c9237Zs, interfaceC8208J7, str, c71661z, interfaceC8410MS, interfaceC8409MR);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public static boolean A03(NativeAdLayout nativeAdLayout) {
        int i3;
        int h3;
        int w2;
        int w3;
        int width = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        int w4 = A01;
        if (width < w4) {
            i3 = A03;
            String[] strArr = A00;
            String str = strArr[1];
            String str2 = strArr[0];
            h3 = str.length();
            w2 = str2.length();
            if (h3 != w2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[1] = "e";
            strArr2[0] = "I";
            if (width >= i3) {
                w3 = A02;
                if (height < w3) {
                }
            }
            return true;
        }
        int w5 = A01;
        if (height < w5) {
            i3 = A03;
            String[] strArr3 = A00;
            String str3 = strArr3[1];
            String str4 = strArr3[0];
            h3 = str3.length();
            w2 = str4.length();
            if (h3 != w2) {
                throw new RuntimeException();
            }
            String[] strArr4 = A00;
            strArr4[1] = "e";
            strArr4[0] = "I";
            if (width >= i3) {
                w3 = A02;
                if (height < w3) {
                }
            }
            return true;
        }
        return false;
    }
}
