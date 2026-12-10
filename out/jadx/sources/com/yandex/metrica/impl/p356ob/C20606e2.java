package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e2 */
/* JADX INFO: loaded from: classes9.dex */
public class C20606e2 {
    @NonNull
    /* JADX INFO: renamed from: b */
    private Map<String, String> m131993b(@Nullable String str) {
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

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21117x0 m131994a(@Nullable String str) {
        HashMap map;
        String strDecode = Uri.decode((String) ((HashMap) m131993b(str)).get("appmetrica_deep_link"));
        if (TextUtils.isEmpty(strDecode)) {
            map = null;
        } else {
            HashMap map2 = (HashMap) m131993b(strDecode);
            map = new HashMap(map2.size());
            for (Map.Entry entry : map2.entrySet()) {
                map.put(Uri.decode((String) entry.getKey()), Uri.decode((String) entry.getValue()));
            }
        }
        return new C21117x0(strDecode, map, str);
    }
}
