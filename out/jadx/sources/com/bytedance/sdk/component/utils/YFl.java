package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class YFl {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.YFl$YFl, reason: collision with other inner class name */
    static class C28286YFl {
        static final Random YFl = YFl.m57485tN();
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57482Sg() {
        String strYFl = YFl(8);
        if (strYFl == null || strYFl.length() != 16) {
            return null;
        }
        return strYFl;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57483Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strYFl = YFl();
        String strYFl2 = YFl(strYFl, 32);
        String strM57482Sg = m57482Sg();
        return 3 + strYFl + strM57482Sg + ((strYFl2 == null || strM57482Sg == null) ? null : com.bytedance.sdk.component.AlY.YFl.YFl(str, strM57482Sg, strYFl2));
    }

    public static String YFl() {
        String strYFl = YFl(16);
        if (strYFl == null || strYFl.length() != 32) {
            return null;
        }
        return strYFl;
    }

    public static String YFl(int i3) {
        try {
            byte[] bArr = new byte[i3];
            C28286YFl.YFl.nextBytes(bArr);
            return C6136wN.YFl(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String YFl(String str, int i3) {
        if (str == null || str.length() != i3) {
            return null;
        }
        int i4 = i3 / 2;
        return str.substring(i4, i3) + str.substring(0, i4);
    }

    public static JSONObject YFl(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strM57483Sg = m57483Sg(str);
                if (TextUtils.isEmpty(strM57483Sg)) {
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
                    jSONObject.put("cypher", 0);
                } else {
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, strM57483Sg);
                    jSONObject.put("cypher", 3);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static JSONObject YFl(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : YFl(jSONObject.toString());
    }

    /* JADX INFO: renamed from: tN */
    public static String m57484tN(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strYFl = YFl(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strYFl == null) ? str : com.bytedance.sdk.component.AlY.YFl.m56718Sg(str.substring(49), strSubstring, strYFl);
    }

    /* JADX INFO: renamed from: tN */
    public static Random m57485tN() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }
}
