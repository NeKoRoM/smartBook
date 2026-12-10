package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import io.appmetrica.analytics.BuildConfig;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPOutputStream;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ir */
/* JADX INFO: loaded from: classes8.dex */
public final class C13230ir {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98650 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98651 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f98652 = true;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f98653 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98655 = 292;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98656 = {370, 393, 408, 377, 397, 400, 407, 361, 406, 403, 324, 402, 392, 395, 405, 409, 350, 376, 362, 337, 348, 414, 404, 389, 391, 339, 398, 351, 396, 353, 394, 363, 336, 326};

    /* JADX INFO: renamed from: ｋ */
    private static long f98654 = -969344515158747502L;

    /* JADX INFO: renamed from: ﻐ */
    public static C13229iq m92922(JSONObject jSONObject, String str) {
        try {
            HttpURLConnection httpURLConnectionM92926 = m92926(str);
            byte[] bArrM92935 = m92935(httpURLConnectionM92926, jSONObject);
            long jM93129 = C13255jp.m93129();
            m92929(httpURLConnectionM92926, bArrM92935);
            String strM92924 = m92924(httpURLConnectionM92926);
            int responseCode = httpURLConnectionM92926.getResponseCode();
            String responseMessage = httpURLConnectionM92926.getResponseMessage();
            if (responseCode >= 400) {
                f98650 = (f98651 + 33) % 128;
                httpURLConnectionM92926.disconnect();
                f98651 = (f98650 + 123) % 128;
            }
            return new C13229iq(strM92924, responseCode, responseMessage, C13255jp.m93129() - jM93129);
        } catch (Throwable th) {
            String strIntern = m92932(null, null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92931("틼특쏨ꎑ锈\ue6b9\u0ec7\ue560裆猒\ua48e묢昂좮쉌庑\udc43ꚢ\u181d\uf458뮯簮뗵訝ᇱ\uda63퍨⇂켿럞楿쟿", Color.red(0)).intern());
            sb.append(th.getLocalizedMessage());
            C13270l.m93303(strIntern, sb.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static String m92923(C13229iq c13229iq) {
        if (c13229iq == null) {
            f98651 = (f98650 + 25) % 128;
            return null;
        }
        String strM92917 = c13229iq.m92917();
        f98650 = (f98651 + InterfaceC13347c3.d.b.f99518i) % 128;
        return strM92917;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92924(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        String string = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        f98650 = (f98651 + 53) % 128;
                        if (stringBuffer.length() > 0) {
                            int i3 = f98651 + 119;
                            f98650 = i3 % 128;
                            if (i3 % 2 == 0) {
                                stringBuffer.append('[');
                            } else {
                                stringBuffer.append('\r');
                            }
                        }
                        stringBuffer.append(line);
                    }
                    string = stringBuffer.toString();
                } catch (Throwable th) {
                    th = th;
                    try {
                        C13270l.m93303(m92932(null, null, Drawable.resolveOpacity(0, 0) + 127, "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern(), m92932(null, null, TextUtils.lastIndexOf("", '0', 0) + 128, "\u0082\u0087\u008c\u008a\u0097\u0087\u0082\u0089\u008b\u008e\u008c\u0085\u0083\u0083\u0082\u008e\u008b\u0089\u008a\u0089\u0089\u0088").intern(), th);
                    } finally {
                        m92933(inputStream);
                        m92933(bufferedReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            bufferedReader = null;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static HttpURLConnection m92925(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod(m92932(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u0092\u0088 ").intern());
        int i3 = f98651 + 77;
        f98650 = i3 % 128;
        if (i3 % 2 != 0) {
            return httpURLConnection;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static HttpURLConnection m92926(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod(m92931("!q끣⇁\ue6be쪔貶쥶", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern());
        httpURLConnection.setRequestProperty(m92931("갖걕Ꮱ뢕䔜쿁ᗟ찃\uf63bꍕ뾍鈒ᣒᢺ\ud951矢", KeyEvent.getMaxKeyCode() >> 16).intern(), m92932(null, null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u0095\u0094\u009f\u0083\u0090\u009e\u0083\u0082\u0087\u0089\u0098\u009d\u0099\u008b\u009c\u008c\u008a\u0087\u009b\u009a\u008c\u008a\u0085\u0083\u0098\u0099\u0085\u0086\u0097\u0097\u0098").intern());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        httpURLConnection.setReadTimeout(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        f98651 = (f98650 + 17) % 128;
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: ｋ */
    public static C13229iq m92927(String str) {
        try {
            HttpURLConnection httpURLConnectionM92925 = m92925(str);
            long jM93129 = C13255jp.m93129();
            String strM92924 = m92924(httpURLConnectionM92925);
            int responseCode = httpURLConnectionM92925.getResponseCode();
            String responseMessage = httpURLConnectionM92925.getResponseMessage();
            if (responseCode >= 400) {
                f98650 = (f98651 + 97) % 128;
                httpURLConnectionM92925.disconnect();
                f98651 = (f98650 + BuildConfig.API_LEVEL) % 128;
            }
            return new C13229iq(strM92924, responseCode, responseMessage, C13255jp.m93129() - jM93129);
        } catch (Throwable th) {
            String strIntern = m92932(null, null, 127 - KeyEvent.keyCodeFromString(""), "\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92932(null, null, View.resolveSize(0, 0) + 127, "\u008b\u0091\u0083\u0087\u0082\u0090\u008f\u0082\u0089\u008b\u0083\u0082\u008e\u008b\u008e\u008c\u0085\u008d\u008c\u0082\u0087\u008b\u0089\u008a\u0089\u0089\u0088").intern());
            sb.append(th.getLocalizedMessage());
            C13270l.m93303(strIntern, sb.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92928(JSONObject jSONObject) {
        String string = jSONObject.toString();
        String strM93184 = C13261jv.m93184(string);
        String strSubstring = string.substring(0, string.lastIndexOf(125));
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring);
        sb.append(m92932(null, null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "¢\u0091¢\u0087\u009d¢¡").intern());
        sb.append(strM93184);
        sb.append(m92931("\uf245\uf267驐\u0c54첿렌", Color.red(0)).intern());
        String string2 = sb.toString();
        f98650 = (f98651 + 97) % 128;
        return string2;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m92929(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.connect();
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
        m92933(dataOutputStream);
        f98651 = (f98650 + 125) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static byte[] m92930(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.flush();
                    gZIPOutputStream2.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    f98651 = (f98650 + BuildConfig.API_LEVEL) % 128;
                    return byteArray;
                } catch (Exception e3) {
                    e = e3;
                    throw new RuntimeException(e);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                            f98651 = (f98650 + 51) % 128;
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92931(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98654, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98654));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92932(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f98656;
                int i4 = f98655;
                if (f98652) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f98653) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m92933(Closeable closeable) {
        int i3 = f98651 + 47;
        f98650 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                throw null;
            }
            if (closeable != null) {
                closeable.close();
                f98650 = (f98651 + 99) % 128;
            }
            int i4 = f98650 + 39;
            f98651 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static boolean m92934(String str) {
        int i3 = f98651 + 89;
        f98650 = i3 % 128;
        int i4 = i3 % 2;
        int length = str.length();
        if (i4 == 0) {
            if (length <= 13404) {
                return false;
            }
        } else if (length <= 256) {
            return false;
        }
        f98651 = (f98650 + 107) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static byte[] m92935(HttpURLConnection httpURLConnection, JSONObject jSONObject) throws Throwable {
        String strIntern;
        int i3;
        String strM92928 = m92928(jSONObject);
        byte[] bytes = strM92928.getBytes(m92932(null, null, View.MeasureSpec.getMode(0) + 127, "\u0095\u0094\u0093\u0092\u0084").intern());
        if (!(!m92934(strM92928))) {
            int i4 = f98651 + 37;
            f98650 = i4 % 128;
            if (i4 % 2 == 0) {
                SystemClock.uptimeMillis();
                strIntern = m92931("\ud82a\ud869沭\u0ffc㩐ᳵꊶἷ與\udc19ࣤ䄦泿柡渫ꓜ횖ম둮ผ", 0).intern();
                i3 = 106 >> (ViewConfiguration.getScrollFriction() > 2.0f ? 1 : (ViewConfiguration.getScrollFriction() == 2.0f ? 0 : -1));
            } else {
                strIntern = m92931("\ud82a\ud869沭\u0ffc㩐ᳵꊶἷ與\udc19ࣤ䄦泿柡渫ꓜ횖ম둮ผ", 1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern();
                i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT;
            }
            httpURLConnection.setRequestProperty(strIntern, m92932(null, null, i3, "\u0097\u0085\u0096\u008e").intern());
            bytes = m92930(bytes);
        }
        f98650 = (f98651 + 61) % 128;
        return bytes;
    }
}
