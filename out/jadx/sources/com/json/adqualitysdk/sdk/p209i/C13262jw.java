package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jw */
/* JADX INFO: loaded from: classes12.dex */
public final class C13262jw {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98977 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98978 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static char f98979 = 57759;

    /* JADX INFO: renamed from: ﻛ */
    private static WeakReference<C13021ay> f98980 = null;

    /* JADX INFO: renamed from: ｋ */
    private static char f98981 = 51767;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98982 = 63850;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98983 = 24287;

    /* JADX INFO: renamed from: ﻐ */
    public static Throwable m93185(Throwable th) {
        while (th.getCause() != null) {
            int i3 = f98978 + 97;
            f98977 = i3 % 128;
            if (i3 % 2 == 0) {
                th.getCause();
                throw null;
            }
            th = th.getCause();
        }
        int i4 = f98977 + 81;
        f98978 = i4 % 128;
        if (i4 % 2 == 0) {
            return th;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m93186(String str, String str2, String str3, Throwable th, boolean z2) {
        int i3 = f98978 + 125;
        f98977 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93194(str, str2, str3, th, null, true, false, false);
            } else {
                m93194(str, str2, str3, th, null, false, false, false);
            }
            f98978 = (f98977 + 29) % 128;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m93187(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98979)) ^ ((c4 >>> 5) + f98982)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98981) ^ ((c5 + i5) ^ ((c5 << 4) + f98983))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93188(String str, String str2, String str3, String str4) {
        int i3 = f98977 + 99;
        f98978 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93196(str, str2, str3, str4);
            } else {
                m93196(str, str2, str3, str4);
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93189(String str, String str2, String str3, Throwable th) {
        int i3 = f98978 + 57;
        f98977 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93186(str, str2, str3, th, true);
            } else {
                m93186(str, str2, str3, th, false);
            }
            int i4 = f98978 + 57;
            f98977 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93190(String str, String str2, Throwable th, boolean z2) {
        f98978 = (f98977 + 65) % 128;
        try {
            m93191(str, str2, th, z2, false);
            int i3 = f98977 + 121;
            f98978 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93191(String str, String str2, Throwable th, boolean z2, boolean z3) {
        f98977 = (f98978 + 43) % 128;
        try {
            m93195(str, str2, th, z2, z3, false);
            f98978 = (f98977 + 51) % 128;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93192(C13021ay c13021ay) {
        f98980 = new WeakReference<>(c13021ay);
        f98978 = (f98977 + 25) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93193(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z2) {
        f98977 = (f98978 + 95) % 128;
        try {
            m93194(str, str2, str3, th, jSONObject, true, false, z2);
            int i3 = f98977 + 87;
            f98978 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m93194(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z2, boolean z3, boolean z4) {
        String str4;
        int i3 = f98978 + 7;
        f98977 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                throw null;
            }
            if (z2) {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(m93187("藓ࣨ", 1 - KeyEvent.keyCodeFromString("")).intern());
                sb.append(str);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(m93187("俑ᦌ볦ൽ\uddebꛒ\uf381⸜", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 7).intern());
                sb2.append(string);
                sb2.append(m93187("숛ꭋ", -TextUtils.indexOf((CharSequence) "", '0')).intern());
                C13270l.m93300(str, sb2.toString(), th, z4);
                str4 = string;
            } else {
                str4 = str3;
            }
            C13021ay c13021ay = f98980.get();
            if (c13021ay != null) {
                int i4 = f98977 + 39;
                f98978 = i4 % 128;
                if (i4 % 2 == 0) {
                    c13021ay.m91175(str, str2, str4, Log.getStackTraceString(th), jSONObject, z3);
                } else {
                    c13021ay.m91175(str, str2, str4, Log.getStackTraceString(th), jSONObject, z3);
                    throw null;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93195(String str, String str2, Throwable th, boolean z2, boolean z3, boolean z4) {
        int i3 = (f98978 + 5) % 128;
        f98977 = i3;
        try {
            if (z2) {
                int i4 = i3 + 125;
                f98978 = i4 % 128;
                if (i4 % 2 != 0) {
                    C13270l.m93304(str, str2, z4);
                    throw null;
                }
                C13270l.m93304(str, str2, z4);
                if (th != null) {
                    int i5 = f98977 + 73;
                    f98978 = i5 % 128;
                    C13270l.m93300(str, (i5 % 2 != 0 ? m93187("妆缨屩眐᭣鸌ႈ뚐", Process.getGidForName("") + 123) : m93187("妆缨屩眐᭣鸌ႈ뚐", 7 - Process.getGidForName(""))).intern(), th, z4);
                }
            } else {
                C13270l.m93300(str, str2, th, z4);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m93187("\ue184䜪⁌괏\ue294䂣⁌괏볽濮", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 9).intern());
            sb.append(str);
            m93194(str, str2, sb.toString(), th, null, false, z3, z4);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m93196(String str, String str2, String str3, String str4) {
        String string = "";
        f98977 = (f98978 + 63) % 128;
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(m93187("藓ࣨ", 1 - (Process.myPid() >> 22)).intern());
            sb.append(str);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m93187("첹낒㌧欷몠휣㳮簣\ue93a톛\uf381⸜", MotionEvent.axisFromString("") + 12).intern());
            sb2.append(string2);
            sb2.append(m93187("娛闶䰝ⷕ鷐㛔檌⯟닟\udc64萵⋷썥\u3097", 14 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
            C13270l.m93304(str, sb2.toString(), false);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            if (str4 != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(m93187("랁⎩", (ViewConfiguration.getTouchSlop() >> 8) + 1).intern());
                sb4.append(str4);
                string = sb4.toString();
            }
            sb3.append(string);
            C13270l.m93304(str, sb3.toString(), false);
            C13021ay c13021ay = f98980.get();
            if (c13021ay != null) {
                int i3 = f98978 + 53;
                f98977 = i3 % 128;
                if (i3 % 2 != 0) {
                    c13021ay.m91177(str, str2, string2, str4);
                } else {
                    c13021ay.m91177(str, str2, string2, str4);
                    int i4 = 63 / 0;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
