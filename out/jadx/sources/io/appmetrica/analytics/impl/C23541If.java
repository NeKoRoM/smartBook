package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.If */
/* JADX INFO: loaded from: classes12.dex */
public final class C23541If {
    /* JADX INFO: renamed from: a */
    public static C23509H7 m144257a(String str) {
        HashMap map;
        String strDecode = Uri.decode((String) m144258b(str).get("appmetrica_deep_link"));
        if (TextUtils.isEmpty(strDecode)) {
            map = null;
        } else {
            HashMap mapM144258b = m144258b(strDecode);
            map = new HashMap(mapM144258b.size());
            for (Map.Entry entry : mapM144258b.entrySet()) {
                map.put(Uri.decode((String) entry.getKey()), Uri.decode((String) entry.getValue()));
            }
        }
        return new C23509H7(strDecode, map, str);
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m144258b(String str) {
        HashMap map = new HashMap();
        if (str != null) {
            int iLastIndexOf = str.lastIndexOf(63);
            if (iLastIndexOf >= 0) {
                str = str.substring(iLastIndexOf + 1);
            }
            if (str.contains(C14170v8.i.f104242b)) {
                for (String str2 : str.split(C14170v8.i.f104244c)) {
                    int iIndexOf = str2.indexOf(C14170v8.i.f104242b);
                    if (iIndexOf >= 0) {
                        map.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                    } else {
                        map.put(str2, "");
                    }
                }
            }
        }
        return map;
    }
}
