package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.app.KeyguardManager;
import android.util.Log;
import android.view.Window;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ML */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8403ML {
    public static byte[] A00;
    public static String[] A01 = {"cuUzkH3QdbH3cJp2RF", "kphHRdIOrc0r15jsPfyG2Jy", "YnKzEWoXtdzuP95TROGjIP", "O6qhnuon9ci7avdCdn", "JszjlqJauoZ2AkEe", "2iwMqZkAQKEhQz1BEXGjAw", "tv2fwm9vcfvUl0RC5d9GYW3eB7CSJdU", "VWHYkG5jfvcYH9oXKfgyVS7MLxk2p9iO"};
    public static final String A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[3].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "jOZxNa7dXP1jVDPJoO";
            strArr2[0] = "z9aGKGtKVlVAFuhw7X";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 48);
            i6++;
        }
    }

    public static void A02() {
        A00 = new byte[]{79, 119, 122, 71, 92, 90, 79, 75, 86, 80, 81, Ascii.f52492US, 86, 81, Ascii.f52492US, 72, 86, 81, 91, 80, 72, Ascii.f52492US, 86, 81, 89, 80, Ascii.f52492US, 92, 87, 90, 92, 84, 98, 108, 112, 110, 124, 104, 123, 109, 91, 87, 66, Ascii.f52489SI, Ascii.DC4, Ascii.f52490SO, Ascii.SYN, 4, 96, 113, 115, 124, 112, 117, 100, 113, 117, 110, 96, 99};
    }

    static {
        A02();
        A02 = C8403ML.class.getSimpleName();
    }

    public static Map<String, String> A01(C9237Zs c9237Zs) {
        Window window;
        HashMap map = new HashMap();
        if (c9237Zs == null) {
            return map;
        }
        try {
            map.put(A00(40, 3, 0), String.valueOf(A04(c9237Zs)));
            Activity activityA0D = c9237Zs.A0D();
            if (activityA0D != null && (window = activityA0D.getWindow()) != null) {
                int i3 = window.getAttributes().flags;
                int flags = window.getAttributes().type;
                map.put(A00(58, 2, 39), Integer.toString(flags));
                int type = 4194304 & i3;
                String strA00 = A00(1, 1, 118);
                String flagDismissKeyguardEnabled = A00(0, 1, 79);
                map.put(A00(48, 5, 39), type > 0 ? strA00 : flagDismissKeyguardEnabled);
                int type2 = 524288 & i3;
                if (A01[6].length() == 6) {
                    throw new RuntimeException();
                }
                A01[7] = "5jjmsuOSeLdxH4ITovSaNkR7tPO8fpvx";
                if (type2 <= 0) {
                    strA00 = flagDismissKeyguardEnabled;
                }
                map.put(A00(53, 5, 50), strA00);
            }
        } catch (Exception e3) {
            Log.e(A02, A00(2, 30, 15), e3);
            InterfaceC75618D interfaceC75618DA07 = c9237Zs.A07();
            int type3 = AbstractC75628E.A2T;
            interfaceC75618DA07.AA0(A00(43, 5, 77), type3, new C75638F(e3));
        }
        return map;
    }

    public static boolean A03(C9237Zs c9237Zs) {
        return !C8386M4.A04(A01(c9237Zs));
    }

    public static boolean A04(C9237Zs c9237Zs) {
        KeyguardManager keyguardManager = (KeyguardManager) c9237Zs.getSystemService(A00(32, 8, 57));
        return keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode();
    }
}
