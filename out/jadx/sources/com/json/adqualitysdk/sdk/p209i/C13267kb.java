package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.kb */
/* JADX INFO: loaded from: classes14.dex */
public final class C13267kb {

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f99007 = {'[', '^', '0', '-', '9', '.', ']', '\\', 'a', 'z', 'A', 'Z', '*', '$', 's', 'S'};

    /* JADX INFO: renamed from: ｋ */
    private static int f99008 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static char f99009 = 4;

    /* JADX INFO: renamed from: ﾒ */
    private static int f99010;

    /* JADX INFO: renamed from: ﻐ */
    public static List<String> m93242(String str, String str2) {
        int i3 = f99010 + 81;
        f99008 = i3 % 128;
        int i4 = i3 % 2;
        List<String> listM93252 = m93252(str, str2, false);
        int i5 = f99010 + 97;
        f99008 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return listM93252;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static boolean m93243(String str) {
        f99008 = (f99010 + 77) % 128;
        if (!TextUtils.isEmpty(str)) {
            return str.matches(m93244(Color.blue(0) + 14, (byte) (63 - Color.alpha(0)), "\u0002\u0001\u000b\u0000\n\u000b\u0007\u000f\u0003\u0000\u0005\u0007\r\u000e").intern());
        }
        f99008 = (f99010 + 125) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93244(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f99007;
                char c3 = f99009;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    public static String m93245(String str, JSONArray jSONArray, boolean z2) {
        f99008 = (f99010 + 81) % 128;
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String strM93250 = m93250(str, jSONArray.optString(i3), z2);
            if (strM93250 != null) {
                return strM93250;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ */
    public static List<String> m93246(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            f99010 = (f99008 + 47) % 128;
            arrayList.addAll(m93252(str, jSONArray.optString(i3), false));
        }
        int i4 = f99008 + 123;
        f99010 = i4 % 128;
        if (i4 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public static boolean m93247(String str, int i3) {
        if (!(!TextUtils.isEmpty(str))) {
            return false;
        }
        f99008 = (f99010 + 23) % 128;
        if (str.length() <= 0 || str.length() > i3) {
            return false;
        }
        f99008 = (f99010 + 1) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static int m93248(String str, String str2) {
        String[] strArrSplit = str.replaceAll(m93244(8 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 97), "\u0001\u0002\u0003\u0000\u0005\u0006¾").intern(), "").split(m93244(TextUtils.getOffsetBefore("", 0) + 2, (byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 68), "\u0004\u0006").intern());
        String[] strArrSplit2 = str2.replaceAll(m93244(7 - KeyEvent.getDeadChar(0, 0), (byte) (97 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0000\u0005\u0006¾").intern(), "").split(m93244(Color.rgb(0, 0, 0) + 16777218, (byte) (68 - View.MeasureSpec.getMode(0)), "\u0004\u0006").intern());
        int i3 = 0;
        while (i3 < strArrSplit.length && i3 < strArrSplit2.length) {
            f99008 = (f99010 + BuildConfig.API_LEVEL) % 128;
            if (!strArrSplit[i3].equals(strArrSplit2[i3])) {
                break;
            }
            i3++;
        }
        if (i3 >= strArrSplit.length || i3 >= strArrSplit2.length) {
            int iSignum = Integer.signum(strArrSplit.length - strArrSplit2.length);
            int i4 = f99010 + 65;
            f99008 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 88 / 0;
            }
            return iSignum;
        }
        int i6 = f99008 + 15;
        f99010 = i6 % 128;
        if (i6 % 2 == 0) {
            return Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
        }
        Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93249(String str) {
        f99008 = (f99010 + 107) % 128;
        if (!TextUtils.isEmpty(str)) {
            int i3 = f99008 + 37;
            f99010 = i3 % 128;
            if (i3 % 2 == 0 ? !str.startsWith(m93244(TextUtils.getCapsMode("", 0, 0) + 1, (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 11), "j").intern()) : !str.startsWith(m93244(0 / TextUtils.getCapsMode("", 1, 1), (byte) (62 << (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "j").intern())) {
                StringBuilder sb = new StringBuilder();
                sb.append(m93244((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8, (byte) (85 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0002\u0001\u0006\u000f\u000b\u0003\u0004\u000e").intern());
                sb.append(str);
                str = sb.toString();
            }
            if (!str.endsWith(m93244(1 - TextUtils.getOffsetBefore("", 0), (byte) (52 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "X").intern())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(m93244(6 - TextUtils.lastIndexOf("", '0'), (byte) (ExpandableListView.getPackedPositionType(0L) + InterfaceC13347c3.d.b.f99516g), "\u0003\u0004\u000f\u0006\u000e\u0007\u0097").intern());
                str = sb2.toString();
            }
        }
        f99010 = (f99008 + 77) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static String m93250(String str, String str2, boolean z2) {
        if (z2) {
            f99008 = (f99010 + 47) % 128;
            str2 = m93249(str2);
        }
        List<String> listM93252 = m93252(str, str2, true);
        if (listM93252.size() <= 0) {
            return null;
        }
        f99008 = (f99010 + 97) % 128;
        String str3 = listM93252.get(0);
        int i3 = f99008 + 53;
        f99010 = i3 % 128;
        if (i3 % 2 == 0) {
            return str3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m93251(String str, String str2) {
        f99010 = (f99008 + 101) % 128;
        String strSubstring = str.substring(0, str.length() - str2.length());
        int i3 = f99008 + 95;
        f99010 = i3 % 128;
        if (i3 % 2 == 0) {
            return strSubstring;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static List<String> m93252(String str, String str2, boolean z2) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            int i3 = f99008 + 125;
            f99010 = i3 % 128;
            if (i3 % 2 != 0) {
                matcher.groupCount();
                throw null;
            }
            if (matcher.groupCount() == 0) {
                arrayList.add(matcher.group());
                if (z2) {
                    int i4 = f99010 + 29;
                    f99008 = i4 % 128;
                    if (i4 % 2 != 0) {
                        return arrayList;
                    }
                    throw null;
                }
            } else {
                for (int i5 = 1; i5 <= matcher.groupCount(); i5++) {
                    arrayList.add(matcher.group(i5));
                    if (z2) {
                        return arrayList;
                    }
                }
                f99010 = (f99008 + 3) % 128;
            }
        }
        return arrayList;
    }
}
