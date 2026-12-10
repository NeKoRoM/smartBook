package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ij */
/* JADX INFO: loaded from: classes.dex */
public final class C13222ij {

    /* JADX INFO: renamed from: ﺙ */
    private static int f98572 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static long f98573;

    /* JADX INFO: renamed from: ﻛ */
    private static Map<String, Integer> f98574;

    /* JADX INFO: renamed from: ｋ */
    private static Map<String, Integer> f98575;

    /* JADX INFO: renamed from: ﾇ */
    private static Map<String, Object> f98576;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98577;

    static {
        m92911();
        f98576 = new HashMap();
        f98574 = new HashMap();
        f98575 = new HashMap();
        int i3 = f98572 + 33;
        f98577 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92909(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98573);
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

    /* JADX INFO: renamed from: ﻐ */
    public static void m92910(Context context, String str, JSONObject jSONObject, Object... objArr) {
        C13217ie.m92894(context).m92902(new Intent(str).putExtra(C13223ik.f98590, jSONObject.toString()));
        f98572 = (f98577 + 35) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static void m92911() {
        f98573 = -5083950951518166115L;
    }
}
