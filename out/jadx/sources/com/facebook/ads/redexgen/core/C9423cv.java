package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9423cv implements InterfaceC70900K {
    public static String A07;
    public static byte[] A08;
    public static String[] A09 = {"76RHNajjOom", "Mjpn3pRzDJalybdRDXibpwNEIm", "yniKdbkjQS3x88FVx9CeVftqblxxQhpu", "Bjsdcl6Zd1aHs", "xxeVE5WeJXBB6h2Smwfm1cLqVC", "jWBIYbGBA8wTLtSAwtOQxldoJ8", "SNbZ6FPeFicMqudBak9DrYkQXr", "PSBHzZzFGATU6u0TdgIgliGoBbccT2bp"};
    public int A00;
    public InputStream A01;
    public HttpURLConnection A02;
    public final String A03;
    public volatile int A04;
    public volatile int A05;
    public volatile String A06;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{43, 98, 120, 43, 98, 101, Ascii.DEL, 110, 121, 121, 126, 123, Ascii.DEL, 110, 111, 33, 117, 110, 33, 102, 49, 47, 50, 46, 102, 41, 32, 32, 53, 35, 50, 102, 108, 96, 35, 47, 46, 52, 37, 46, 52, 109, 44, 37, 46, 39, 52, 40, 122, 96, 5, Ascii.DC4, Ascii.f52490SO, 77, 65, 64, 64, 75, 77, 90, 71, 65, 64, Ascii.f52490SO, 71, 93, Ascii.f52490SO, 79, 76, 93, 75, 64, 90, Ascii.f52489SI, Ascii.DC4, 56, 57, 35, 50, 57, 35, 119, 62, 57, 49, 56, 119, 49, 56, 37, 119, 55, Ascii.CAN, 47, 47, 50, 47, 125, 57, 52, 46, 62, 50, 51, 51, 56, 62, 41, 52, 51, 58, 125, Ascii.NAK, 41, 41, 45, 8, 47, 49, Ascii.f52488RS, 50, 51, 51, 56, 62, 41, 52, 50, 51, Ascii.NAK, 34, 34, Utf8.REPLACEMENT_BYTE, 34, 112, 54, 53, 36, 51, 56, 57, 62, 55, 112, 57, 62, 54, Utf8.REPLACEMENT_BYTE, 112, 54, 34, Utf8.REPLACEMENT_BYTE, 61, 112, Ascii.ESC, 44, 44, 49, 44, 126, 49, 46, 59, 48, 55, 48, 57, 126, 61, 49, 48, 48, 59, 61, 42, 55, 49, 48, 126, 56, 49, 44, 126, 35, Ascii.DC4, Ascii.DC4, 9, Ascii.DC4, 70, Ascii.DC4, 3, 7, 2, Ascii.f52489SI, 8, 1, 70, 2, 7, Ascii.DC2, 7, 70, 0, Ascii.DC4, 9, Ascii.f52493VT, 70, 92, 96, 96, 100, 65, 102, 120, 71, 123, 97, 102, 119, 113, 111, 97, 102, 120, 41, 51, 101, 70, 74, 72, 93, 64, 70, 71, 0, Utf8.REPLACEMENT_BYTE, 42, 33, 111, 44, 32, 33, 33, 42, 44, 59, 38, 32, 33, 111, 85, 102, 105, 96, 98, 109, 90, 94, 91, Ascii.f52492US, 92, 80, 81, 75, 90, 81, 75, Ascii.f52492US, 86, 81, 89, 80, Ascii.f52492US, 89, 77, 80, 82, Ascii.f52492US, 106, 93, 89, 92, 81, 86, 95, Ascii.CAN, 75, 87, 77, 74, 91, 93, Ascii.CAN, 33, Ascii.SUB, Ascii.SUB, 85, Ascii.CAN, Ascii.DC4, Ascii.ESC, Ascii.f52482FF, 85, 7, Ascii.DLE, 17, Ascii.f52483FS, 7, Ascii.DLE, Ascii.SYN, 1, 6, 79, 85, 92, 6, Ascii.f52483FS, 81, 85, 81, 89, 6, Ascii.f52483FS, Ascii.f52488RS, 5, 8, Ascii.f52481EM, Ascii.f52489SI, 65, 99};
    }

    static {
        A04();
        A07 = C9423cv.class.getSimpleName();
    }

    public C9423cv(String str) {
        this(str, C70880I.A01(str));
    }

    public C9423cv(String str, int i3) {
        this(str);
        this.A00 = i3;
    }

    public C9423cv(String str, String str2) {
        this.A05 = Integer.MIN_VALUE;
        this.A00 = -1;
        this.A03 = (String) AbstractC70890J.A00(str);
        this.A06 = str2;
    }

    private int A00(HttpURLConnection httpURLConnection, int i3, int i4) throws IOException {
        int contentLength = httpURLConnection.getContentLength();
        if (i4 == 200) {
            return contentLength;
        }
        return i4 == 206 ? contentLength + i3 : this.A05;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    private HttpURLConnection A02(int i3, int i4) throws C9425cx, IOException {
        HttpURLConnection httpURLConnection;
        boolean z2;
        int code = 0;
        String headerField = this.A03;
        do {
            String str = A01(234, 16, 75) + (i3 > 0 ? A01(19, 13, 66) + i3 : A01(0, 0, 127)) + A01(15, 4, 5) + headerField;
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            if (i3 > 0) {
                httpURLConnection.setRequestProperty(A01(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 5, 3), A01(322, 6, 120) + i3 + A01(50, 1, 44));
            }
            if (i4 > 0) {
                httpURLConnection.setConnectTimeout(i4);
                if (A09[3].length() != 13) {
                    throw new RuntimeException();
                }
                A09[0] = "1Ss55MOjwkg";
                httpURLConnection.setReadTimeout(i4);
            }
            int responseCode = httpURLConnection.getResponseCode();
            this.A04 = responseCode;
            if (responseCode != 301) {
                String[] strArr = A09;
                String url = strArr[4];
                String str2 = strArr[6];
                int length = url.length();
                int redirectCount = str2.length();
                if (length == redirectCount) {
                    String[] strArr2 = A09;
                    strArr2[1] = "p6lJtanqIpTVtR8wvrkpKJ2zYO";
                    strArr2[5] = "gJMCNOhCywWTIArSLN7pAqKg27";
                    if (responseCode != 302) {
                        if (responseCode == 303) {
                            z2 = false;
                        }
                    }
                } else if (responseCode != 302) {
                    if (responseCode == 303) {
                        z2 = false;
                    }
                }
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                headerField = httpURLConnection.getHeaderField(A01(226, 8, 45));
                code++;
                httpURLConnection.disconnect();
            }
            if (code > 5) {
                String url2 = A01(293, 20, 113) + code;
                throw new C9425cx(url2);
            }
        } while (z2);
        return httpURLConnection;
    }

    private void A03() throws C9425cx {
        String str = A01(255, 23, 59) + this.A03;
        HttpURLConnection httpURLConnectionA02 = null;
        InputStream inputStream = null;
        try {
            httpURLConnectionA02 = A02(0, 10000);
            this.A05 = httpURLConnectionA02.getContentLength();
            this.A06 = httpURLConnectionA02.getContentType();
            inputStream = httpURLConnectionA02.getInputStream();
            Log.i(A07, A01(74, 18, 83) + this.A03 + A01(313, 9, 56) + this.A06 + A01(32, 18, 68) + this.A05);
        } catch (IOException e3) {
            Log.e(A07, A01(TsExtractor.TS_STREAM_TYPE_AC3, 25, 84) + this.A03, e3);
        } finally {
            C70880I.A05(inputStream);
            if (httpURLConnectionA02 != null) {
                httpURLConnectionA02.disconnect();
            }
        }
    }

    private final void A05(int i3, int i4) throws C9425cx {
        try {
            this.A02 = A02(i3, i4);
            this.A06 = this.A02.getContentType();
            this.A01 = new BufferedInputStream(this.A02.getInputStream(), Segment.SIZE);
            this.A05 = A00(this.A02, i3, this.A02.getResponseCode());
        } catch (IOException e3) {
            throw new C9425cx(A01(154, 29, 90) + this.A03 + A01(19, 13, 66) + i3, e3);
        }
    }

    public final int A06() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final void AEF(int i3) throws C9425cx {
        A05(i3, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final void close() throws C9425cx {
        if (this.A02 != null) {
            try {
                this.A02.disconnect();
            } catch (NullPointerException e3) {
                throw new C9425cx(A01(92, 37, 89), e3);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final synchronized int length() throws C9425cx {
        if (this.A05 == Integer.MIN_VALUE) {
            A03();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final int read(byte[] bArr) throws C9425cx {
        InputStream inputStream = this.A01;
        String strA01 = A01(183, 24, 98);
        if (inputStream != null) {
            try {
                return this.A01.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e3) {
                throw new C8098HJ(A01(278, 15, 60) + this.A03 + A01(0, 15, 15), e3);
            } catch (IOException e4) {
                throw new C9425cx(strA01 + this.A03, e4);
            }
        }
        throw new C9425cx(strA01 + this.A03 + A01(51, 23, 42));
    }

    public final String toString() {
        return A01(207, 19, 16) + this.A03 + A01(328, 1, 26);
    }
}
