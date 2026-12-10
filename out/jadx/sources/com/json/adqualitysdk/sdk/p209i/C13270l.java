package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.util.Log;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityLogLevel;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C13270l {

    /* JADX INFO: renamed from: ﻐ */
    private static long f99028 = -3218104212240491958L;

    /* JADX INFO: renamed from: ｋ */
    private static int f99029 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f99030 = 1;

    /* JADX INFO: renamed from: ﱡ */
    public static void m93291(String str, String str2) {
        f99029 = (f99030 + 91) % 128;
        m93302(str, str, str2);
        f99029 = (f99030 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﺙ */
    public static void m93292(String str, String str2) {
        f99029 = (f99030 + 105) % 128;
        m93311(str, str2, (Object) null);
        f99029 = (f99030 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static ISAdQualityLogLevel m93293() {
        int i3 = f99029 + 121;
        f99030 = i3 % 128;
        if (i3 % 2 != 0) {
            return C13276r.m93362().m93371();
        }
        C13276r.m93362().m93371();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m93294(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m93306("騃뚋썃᰽⣕䕚阍ꋝﾱࡤ⒔熺艊\udf0c\uebf5і儖淀뺨쭺\ue78cヅ", 11442 - TextUtils.indexOf((CharSequence) "", '0')).intern());
        sb.append(str);
        String string = sb.toString();
        int i3 = f99029 + 85;
        f99030 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻐ */
    public static void m93295(String str, String str2) {
        int i3 = f99029 + 121;
        f99030 = i3 % 128;
        int i4 = i3 % 2;
        m93298(str, str, str2, (Object) null);
        if (i4 == 0) {
            int i5 = 42 / 0;
        }
        int i6 = f99030 + 87;
        f99029 = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m93296(String str, String str2, String str3, Throwable th, boolean z2) {
        f99029 = (f99030 + 5) % 128;
        if (m93305()) {
            f99030 = (f99029 + InterfaceC13347c3.d.b.f99518i) % 128;
            Log.e(m93294(str), str3, th);
            int i3 = f99030 + 79;
            f99029 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 88 / 0;
                return;
            }
            return;
        }
        if (z2) {
            int i5 = f99030 + 45;
            f99029 = i5 % 128;
            if (i5 % 2 != 0) {
                m93293().shouldPrintLog(ISAdQualityLogLevel.ERROR);
                throw null;
            }
            if (m93293().shouldPrintLog(ISAdQualityLogLevel.ERROR)) {
                Log.e(m93294(str2), str3, th);
                f99029 = (f99030 + 125) % 128;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93297(String str, String str2) {
        f99029 = (f99030 + 93) % 128;
        m93299(str, str, str2, true);
        f99030 = (f99029 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m93298(String str, String str2, String str3, Object obj) {
        f99029 = (f99030 + InterfaceC13347c3.d.b.f99518i) % 128;
        m93312(str, str2, str3, obj, true);
        f99030 = (f99029 + 125) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m93299(String str, String str2, String str3, boolean z2) {
        if (m93305()) {
            Log.i(m93294(str), str3);
            return;
        }
        if (z2) {
            int i3 = f99029 + 33;
            f99030 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 52 / 0;
                if (!m93293().shouldPrintLog(ISAdQualityLogLevel.INFO)) {
                    return;
                }
            } else if (!m93293().shouldPrintLog(ISAdQualityLogLevel.INFO)) {
                return;
            }
            int i5 = f99030 + 79;
            f99029 = i5 % 128;
            if (i5 % 2 == 0) {
                Log.i(m93294(str2), str3);
            } else {
                Log.i(m93294(str2), str3);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93300(String str, String str2, Throwable th, boolean z2) {
        f99030 = (f99029 + BuildConfig.API_LEVEL) % 128;
        m93296(str, str, str2, th, z2);
        int i3 = f99030 + InterfaceC13347c3.d.b.f99513d;
        f99029 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93301(String str, String str2) {
        int i3 = f99029 + 101;
        f99030 = i3 % 128;
        int i4 = i3 % 2;
        m93303(str, str2, (Throwable) null);
        if (i4 == 0) {
            int i5 = 98 / 0;
        }
        f99029 = (f99030 + 55) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m93302(String str, String str2, String str3) {
        if (m93305()) {
            f99030 = (f99029 + 23) % 128;
            Log.v(m93294(str), str3);
            return;
        }
        if (m93293().shouldPrintLog(ISAdQualityLogLevel.VERBOSE)) {
            f99030 = (f99029 + BuildConfig.API_LEVEL) % 128;
            Log.v(m93294(str2), str3);
        }
        int i3 = f99030 + 11;
        f99029 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93303(String str, String str2, Throwable th) {
        f99029 = (f99030 + 49) % 128;
        m93296(str, str, str2, th, false);
        f99029 = (f99030 + 19) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93304(String str, String str2, boolean z2) {
        f99030 = (f99029 + 67) % 128;
        m93309(str, str, str2, z2);
        int i3 = f99029 + 105;
        f99030 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static boolean m93305() {
        int i3 = f99029 + 19;
        f99030 = i3 % 128;
        if (i3 % 2 != 0) {
            return C13276r.m93362().m93369();
        }
        int i4 = 22 / 0;
        return C13276r.m93362().m93369();
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93306(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f99028);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m93307(String str, String str2) {
        int i3 = f99029 + 47;
        f99030 = i3 % 128;
        int i4 = i3 % 2;
        m93313(str, str2, (Throwable) null);
        if (i4 == 0) {
            throw null;
        }
        f99029 = (f99030 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m93308(String str, String str2, Object obj) {
        f99030 = (f99029 + 35) % 128;
        m93298(str, str, str2, obj);
        f99030 = (f99029 + 67) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m93309(String str, String str2, String str3, boolean z2) {
        f99029 = (f99030 + InterfaceC13347c3.d.b.f99516g) % 128;
        m93296(str, str2, str3, null, z2);
        f99029 = (f99030 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93310(String str, String str2) {
        int i3 = f99029 + 7;
        f99030 = i3 % 128;
        int i4 = i3 % 2;
        m93299(str, str, str2, false);
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93311(String str, String str2, Object obj) {
        int i3 = f99029 + 67;
        f99030 = i3 % 128;
        m93312(str, str, str2, obj, i3 % 2 == 0);
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93312(String str, String str2, String str3, Object obj, boolean z2) {
        int i3 = f99029 + 95;
        f99030 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(m93306("驀", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 54251).intern());
            sb.append(obj.toString());
            str3 = sb.toString();
            f99029 = (f99030 + 87) % 128;
        }
        if (m93305()) {
            Log.d(m93294(str), str3);
            return;
        }
        if (z2) {
            int i4 = f99029 + 99;
            f99030 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 63 / 0;
                if (!m93293().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
                    return;
                }
            } else if (!m93293().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
                return;
            }
            Log.d(m93294(str2), str3);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93313(String str, String str2, Throwable th) {
        f99030 = (f99029 + 117) % 128;
        m93296(str, str, str2, th, true);
        f99030 = (f99029 + 39) % 128;
    }
}
