package com.apm.insight.p034l;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.q */
/* JADX INFO: loaded from: classes9.dex */
public class C3982q {

    /* JADX INFO: renamed from: a */
    private static int f52266a;

    /* JADX INFO: renamed from: a */
    public static int m45049a(Object obj, int i3) {
        if (obj == null) {
            return i3;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt(String.valueOf(obj));
            } catch (Throwable unused) {
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static Float m45050a(Map<? super String, Float> map) {
        float fFloatValue = 0.0f;
        for (Float f3 : map.values()) {
            if (f3 != null) {
                fFloatValue += f3.floatValue();
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: a */
    public static Long m45051a(Map<? super String, Long> map, String str, Long l2) {
        if (str == null || map == null) {
            return -1L;
        }
        Long l3 = map.get(str);
        if (l3 != null) {
            l2 = Long.valueOf(l3.longValue() + l2.longValue());
        }
        map.put(str, l2);
        return l2;
    }

    /* JADX INFO: renamed from: a */
    public static void m45052a(JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45053a(int i3) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m45054b(int i3) {
        if (i3 == 0) {
            return 4;
        }
        if (i3 == 1) {
            return 8;
        }
        if (i3 == 2) {
            return 16;
        }
        if (i3 == 3) {
            return 32;
        }
        if (i3 != 4) {
            return i3 != 5 ? 0 : 128;
        }
        return 64;
    }
}
