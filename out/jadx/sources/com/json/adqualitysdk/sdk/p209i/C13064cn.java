package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.content.Context;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cn */
/* JADX INFO: loaded from: classes5.dex */
public final class C13064cn extends C13078da {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97603 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f97604 = {153, 309, 293, 266, 262, 261, 273, 281, 290, 298, 293, 297};

    /* JADX INFO: renamed from: ﾇ */
    private static int f97605;

    /* JADX INFO: renamed from: ﭴ */
    public static boolean m92147() {
        f97605 = (f97603 + 57) % 128;
        boolean zMo90975 = AbstractC13011ao.m90959().mo90975();
        int i3 = f97603 + 45;
        f97605 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 89 / 0;
        }
        return zMo90975;
    }

    /* JADX INFO: renamed from: ﭸ */
    public static double m92148() {
        f97603 = (f97605 + 51) % 128;
        double dMo90976 = AbstractC13011ao.m90959().mo90976();
        f97605 = (f97603 + 81) % 128;
        return dMo90976;
    }

    /* JADX INFO: renamed from: ﮉ */
    private static C13220ih m92149() {
        int i3 = f97605 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97603 = i3 % 128;
        if (i3 % 2 != 0) {
            return C13242jc.m93041().m93049();
        }
        C13242jc.m93041().m93049();
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ */
    public static boolean m92150() {
        f97603 = (f97605 + 65) % 128;
        boolean zMo90981 = AbstractC13011ao.m90959().mo90981();
        int i3 = f97603 + 51;
        f97605 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 30 / 0;
        }
        return zMo90981;
    }

    /* JADX INFO: renamed from: ﮐ */
    public static C13082de m92151() {
        C13082de c13082de = new C13082de();
        f97605 = (f97603 + 39) % 128;
        return c13082de;
    }

    /* JADX INFO: renamed from: ﮐ */
    public static String m92152(C13059ci c13059ci) {
        int i3 = f97605 + 35;
        f97603 = i3 % 128;
        int i4 = i3 % 2;
        C13062cl c13062clM92054 = c13059ci.m92054();
        if (i4 != 0) {
            return c13062clM92054.m92139();
        }
        c13062clM92054.m92139();
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    public static C13086di m92153() {
        C13086di c13086di = new C13086di();
        f97605 = (f97603 + 121) % 128;
        return c13086di;
    }

    /* JADX INFO: renamed from: ﱡ */
    public static JSONObject m92154() {
        JSONObject jSONObjectM90990;
        int i3 = f97605 + 19;
        f97603 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONObjectM90990 = AbstractC13011ao.m90959().m90990();
            int i4 = 82 / 0;
        } else {
            jSONObjectM90990 = AbstractC13011ao.m90959().m90990();
        }
        f97605 = (f97603 + 99) % 128;
        return jSONObjectM90990;
    }

    /* JADX INFO: renamed from: ﺙ */
    public static C13080dc m92155() {
        C13080dc c13080dc = new C13080dc();
        int i3 = f97605 + 3;
        f97603 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13080dc;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    public static String m92156(C13059ci c13059ci) {
        int i3 = f97603 + 97;
        f97605 = i3 % 128;
        int i4 = i3 % 2;
        C13062cl c13062clM92054 = c13059ci.m92054();
        if (i4 != 0) {
            c13062clM92054.m92143();
            throw null;
        }
        String strM92143 = c13062clM92054.m92143();
        int i5 = f97605 + 113;
        f97603 = i5 % 128;
        if (i5 % 2 != 0) {
            return strM92143;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public static String m92157() {
        f97605 = (f97603 + 77) % 128;
        String sDKVersion = IronSourceAdQuality.getSDKVersion();
        int i3 = f97603 + 39;
        f97605 = i3 % 128;
        if (i3 % 2 == 0) {
            return sDKVersion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public static String m92158(C13059ci c13059ci) {
        f97605 = (f97603 + 13) % 128;
        String strM92708 = c13059ci.m92060().m92708();
        int i3 = f97603 + 83;
        f97605 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return strM92708;
    }

    /* JADX INFO: renamed from: ﻐ */
    public static String m92159(C13059ci c13059ci) {
        int i3 = f97603 + 49;
        f97605 = i3 % 128;
        int i4 = i3 % 2;
        C13062cl c13062clM92054 = c13059ci.m92054();
        if (i4 != 0) {
            c13062clM92054.m92134();
            throw null;
        }
        String strM92134 = c13062clM92054.m92134();
        int i5 = f97603 + 95;
        f97605 = i5 % 128;
        if (i5 % 2 == 0) {
            return strM92134;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92160(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f97604, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public static JSONObject m92161() {
        f97605 = (f97603 + 71) % 128;
        C13220ih c13220ihM92149 = m92149();
        JSONObject jSONObjectM93213 = C13263jx.m93213(c13220ihM92149.m92907(), c13220ihM92149.m92908(), c13220ihM92149.m92905(), c13220ihM92149.m92906());
        int i3 = f97605 + 29;
        f97603 = i3 % 128;
        if (i3 % 2 != 0) {
            return jSONObjectM93213;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static C13079db m92162() {
        C13079db c13079db = new C13079db();
        f97605 = (f97603 + 31) % 128;
        return c13079db;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Object m92163(C13059ci c13059ci) {
        f97603 = (f97605 + 39) % 128;
        C13062cl c13062clM92054 = c13059ci.m92054();
        f97603 = (f97605 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        return c13062clM92054;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static String m92164(List<Object> list) {
        int i3 = f97605 + 113;
        f97603 = i3 % 128;
        return ISAdQualityAdType.fromInt(((Integer) C13078da.m92277(list, i3 % 2 == 0 ? 1 : 0, Integer.class)).intValue()).name().toLowerCase();
    }

    /* JADX INFO: renamed from: ｋ */
    public static Activity m92165() {
        int i3 = f97603 + 45;
        f97605 = i3 % 128;
        if (i3 % 2 == 0) {
            return AbstractC13240ja.m93009().mo93011();
        }
        AbstractC13240ja.m93009().mo93011();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public static Object m92166(C13059ci c13059ci) {
        f97603 = (f97605 + 123) % 128;
        Context contextM92062 = c13059ci.m92062();
        int i3 = f97603 + 27;
        f97605 = i3 % 128;
        if (i3 % 2 == 0) {
            return contextM92062;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public static Object m92167(List<Object> list) {
        f97605 = (f97603 + 121) % 128;
        C13270l.m93297(m92160("\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001", false, new int[]{0, 12, 191, 5}).intern(), (String) C13078da.m92277(list, 0, String.class));
        int i3 = f97605 + 77;
        f97603 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static long m92168() {
        f97603 = (f97605 + 89) % 128;
        long jM92905 = m92149().m92905();
        f97605 = (f97603 + 25) % 128;
        return jM92905;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static Object m92169(C13059ci c13059ci, List<Object> list) {
        String str;
        Object objM92277;
        int i3 = f97605 + 85;
        f97603 = i3 % 128;
        if (i3 % 2 == 0) {
            str = (String) C13078da.m92277(list, 1, String.class);
            objM92277 = C13078da.m92277(list, 0, JSONObject.class);
        } else {
            str = (String) C13078da.m92277(list, 0, String.class);
            objM92277 = C13078da.m92277(list, 1, JSONObject.class);
        }
        c13059ci.m92059(str, (JSONObject) objM92277);
        f97603 = (f97605 + 31) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static JSONObject m92170(C13059ci c13059ci) {
        f97605 = (f97603 + 81) % 128;
        JSONObject jSONObjectM92051 = c13059ci.m92051();
        int i3 = f97603 + 43;
        f97605 = i3 % 128;
        if (i3 % 2 == 0) {
            return jSONObjectM92051;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static long m92171() {
        f97605 = (f97603 + 3) % 128;
        long jM93128 = C13255jp.m93128();
        int i3 = f97605 + 55;
        f97603 = i3 % 128;
        if (i3 % 2 != 0) {
            return jM93128;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m92172(C13059ci c13059ci) {
        int i3 = f97603 + 79;
        f97605 = i3 % 128;
        int i4 = i3 % 2;
        C13062cl c13062clM92054 = c13059ci.m92054();
        if (i4 != 0) {
            c13062clM92054.m92137();
            throw null;
        }
        String strM92137 = c13062clM92054.m92137();
        f97603 = (f97605 + 117) % 128;
        return strM92137;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final Object m92173(final C13059ci c13059ci, List<Object> list, final C13094dq c13094dq) {
        final C13093dp c13093dp;
        int i3 = f97603 + 99;
        f97605 = i3 % 128;
        if (i3 % 2 == 0 ? (c13093dp = (C13093dp) C13078da.m92277(list, 0, C13093dp.class)) != null : (c13093dp = (C13093dp) C13078da.m92277(list, 1, C13093dp.class)) != null) {
            c13059ci.m92055(new InterfaceC13221ii() { // from class: com.ironsource.adqualitysdk.sdk.i.cn.2
                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13221ii
                /* JADX INFO: renamed from: ﾒ */
                public final JSONObject mo91120(String str, JSONObject jSONObject) {
                    return (JSONObject) c13093dp.m92502(c13094dq, c13059ci, Arrays.asList(str, jSONObject)).m92538();
                }
            });
        }
        int i4 = f97603 + 89;
        f97605 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039 A[PHI: r0 r1 r5
      0x0039: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v7 java.lang.String) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r1v4 com.ironsource.adqualitysdk.sdk.i.at) = (r1v3 com.ironsource.adqualitysdk.sdk.i.at), (r1v6 com.ironsource.adqualitysdk.sdk.i.at) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v2 java.util.List<java.lang.Object>) = (r5v1 java.util.List<java.lang.Object>), (r5v7 java.util.List<java.lang.Object>) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﾇ */
    public final Object m92174(List<Object> list) {
        String str;
        List<Object> listM92279;
        C13016at c13016atM93368;
        int i3 = f97603 + 29;
        f97605 = i3 % 128;
        if (i3 % 2 != 0) {
            str = (String) C13078da.m92277(list, 1, String.class);
            listM92279 = C13078da.m92279(list, 0);
            c13016atM93368 = C13276r.m93362().m93368();
            if (c13016atM93368 != null) {
                c13016atM93368.m91116(str, listM92279);
            }
        } else {
            str = (String) C13078da.m92277(list, 0, String.class);
            listM92279 = C13078da.m92279(list, 1);
            c13016atM93368 = C13276r.m93362().m93368();
            if (c13016atM93368 != null) {
                c13016atM93368.m91116(str, listM92279);
            }
        }
        f97603 = (f97605 + 47) % 128;
        return null;
    }
}
