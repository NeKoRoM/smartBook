package com.yandex.metrica.impl.p356ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m8 */
/* JADX INFO: loaded from: classes12.dex */
class C20828m8 {

    /* JADX INFO: renamed from: a */
    private static String[] f148209a = {"arg_ak", "arg_pn", "arg_pd", "arg_ps", "arg_rt"};

    C20828m8() {
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private C19898C4 m132613a(@NonNull JSONObject jSONObject) {
        try {
            for (String str : f148209a) {
                if (!jSONObject.has(str)) {
                    return null;
                }
            }
            int i3 = jSONObject.getInt("arg_pd");
            if (i3 == 0) {
                i3 = Integer.parseInt(jSONObject.getString("arg_pd"));
            }
            return new C19898C4(jSONObject.getString("arg_ak"), jSONObject.getString("arg_pn"), Integer.valueOf(i3), jSONObject.getString("arg_ps"), CounterConfiguration.EnumC19767b.m129865a(jSONObject.getString("arg_rt")));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C19898C4 m132614a(@NonNull String str) {
        try {
            return m132613a(new JSONObject(new String(Base64.decode(str, 0))).getJSONObject("arg_cd"));
        } catch (Exception unused) {
            return null;
        }
    }
}
