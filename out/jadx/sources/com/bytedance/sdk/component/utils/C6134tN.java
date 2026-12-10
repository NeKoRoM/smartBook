package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.mbridge.msdk.foundation.tools.SameMD5;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C6134tN {
    private static HashMap<String, ArrayList<String>> YFl = new HashMap<>();

    /* JADX INFO: renamed from: Sg */
    private static Signature[] m57513Sg(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e3) {
            YoT.m57490Sg(e3.toString());
            return null;
        }
    }

    public static String YFl(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListYFl = YFl(context, "SHA1");
        if (arrayListYFl != null && arrayListYFl.size() != 0) {
            for (int i3 = 0; i3 < arrayListYFl.size(); i3++) {
                sb.append(arrayListYFl.get(i3));
                if (i3 < arrayListYFl.size() - 1) {
                    sb.append(StringUtils.COMMA);
                }
            }
        }
        return sb.toString();
    }

    private static String YFl(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b3 : bArrDigest) {
                sb.append(Integer.toHexString((b3 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e3) {
            YoT.m57490Sg(e3.toString());
            return "error!";
        }
    }

    public static ArrayList<String> YFl(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (YFl.get(str) != null) {
                return YFl.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : m57513Sg(context, packageName)) {
                    String strYFl = "error!";
                    if (SameMD5.TAG.equals(str)) {
                        strYFl = YFl(signature, SameMD5.TAG);
                    } else if ("SHA1".equals(str)) {
                        strYFl = YFl(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strYFl = YFl(signature, "SHA256");
                    }
                    arrayList.add(strYFl);
                }
            } catch (Exception e3) {
                YoT.m57490Sg(e3.toString());
            }
            YFl.put(str, arrayList);
        }
        return arrayList;
    }
}
