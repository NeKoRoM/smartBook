package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.View;
import com.json.InterfaceC13347c3;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cv */
/* JADX INFO: loaded from: classes4.dex */
public final class C13072cv extends C13078da {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97736 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97737 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static long f97738 = 209234259870455650L;

    /* JADX INFO: renamed from: ﻐ */
    public static char m92255(List<Object> list) {
        int i3 = f97737 + 85;
        f97736 = i3 % 128;
        char cIntValue = (char) ((Number) (i3 % 2 != 0 ? C13078da.m92277(list, 1, Number.class) : C13078da.m92277(list, 0, Number.class))).intValue();
        f97737 = (f97736 + 1) % 128;
        return cIntValue;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Class m92256(List<Object> list) {
        int i3 = f97736 + 71;
        f97737 = i3 % 128;
        return Array.newInstance((Class<?>) (i3 % 2 == 0 ? C13078da.m92277(list, 1, Class.class) : C13078da.m92277(list, 0, Class.class)), 0).getClass();
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92257(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97738);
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
    public static Object m92258(C13059ci c13059ci, List<Object> list) {
        List list2;
        Class cls = (Class) C13078da.m92277(list, 0, Class.class);
        List arrayList = new ArrayList();
        if (list.size() > 1) {
            arrayList = (List) C13078da.m92277(list, 1, List.class);
        }
        if (list.size() > 2) {
            f97736 = (f97737 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
            list2 = (List) C13078da.m92277(list, 2, List.class);
        } else {
            list2 = null;
        }
        try {
            if (list2 != null) {
                Class[] clsArr = new Class[list2.size()];
                list2.toArray(clsArr);
                return C13266ka.m93236(cls, arrayList, clsArr);
            }
            Object objM93226 = C13266ka.m93226(cls, (List<Object>) arrayList);
            int i3 = f97737 + 29;
            f97736 = i3 % 128;
            if (i3 % 2 == 0) {
                return objM93226;
            }
            throw null;
        } catch (Exception e3) {
            String strM92143 = c13059ci.m92054().m92143();
            StringBuilder sb = new StringBuilder();
            sb.append(m92257("霧\ud8b5࡚秢ꦄ\u197b䫟몓\uea2f寎譤\ufb1cⲰ鱤채㶧浗\udee0໘", View.resolveSize(0, 0) + 20389).intern());
            sb.append(cls.getName());
            String string = "";
            sb.append(m92257("靂椺歕涛澶憩戙摙晽碶窔", TextUtils.getCapsMode("", 0, 0) + 65071).intern());
            sb.append(arrayList);
            if (list2 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m92257("靂韜隲閛鐾鍚鈴鄚釩郆龱麄鴶", TextUtils.getOffsetAfter("", 0) + 223).intern());
                sb2.append(list2);
                string = sb2.toString();
            }
            sb.append(string);
            C13066cp.m92184(strM92143, sb.toString(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static boolean m92259(List<Object> list) {
        f97736 = (f97737 + 97) % 128;
        if (C13266ka.m93223(C13078da.m92277(list, 0, Object.class), (String) C13078da.m92277(list, 1, String.class), (List) C13078da.m92277(list, 2, List.class)) != null) {
            f97736 = (f97737 + 73) % 128;
            return true;
        }
        f97736 = (f97737 + 49) % 128;
        return false;
    }
}
