package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9428d0 implements InterfaceC707000 {
    public static byte[] A09;
    public static String[] A0A = {"jhQijRHeS2b3DC", "TrxlLGPRt74PJqIyPQ202SRMEezA", "IB0ZY9fOXgD7jLe6Y4PRk3dCNjPCK6", "H6fabJXG57DAkPtsQTSNUghzavXSaH69", "ufMT47zQTczJDi2Vdc2LdI1YLyWR3nOe", "Lk9ILhYpp3cxsVDBevZ7UGW4HuH86l", "wl", "vesbJwqYWy5viKlOFyHJIQca6g"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final C707808 A02;
    public final InterfaceC70910L A04;
    public final C75317j A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final C70800A A03 = new C70800A();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0126: INVOKE 
      (r10v1 ?? I:com.facebook.ads.redexgen.X.0L)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.Long)
      (r15 I:java.lang.Long)
      (r16 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.AEs(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:43:0x011a */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0141: INVOKE 
      (r10v0 ?? I:com.facebook.ads.redexgen.X.0L)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.Long)
      (r15 I:java.lang.Long)
      (r16 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.AEs(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:49:0x0135 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0124: MOVE (r16 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:43:0x011a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x013f: MOVE (r16 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:49:0x0135 */
    private File A02(C707606 c707606, String str, String str2, int i3, C707909 c707909) throws Exception {
        C707606 c707607;
        String strAEs;
        C707606 c707608;
        String strAEs2;
        String strA03 = A03(222, 22, 17);
        try {
            String str3 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            C9424cw c9424cw = new C9424cw(file, new C8101HM(C8187Im.A0P(this.A05)));
            if (c9424cw.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 36) + c9424cw.A00.getName();
                }
                this.A06.put(str3, file);
                c9424cw.A06();
                this.A04.AEt(str3, true, c707606);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, 76) + c9424cw.A00.getName();
            }
            if (!c707909.A04()) {
                return null;
            }
            this.A04.AEt(str3, false, c707606);
            for (int i4 = 0; i4 < this.A00; i4++) {
                try {
                    C75317j c75317j = this.A05;
                    if (A0A[3].charAt(31) != '9') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0A;
                    strArr[2] = "QJ6lhIf3SMnJsUHWjUzyv1yZJIRdgp";
                    strArr[5] = "f1TQksdEGnGezGtACwRIsNgGsb1lS2";
                    str3 = str3;
                    try {
                        A05(c75317j, c9424cw, str3, i3, i4, jCurrentTimeMillis);
                        break;
                    } catch (C70870H e3) {
                        e = e3;
                        if (i4 == this.A00 - 1) {
                            A06(c9424cw);
                            if (e instanceof C9425cx) {
                                throw ((C9425cx) e);
                            }
                            if (e instanceof C9422cu) {
                                throw ((C9422cu) e);
                            }
                        }
                    }
                } catch (C70870H e4) {
                    e = e4;
                }
            }
            int iA03 = c9424cw.A03();
            c9424cw.A06();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            c707909.A00().A4q(file, this.A04);
            this.A06.put(str3, file);
            this.A04.AEs(str3, IronSourceConstants.IS_CALLBACK_AD_DISPLAYED, null, Long.valueOf(iA03), Long.valueOf(jCurrentTimeMillis2), c707606);
            return file;
        } catch (C9422cu e5) {
            this.A04.AEs(strAEs2, IronSourceConstants.IS_CALLBACK_AD_CLOSED, e5.toString(), null, null, c707608);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e5);
            return null;
        } catch (C9425cx e6) {
            this.A04.AEs(strAEs, 2119, e6.toString(), null, null, c707607);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e6);
            return null;
        }
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-95, -23, -30, -12, -95, -29, -26, -26, -17, -95, -22, -17, -11, -26, -13, -13, -10, -15, -11, -26, -27, -81, -128, 116, -70, -67, -64, -71, 116, -73, -64, -71, -75, -62, -71, -72, -114, 116, -52, -66, -33, Ascii.DC2, Ascii.DC2, 3, Ascii.f52493VT, Ascii.f52490SO, Ascii.DC2, -40, -66, -103, -73, -71, -66, -65, -60, -67, 118, -68, -65, -62, -69, 118, -71, -59, -61, -58, -62, -69, -54, -69, 118, -63, -33, -31, -26, -25, -20, -27, -98, -28, -25, -22, -29, -98, -20, -19, -14, -98, -31, -19, -21, -18, -22, -29, -14, -29, -98, -87, -57, -55, -50, -49, -44, -51, -122, -43, -52, -122, -121, -91, -78, 107, -72, 100, -89, -80, -77, -73, -87, 100, -89, -91, -89, -84, -87, 100, -86, -83, -80, -87, 114, -61, -31, -18, -89, -12, -96, -14, -27, -31, -28, -96, -31, -13, -13, -27, -12, -13, -82, -63, -33, -20, -91, -14, -98, -16, -29, -33, -30, -98, -22, -29, -20, -27, -14, -26, -98, -19, -28, -98, -124, -91, -84, -91, -76, -87, -82, -89, 96, -93, -95, -93, -88, -91, 96, -90, -87, -84, -91, 96, -95, -90, -76, -91, -78, 96, -91, -72, -93, -91, -91, -92, -87, -82, -89, 96, -78, -91, -76, -78, -71, 96, -95, -76, -76, -91, -83, -80, -76, -77, 122, 96, -120, -75, -75, -78, -75, 99, -90, -92, -90, -85, -84, -79, -86, 99, -73, -85, -88, 99, -87, -84, -81, -88, -89, -44, -44, -47, -44, -126, -59, -50, -57, -61, -48, -53, -48, -55, -126, -56, -53, -50, -57, -23, Ascii.SYN, Ascii.SYN, 19, Ascii.SYN, -60, 7, Ascii.DLE, 19, Ascii.ETB, Ascii.f52480CR, Ascii.DC2, Ascii.f52493VT, -60, Ascii.ETB, 19, Ascii.f52481EM, Ascii.SYN, 7, 9, -39, -2, -13, -1, -3, 0, -4, -11, 4, -11, -80, 2, -11, 3, 0, -1, -2, 3, -11, -66, 2, 32, 39, Ascii.ETB, Ascii.f52483FS, Ascii.NAK, -50, 34, Ascii.f52484GS, -50, 32, 19, Ascii.f52489SI, Ascii.DC2, -50, -31, -28, -18, -9, -83, -26, -23, -20, -27, -83, -29, -31, -29, -24, -27, -50, -32, -32, -46, -31, -89, -100, -100, -100, -77, -74, -71, -78, -121, 124, 124, 124, -82, -69, -79, -65, -68, -74, -79, -84, -82, -64, -64, -78, -63, 124};
    }

    static {
        A04();
        A0B = C9428d0.class.getSimpleName();
    }

    public C9428d0(C75317j c75317j, C707808 c707808, InterfaceC70910L interfaceC70910L) {
        this.A05 = c75317j;
        this.A08 = c707808.A02();
        this.A00 = c707808.A00();
        this.A04 = interfaceC70910L;
        this.A01 = c707808.A01();
        this.A02 = c707808;
    }

    public static C9426cy A00(Context context, String str) throws C70870H {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStreamOpen.read(bArr, 0, bArr.length);
                if (i3 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i3);
                } else {
                    return new C9426cy(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (IOException e3) {
            throw new C70870H(A03(131, 18, 78), e3);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 78));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0157 A[Catch: 0H -> 0x015f, all -> 0x01c6, TRY_ENTER, TRY_LEAVE, TryCatch #14 {0H -> 0x015f, blocks: (B:12:0x007c, B:40:0x00f8, B:42:0x0100, B:50:0x0144, B:56:0x0157, B:48:0x013e), top: B:111:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    private void A05(Context context, C9424cw c9424cw, String str, int i3, int i4, long j3) throws Exception {
        InterfaceC70900K c9423cv;
        int iA06;
        int iA07;
        String[] strArr;
        String strA03 = A03(263, 20, IronSourceConstants.FIRST_INSTANCE_RESULT);
        String strA04 = A03(342, 22, 27);
        if (str.startsWith(strA04)) {
            String localUrl = str.substring(strA04.length());
            c9423cv = A00(context, localUrl);
        } else {
            String strA05 = A03(333, 9, 59);
            if (str.startsWith(strA05)) {
                String localUrl2 = str.substring(strA05.length());
                c9423cv = A00(context, localUrl2);
            } else {
                c9423cv = new C9423cv(str, i3);
            }
        }
        try {
            if (this.A08) {
                try {
                    try {
                        String str2 = A03(303, 15, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES) + str + A03(38, 11, 108) + i4;
                    } catch (C70870H e3) {
                        e = e3;
                        iA06 = 0;
                        try {
                            if (c9423cv instanceof C9423cv) {
                                try {
                                    iA06 = ((C9423cv) c9423cv).A06();
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        c9423cv.close();
                                    } catch (C70870H | IllegalArgumentException e4) {
                                        if (this.A08) {
                                            Log.e(A0B, strA03, e4);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            try {
                                this.A05.A07().AAJ(j3, System.currentTimeMillis() - j3, 0L, 0L, iA06, null);
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                c9423cv.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (A0A[4].charAt(27) == 'R') {
                                A0A[3] = "p8aYiN6IujE52Q2p9R2WzRwMj4wd2wO9";
                            }
                            throw new RuntimeException();
                        }
                    }
                } catch (C70870H e5) {
                    e = e5;
                    iA06 = 0;
                    if (c9423cv instanceof C9423cv) {
                        iA06 = ((C9423cv) c9423cv).A06();
                    }
                    this.A05.A07().AAJ(j3, System.currentTimeMillis() - j3, 0L, 0L, iA06, null);
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    c9423cv.close();
                    throw th;
                }
            }
            int iA03 = c9424cw.A03();
            int length = c9423cv.length();
            boolean z2 = length < 0;
            if (A0A[3].charAt(31) == '9') {
                A0A[3] = "O2qol2VIPsSIkPIIN6kN5hssl2djupr9";
                if (z2) {
                    boolean zA07 = A07(c9424cw);
                    if (this.A08) {
                        String str3 = A03(149, 21, 76) + str + A03(22, 16, 34) + zA07;
                    }
                }
                try {
                    try {
                        if (z2 || iA03 < length) {
                            c9423cv.AEF(iA03);
                            byte[] buffer = new byte[Segment.SIZE];
                            while (true) {
                                int i5 = c9423cv.read(buffer);
                                if (i5 == -1) {
                                    break;
                                } else {
                                    c9424cw.A08(buffer, i5);
                                }
                            }
                            if (!z2 || c9424cw.A03() == length) {
                                c9424cw.A07();
                                iA07 = 0;
                                if (c9423cv instanceof C9423cv) {
                                    iA07 = ((C9423cv) c9423cv).A06();
                                }
                                InterfaceC75618D interfaceC75618DA07 = this.A05.A07();
                                long jCurrentTimeMillis = System.currentTimeMillis() - j3;
                                long jA03 = c9424cw.A03();
                                strArr = A0A;
                                if (strArr[2].length() != strArr[5].length()) {
                                    A0A[0] = "LJMphR6GQubhlr";
                                } else {
                                    A0A[0] = "i3csCW72L1z7Bc";
                                }
                                interfaceC75618DA07.AAJ(j3, jCurrentTimeMillis, jA03, 0L, iA07, null);
                                c9423cv.close();
                                return;
                            }
                            throw new C9425cx(A03(283, 20, 94));
                        }
                        c9423cv.close();
                        return;
                    } catch (C70870H | IllegalArgumentException e6) {
                        if (this.A08) {
                            String str4 = A0B;
                            String[] strArr2 = A0A;
                            if (strArr2[2].length() != strArr2[5].length()) {
                                throw new RuntimeException();
                            }
                            A0A[1] = "AOKjIt2kEVzrEy7KBqss66";
                            Log.e(str4, strA03, e6);
                            return;
                        }
                        return;
                    }
                    if (!z2) {
                        c9424cw.A07();
                    } else {
                        throw new C9425cx(A03(283, 20, 94));
                    }
                    iA07 = 0;
                    if (c9423cv instanceof C9423cv) {
                        iA07 = ((C9423cv) c9423cv).A06();
                    }
                    InterfaceC75618D interfaceC75618DA08 = this.A05.A07();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j3;
                    long jA04 = c9424cw.A03();
                    strArr = A0A;
                    if (strArr[2].length() != strArr[5].length()) {
                        A0A[0] = "LJMphR6GQubhlr";
                    } else {
                        A0A[0] = "i3csCW72L1z7Bc";
                    }
                    interfaceC75618DA08.AAJ(j3, jCurrentTimeMillis2, jA04, 0L, iA07, null);
                } catch (C70870H e7) {
                    e = e7;
                    iA06 = 0;
                    if (c9423cv instanceof C9423cv) {
                        iA06 = ((C9423cv) c9423cv).A06();
                    }
                    this.A05.A07().AAJ(j3, System.currentTimeMillis() - j3, 0L, 0L, iA06, null);
                    throw e;
                } catch (Throwable th5) {
                    th = th5;
                    c9423cv.close();
                    throw th;
                }
            }
            throw new RuntimeException();
        } catch (C70870H e8) {
            e = e8;
            if (A0A[0].length() == 14) {
                String[] strArr3 = A0A;
                strArr3[2] = "7VHRmmesbfeDqucWLtEKLKcMBQJVNm";
                strArr3[5] = "oM47EpnTTF1S9ikTK6B0AzPGZuSKH0";
            }
        }
    }

    private void A06(C9424cw c9424cw) {
        try {
            File fileA04 = c9424cw.A04();
            if (fileA04.exists()) {
                c9424cw.A06();
                boolean zDelete = fileA04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(170, 52, 14) + zDelete);
                }
            }
        } catch (Exception e3) {
            if (A0A[0].length() != 14) {
                throw new RuntimeException();
            }
            A0A[3] = "fJTJjiotuyJvZrF72L8221tI8VUznJb9";
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 18), e3);
            }
        }
    }

    private boolean A07(C9424cw c9424cw) {
        try {
            c9424cw.A05();
            if (A0A[4].charAt(27) != 'R') {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[7] = "zmS4hUlvHkaHxqc9Vg18exvolw";
            strArr[6] = "qC";
            return true;
        } catch (C9422cu e3) {
            if (this.A08) {
                Log.e(A0B, A03(244, 19, 48), e3);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> C707202<T> A08(C707606 c707606, C707909<T> c707909) {
        Semaphore semaphore;
        if (c707909.A03()) {
            File file = this.A06.get(c707606.A09);
            if (file != null) {
                this.A04.AEt(c707606.A09, true, c707606);
                return c707909.A00().A3i(file, this.A04);
            }
            this.A04.AEt(c707606.A09, false, c707606);
            return new C707202<>(false, null);
        }
        String str = c707606.A09;
        String str2 = c707606.A04;
        StringBuilder sb = new StringBuilder();
        String baseUrl = this.A03.A03(str);
        String extension = sb.append(baseUrl).append(str2).toString();
        synchronized (this.A07) {
            semaphore = this.A07.get(extension);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(extension, semaphore);
            }
            try {
            } catch (Throwable th) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                    throw th;
                }
            }
        }
        try {
            semaphore.acquire();
            File fileA02 = A02(c707606, str, extension, this.A01, c707909);
            if (fileA02 != null) {
                C707202<T> c707202A3i = c707909.A00().A3i(fileA02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                }
                return c707202A3i;
            }
            C707202<T> c707202 = new C707202<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
            }
            return c707202;
        } catch (InterruptedException unused) {
            if (this.A08) {
                StringBuilder sb2 = new StringBuilder();
                String baseUrl2 = A03(97, 11, 52);
                StringBuilder sbAppend = sb2.append(baseUrl2).append(str);
                String baseUrl3 = A03(0, 22, 79);
                sbAppend.append(baseUrl3).toString();
            }
            C707202<T> c707203 = new C707202<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
                return c707203;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC707000
    public final C707202<Bitmap> AFl(C707606 c707606, boolean z2) {
        return A08(c707606, new C707909(new C9431d3(c707606.A01, c707606.A00, this.A02.A04(), this.A02.A03(), z2)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC707000
    public final File AFm(C707606 c707606) {
        C707909 c707909 = new C707909(new C9430d2());
        c707909.A01(true);
        c707909.A02(false);
        return (File) A08(c707606, c707909).A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC707000
    public final String AFn(C707606 c707606) {
        return (String) A08(c707606, new C707909(new C9429d1())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC707000
    public final String AFo(C707606 c707606) {
        C707909 c707909 = new C707909(new C9429d1());
        c707909.A01(true);
        c707909.A02(false);
        return (String) A08(c707606, c707909).A00();
    }
}
