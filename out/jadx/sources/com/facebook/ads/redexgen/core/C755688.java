package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.88 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C755688 {
    public static SparseIntArray A00;
    public static Executor A01;
    public static boolean A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"7RJhgfAHrbCmdmvJO272XvW7u1fNB6AD", "SRAGcoTEjCaoOjv1TM3aABjegfXmDbQ2", "TJJTsgNcbEXqB1u8vE3MpXQkjlg70u98", "t1ySRzXu9XpLihhV0EPpMNwY8xH1TItL", "3rsqEGuQmw5YOXxTuvx2sfjKNK9b", "ZMUzhorUr0JjW6bP", "tg0Wl7kwCnCjIdXfhu7KKTsHjGWToUDr", "3JMITBtDsKuz"};
    public static final List<Integer> A06;
    public static final List<C755789> A07;
    public static final AtomicBoolean A08;
    public static final AtomicInteger A09;
    public static final AtomicReference<InterfaceC755486> A0A;
    public static final AtomicReference<InterfaceC755587> A0B;
    public static final AtomicReference<Boolean> A0C;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{117, 105, -86, -83, -83, -78, -67, -78, -72, -73, -86, -75, -110, -73, -81, -72, 105, -122, 105, -53, -65, Ascii.f52482FF, 4, Ascii.DC2, Ascii.DC2, 0, 6, 4, -65, -36, -65, -43, -55, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52484GS, 34, Ascii.f52481EM, Ascii.f52490SO, -20, Ascii.CAN, Ascii.f52480CR, Ascii.f52490SO, -55, -26, -55, -46, -91, -61, -48, -119, -42, -126, -50, -47, -55, -126, -90, -57, -60, -41, -55, -126, -89, -40, -57, -48, -42, -112, -126, -91, -47, -48, -42, -57, -38, -42, -126, -53, -43, -126, -48, -41, -50, -50, -112, -74, -30, -24, -31, -25, -40, -27, -83, -109, -46, -13, -16, 3, -11, -82, -15, 0, -17, 1, -10, -82, -16, -13, -15, -17, 3, 1, -13, -82, -3, -12, -82, -13, 4, -13, -4, 2, -82, 5, -9, 2, -10, -82, 1, 3, -16, 2, 7, -2, -13, -82, -53, -82, -56, -5, -26, -24, -24, -25, -24, -25, -93, -20, -15, -80, -16, -24, -16, -14, -11, -4, -93, -17, -14, -22, -93, -17, -20, -16, -20, -9, -92, -93, -49, -28, -10, -9, -93, -24, -7, -24, -15, -9, -67, -93, -12, 39, Ascii.DC2, Ascii.DC4, Ascii.f52492US, 35, Ascii.CAN, Ascii.f52488RS, Ascii.f52484GS, -49, -13, Ascii.DC4, 17, 36, Ascii.SYN, -49, -12, 37, Ascii.DC4, Ascii.f52484GS, 35, -49, 38, Ascii.CAN, 35, Ascii.ETB, -49, 34, 36, 17, 35, 40, Ascii.f52492US, Ascii.DC4, -49, -20, -49, -123, -72, -93, -91, -80, -76, -87, -81, -82, 96, -92, -75, -78, -87, -82, -89, 96, -84, -81, -89, -89, -87, -82, -89, 96, -92, -91, -94, -75, -89, 96, -91, -74, -91, -82, -76, 110, -55, -4, -25, -23, -12, -8, -19, -13, -14, -92, -9, -20, -13, -7, -16, -24, -92, -14, -13, -8, -92, -20, -27, -12, -12, -23, -14, -92, -20, -23, -10, -23, -78, -122, -126, -127, -75, -92, -87, -91, -82, -93, -91, -114, -91, -76, -73, -81, -78, -85, -20, 17, 9, Ascii.DC2, -61, -25, 8, 5, Ascii.CAN, 10, -61, -24, Ascii.f52481EM, 8, 17, Ascii.ETB, -61, Ascii.SUB, Ascii.f52482FF, Ascii.ETB, Ascii.f52493VT, -61, Ascii.SYN, Ascii.CAN, 5, Ascii.ETB, Ascii.f52483FS, 19, 8, -61, -32, -61, -99, -72, -72, 105, -74, -86, -73, -62, 105, -82, -65, -82, -73, -67, -68, 105, -72, -81, 105, -68, -66, -85, -67, -62, -71, -82, 105, -84, -72, -83, -82, -125, 105, -8, -6, -11, -6, -9, 10, -9, -11, 2, 5, -3, -3, -1, 4, -3, -90, -77, -72, -93, -88, -87, -72, -87, -89, -72, -83, -77, -78, -93, -69, -77, -93, -73, -83, -85, -78, -91, -80, -93, -88, -91, -72, -91, -93, -80, -77, -85, -85, -83, -78, -85, -6, -8, -6, -1, -4, -60, -59, -65, -52, -49, -57, -57, -55, -50, -57, -49, -43, -54, -36, -47, -31, -16, -23, -23, -32, -25, Ascii.f52493VT, Ascii.DC2, 5, 1, Ascii.CAN, 3, Ascii.f52490SO, Ascii.f52493VT, 6, 3, Ascii.SYN, Ascii.f52493VT, 17, Ascii.DLE, -80, -89, -74, -71, -79, -76, -83};
    }

    static {
        A04();
        A00 = new SparseIntArray();
        A03 = false;
        A0B = new AtomicReference<>();
        A0A = new AtomicReference<>();
        A01 = Executors.newSingleThreadExecutor();
        A06 = Arrays.asList(10, 50, 100, 1000);
        A07 = Collections.synchronizedList(new ArrayList());
        A09 = new AtomicInteger();
        A08 = new AtomicBoolean();
        A0C = new AtomicReference<>(false);
        A02 = false;
    }

    public static int A00(String str, int i3, C75317j c75317j) {
        if ((A01(462, 7, 5).equals(str) && AbstractC75628E.A20 == i3) || A01(422, 5, 90).equals(str) || A01(442, 6, 62).equals(str)) {
            return 200;
        }
        if (A01(386, 36, 7).equals(str)) {
            return 50;
        }
        if (A01(371, 15, 89).equals(str)) {
            return AbstractC8189Io.A05(c75317j);
        }
        return -1;
    }

    public static /* synthetic */ List A02() {
        List<C755789> list = A07;
        if (A05[0].charAt(12) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[6] = "zk7JrRKdkqRVNKieaZlWPGFPyzHfiD6w";
        strArr[3] = "fyoGHU5IjzPGh6SPmUkkru2DTQYQg6uC";
        return list;
    }

    public static void A05(C75317j c75317j, int i3, int i4) {
        c75317j.A07().AA0(A01(427, 10, 35), AbstractC75628E.A2Z, new C75638F(A01(338, 33, 12) + i3, A01(87, 9, 54) + i4));
    }

    @Deprecated
    public static void A06(C75317j c75317j, String str, int i3, C75638F c75638f) {
        if (c75317j == null) {
            A0F(new RuntimeException(A01(48, 39, 37)));
            return;
        }
        AbstractC75307i.A01(c75317j.A01());
        if (A02 && c75638f.A01() == 0) {
            A0D(new RuntimeException(A01(96, 44, 81) + str + A01(31, 16, 108) + i3, c75638f));
        }
        try {
            if (A0J(c75317j, str, i3, Math.random(), c75638f)) {
                A09(c75317j, str, i3, c75638f);
            }
        } catch (Throwable th) {
            if (A05[7].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "Wr4fCxMFDWkIVvnx3dc83TKhQDpVGTp5";
            strArr[3] = "OVQSbEPH5m9BJKnAfFJqQw5cDphpT4wi";
            A0F(th);
        }
    }

    @Deprecated
    public static void A07(C75317j c75317j, String str, int i3, C75638F c75638f) {
        try {
            c75638f.A05(2);
            c75638f.A0A(false);
            c75638f.A06(1);
            if (AbstractC8189Io.A0Q(c75317j)) {
                c75638f.A08(true);
            } else {
                c75638f.A08(false);
            }
            A06(c75317j, str, i3, c75638f);
        } catch (Throwable t2) {
            A0F(t2);
        }
    }

    @Deprecated
    public static void A08(C75317j c75317j, String str, int i3, C75638F c75638f) {
        try {
            c75638f.A05(2);
            c75638f.A08(false);
            A06(c75317j, str, i3, c75638f);
        } catch (Throwable th) {
            String[] strArr = A05;
            if (strArr[2].charAt(18) != strArr[1].charAt(18)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[2] = "lrlTLjNTeannl0YPXC3Gfh7JwXVpOQq4";
            strArr2[1] = "kBSf974kPIRKP3U3j132aDHcl1k5alA0";
            A0F(th);
        }
    }

    public static void A09(C75317j c75317j, String str, int i3, C75638F c75638f) {
        synchronized (C755688.class) {
            if (!A03) {
                int iA01 = AbstractC8189Io.A01(c75317j);
                int threshold = A09.getAndIncrement();
                if (threshold < iA01 - 1) {
                    A07.add(new C755789(str, i3, c75638f));
                } else if (A09.get() == iA01) {
                    A07.add(new C755789(A01(427, 10, 35), AbstractC75628E.A2W, new C75638F(A01(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 42, 70) + str + A01(47, 1, 91) + i3)));
                }
            } else {
                A0A(c75317j, str, i3, c75638f, true);
            }
        }
    }

    public static void A0A(C75317j c75317j, String str, int i3, C75638F c75638f, boolean z2) {
        InterfaceC755587 interfaceC755587 = A0B.get();
        boolean z3 = interfaceC755587 != null && interfaceC755587.A9f();
        boolean z4 = A08.get();
        String[] strArr = A05;
        if (strArr[6].charAt(6) == strArr[3].charAt(6)) {
            throw new RuntimeException();
        }
        A05[0] = "wcUF0zMFhzDc2LBIPX26ddygqjW04ktX";
        if (z4 || z3) {
            int iA01 = c75638f.A01();
            String strA01 = A01(289, 17, 3);
            String strA02 = A01(31, 16, 108);
            if (iA01 == 0) {
                Log.e(strA01, A01(182, 37, IronSourceConstants.FIRST_INSTANCE_RESULT) + str + strA02 + i3, c75638f);
            } else {
                Log.i(strA01, A01(306, 32, 102) + str + strA02 + i3 + A01(19, 12, 98) + c75638f.getMessage() + A01(0, 19, 12) + c75638f.A03());
            }
        }
        C9228Zj c9228Zj = new C9228Zj(c75317j, str, i3, c75638f, interfaceC755587);
        if (z2) {
            A01.execute(c9228Zj);
        } else {
            c9228Zj.run();
        }
    }

    public static void A0C(C9236Zr c9236Zr, InterfaceC755587 interfaceC755587, InterfaceC755486 interfaceC755486, boolean z2) {
        A0A.set(interfaceC755486);
        A0B.set(interfaceC755587);
        A08.set(z2);
        synchronized (C755688.class) {
            if (!A03) {
                A03 = true;
                A01.execute(new C9229Zk(c9236Zr));
            }
        }
    }

    public static void A0D(final RuntimeException runtimeException) {
        if (A02) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.ads.redexgen.X.85
                @Override // java.lang.Runnable
                public final void run() {
                    throw runtimeException;
                }
            });
        }
    }

    @Deprecated
    public static void A0E(Throwable th) {
        if (A02) {
            A0D(new RuntimeException(A01(256, 33, 71), th));
        }
    }

    public static void A0F(Throwable th) {
        Log.e(A01(289, 17, 3), A01(219, 37, 3), th);
        if (A02) {
            A0D(new RuntimeException(th));
        }
    }

    public static boolean A0H(C75317j c75317j) {
        Boolean shouldSkipFunnelEventsForSession = A0C.get();
        return (shouldSkipFunnelEventsForSession == null || !shouldSkipFunnelEventsForSession.booleanValue()) && AbstractC8189Io.A0A(c75317j) != 0;
    }

    public static boolean A0I(C75317j c75317j) {
        Boolean shouldSkipFunnelEventsForSession = A0C.get();
        if (shouldSkipFunnelEventsForSession != null && shouldSkipFunnelEventsForSession.booleanValue()) {
            return false;
        }
        double funnelEventLogProbability = 1.0d / ((double) AbstractC8189Io.A0A(c75317j));
        return c75317j.A08().A00() <= funnelEventLogProbability;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x017b, code lost:
    
        com.facebook.ads.redexgen.core.C755688.A0C.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0185, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0186, code lost:
    
        if (r0 <= 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0188, code lost:
    
        r7 = 1.0d / ((double) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x018a, code lost:
    
        if (r11 == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x018c, code lost:
    
        r7 = r7 * r2;
        r2 = com.facebook.ads.redexgen.core.C755688.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x019e, code lost:
    
        if (r2[6].charAt(6) == r2[3].charAt(6)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a0, code lost:
    
        r2 = com.facebook.ads.redexgen.core.C755688.A05;
        r2[5] = "ov2u4VJ7e4Jf0Cpe";
        r2[4] = "3S8vDNMGZoIrI2ECoHj3stfewtnb";
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ae, code lost:
    
        if (r9 > r7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b0, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01b2, code lost:
    
        r2 = com.facebook.ads.redexgen.core.C755688.A05;
        r2[2] = "J7AbISTAh4tNpjUdhq3A9LORixiN2LjD";
        r2[1] = "NK4gpNISnoGezA2FzC3Uh9mHyAzfRHIK";
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c0, code lost:
    
        if (r9 > r7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c3, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c7, code lost:
    
        if (r9 > r7) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01cb, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0152, code lost:
    
        if (r6 == 2) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0161, code lost:
    
        if (r6 == 2) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0163, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0164, code lost:
    
        r0 = com.facebook.ads.redexgen.core.C755688.A0C.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016c, code lost:
    
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0172, code lost:
    
        if (r0.booleanValue() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0174, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0175, code lost:
    
        r0 = com.facebook.ads.redexgen.core.AbstractC8189Io.A0A(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0179, code lost:
    
        if (r0 != 0) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0J(C75317j c75317j, String str, int i3, double d3, C75638F c75638f) {
        double d4;
        boolean z2;
        int additionalDebugLoggingSamplingPercentage;
        try {
            int iA04 = AbstractC8189Io.A04(c75317j);
            if (iA04 < 1) {
                return false;
            }
            HashMap<String, Integer> blackListEventsHashMap = AbstractC8189Io.A0M(c75317j);
            Set<String> setKeySet = blackListEventsHashMap.keySet();
            String str2 = str + A01(47, 1, 91) + i3;
            boolean zContains = setKeySet.contains(str2);
            String[] strArr = A05;
            if (strArr[5].length() != strArr[4].length()) {
                String[] strArr2 = A05;
                strArr2[5] = "Da1Avoa7PC9D4jtB";
                strArr2[4] = "iedDIpQY7PrwfrxyH9GARbotTLh4";
                if (zContains) {
                    Integer num = blackListEventsHashMap.get(str2);
                    int additionalDebugLoggingSamplingPercentage2 = num != null ? num.intValue() : -1;
                    if (additionalDebugLoggingSamplingPercentage2 == 0) {
                        return false;
                    }
                    if (additionalDebugLoggingSamplingPercentage2 > 0) {
                        return d3 <= 1.0d / ((double) additionalDebugLoggingSamplingPercentage2);
                    }
                    int additionalDebugLoggingSamplingPercentage3 = AbstractC8189Io.A03(c75317j);
                    if (additionalDebugLoggingSamplingPercentage3 < 1) {
                        return false;
                    }
                    d4 = ((double) (iA04 * additionalDebugLoggingSamplingPercentage3)) / 10000.0d;
                } else if (!c75638f.A0B()) {
                    d4 = 0.0d;
                } else {
                    d4 = ((double) iA04) / 100.0d;
                }
                double ipcValidationEventLogProbability = c75317j.A08().A00();
                if (A01(422, 5, 90).equals(str)) {
                    if (c75317j.A04().A9O()) {
                        return true;
                    }
                    int additionalDebugLoggingSamplingPercentage4 = AbstractC8189Io.A06(c75317j);
                    if (additionalDebugLoggingSamplingPercentage4 == 0) {
                        return false;
                    }
                    if (additionalDebugLoggingSamplingPercentage4 > 0) {
                        double d5 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage4);
                        if (zContains) {
                            return ipcValidationEventLogProbability <= d5 * d4;
                        }
                        return ipcValidationEventLogProbability <= d5;
                    }
                }
                if (A01(462, 7, 5).equals(str) && AbstractC75628E.A20 == i3) {
                    if (!A08.get()) {
                        additionalDebugLoggingSamplingPercentage = AbstractC8189Io.A0E(c75317j);
                    } else {
                        additionalDebugLoggingSamplingPercentage = 1;
                    }
                    if (additionalDebugLoggingSamplingPercentage == 0) {
                        return false;
                    }
                    if (additionalDebugLoggingSamplingPercentage > 0) {
                        double d6 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage);
                        if (zContains) {
                            return ipcValidationEventLogProbability <= d6 * d4;
                        }
                        return ipcValidationEventLogProbability <= d6;
                    }
                }
                if (A01(437, 5, 44).equals(str)) {
                    return true;
                }
                if (A01(442, 6, 62).equals(str)) {
                    if ((!AbstractC8189Io.A0S(c75317j) || !c75638f.A0C()) && c75638f.A00() != 1) {
                        int iA00 = c75638f.A00();
                        if (A05[7].length() != 7) {
                            String[] strArr3 = A05;
                            strArr3[2] = "6ijQ6X2zmPYfQQU2WY3EqOEmj8b0STeR";
                            strArr3[1] = "v2LtmjlgYOVyMOqq5T34ZrqwCCOH8Ygu";
                        } else {
                            String[] strArr4 = A05;
                            strArr4[2] = "wTzk43rUxJxbc4jkjq3CyWQqu78IUc7I";
                            strArr4[1] = "zVF5buGMjKYPgcPHAX3soMXKkjG8wJtb";
                        }
                    }
                    if (zContains) {
                        double d7 = 1.0d - d4;
                        if (A05[7].length() != 7) {
                            A05[0] = "IU4RZwbJxJdQMYPPezGzztuufFdsMCjm";
                            if (d3 < d7) {
                                return false;
                            }
                        } else if (d3 < d7) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                if (A01(448, 14, 101).equals(str)) {
                    if (c75317j.A04().A9O()) {
                        return true;
                    }
                    z2 = true;
                    int additionalDebugLoggingSamplingPercentage5 = AbstractC8189Io.A0B(c75317j);
                    if (additionalDebugLoggingSamplingPercentage5 == 0) {
                        return false;
                    }
                    if (additionalDebugLoggingSamplingPercentage5 > 0) {
                        double d8 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage5);
                        String[] strArr5 = A05;
                        if (strArr5[6].charAt(6) != strArr5[3].charAt(6)) {
                            String[] strArr6 = A05;
                            strArr6[2] = "IV4whqvlQLD0BGXZPQ3YwVprPZOrPfbL";
                            strArr6[1] = "vZNpMhzuAfXWQcU0qp3zVw8qbcOKNKfo";
                            if (zContains) {
                                return ipcValidationEventLogProbability <= d8 * d4;
                            }
                            if (A05[7].length() != 7) {
                                String[] strArr7 = A05;
                                strArr7[2] = "6LkwaBQPiPnxYF7a6l3NxmTSXnPItWFw";
                                strArr7[1] = "XjU0i6EyUZ5pzK8FIO3t5mLCTCszmPw2";
                                if (ipcValidationEventLogProbability <= d8) {
                                    return true;
                                }
                            } else if (ipcValidationEventLogProbability <= d8) {
                                return true;
                            }
                            return false;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (d3 >= 1.0d - d4) {
                    return z2;
                }
                return false;
            }
            throw new RuntimeException();
        } catch (Throwable t2) {
            A0F(t2);
            return false;
        }
    }

    public static boolean A0K(C75317j c75317j, String str, int i3, C75638F c75638f) {
        if (!AbstractC8189Io.A0P(c75317j)) {
            return true;
        }
        int customLimit = A00.get(i3);
        int eventsLimit = AbstractC8189Io.A00(c75317j);
        if (c75638f.A02() != -1) {
            eventsLimit = c75638f.A02();
        } else {
            int currentCounter = A00(str, i3, c75317j);
            if (eventsLimit < currentCounter) {
                eventsLimit = currentCounter;
            }
        }
        if (customLimit >= eventsLimit) {
            if (A06.contains(Integer.valueOf(customLimit)) && c75638f.A0D()) {
                A05(c75317j, i3, customLimit);
            }
            A00.put(i3, customLimit + 1);
            return true;
        }
        A00.put(i3, customLimit + 1);
        return false;
    }
}
