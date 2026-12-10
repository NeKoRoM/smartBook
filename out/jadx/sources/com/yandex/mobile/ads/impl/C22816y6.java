package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22816y6 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m143097a(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            int length = Uri.encode(str).length();
            if (length <= 1024) {
                return str;
            }
            int i3 = tg1.f158773b;
            tg1.m141079a("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. Current size is %s bytes", 1024, Integer.valueOf(length));
            return null;
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static HashMap m143098a(@Nullable Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        HashMap map2 = new HashMap();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append(C14170v8.i.f104244c);
            sb.append(Uri.encode(str));
            sb.append(C14170v8.i.f104242b);
            sb.append(Uri.encode(str2));
            if (sb.length() > 61440) {
                int i3 = tg1.f158773b;
                tg1.m141079a("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. First %s bytes of the parameter will be used", 61440, 61440);
                return map2;
            }
            map2.put(str, str2);
        }
        return map2;
    }
}
