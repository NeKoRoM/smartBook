package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.b1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC17717b1 {

    /* JADX INFO: renamed from: a */
    public final C18018s f127872a;

    /* JADX INFO: renamed from: b */
    public final C17853j f127873b;

    /* JADX INFO: renamed from: c */
    public final Context f127874c;

    /* JADX INFO: renamed from: d */
    public final C17695a1 f127875d;

    /* JADX INFO: renamed from: e */
    public boolean f127876e = true;

    public AbstractC17717b1(C18018s c18018s, C17853j c17853j, int i3, Context context) {
        this.f127872a = c18018s;
        this.f127873b = c17853j;
        this.f127874c = context;
        C17695a1 c17695a1M116396a = C17695a1.m116396a(c18018s, c17853j, context);
        this.f127875d = c17695a1M116396a;
        c17695a1M116396a.m116402b(i3);
    }

    /* JADX INFO: renamed from: a */
    public C17770e1 m116478a(JSONObject jSONObject, String str) {
        C17770e1 c17770e1NewBanner = C17770e1.newBanner();
        this.f127875d.m116401a(jSONObject, c17770e1NewBanner);
        if (c17770e1NewBanner.getWidth() == 0 || c17770e1NewBanner.getHeight() == 0) {
            m116479a("Required field", "Unable to add companion banner with width " + c17770e1NewBanner.getWidth() + " and height " + c17770e1NewBanner.getHeight(), str);
            return null;
        }
        c17770e1NewBanner.setAssetWidth(jSONObject.optInt("assetWidth"));
        c17770e1NewBanner.setAssetHeight(jSONObject.optInt("assetHeight"));
        c17770e1NewBanner.setExpandedWidth(jSONObject.optInt("expandedWidth"));
        c17770e1NewBanner.setExpandedHeight(jSONObject.optInt("expandedHeight"));
        c17770e1NewBanner.setStaticResource(jSONObject.optString("staticResource"));
        c17770e1NewBanner.setIframeResource(jSONObject.optString("iframeResource"));
        c17770e1NewBanner.setHtmlResource(jSONObject.optString("htmlResource"));
        c17770e1NewBanner.setApiFramework(jSONObject.optString("apiFramework"));
        c17770e1NewBanner.setAdSlotID(jSONObject.optString("adSlotID"));
        String strOptString = jSONObject.optString("required");
        if (!TextUtils.isEmpty(strOptString)) {
            if ("all".equals(strOptString) || "any".equals(strOptString) || "none".equals(strOptString)) {
                c17770e1NewBanner.setRequired(strOptString);
            } else {
                m116479a("Bad value", "Wrong companion required attribute:" + strOptString, str);
            }
        }
        return c17770e1NewBanner;
    }

    /* JADX INFO: renamed from: a */
    public void m116479a(String str, String str2, String str3) {
        if (this.f127876e) {
            String str4 = this.f127872a.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f127873b.getSlotId()).m116496c(str3);
            if (str4 == null) {
                str4 = this.f127872a.f129083b;
            }
            c17721b5M116496c.m116494b(str4).m116495b(this.f127874c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116480a(JSONObject jSONObject, AbstractC17786f0 abstractC17786f0) {
        m116481b(jSONObject, abstractC17786f0);
        Boolean boolM117829d = this.f127872a.m117829d();
        abstractC17786f0.setAllowClose(boolM117829d != null ? boolM117829d.booleanValue() : jSONObject.optBoolean("allowClose", abstractC17786f0.isAllowClose()));
        Boolean boolM117837f = this.f127872a.m117837f();
        abstractC17786f0.setAllowPause(boolM117837f != null ? boolM117837f.booleanValue() : jSONObject.optBoolean("hasPause", abstractC17786f0.isAllowPause()));
        Boolean boolM117840g = this.f127872a.m117840g();
        abstractC17786f0.setAllowReplay(boolM117840g != null ? boolM117840g.booleanValue() : jSONObject.optBoolean("allowReplay", abstractC17786f0.isAllowReplay()));
        float fM117833e = this.f127872a.m117833e();
        if (fM117833e < 0.0f) {
            fM117833e = (float) jSONObject.optDouble("allowCloseDelay", abstractC17786f0.getAllowCloseDelay());
        }
        abstractC17786f0.setAllowCloseDelay(fM117833e);
    }

    /* JADX INFO: renamed from: b */
    public void m116481b(JSONObject jSONObject, AbstractC17786f0 abstractC17786f0) {
        float fM117864y = this.f127872a.m117864y();
        if (fM117864y < 0.0f && jSONObject.has("point")) {
            fM117864y = (float) jSONObject.optDouble("point");
            if (fM117864y < 0.0f) {
                m116479a("Bad value", "Wrong value " + fM117864y + " for point", abstractC17786f0.getId());
            }
        }
        float fM117865z = this.f127872a.m117865z();
        if (fM117865z < 0.0f && jSONObject.has("pointP")) {
            fM117865z = (float) jSONObject.optDouble("pointP");
            if (fM117865z < 0.0f) {
                m116479a("Bad value", "Wrong value " + fM117865z + " for pointP", abstractC17786f0.getId());
            }
        }
        if (fM117864y < 0.0f && fM117865z < 0.0f) {
            fM117864y = -1.0f;
            fM117865z = -1.0f;
        }
        abstractC17786f0.setPoint(fM117864y);
        abstractC17786f0.setPointP(fM117865z);
    }

    /* JADX INFO: renamed from: c */
    public void m116482c(JSONObject jSONObject, AbstractC17786f0 abstractC17786f0) {
        C17770e1 c17770e1M116478a;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("companionAds");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null && (c17770e1M116478a = m116478a(jSONObjectOptJSONObject, abstractC17786f0.getId())) != null) {
                abstractC17786f0.addCompanion(c17770e1M116478a);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m116483d(JSONObject jSONObject, AbstractC17786f0 abstractC17786f0) {
        this.f127875d.m116401a(jSONObject, abstractC17786f0);
        this.f127876e = abstractC17786f0.isLogErrors();
        if (!"statistics".equals(abstractC17786f0.getType())) {
            return false;
        }
        m116481b(jSONObject, abstractC17786f0);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public C17863j9 m116484e(JSONObject jSONObject, AbstractC17786f0 abstractC17786f0) {
        int iOptInt;
        String strOptString = jSONObject.optString("src");
        if (TextUtils.isEmpty(strOptString)) {
            AbstractC17864ja.m117087a("CommonVideoParser: encoded shoppable source is empty or null");
            return null;
        }
        try {
            String str = new String(Base64.decode(strOptString, 0));
            int i3 = 2;
            if (jSONObject.has("interactionTimeout")) {
                iOptInt = jSONObject.optInt("interactionTimeout");
            } else {
                m116479a("Bad value", "Shoppable banner hasn't interactionTimeout", abstractC17786f0.getId());
                iOptInt = 2;
            }
            if (iOptInt < 0) {
                m116479a("Bad value", "Shoppable banner has invalid interactionTimeout", abstractC17786f0.getId());
            } else {
                i3 = iOptInt;
            }
            C17863j9 c17863j9NewBanner = C17863j9.newBanner(str, (long) (Math.min(i3, abstractC17786f0.getDuration()) * 1000.0f));
            this.f127875d.m116401a(jSONObject, c17863j9NewBanner);
            return c17863j9NewBanner;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("CommonVideoParser: shoppable source parsing is ended with exception - " + th);
            m116479a("Bad value", "Shoppable banner has invalid or empty source", abstractC17786f0.getId());
            return null;
        }
    }
}
