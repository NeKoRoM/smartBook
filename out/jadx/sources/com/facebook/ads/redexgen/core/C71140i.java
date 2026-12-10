package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0i */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71140i {
    public static byte[] A00;
    public static final String A01;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{44, Ascii.ETB, Ascii.CAN, Ascii.ESC, Ascii.NAK, Ascii.f52483FS, 89, Ascii.f52480CR, Ascii.SYN, 89, 9, Ascii.CAN, Ascii.f52493VT, 10, Ascii.f52483FS, 89, 19, 10, Ascii.SYN, Ascii.ETB, 89, Ascii.f52484GS, Ascii.CAN, Ascii.f52480CR, Ascii.CAN, 89, Ascii.DLE, Ascii.ETB, 89, 56, Ascii.f52484GS, 56, Ascii.SUB, Ascii.f52480CR, Ascii.DLE, Ascii.SYN, Ascii.ETB, Utf8.REPLACEMENT_BYTE, Ascii.CAN, Ascii.SUB, Ascii.f52480CR, Ascii.SYN, Ascii.f52493VT, 0, 87, 114, 119, 98, 119, 51, 50, 47, 53, 40, 57, 126, 97, 116, Ascii.DEL, 78, 125, 120, Ascii.DEL, 122, 49, 32, 51, 50, 40, 47, 38, 62, 47, 61, 61, 58, 38, 60, 33, 59, 41, 38, 42, 45, 54, 43, 60, 88, 95, 68, 89, 78, 116, 94, 89, 71, 116, 92, 78, 73, 116, 77, 74, 71, 71, 73, 74, 72, 64, 50, 52, 51, 35, 76, 83, 94, 95, 85, 101, 79, 72, 86};
    }

    static {
        A03();
        A01 = C71140i.class.getSimpleName();
    }

    public static AbstractC71130h A00(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> extraData, C71601T c71601t) {
        return A01(c9237Zs, interfaceC8208J7, str, uri, extraData, true, false, c71601t);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    public static AbstractC71130h A01(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String action, Uri uri, Map<String, String> map, boolean z2, boolean z3, C71601T c71601t) {
        C71190o c71190oA00;
        byte b3;
        if (uri == null || uri.getAuthority() == null) {
            return null;
        }
        String key = uri.getAuthority();
        String queryParameter = uri.getQueryParameter(A02(113, 9, 51));
        String queryParameter2 = uri.getQueryParameter(A02(45, 4, 31));
        if (queryParameter2 != null && !TextUtils.isEmpty(queryParameter2)) {
            try {
                JSONObject jSONObject = new JSONObject(queryParameter2);
                Iterator<String> dataIterator = jSONObject.keys();
                while (dataIterator.hasNext()) {
                    String next = dataIterator.next();
                    try {
                        map.put(next, jSONObject.getString(next));
                    } catch (JSONException e3) {
                        e = e3;
                        c9237Zs.A07().AA0(A02(64, 7, 72), AbstractC75628E.A23, new C75638F(e));
                        Log.w(A01, A02(0, 45, InterfaceC13347c3.d.b.INSTANCE_DESTROYED), e);
                        c71190oA00 = C71190o.A00(interfaceC8208J7, ActivityUtils.A00());
                        switch (key.hashCode()) {
                            case -1458789996:
                                if (key.equals(A02(71, 11, 71))) {
                                    b3 = -1;
                                } else {
                                    b3 = 2;
                                }
                                break;
                            case 109770977:
                                if (key.equals(A02(82, 5, 80))) {
                                    b3 = -1;
                                } else {
                                    b3 = 0;
                                }
                                break;
                            case 1546100943:
                                if (key.equals(A02(55, 9, 24))) {
                                    b3 = -1;
                                } else {
                                    b3 = 1;
                                }
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        switch (b3) {
                            case 0:
                                if (queryParameter != null) {
                                    return null;
                                }
                                if (z3) {
                                }
                                break;
                            case 1:
                                if (A02(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 4, 79).equals(uri.getQueryParameter(A02(49, 6, 85)))) {
                                    return new C8044GP(c9237Zs, interfaceC8208J7, action, uri, map, c71190oA00, z2);
                                }
                                return z3 ? new C8055Ga(c9237Zs, interfaceC8208J7, action, uri, map) : new C8045GQ(c9237Zs, interfaceC8208J7, action, uri, map, c71190oA00, z2);
                            case 2:
                                return new C9413cl(c9237Zs, interfaceC8208J7, action, uri, map);
                            default:
                                return new C9412ck(c9237Zs, interfaceC8208J7, action, uri);
                        }
                    }
                }
            } catch (JSONException e4) {
                e = e4;
            }
        }
        c71190oA00 = C71190o.A00(interfaceC8208J7, ActivityUtils.A00());
        switch (key.hashCode()) {
            case -1458789996:
                if (key.equals(A02(71, 11, 71))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 109770977:
                if (key.equals(A02(82, 5, 80))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 1546100943:
                if (key.equals(A02(55, 9, 24))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                if (queryParameter != null) {
                    return null;
                }
                return (z3 || TextUtils.isEmpty(uri.getQueryParameter(A02(87, 22, 34)))) ? new C8059Gf(c9237Zs, interfaceC8208J7, action, uri, map, c71190oA00, z2, c71601t) : new C8055Ga(c9237Zs, interfaceC8208J7, action, uri, map, true);
            case 1:
                if (A02(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 4, 79).equals(uri.getQueryParameter(A02(49, 6, 85)))) {
                    return new C8044GP(c9237Zs, interfaceC8208J7, action, uri, map, c71190oA00, z2);
                }
                if (z3) {
                }
            case 2:
                return new C9413cl(c9237Zs, interfaceC8208J7, action, uri, map);
            default:
                return new C9412ck(c9237Zs, interfaceC8208J7, action, uri);
        }
    }

    public static boolean A04(String str) {
        return A02(82, 5, 80).equalsIgnoreCase(str) || A02(55, 9, 24).equalsIgnoreCase(str);
    }
}
