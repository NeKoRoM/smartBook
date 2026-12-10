package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6f */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74786f {
    public static InterfaceC707000 A0A;
    public static List<String> A0B;
    public static byte[] A0C;
    public static String[] A0D = {"9sbbD15", "Lu4K49mlxrSXSmjNh7fbv8QTyeXNNeG", "dxmg93Ac1Ci0DpKcQcYnCSB5QhHSt8Hl", "k6rgF4fsXLHTj2vl", "7FEQyJVT", "NWpMXisSbHx8hQWP", "4pbn9SiXGJE3zFdxdKEeQNSdsbhvbmq3", "cv"};
    public static final String A0E;
    public static final Map<String, C707606> A0F;
    public static final Map<String, C74806h> A0G;
    public long A00;
    public C8216JF A01;
    public final C74796g A03;
    public final C75317j A04;
    public final boolean A08;
    public final boolean A09;
    public final Map<String, Bitmap> A07 = Collections.synchronizedMap(new HashMap());
    public final Handler A02 = new Handler(Looper.getMainLooper());
    public final List<Callable<Boolean>> A05 = new ArrayList();
    public final List<Callable<Boolean>> A06 = new ArrayList();

    public static String A08(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 92);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static AtomicBoolean A0D(ArrayList<Callable<Boolean>> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<Callable<Boolean>> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ExecutorC8390M8.A02().submit(it.next()));
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        try {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Boolean bool = (Boolean) ((Future) it2.next()).get();
                atomicBoolean.set(atomicBoolean.get() && bool != null && bool.booleanValue());
            }
        } catch (InterruptedException | ExecutionException e3) {
            Log.e(A0E, A08(86, 42, WebSocketProtocol.PAYLOAD_SHORT), e3);
            atomicBoolean.set(false);
        }
        return atomicBoolean;
    }

    public static void A0F() {
        A0C = new byte[]{122, 122, 121, 125, 125, 112, 124, 122, 93, 86, 93, 92, Ascii.f52480CR, 90, 87, Ascii.f52489SI, 34, 38, 116, 39, 46, 46, 34, 35, Ascii.f52493VT, 41, 43, 32, 45, 104, 59, 60, 41, 58, 60, 45, 44, 102, 100, 70, 68, 79, 78, 73, 64, 7, 68, 72, 74, 87, 75, 66, 83, 66, Utf8.REPLACEMENT_BYTE, Ascii.f52484GS, Ascii.f52492US, Ascii.DC4, Ascii.NAK, Ascii.DC2, Ascii.ESC, 92, Ascii.SUB, Ascii.f52484GS, Ascii.NAK, Ascii.DLE, Ascii.f52481EM, Ascii.CAN, 69, 103, 101, 110, 111, 104, 97, 38, 117, 114, 103, 116, 114, 99, 98, 40, 40, 40, 103, 90, 65, 71, 82, 86, 75, 77, 76, 2, 85, 74, 75, 78, 71, 2, 71, 90, 71, 65, 87, 86, 75, 76, 69, 2, 65, 67, 65, 74, 71, 2, 70, 77, 85, 76, 78, 77, 67, 70, 81, Ascii.f52482FF, 66, 64, 66, 73, 68, 98, 78, 76, 81, 77, 68, 85, 72, 78, 79, 105, 78, 78, 74, 111, 109, 111, 100, 105, 74, 109, 101, 96, 121, 126, 105, 68, 99, 99, 103, 104, 117, 104, 110, 120, 121, 104, 101, 102, 104, 109, 119, 116, 122, Ascii.DEL, 68, 111, 114, 118, 126, 68, 118, 104, 89, 66, 69, 93};
    }

    static {
        A0F();
        A0E = C74786f.class.getSimpleName();
        A0F = Collections.synchronizedMap(new HashMap());
        A0G = Collections.synchronizedMap(new HashMap());
    }

    public C74786f(C75317j c75317j) {
        this.A04 = c75317j;
        this.A03 = C74796g.A06(c75317j.A01());
        this.A08 = C8187Im.A2d(c75317j);
        this.A09 = C8187Im.A2m(c75317j, C8720RS.A03());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.07] */
    public static synchronized InterfaceC707000 A03(C9236Zr c9236Zr) {
        if (A0A == null) {
            A0A = AbstractC707101.A00(c9236Zr, new Object() { // from class: com.facebook.ads.redexgen.X.07
                public int A00;
                public int A01;
                public boolean A02;
                public boolean A03;
                public boolean A04;

                public final C707707 A00(int i3) {
                    this.A00 = i3;
                    return this;
                }

                public final C707707 A01(int i3) {
                    this.A01 = i3;
                    return this;
                }

                public final C707707 A02(boolean z2) {
                    this.A02 = z2;
                    return this;
                }

                public final C707707 A03(boolean z2) {
                    this.A03 = z2;
                    return this;
                }

                public final C707707 A04(boolean z2) {
                    this.A04 = z2;
                    return this;
                }

                public final C707808 A05() {
                    return new C707808(this.A00, this.A02, this.A01, this.A03, this.A04);
                }
            }.A00(C8187Im.A06(c9236Zr)).A02(c9236Zr.A04().A9O()).A01(-1).A03(C8187Im.A0m(c9236Zr)).A04(C8187Im.A2l(c9236Zr)).A05(), A05(c9236Zr));
        }
        return A0A;
    }

    public static C707606 A04(C75317j c75317j, String str) {
        C707606 c707606 = A0F.get(str);
        if (C74816i.A06(c75317j) && c707606 != null) {
            C707606 storedCacheData = new C707606(c707606);
            return storedCacheData;
        }
        C707606 storedCacheData2 = new C707606(str);
        return storedCacheData2;
    }

    public static C9241Zw A05(C9236Zr c9236Zr) {
        return new C9241Zw(c9236Zr);
    }

    public static synchronized List<String> A09(C75317j c75317j) {
        if (A0B == null) {
            A0B = new ArrayList();
            A0J(A0B, c75317j);
        }
        return A0B;
    }

    public static /* synthetic */ Map A0A() {
        Map<String, C74806h> map = A0G;
        if (A0D[7].length() == 16) {
            throw new RuntimeException();
        }
        A0D[6] = "WjQPXn0MHZbTNsTxKlY7B5aUAaJR9kiv";
        return map;
    }

    public static void A0H(C75317j c75317j, String str) {
        if (C74816i.A06(c75317j) && !TextUtils.isEmpty(str)) {
            C74806h c74806h = A0G.get(str);
            if (A0D[7].length() == 16) {
                throw new RuntimeException();
            }
            A0D[6] = "a10tGuQmEwUEP0sxRmqxEmZkNnUikCvX";
            if (c74806h != null) {
                c74806h.A00 = A08(186, 4, 118);
                C9236Zr c9236ZrA01 = c75317j.A01();
                C8724RW c8724rwA05 = C8724RW.A05(c9236ZrA01);
                String strA08 = C8724RW.A08(c9236ZrA01, AbstractC8325L5.A00(str));
                if (strA08 == null) {
                    strA08 = str;
                }
                C74816i.A04(c75317j, c74806h, c8724rwA05.A0H(strA08));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(EnumC8215JE enumC8215JE) {
        if (this.A01 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(A08(174, 12, 71), C8376Lu.A04(this.A00));
        this.A01.A04(enumC8215JE, map);
    }

    public static void A0J(List<String> cacheDirs, C75317j c75317j) {
        A0K(cacheDirs, C9428d0.A01(c75317j));
        A0K(cacheDirs, C74796g.A07(c75317j));
    }

    public static void A0K(List<String> list, File file) {
        String path;
        if (file == null || (path = file.getPath()) == null) {
            return;
        }
        String path2 = A08(0, 0, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
        if (path != path2) {
            Locale locale = Locale.getDefault();
            String path3 = A0D[4];
            if (path3.length() == 2) {
                throw new RuntimeException();
            }
            A0D[4] = "BAOa9xP";
            String path4 = path.toLowerCase(locale);
            list.add(path4);
        }
    }

    public final Bitmap A0M(String str) {
        return this.A07.get(str);
    }

    public final Bitmap A0N(String str, int i3, int i4) {
        if (this.A08) {
            C707606 c707606A04 = A04(this.A04, str);
            c707606A04.A03 = A08(186, 4, 118);
            c707606A04.A01 = i4;
            c707606A04.A00 = i3;
            return A03(this.A04.A01()).AFl(c707606A04, true).A00();
        }
        return this.A03.A0E(this.A04, str, i3, i4, A08(170, 4, 85));
    }

    public final File A0O(String str) {
        C707606 c707606A04 = A04(this.A04, str);
        c707606A04.A03 = A08(186, 4, 118);
        return A03(this.A04.A01()).AFm(c707606A04);
    }

    public final File A0P(String str) {
        if (this.A08) {
            return A0O(str);
        }
        return this.A03.A0F(str);
    }

    public final String A0Q(String str) {
        if (this.A08) {
            return A0R(str);
        }
        return this.A03.A0G(str);
    }

    public final String A0R(String str) {
        C707606 c707606A04 = A04(this.A04, str);
        c707606A04.A03 = A08(186, 4, 118);
        String strAFo = A03(this.A04.A01()).AFo(c707606A04);
        return strAFo != null ? strAFo : str;
    }

    public final String A0S(String str) {
        if (this.A09) {
            A0H(this.A04, str);
            return str;
        }
        return A0R(str);
    }

    public final void A0T() {
        AbstractC8255Ju.A05(A08(128, 19, 125), A08(38, 16, 123), A08(8, 8, 50));
    }

    public final void A0U() {
        AbstractC8255Ju.A05(A08(147, 16, 80), A08(54, 14, 32), A08(0, 8, 20));
    }

    public final void A0V() {
        this.A07.clear();
    }

    public final void A0W(InterfaceC74706X interfaceC74706X, C74716Y c74716y) {
        AbstractC8255Ju.A05(A08(163, 7, 81), A08(68, 18, 90), A08(16, 8, 75));
        this.A00 = System.currentTimeMillis();
        C74816i.A02(this.A04, c74716y, C74816i.A07, A08(24, 14, 20), -1L);
        ExecutorC8390M8.A03().execute(new C9242Zx(this, new ArrayList(this.A05), c74716y, interfaceC74706X, new ArrayList(this.A06)));
        this.A05.clear();
        this.A06.clear();
    }

    public final void A0X(C74746b c74746b) {
        this.A05.add(new CallableC74756c(this, c74746b));
    }

    public final void A0Y(C74746b c74746b) {
        c74746b.A05 = true;
        this.A06.add(new CallableC74756c(this, c74746b));
    }

    public final void A0Z(C74746b c74746b) {
        c74746b.A05 = true;
        if (this.A09) {
            this.A06.add(new CallableC74736a(this, c74746b));
        } else {
            this.A06.add(new CallableC74756c(this, c74746b));
        }
    }

    public final void A0a(C74746b c74746b) {
        if (this.A09) {
            this.A05.add(new CallableC74736a(this, c74746b));
        } else {
            this.A05.add(new CallableC74756c(this, c74746b));
        }
    }

    public final void A0b(final C74766d c74766d) {
        Callable<Boolean> callable = new Callable<Boolean>(c74766d) { // from class: com.facebook.ads.redexgen.X.6e
            public static byte[] A02;
            public final C74766d A00;

            static {
                A02();
            }

            public static String A01(int i3, int i4, int i5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
                for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                    bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 2);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A02 = new byte[]{-35, -31, -43, -37, -39};
            }

            {
                this.A00 = c74766d;
            }

            private final Boolean A00() throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return null;
                }
                try {
                    TrafficStats.setThreadStatsTag(61453);
                    C707606 c707606 = new C707606(this.A00.A07, this.A00.A06, this.A00.A05, A01(0, 5, IronSourceConstants.FIRST_INSTANCE_RESULT), this.A00.A01, this.A00.A02);
                    c707606.A01 = this.A00.A04;
                    c707606.A00 = this.A00.A03;
                    if (C74816i.A06(this.A01.A04)) {
                        C74786f.A0F.put(this.A00.A07, c707606);
                    }
                    boolean precacheResult = false;
                    if (this.A01.A08) {
                        precacheResult = C74786f.A03(this.A01.A04.A01()).AFl(c707606, false).A01();
                    } else if (this.A01.A03.A0D(this.A00) != null) {
                        precacheResult = true;
                    }
                    C74846l c74846l = this.A00.A00;
                    if (c74846l != null && c74846l.A02()) {
                        int iA00 = c74846l.A00();
                        int iA01 = c74846l.A01();
                        if (iA00 <= 0 || iA01 <= 0) {
                            if (this.A01.A08) {
                                A04(this.A00.A07, c707606);
                            } else {
                                A03(this.A00.A03, this.A00.A04);
                            }
                        } else if (this.A01.A08) {
                            c707606.A00 = iA00;
                            c707606.A01 = iA01;
                            A04(this.A00.A07, c707606);
                        } else {
                            A03(iA00, iA01);
                        }
                    }
                    return Boolean.valueOf(precacheResult);
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                    return null;
                }
            }

            private void A03(int i3, int i4) {
                Bitmap bitmapA0E = this.A01.A03.A0E(this.A01.A04, this.A00.A07, i3, i4, this.A00.A01);
                if (bitmapA0E == null) {
                    return;
                }
                this.A01.A07.put(this.A00.A07, bitmapA0E);
            }

            private void A04(String str, C707606 c707606) {
                Bitmap bitmapA00 = C74786f.A03(this.A01.A04.A01()).AFl(c707606, true).A00();
                if (bitmapA00 == null) {
                    return;
                }
                this.A01.A07.put(str, bitmapA00);
            }

            @Override // java.util.concurrent.Callable
            public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
                if (AbstractC8286KQ.A02(this)) {
                    return null;
                }
                try {
                    return A00();
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                    return null;
                }
            }
        };
        if (!c74766d.A02) {
            this.A05.add(callable);
        } else {
            this.A06.add(callable);
        }
    }

    public final void A0c(C74766d c74766d) {
        c74766d.A02 = true;
        A0b(c74766d);
    }

    public final void A0d(C8216JF c8216jf) {
        this.A01 = c8216jf;
    }
}
