package com.yandex.metrica.impl.p356ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q8 */
/* JADX INFO: loaded from: classes12.dex */
class C20936q8 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f148495a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private String f148496b;

    C20936q8() {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m132796a() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.f148495a;
            if (str == null) {
                str = "";
            }
            return Base64.encodeToString(jSONObject.put("arg_ee", str).put("arg_hv", this.f148496b).toString().getBytes(), 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132797a(@Nullable String str) {
        this.f148495a = str;
    }

    /* JADX INFO: renamed from: b */
    public void m132798b(@Nullable String str) {
        this.f148496b = str;
    }
}
