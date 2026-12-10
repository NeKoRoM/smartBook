package com.p346my.tracker.obfuscated;

import android.text.TextUtils;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.d */
/* JADX INFO: loaded from: classes6.dex */
public class C18166d {

    /* JADX INFO: renamed from: a */
    private final JSONObject f129784a;

    /* JADX INFO: renamed from: b */
    private final String f129785b;

    /* JADX INFO: renamed from: c */
    private final String f129786c;

    /* JADX INFO: renamed from: d */
    private final String f129787d;

    /* JADX INFO: renamed from: e */
    private final int f129788e;

    /* JADX INFO: renamed from: f */
    private final boolean f129789f;

    /* JADX INFO: renamed from: g */
    private final long f129790g;

    /* JADX INFO: renamed from: h */
    private JSONObject f129791h;

    /* JADX INFO: renamed from: i */
    private Long f129792i;

    C18166d(JSONObject jSONObject, String str, String str2, String str3, int i3, boolean z2, long j3) {
        this.f129785b = str;
        this.f129784a = jSONObject;
        this.f129786c = str2;
        this.f129787d = str3;
        this.f129788e = i3;
        this.f129789f = z2;
        this.f129790g = j3;
    }

    /* JADX INFO: renamed from: a */
    public static C18166d m118534a(String str, String str2, String str3, int i3, long j3) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            if (!TextUtils.isEmpty(strOptString)) {
                return new C18166d(jSONObject, str2, str3, strOptString, i3, jSONObject.has("priceType") && jSONObject.getInt("priceType") == 2, j3);
            }
            C18276z0.m119114a("RawPurchase: empty productId in data " + str);
            return null;
        } catch (Throwable th) {
            C18276z0.m119119b("RawPurchase error: creating object failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public C18166d m118535a(long j3) {
        this.f129792i = Long.valueOf(j3);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C18166d m118536a(JSONObject jSONObject) {
        this.f129791h = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m118537a() {
        return this.f129785b;
    }

    /* JADX INFO: renamed from: b */
    public Long m118538b() {
        return this.f129792i;
    }

    /* JADX INFO: renamed from: c */
    public String m118539c() {
        return this.f129787d;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m118540d() {
        return this.f129791h;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m118541e() {
        return this.f129784a;
    }

    /* JADX INFO: renamed from: f */
    public String m118542f() {
        return this.f129786c;
    }

    /* JADX INFO: renamed from: g */
    public int m118543g() {
        return this.f129788e;
    }

    /* JADX INFO: renamed from: h */
    public long m118544h() {
        return this.f129790g;
    }
}
