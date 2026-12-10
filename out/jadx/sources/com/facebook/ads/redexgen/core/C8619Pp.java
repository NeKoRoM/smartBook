package com.facebook.ads.redexgen.core;

import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8619Pp {
    public static byte[] A00;
    public static String[] A01 = {"qx9J4yAnPXaVyRX1wkhfMyD35E0bVkcp", "bG7a76MJuQYCTQVI4bECP0jat3LYDm8S", "3sji", "WOIjjsVKw0oGTZJ8bV1Eiv07MXmRBJ4e", "zigTdk", "jLtidcNh89Szai5k4uiuh5UaOWCNfF4m", "9OqLRA6IbqecmBl4IJChXH2akamtN0Bd", "1PwXl0SmV68MCkNjB88Y7o3DlBd3CbFY"};
    public static final String A02;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 99);
            String[] strArr = A01;
            if (strArr[4].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "3GrjuQcpYdFWBcs25Ezt7MBLI0wjxHRp";
            strArr2[7] = "nD922LhxjrSAIQnDmHWR8rAyvz5NrvSF";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-71, -41, -39, -34, -37, -106, -29, -33, -23, -23, -106, -36, -27, -24, -106, -36, -33, -30, -37, -106, -21, -24, -30, -80, -106, Ascii.DC2, 48, 50, 55, 52, -17, 60, 56, 66, 66, -17, 53, 62, 65, -17, 56, 60, 48, 54, 52, -17, 68, 65, 59, 9, -17, -47, -43, -32, -24, Ascii.NAK, Ascii.NAK, Ascii.DC2, Ascii.NAK, -61, Ascii.DC2, 19, 8, 17, Ascii.f52482FF, 17, 10, -61, 6, 4, 6, Ascii.f52493VT, 8, 7, -61, 9, Ascii.f52482FF, Ascii.f52489SI, 8, -61, 9, Ascii.DC2, Ascii.NAK, -61, Ascii.CAN, Ascii.NAK, Ascii.f52489SI, -35, -61, -36, -40, -41, Ascii.f52493VT, -6, -1, -5, 4, -7, -5, -28, -5, 10, Ascii.f52480CR, 5, 8, 1, -17, -21, -46, -12, -15, -27, -25, -11, -11, -21, -16, -23, -94, -24, -21, -18, -25, -94, -9, -12, -18, -68, -94, -16, Ascii.DC2, Ascii.f52489SI, 3, 5, 19, 19, 9, Ascii.f52490SO, 7, -64, 9, Ascii.f52480CR, 1, 7, 5, -64, Ascii.NAK, Ascii.DC2, Ascii.f52482FF, -38, -64, 34, 68, 65, 53, 55, 69, 69, 59, 64, 57, -14, 72, 59, 54, 55, 65, -14, 71, 68, 62, Ascii.f52482FF, -14, Ascii.f52489SI, Ascii.f52488RS, Ascii.ETB, -19, -8, -9, -12, -18};
    }

    static {
        A04();
        A02 = C8619Pp.class.getSimpleName();
    }

    public static WebResourceResponse A00(C9237Zs c9237Zs, C74786f c74786f, WebResourceRequest webResourceRequest, C8617Pn c8617Pn, boolean z2) {
        String string = webResourceRequest.getUrl().toString();
        if (c8617Pn.A05) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(string);
            if (c8617Pn.A01.contains(string)) {
                StringBuilder sb = new StringBuilder();
                String url = A03(108, 21, 31);
                sb.append(url).append(string).toString();
                File cachedFile = c74786f.A0O(string);
                if (cachedFile != null) {
                    if (z2) {
                        String url2 = c8617Pn.A00;
                        if (string.equals(url2)) {
                            return A02(map, strGuessContentTypeFromName, new C8611Ph(c9237Zs.A01(), new FileInputStream(cachedFile), new C8885U8(c9237Zs, string)));
                        }
                    }
                    return A01(map, strGuessContentTypeFromName, cachedFile);
                }
                StringBuilder sb2 = new StringBuilder();
                String url3 = A03(0, 25, 19);
                sb2.append(url3).append(string).toString();
            }
            if (c8617Pn.A02.contains(string)) {
                StringBuilder sb3 = new StringBuilder();
                String url4 = A03(TsExtractor.TS_STREAM_TYPE_AC3, 22, 61);
                sb3.append(url4).append(string).toString();
                File fileA0P = c74786f.A0P(string);
                if (fileA0P != null) {
                    return A01(map, strGuessContentTypeFromName, fileA0P);
                }
                StringBuilder sb4 = new StringBuilder();
                String url5 = A03(25, 26, 108);
                sb4.append(url5).append(string).toString();
            }
            if (c8617Pn.A03.contains(string)) {
                StringBuilder sb5 = new StringBuilder();
                String url6 = A03(151, 22, InterfaceC13347c3.d.b.f99518i);
                sb5.append(url6).append(string).toString();
                return AbstractC8608Pe.A00(c9237Zs, webResourceRequest, webResourceRequest.getUrl(), strGuessContentTypeFromName, map);
            }
        } catch (IOException e3) {
            StringBuilder sb6 = new StringBuilder();
            String url7 = A03(54, 35, 64);
            String mimeType = sb6.append(url7).append(string).toString();
            String url8 = A03(89, 17, 51);
            Log.e(url8, mimeType, e3);
        }
        return null;
    }

    public static WebResourceResponse A01(HashMap<String, String> responseHeaders, String str, File file) throws FileNotFoundException {
        return A02(responseHeaders, str, new FileInputStream(file));
    }

    public static WebResourceResponse A02(HashMap<String, String> responseHeaders, String str, InputStream inputStream) {
        return new WebResourceResponse(str, null, 200, A03(106, 2, 61), responseHeaders, inputStream);
    }

    public static void A05(C75317j c75317j, String str, String str2) {
        C75638F c75638f = new C75638F(A03(51, 3, 42));
        c75638f.A05(1);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A03(176, 2, 34), str);
            jSONObject.put(A03(178, 3, 31), str2);
            c75638f.A07(jSONObject);
        } catch (JSONException unused) {
        }
        c75317j.A07().AA1(A03(173, 3, 72), AbstractC75628E.A12, c75638f);
    }
}
