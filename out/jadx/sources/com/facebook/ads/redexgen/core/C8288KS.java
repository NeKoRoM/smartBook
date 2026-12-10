package com.facebook.ads.redexgen.core;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8288KS implements InterfaceC8744Rq {
    public static byte[] A07;
    public static String[] A08 = {"QhNFYJC9gEUd0JRpeTZcIYaCPwaofmcY", "H7lFuH2c6lRKE1KzrEc8woYXA3m4qwgD", "VasthUCsKtAfJQ49O69n9k2VDB8sk6Ry", "CLNAbcda3kskZ9l1P61KK9o7E81JDy0P", "FTSbac7VR6oRDuoXxASKkUBG2ay4Jl1O", "oDWQMCtwqliv6oQHoqRk4BTd2HTxQUcC", "maa7C87UpzAlS2qduOc8uqrscl2NkhxH", ""};
    public static final String A09;
    public InterfaceC75618D A00;
    public Executor A01;
    public boolean A02;
    public C8749Rv A03;
    public final InterfaceC8754S0 A04 = new C8323L3();
    public final InterfaceC8759S5 A05;
    public final InterfaceC8760S6 A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final InterfaceC8743Rp A01(AbstractC8756S2 abstractC8756S2) throws C8757S3 {
        C8757S3 c8757s3;
        String strA07 = A07(220, 7, 86);
        HttpURLConnection httpURLConnection = null;
        C8289KT c8289ktA05 = null;
        boolean z2 = false;
        try {
            try {
                this.A02 = false;
                HttpURLConnection httpURLConnectionA08 = A08(abstractC8756S2.A05(), C8327L7.A04() ? A09() : null);
                A0H(httpURLConnectionA08, abstractC8756S2);
                A0G(httpURLConnectionA08, abstractC8756S2);
                if (this.A06.A9X()) {
                    this.A06.AAO(httpURLConnectionA08, abstractC8756S2.A06());
                }
                httpURLConnectionA08.connect();
                this.A02 = true;
                Set<String> setA01 = this.A03.A01();
                Set<String> setA02 = this.A03.A02();
                boolean z3 = (setA01 == null || setA01.isEmpty()) ? false : true;
                if (setA02 != null && !setA02.isEmpty()) {
                    z2 = true;
                }
                if ((httpURLConnectionA08 instanceof HttpsURLConnection) && (z3 || z2)) {
                    try {
                        AbstractC8761S7.A03((HttpsURLConnection) httpURLConnectionA08, setA01, setA02);
                    } catch (CertificateException e3) {
                        this.A00.AAS(strA07, AbstractC75628E.A1z, new C75638F(e3));
                    } catch (Exception e4) {
                        this.A00.AAS(strA07, AbstractC75628E.A1y, new C75638F(e4));
                    }
                }
                if (httpURLConnectionA08.getDoOutput() && abstractC8756S2.A06() != null) {
                    A00(httpURLConnectionA08, abstractC8756S2.A06());
                }
                C8289KT c8289ktA06 = httpURLConnectionA08.getDoInput() ? A06(httpURLConnectionA08) : new C8289KT(httpURLConnectionA08, null);
                if (this.A06.A9X()) {
                    this.A06.AAP(c8289ktA06);
                }
                if (httpURLConnectionA08 != null) {
                    httpURLConnectionA08.disconnect();
                }
                return c8289ktA06;
            } catch (Throwable th) {
                if (this.A06.A9X()) {
                    this.A06.AAP(c8289ktA05);
                }
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e5) {
            try {
                try {
                    c8289ktA05 = A05(null);
                    if (A08[7].length() == 19) {
                        throw new RuntimeException();
                    }
                    A08[5] = "6Q02gTcavt1J3D6llCgnQfsLExV7BLlB";
                    if (c8289ktA05 == null || c8289ktA05.A8R() <= 0) {
                        c8757s3 = new C8757S3(e5, c8289ktA05);
                        throw c8757s3;
                    }
                    if (this.A06.A9X()) {
                        this.A06.AAP(c8289ktA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return c8289ktA05;
                } catch (Throwable unused) {
                    if (c8289ktA05 == null || c8289ktA05.A8R() <= 0) {
                        throw new C8757S3(e5, c8289ktA05);
                    }
                    if (this.A06.A9X()) {
                        this.A06.AAP(c8289ktA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return c8289ktA05;
                }
            } catch (Exception unused2) {
                Log.e(getClass().getSimpleName(), A07(117, 13, 98), e5);
                if (0 != 0 && c8289ktA05.A8R() > 0) {
                    if (this.A06.A9X()) {
                        this.A06.AAP(null);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                c8757s3 = new C8757S3(e5, null);
            }
        }
    }

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{59, 57, 102, 107, Ascii.f52490SO, 102, 100, 77, 64, 9, 77, 79, Ascii.f52488RS, 93, 75, 76, 82, Ascii.f52488RS, 42, 99, 121, 42, 100, 101, 126, 42, 107, 42, 124, 107, 102, 99, 110, 42, 95, 88, 70, 80, Ascii.f52492US, Ascii.SYN, 80, 75, 120, 116, Ascii.ETB, 0, 116, 105, 116, 55, 59, 73, 79, 59, 38, 59, 38, 42, 126, 120, 115, 99, 100, 109, 42, 94, 4, 34, 43, 38, 55, 52, 34, 35, 71, 51, 46, 42, 34, 71, 90, 71, 71, 101, 116, 116, 105, 110, 103, 32, 116, 104, 101, 32, 104, 116, 116, 112, 32, 114, 101, 115, 112, 111, 110, 115, 101, 32, 116, 105, 109, 101, 100, 32, 111, 117, 116, 61, Ascii.SYN, 7, 4, Ascii.f52483FS, 1, Ascii.CAN, 83, Ascii.SYN, 1, 1, Ascii.f52483FS, 1, Ascii.ETB, Ascii.SYN, 4, 111, 122, Ascii.SYN, 7, 7, Ascii.ESC, Ascii.f52488RS, Ascii.DC4, Ascii.SYN, 3, Ascii.f52488RS, Ascii.CAN, Ascii.f52481EM, 88, Ascii.f52489SI, 90, 0, 0, 0, 90, 17, Ascii.CAN, 5, Ascii.SUB, 90, 2, 5, Ascii.ESC, Ascii.DC2, Ascii.f52481EM, Ascii.DC4, Ascii.CAN, 19, Ascii.DC2, 19, 76, Ascii.DC4, Ascii.f52492US, Ascii.SYN, 5, 4, Ascii.DC2, 3, 74, 34, 35, 49, 90, 79, 89, 79, 72, 86, Ascii.SUB, Ascii.ETB, 81, Ascii.SUB, Ascii.ETB, 83, 120, 100, 100, 96, 62, 96, 98, Ascii.DEL, 104, 105, 88, Ascii.DEL, 99, 100, Ascii.ESC, 7, 7, 3, 93, 3, 1, Ascii.f52483FS, Ascii.f52493VT, 10, 35, Ascii.f52483FS, 1, 7, 41, 34, 51, 48, 40, 53, 44};
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 44 out of bounds for length 31
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final InterfaceC8743Rp A0J(AbstractC8756S2 abstractC8756S2) throws C8757S3 {
        InterfaceC8743Rp interfaceC8743RpA00;
        long length;
        long length2;
        int iA8R;
        int i3 = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA01 = abstractC8756S2.A02().A01();
        long jA03 = abstractC8756S2.A02().A03();
        long jCurrentTimeMillis2 = System.currentTimeMillis() + ((long) abstractC8756S2.A02().A04());
        while (true) {
            if (i3 >= iA01 || jCurrentTimeMillis2 <= System.currentTimeMillis()) {
                break;
            }
            try {
                if (this.A06.A9X()) {
                    String str = (i3 + 1) + A07(37, 4, 97) + iA01 + A07(56, 9, 27) + abstractC8756S2.A05();
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC8743Rp interfaceC8743RpA01 = A01(abstractC8756S2);
                if (interfaceC8743RpA01 != null) {
                    this.A00.AAJ(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, interfaceC8743RpA01.A6W().length, abstractC8756S2.A04 == null ? 0L : abstractC8756S2.A04.length, interfaceC8743RpA01.A8R(), null);
                    return interfaceC8743RpA01;
                }
                continue;
            } catch (C8757S3 e3) {
                if (!A0I(e3, jCurrentTimeMillis, abstractC8756S2)) {
                    if (this.A05.ABv(e3)) {
                    }
                    interfaceC8743RpA00 = e3.A00();
                    InterfaceC75618D interfaceC75618D = this.A00;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (A08[1].charAt(0) != 'l') {
                        A08[4] = "ETXEAYq6mx6OG4ZVoxEdED8XICrn9DEf";
                        if (interfaceC8743RpA00 != null) {
                            if (interfaceC8743RpA00.A6W() == null) {
                                length = interfaceC8743RpA00.A6W().length;
                            }
                        }
                        if (abstractC8756S2.A04 == null) {
                            length2 = 0;
                        } else {
                            length2 = abstractC8756S2.A04.length;
                        }
                        if (interfaceC8743RpA00 == null) {
                            iA8R = 0;
                        } else {
                            iA8R = interfaceC8743RpA00.A8R();
                        }
                        interfaceC75618D.AAJ(jCurrentTimeMillis, jCurrentTimeMillis3, length, length2, iA8R, e3);
                        throw e3;
                    }
                    A08[1] = "GUaOJDLzyYCGW5Cxc7undAaXJNT5GVew";
                    if (interfaceC8743RpA00 != null) {
                        if (interfaceC8743RpA00.A6W() == null) {
                            length = interfaceC8743RpA00.A6W().length;
                        }
                    }
                    if (abstractC8756S2.A04 == null) {
                        length2 = 0;
                    } else {
                        length2 = abstractC8756S2.A04.length;
                    }
                    if (interfaceC8743RpA00 == null) {
                        iA8R = 0;
                    } else {
                        iA8R = interfaceC8743RpA00.A8R();
                    }
                    interfaceC75618D.AAJ(jCurrentTimeMillis, jCurrentTimeMillis3, length, length2, iA8R, e3);
                    throw e3;
                    length = 0;
                    if (abstractC8756S2.A04 == null) {
                        length2 = 0;
                    } else {
                        length2 = abstractC8756S2.A04.length;
                    }
                    if (interfaceC8743RpA00 == null) {
                        iA8R = 0;
                    } else {
                        iA8R = interfaceC8743RpA00.A8R();
                    }
                    interfaceC75618D.AAJ(jCurrentTimeMillis, jCurrentTimeMillis3, length, length2, iA8R, e3);
                    throw e3;
                }
                int i4 = iA01 - 1;
                if (A08[1].charAt(0) == 'l') {
                    throw new RuntimeException();
                }
                A08[1] = "iDEOxz3pTPjJqVLmMx3mPs9K2XOoyKBI";
                if (i3 < i4) {
                    continue;
                } else {
                    if (this.A05.ABv(e3) || i3 >= iA01 - 1) {
                        interfaceC8743RpA00 = e3.A00();
                        InterfaceC75618D interfaceC75618D2 = this.A00;
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (A08[1].charAt(0) != 'l') {
                            A08[4] = "ETXEAYq6mx6OG4ZVoxEdED8XICrn9DEf";
                            if (interfaceC8743RpA00 != null) {
                                if (interfaceC8743RpA00.A6W() == null) {
                                    length = interfaceC8743RpA00.A6W().length;
                                }
                            }
                            if (abstractC8756S2.A04 == null) {
                                length2 = 0;
                            } else {
                                length2 = abstractC8756S2.A04.length;
                            }
                            if (interfaceC8743RpA00 == null) {
                                iA8R = 0;
                            } else {
                                iA8R = interfaceC8743RpA00.A8R();
                            }
                            interfaceC75618D2.AAJ(jCurrentTimeMillis, jCurrentTimeMillis4, length, length2, iA8R, e3);
                            throw e3;
                        }
                        A08[1] = "GUaOJDLzyYCGW5Cxc7undAaXJNT5GVew";
                        if (interfaceC8743RpA00 != null) {
                            if (interfaceC8743RpA00.A6W() == null) {
                                length = interfaceC8743RpA00.A6W().length;
                            }
                        }
                        if (abstractC8756S2.A04 == null) {
                            length2 = 0;
                        } else {
                            length2 = abstractC8756S2.A04.length;
                        }
                        if (interfaceC8743RpA00 == null) {
                            iA8R = 0;
                        } else {
                            iA8R = interfaceC8743RpA00.A8R();
                        }
                        interfaceC75618D2.AAJ(jCurrentTimeMillis, jCurrentTimeMillis4, length, length2, iA8R, e3);
                        throw e3;
                        length = 0;
                        if (abstractC8756S2.A04 == null) {
                            length2 = 0;
                        } else {
                            length2 = abstractC8756S2.A04.length;
                        }
                        if (interfaceC8743RpA00 == null) {
                            iA8R = 0;
                        } else {
                            iA8R = interfaceC8743RpA00.A8R();
                        }
                        interfaceC75618D2.AAJ(jCurrentTimeMillis, jCurrentTimeMillis4, length, length2, iA8R, e3);
                        throw e3;
                    }
                    if (jA03 > 0) {
                        try {
                            Thread.sleep(jA03);
                        } catch (InterruptedException e4) {
                            this.A00.AAJ(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, 0L, abstractC8756S2.A04 != null ? abstractC8756S2.A04.length : 0L, 0, e4);
                            throw e3;
                        }
                    } else {
                        continue;
                    }
                }
            }
            i3++;
        }
        this.A00.AAJ(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, 0L, abstractC8756S2.A04 == null ? 0L : abstractC8756S2.A04.length, 0, new TimeoutException(A07(82, 35, 17)));
        return null;
    }

    static {
        A0A();
        A09 = InterfaceC8744Rq.class.getSimpleName();
    }

    public C8288KS(C8749Rv c8749Rv, InterfaceC75618D interfaceC75618D, Executor executor) {
        A0B();
        this.A03 = c8749Rv;
        this.A06 = new C8287KR(c8749Rv.A04());
        final InterfaceC8760S6 interfaceC8760S6 = this.A06;
        this.A05 = new AbstractC8309Kn(interfaceC8760S6) { // from class: com.facebook.ads.redexgen.X.7A
        };
        this.A01 = executor;
        this.A00 = interfaceC75618D;
    }

    private final int A00(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        OutputStream outputStreamAEJ = null;
        try {
            outputStreamAEJ = this.A05.AEJ(httpURLConnection);
            if (outputStreamAEJ != null) {
                this.A05.AHj(outputStreamAEJ, bArr);
            }
            return httpURLConnection.getResponseCode();
        } finally {
            if (outputStreamAEJ != null) {
                try {
                    outputStreamAEJ.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final InterfaceC8743Rp A02(AbstractC8756S2 abstractC8756S2) {
        if (this.A03.A04()) {
            A0C(abstractC8756S2);
        }
        InterfaceC8743Rp interfaceC8743RpA01 = null;
        try {
            interfaceC8743RpA01 = A01(abstractC8756S2);
            return interfaceC8743RpA01;
        } catch (C8757S3 hre) {
            this.A05.ABv(hre);
            return interfaceC8743RpA01;
        } catch (Exception e3) {
            this.A05.ABv(new C8757S3(e3, interfaceC8743RpA01));
            return interfaceC8743RpA01;
        }
    }

    private final InterfaceC8743Rp A03(String str, C8758S4 c8758s4, C8752Ry c8752Ry) {
        return A02(new C8304Ki(str, c8758s4, c8752Ry));
    }

    private final InterfaceC8743Rp A04(String str, String str2, byte[] bArr, C8752Ry c8752Ry) {
        return A02(new C8290KU(str, null, str2, bArr, c8752Ry));
    }

    private final C8289KT A05(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream = null;
        byte[] responseBody = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                responseBody = this.A05.AEr(errorStream);
            }
            return new C8289KT(httpURLConnection, responseBody);
        } finally {
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final C8289KT A06(HttpURLConnection httpURLConnection) throws Exception {
        InputStream inputStreamAEI = null;
        byte[] responseBody = null;
        try {
            inputStreamAEI = this.A05.AEI(httpURLConnection);
            if (inputStreamAEI != null) {
                responseBody = this.A05.AEr(inputStreamAEI);
            }
            C8289KT c8289kt = new C8289KT(httpURLConnection, responseBody);
            if (inputStreamAEI != null) {
                try {
                    inputStreamAEI.close();
                } catch (Exception unused) {
                }
            }
            return c8289kt;
        } catch (Throwable th) {
            String[] strArr = A08;
            if (strArr[3].charAt(2) != strArr[0].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "UXNjV4lzV2ywD4tdDbD0LjxSkhTqZWDx";
            strArr2[0] = "ckNMQEffDKJwLTwRJSWHE7UL6GsW6bMO";
            if (inputStreamAEI != null) {
                try {
                    inputStreamAEI.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private final HttpURLConnection A08(String str, Proxy proxy) throws IOException {
        try {
            new URL(str);
            TrafficStats.setThreadStatsTag(61453);
            return this.A05.AEH(str, proxy);
        } catch (MalformedURLException e3) {
            throw new IllegalArgumentException(str + A07(18, 19, 27), e3);
        }
    }

    public static Proxy A09() {
        Proxy proxy = Proxy.NO_PROXY;
        String property = System.getProperty(A07(PsExtractor.AUDIO_STREAM, 14, 1));
        String proxyAddress = System.getProperty(A07(InterfaceC13347c3.c.b.f99508g, 14, 98));
        int port = -1;
        if (proxyAddress != null) {
            try {
                port = Integer.parseInt(proxyAddress);
            } catch (NumberFormatException unused) {
                return proxy;
            }
        }
        if (!TextUtils.isEmpty(property) && port > 0 && port <= 65535) {
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, port));
        }
        return proxy;
    }

    public static synchronized void A0B() {
        if (CookieHandler.getDefault() == null) {
            CookieHandler.setDefault(new CookieManager());
        }
    }

    private void A0C(AbstractC8756S2 abstractC8756S2) {
        StringBuilder sb = new StringBuilder(A07(182, 10, 43));
        boolean zEquals = abstractC8756S2.A03().equals(EnumC8755S1.A06);
        String strA07 = A07(41, 1, 120);
        if (zEquals) {
            byte[] bArrA06 = abstractC8756S2.A06();
            if (A08[1].charAt(0) == 'l') {
                throw new RuntimeException();
            }
            A08[4] = "MgpsgMtpOSh21D9UNcI3ZUtvoefc4JIC";
            if (bArrA06 != null) {
                sb.append(A07(7, 5, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES));
                sb.append(new String(abstractC8756S2.A06(), Charset.forName(A07(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 5, 83))));
                sb.append(strA07);
            }
        }
        for (Map.Entry<String, String> entry : abstractC8756S2.A02().A06().entrySet()) {
            sb.append(A07(2, 5, 87));
            sb.append(entry.getKey());
            sb.append(A07(66, 1, 47));
            sb.append(entry.getValue());
            sb.append(strA07);
        }
        sb.append(A07(0, 2, 10));
        sb.append(abstractC8756S2.A05());
        sb.append(strA07);
        String string = sb.toString();
        A0E(string, 1, (string.length() / 4000) + 1);
    }

    private void A0D(AbstractC8756S2 abstractC8756S2, InterfaceC8745Rr interfaceC8745Rr) {
        this.A04.A6R(this, interfaceC8745Rr, this.A01).A04(abstractC8756S2);
        if (this.A03.A04()) {
            A0C(abstractC8756S2);
        }
    }

    private void A0E(String str, int i3, int i4) {
        String str2 = A09 + A07(12, 6, 47) + i3 + A07(65, 1, 96) + i4;
        if (str.length() > 4000) {
            str.substring(0, 4000);
            A0E(str.substring(4000), i3 + 1, i4);
        }
    }

    private void A0F(String str, String str2, byte[] bArr, InterfaceC8745Rr interfaceC8745Rr, C8752Ry c8752Ry) {
        C8290KU req = new C8290KU(str, null, str2, bArr, c8752Ry);
        A0D(req, interfaceC8745Rr);
    }

    private void A0G(HttpURLConnection httpURLConnection, AbstractC8756S2 abstractC8756S2) {
        Map<String, String> mapA06 = abstractC8756S2.A02().A06();
        InterfaceC8742Ro interfaceC8742RoA05 = abstractC8756S2.A02().A05();
        for (String str : mapA06.keySet()) {
            httpURLConnection.setRequestProperty(str, mapA06.get(str));
        }
        if (interfaceC8742RoA05 != null) {
            Map<String, String> mapA6A = interfaceC8742RoA05.A6A(this.A03.A03());
            for (String str2 : mapA6A.keySet()) {
                httpURLConnection.setRequestProperty(str2, mapA6A.get(str2));
            }
        }
    }

    private final void A0H(HttpURLConnection httpURLConnection, AbstractC8756S2 abstractC8756S2) throws IOException {
        C8752Ry c8752RyA02 = abstractC8756S2.A02();
        httpURLConnection.setConnectTimeout(c8752RyA02.A00());
        httpURLConnection.setReadTimeout(c8752RyA02.A02());
        this.A05.AEZ(httpURLConnection, abstractC8756S2.A03(), abstractC8756S2.A04());
    }

    private final boolean A0I(Throwable th, long j3, AbstractC8756S2 abstractC8756S2) {
        C8752Ry c8752RyA02 = abstractC8756S2.A02();
        long jCurrentTimeMillis = (System.currentTimeMillis() - j3) + 10;
        if (this.A06.A9X()) {
            String str = A07(67, 15, 118) + jCurrentTimeMillis + A07(42, 7, 69) + c8752RyA02.A00() + A07(49, 7, 10) + c8752RyA02.A02();
        }
        if (this.A02) {
            long jA02 = c8752RyA02.A02();
            if (A08[4].charAt(1) == 'Y') {
                throw new RuntimeException();
            }
            A08[7] = "tgQXMymp9cIZW";
            return jCurrentTimeMillis >= jA02;
        }
        long elapsedTime = c8752RyA02.A00();
        return jCurrentTimeMillis >= elapsedTime;
    }

    public final C8749Rv A0K() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8744Rq
    @Deprecated
    public final InterfaceC8743Rp AER(String str, Map<String, String> parameters) {
        return A03(str, new C8758S4(parameters), this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8744Rq
    @Deprecated
    public final InterfaceC8743Rp AES(String str, byte[] bArr) {
        return A04(str, A07(TsExtractor.TS_STREAM_TYPE_E_AC3, 47, 102), bArr, this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8744Rq
    public final void AET(String str, byte[] bArr, InterfaceC8745Rr interfaceC8745Rr) {
        A0F(str, A07(TsExtractor.TS_STREAM_TYPE_E_AC3, 47, 102), bArr, interfaceC8745Rr, this.A03.A00());
    }
}
