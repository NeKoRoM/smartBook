package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.Nullable;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.T4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8819T4 {
    public static byte[] A03;
    public static String[] A04 = {"nvoCYT5lXV50ozFrdUrQJCA6z0GvB", "", "jdLKha1Na7nbzs0Nk4YLOHAcdwecuvvy", "x", "dSWVRlyTiHf7svvh2WPzEDVR9b7sv5FM", "fWYFOffN0cZPNc3vcPN7ReiBLy1A48b", "e5JjNsryHusTZGAVeTKu2QwvoQvLupoE", "SBHDzKPIpiPnF71bMjezo2z0"};
    public BlockingDeque<C8820T5> A00;
    public final int A01;

    @Nullable
    public final String A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 86);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A05(List<Long> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            A09(sb, A00(it.next().longValue()));
        }
        return A03(sb.toString());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A07(Map<String, Object> map) {
        return new JSONObject(map).toString();
    }

    public static void A08() {
        A03 = new byte[]{56, 59, 58, 61, 60, Utf8.REPLACEMENT_BYTE, 62, 49, 48, 51, 50, 53, 52, 55, 54, 41, 40, 43, 42, 45, 44, 47, 46, 33, 32, 35, Ascii.CAN, Ascii.ESC, Ascii.SUB, Ascii.f52484GS, Ascii.f52483FS, Ascii.f52492US, Ascii.f52488RS, 17, Ascii.DLE, 19, Ascii.DC2, Ascii.NAK, Ascii.DC4, Ascii.ETB, Ascii.SYN, 9, 8, Ascii.f52493VT, 10, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52489SI, Ascii.f52490SO, 1, 0, 3, 73, 72, 75, 74, 77, 76, 79, 78, 65, 64, 82, 86, 33, 34, 48, 38, 7, 38, 47, 55, 34, 112, 38, 107, 76, 120, 105, 100, 98, 84, 100, 91, 87, 69, 83, 80, 94, 87, 7, 2, 69, 77, 6, Ascii.f52483FS, 60, 0, Ascii.SUB, 1, Ascii.f52493VT, 32, 1, 17, Ascii.f52493VT, 46, 17, Ascii.f52484GS, Ascii.f52489SI, Ascii.f52481EM, Ascii.SUB, Ascii.DC4, Ascii.f52484GS, 77, 72, 124, 111, 120, 121, 99, 101, 100, 48, 105, 46, 57, 57, 105, 113, 105, Ascii.CAN, 2, 17, Ascii.f52490SO, Ascii.DC4, Ascii.f52490SO, 19, 8, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52489SI, Ascii.DC4, 6, 10, 19, Ascii.DC4, 8, 10, Ascii.ESC, 105, 54};
    }

    static {
        A08();
    }

    public C8819T4(@Nullable String str) {
        this(str, 2000);
    }

    public C8819T4(@Nullable String str, int i3) {
        this.A02 = str;
        this.A01 = i3;
        this.A00 = new LinkedBlockingDeque();
    }

    public static long A00(long j3) {
        return (j3 << 1) ^ (j3 >> 63);
    }

    public static long A01(List<C8820T5> list, int i3, int i4) {
        HashMap map = new HashMap();
        for (int i5 = i3 + 1; i5 < i3 + i4; i5++) {
            long jA03 = list.get(i5).A03();
            long jA01 = list.get(i5).A01();
            if (map.containsKey(Long.valueOf(jA03))) {
                map.put(Long.valueOf(jA03), Integer.valueOf(((Integer) map.get(Long.valueOf(jA03))).intValue() + 1));
            } else {
                map.put(Long.valueOf(jA03), 1);
            }
            if (map.containsKey(Long.valueOf(jA01))) {
                map.put(Long.valueOf(jA01), Integer.valueOf(((Integer) map.get(Long.valueOf(jA01))).intValue() + 1));
            } else {
                map.put(Long.valueOf(jA01), 1);
            }
        }
        long jLongValue = 3333;
        int baseCountMax = 0;
        String[] strArr = A04;
        if (strArr[2].charAt(28) != strArr[6].charAt(28)) {
            throw new RuntimeException();
        }
        A04[1] = "";
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (baseCountMax < iIntValue) {
                baseCountMax = iIntValue;
                jLongValue = ((Long) entry.getKey()).longValue();
            }
        }
        for (int baseCountMax2 = i3 + 1; baseCountMax2 < i3 + i4; baseCountMax2++) {
            list.get(baseCountMax2).A09(list.get(baseCountMax2).A03() - jLongValue);
            list.get(baseCountMax2).A07(list.get(baseCountMax2).A01() - jLongValue);
        }
        return jLongValue;
    }

    public static String A03(String str) {
        String strA02 = A02(0, 64, 47);
        StringBuilder sb = new StringBuilder(str);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder p2 = new StringBuilder();
        int length = sb.length() % 3;
        if (length > 0) {
            while (length < 3) {
                p2.append(C13832nb.f102278T);
                String[] strArr = A04;
                String str2 = strArr[7];
                String base64chars = strArr[3];
                if (str2.length() == base64chars.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A04;
                strArr2[7] = "XxQGiDHDCrtvnrkU3l3PFftc";
                strArr2[3] = "L";
                sb.append((char) 0);
                length++;
            }
        }
        for (int n3 = 0; n3 < sb.length(); n3 += 3) {
            int iCharAt = (sb.charAt(n3) << 16) + (sb.charAt(n3 + 1) << '\b') + sb.charAt(n3 + 2);
            int n4 = (iCharAt >> 12) & 63;
            int n2 = (iCharAt >> 6) & 63;
            StringBuilder sb3 = sb2.append(strA02.charAt((iCharAt >> 18) & 63));
            sb3.append(strA02.charAt(n4)).append(strA02.charAt(n2)).append(strA02.charAt(iCharAt & 63));
        }
        StringBuilder r2 = new StringBuilder();
        String base64chars2 = sb2.substring(0, sb2.length() - p2.length());
        return r2.append(base64chars2).append((Object) p2).toString();
    }

    @Nullable
    public static String A04(@Nullable List<C8820T5> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        if (A04[4].charAt(10) != 'f') {
            throw new RuntimeException();
        }
        A04[5] = "agnihNLFoXZD0MCg0BlXig325JHBk82";
        return A06(list, 0, size, false);
    }

    @Nullable
    public static String A06(@Nullable List<C8820T5> list, int i3, int i4, boolean z2) {
        if (list == null || list.isEmpty() || i3 < 0 || i3 >= list.size() || i4 <= 0 || i3 + i4 > list.size()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A02(73, 2, 64), list.get(i3).A05());
        map.put(A02(BuildConfig.API_LEVEL, 7, 92), 1);
        boolean z3 = false;
        boolean z4 = false;
        if (i4 > 1) {
            A0A(list, i3, i4);
            map.put(A02(64, 9, 21), Long.valueOf(A01(list, i3, i4)));
            ArrayList arrayList = new ArrayList();
            List<Long> viewable50FrameTimestampList = new ArrayList<>();
            List<Long> audioFrameTimestampList = new ArrayList<>();
            for (int i5 = i3 + 1; i5 < i3 + i4; i5++) {
                arrayList.add(Long.valueOf(list.get(i5).A03()));
                arrayList.add(Long.valueOf(list.get(i5).A01()));
                arrayList.add(Long.valueOf(list.get(i5).A02()));
                viewable50FrameTimestampList.add(Long.valueOf(list.get(i5).A00()));
                if (list.get(i5).A00() != 0) {
                    z3 = true;
                }
                if (z2) {
                    audioFrameTimestampList.add(Long.valueOf(list.get(i5).A04()));
                    if (list.get(i5).A04() != 0) {
                        z4 = true;
                    }
                }
            }
            map.put(A02(92, 2, 117), A05(arrayList));
            map.put(A02(75, 6, 91), A05(viewable50FrameTimestampList));
            map.put(A02(94, 9, 57), Boolean.valueOf(z3));
            if (z2) {
                map.put(A02(81, 11, 100), A05(audioFrameTimestampList));
                map.put(A02(InterfaceC13347c3.d.b.f99513d, 12, 46), Boolean.valueOf(z4));
            }
        }
        String encodedFrameData = A07(map);
        if (encodedFrameData.length() > 900000) {
            return A02(122, 29, 29);
        }
        return encodedFrameData;
    }

    public static void A09(StringBuilder sb, long j3) {
        while (j3 >= 128) {
            int b3 = 128 - 1;
            char c3 = (char) ((((long) b3) & j3) | ((long) 128));
            j3 >>= 7;
            sb.append(c3);
        }
        int b4 = (int) j3;
        sb.append((char) b4);
    }

    public static void A0A(List<C8820T5> list, int i3, int i4) {
        long jA00;
        for (int i5 = (i3 + i4) - 1; i5 > i3; i5--) {
            int i6 = i5 - 1;
            list.get(i5).A09(list.get(i5).A03() - list.get(i6).A03());
            int i7 = i5 - 1;
            list.get(i5).A07(list.get(i5).A01() - list.get(i7).A01());
            int i8 = i5 - 1;
            list.get(i5).A08(list.get(i5).A02() - list.get(i8).A02());
            C8820T5 c8820t5 = list.get(i5);
            int i9 = i5 - 1;
            long jA04 = 0;
            if (list.get(i9).A00() == -1) {
                jA00 = 0;
            } else {
                int i10 = i5 - 1;
                jA00 = list.get(i5).A00() - list.get(i10).A00();
            }
            c8820t5.A06(jA00);
            C8820T5 c8820t6 = list.get(i5);
            int i11 = i5 - 1;
            if (list.get(i11).A04() != -1) {
                int i12 = i5 - 1;
                jA04 = list.get(i5).A04() - list.get(i12).A04();
            }
            c8820t6.A0A(jA04);
            list.get(i5).A08(list.get(i5).A02() - list.get(i5).A01());
        }
    }

    public final List<C8820T5> A0B() {
        ArrayList arrayList = new ArrayList();
        this.A00.drainTo(arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    public final void A0C(C8820T5 c8820t5) {
        C8820T5 c8820t5PeekLast = this.A00.peekLast();
        if (c8820t5PeekLast != null) {
            long jA03 = c8820t5PeekLast.A03();
            long jA04 = c8820t5.A03();
            if (A04[4].charAt(10) == 'f') {
                A04[1] = "";
                if (jA03 == jA04 && c8820t5PeekLast.A01() == c8820t5.A01()) {
                    return;
                }
                this.A00.add(c8820t5);
                if (A04[4].charAt(10) == 'f') {
                    A04[0] = "kleFc3GTYdmSeGzzaJMmIvt997RVj";
                    return;
                }
            }
        } else {
            this.A00.add(c8820t5);
            if (A04[4].charAt(10) == 'f') {
                A04[0] = "kleFc3GTYdmSeGzzaJMmIvt997RVj";
                return;
            }
        }
        throw new RuntimeException();
    }
}
