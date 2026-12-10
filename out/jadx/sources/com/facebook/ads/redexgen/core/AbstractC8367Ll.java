package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ll */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8367Ll {
    public static byte[] A00;
    public static String[] A01 = {"LplfTEYRnODnDpz21EneRZRsMargZTNK", "2NrlLG7hqMfWnzI4aYc74QPIxJ4DJ1XR", "L7pmDhfbtl8pdMobHzydLQ1D6YOazgIb", "V9Kuj32Ww6lLhCXMI4XEd9rHt60G9lJq", "k0plFnx6zt0D5xnpu3Hlko5", "WGZsYEfxfTD4T7Cqe3yCHw86dz09xOKF", "rh2k8IOHNldhKVbVonTuZ6bN28ke0n", "kkjOWDxiYS6HSpJcTpvH6ub4oru0qlUQ"};
    public static final Pattern A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{Ascii.f52480CR, 121, 86, Ascii.f52490SO, 68, 81, 121, 86, Ascii.f52490SO, 126, 68, 8, 95, Ascii.f52493VT, 120, Ascii.f52490SO, Ascii.f52482FF, 126, 100, 8, Ascii.DEL, 120, Ascii.f52493VT, Ascii.f52489SI, 125, 75, 76, 76, 91, 80, 74, Ascii.f52488RS, 77, 74, 95, 93, 85, Ascii.f52488RS, 74, 76, 95, 93, 91, 77, 65, 67, 0, 72, 79, 77, 75, 76, 65, 65, 69, 0, 79, 74, 93};
    }

    static {
        A07();
        A02 = Pattern.compile(A02(0, 24, 9));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 18)), -1, -1, false);
    }

    public static String A01(int i3) {
        if (i3 <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / i3) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, Throwable th) {
        int iA0K = C8187Im.A0K(context);
        int maxStacktraceLines = C8187Im.A03(context);
        return A06(th, iA0K, maxStacktraceLines, C8187Im.A1X(context));
    }

    public static String A04(String str) {
        Matcher matcher = A02.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(Throwable th, int i3, int i4, boolean z2) {
        String strA02 = A02(0, 0, 105);
        if (th == null) {
            return strA02;
        }
        try {
            C8986Vm c8986Vm = new C8986Vm();
            InterfaceC8365Lj c8985Vl = c8986Vm;
            String[] strArr = A01;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "oxxlcYcFfaMihpA7yH6yiqF";
            strArr2[6] = "gkLsRpbpRAovdKGTxU7IYJzRyz6pLt";
            if (i4 >= 0) {
                c8985Vl = new C8984Vk(c8985Vl, i4);
            }
            if (i3 >= 0) {
                c8985Vl = new C8983Vj(c8985Vl, i3, i3);
            }
            if (z2) {
                c8985Vl = new C8985Vl(c8985Vl);
            }
            C8987Vn c8987Vn = new C8987Vn(c8986Vm, 1, c8985Vl);
            th.printStackTrace(new PrintWriter(new C8366Lk(c8987Vn)));
            c8987Vn.flush();
            return c8986Vm.toString();
        } catch (Exception unused) {
            return strA02;
        }
    }

    public static boolean A08(C8364Li c8364Li) {
        String middle = c8364Li.A02();
        if (middle == null) {
            return false;
        }
        boolean zA0A = A0A(middle);
        if (A01[7].charAt(20) == 'o') {
            throw new RuntimeException();
        }
        A01[2] = "GqDFUg33w18rdOydcZHrPduzmWx6ZxUu";
        if (zA0A) {
            return true;
        }
        for (String str : c8364Li.A01()) {
            if (A01[2].charAt(10) != '8') {
                if (A0A(str)) {
                    return true;
                }
            } else {
                String[] strArr = A01;
                strArr[5] = "ZCUrIEQiGOY9U2nVCEFSNgqRdbKvDffQ";
                strArr[0] = "2Hs1eEyuwWDgIwWONAgBlK6IqUqjA257";
                if (A0A(str)) {
                    return true;
                }
            }
        }
        Iterator<String> it = c8364Li.A00().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 2));
    }
}
