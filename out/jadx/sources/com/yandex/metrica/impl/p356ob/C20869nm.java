package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm */
/* JADX INFO: loaded from: classes10.dex */
public class C20869nm extends C20414Wl {

    /* JADX INFO: renamed from: h */
    @Nullable
    public volatile String f148287h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public volatile String f148288i;

    C20869nm(@NonNull String str, @NonNull String str2, @Nullable C20414Wl.b bVar, int i3, boolean z2) {
        super(str, str2, null, i3, z2, C20414Wl.c.VIEW, C20414Wl.a.WEBVIEW);
        this.f148287h = null;
        this.f148288i = null;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    @Nullable
    /* JADX INFO: renamed from: a */
    JSONArray mo130223a(@NonNull C20115Kl c20115Kl) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", "HTML");
            if (c20115Kl.f145559j) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("u", C20345U2.m131406a(this.f148287h, c20115Kl.f145564o));
                jSONObject2.putOpt("ou", C20345U2.m131406a(this.f148288i, c20115Kl.f145564o));
                if (jSONObject2.length() > 0) {
                    jSONObject.put("i", jSONObject2);
                }
            }
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    /* JADX INFO: renamed from: a */
    boolean mo130224a() {
        return true;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20414Wl
    public String toString() {
        return "WebViewElement{url='" + this.f148287h + "', originalUrl='" + this.f148288i + "', mClassName='" + this.f146665a + "', mId='" + this.f146666b + "', mParseFilterReason=" + this.f146667c + ", mDepth=" + this.f146668d + ", mListItem=" + this.f146669e + ", mViewType=" + this.f146670f + ", mClassType=" + this.f146671g + "} ";
    }
}
