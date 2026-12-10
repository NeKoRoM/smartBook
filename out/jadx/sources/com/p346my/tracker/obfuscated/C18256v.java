package com.p346my.tracker.obfuscated;

import android.text.TextUtils;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C18256v {

    /* JADX INFO: renamed from: a */
    private final JSONObject f130291a;

    /* JADX INFO: renamed from: b */
    private final String f130292b;

    /* JADX INFO: renamed from: c */
    private final String f130293c;

    /* JADX INFO: renamed from: d */
    private final boolean f130294d;

    /* JADX INFO: renamed from: e */
    private final long f130295e;

    /* JADX INFO: renamed from: f */
    private JSONObject f130296f;

    /* JADX INFO: renamed from: g */
    private Long f130297g;

    C18256v(JSONObject jSONObject, String str, String str2, boolean z2, long j3) {
        this.f130292b = str;
        this.f130291a = jSONObject;
        this.f130293c = str2;
        this.f130294d = z2;
        this.f130295e = j3;
    }

    /* JADX INFO: renamed from: a */
    public static C18256v m119058a(String str, String str2, long j3) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
                return m119059a(jSONObject, str2, j3);
            }
            C18276z0.m119114a("RawPurchase: empty productId in data " + str);
            return null;
        } catch (Throwable th) {
            C18276z0.m119119b("RawPurchase error: creating object failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18256v m119059a(JSONObject jSONObject, String str, long j3) {
        return new C18256v(jSONObject, str, jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID), jSONObject.has("autoRenewing"), j3);
    }

    /* JADX INFO: renamed from: a */
    public C18256v m119060a(long j3) {
        this.f130297g = Long.valueOf(j3);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C18256v m119061a(JSONObject jSONObject) {
        this.f130296f = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m119062a() {
        return this.f130292b;
    }

    /* JADX INFO: renamed from: b */
    public Long m119063b() {
        return this.f130297g;
    }

    /* JADX INFO: renamed from: c */
    public String m119064c() {
        return this.f130293c;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m119065d() {
        return this.f130291a;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m119066e() {
        return this.f130296f;
    }

    /* JADX INFO: renamed from: f */
    public long m119067f() {
        return this.f130295e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m119068g() {
        return this.f130294d;
    }
}
