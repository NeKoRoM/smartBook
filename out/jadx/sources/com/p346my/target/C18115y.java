package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.y */
/* JADX INFO: loaded from: classes2.dex */
public class C18115y {

    /* JADX INFO: renamed from: a */
    public final C18018s f129555a;

    /* JADX INFO: renamed from: b */
    public final C17853j f129556b;

    /* JADX INFO: renamed from: c */
    public final Context f129557c;

    /* JADX INFO: renamed from: d */
    public final C17813ga f129558d;

    public C18115y(C18018s c18018s, C17853j c17853j, Context context) {
        this.f129555a = c18018s;
        this.f129556b = c17853j;
        this.f129557c = context;
        this.f129558d = C17813ga.m116866a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C18115y m118261a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C18115y(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public final C17976p7 m118262a(C17976p7 c17976p7, JSONObject jSONObject) {
        return jSONObject == null ? c17976p7 : C17993q7.m117679a(this.f129556b, this.f129555a.f129083b, true, this.f129557c).m117680a(c17976p7, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public C18018s m118263a(JSONObject jSONObject, C17921n c17921n) {
        JSONObject jSONObjectOptJSONObject;
        C17743ca c17743caMo116452a;
        int iM117797B = this.f129555a.m117797B();
        Boolean boolValueOf = null;
        if (iM117797B >= 5) {
            c17921n.m117358a(C17904m.f128498i);
            AbstractC17864ja.m117087a("AdditionalDataParser: Got additional data, but max redirects limit exceeded");
            return null;
        }
        int iOptInt = jSONObject.optInt("id", this.f129555a.m117858s());
        String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            c17921n.m117358a(C17904m.f128503n);
            m118264a("Required field", "No url in additionalData Id = " + iOptInt);
            return null;
        }
        C18018s c18018sM117795b = C18018s.m117795b(strOptString);
        c18018sM117795b.m117834e(iM117797B + 1);
        c18018sM117795b.m117824c(iOptInt);
        c18018sM117795b.m117821b(jSONObject.optBoolean("doAfter", c18018sM117795b.m117801F()));
        c18018sM117795b.m117817b(jSONObject.optInt("doOnEmptyResponseFromId", c18018sM117795b.m117857r()));
        c18018sM117795b.m117828c(jSONObject.optBoolean("isMidrollPoint", c18018sM117795b.m117803H()));
        float fM117833e = this.f129555a.m117833e();
        if (fM117833e < 0.0f) {
            fM117833e = (float) jSONObject.optDouble("allowCloseDelay", c18018sM117795b.m117833e());
        }
        c18018sM117795b.m117806a(fM117833e);
        Boolean boolM117829d = this.f129555a.m117829d();
        if (boolM117829d == null) {
            boolM117829d = jSONObject.has("allowClose") ? Boolean.valueOf(jSONObject.optBoolean("allowClose")) : null;
        }
        c18018sM117795b.m117819b(boolM117829d);
        Boolean boolM117837f = this.f129555a.m117837f();
        if (boolM117837f == null) {
            boolM117837f = jSONObject.has("hasPause") ? Boolean.valueOf(jSONObject.optBoolean("hasPause")) : null;
        }
        c18018sM117795b.m117825c(boolM117837f);
        Boolean boolM117842h = this.f129555a.m117842h();
        if (boolM117842h == null) {
            boolM117842h = jSONObject.has("allowSeek") ? Boolean.valueOf(jSONObject.optBoolean("allowSeek")) : null;
        }
        c18018sM117795b.m117835e(boolM117842h);
        Boolean boolM117844i = this.f129555a.m117844i();
        if (boolM117844i == null) {
            boolM117844i = jSONObject.has("allowSkip") ? Boolean.valueOf(jSONObject.optBoolean("allowSkip")) : null;
        }
        c18018sM117795b.m117839f(boolM117844i);
        Boolean boolM117846j = this.f129555a.m117846j();
        if (boolM117846j == null) {
            boolM117846j = jSONObject.has("allowTrackChange") ? Boolean.valueOf(jSONObject.optBoolean("allowTrackChange")) : null;
        }
        c18018sM117795b.m117841g(boolM117846j);
        Boolean boolM117863x = this.f129555a.m117863x();
        if (boolM117863x == null) {
            boolM117863x = jSONObject.has("openInBrowser") ? Boolean.valueOf(jSONObject.optBoolean("openInBrowser")) : null;
        }
        c18018sM117795b.m117851l(boolM117863x);
        Boolean boolM117856q = this.f129555a.m117856q();
        if (boolM117856q == null) {
            boolM117856q = jSONObject.has("directLink") ? Boolean.valueOf(jSONObject.optBoolean("directLink")) : null;
        }
        c18018sM117795b.m117847j(boolM117856q);
        Boolean boolM117840g = this.f129555a.m117840g();
        if (boolM117840g == null) {
            boolM117840g = jSONObject.has("allowReplay") ? Boolean.valueOf(jSONObject.optBoolean("allowReplay")) : null;
        }
        c18018sM117795b.m117831d(boolM117840g);
        Boolean boolM117822c = this.f129555a.m117822c();
        if (boolM117822c == null) {
            boolM117822c = jSONObject.has("allowBackButton") ? Boolean.valueOf(jSONObject.optBoolean("allowBackButton")) : null;
        }
        c18018sM117795b.m117812a(boolM117822c);
        Boolean boolM117848k = this.f129555a.m117848k();
        if (boolM117848k == null) {
            boolM117848k = jSONObject.has("automute") ? Boolean.valueOf(jSONObject.optBoolean("automute")) : null;
        }
        c18018sM117795b.m117843h(boolM117848k);
        Boolean boolM117850l = this.f129555a.m117850l();
        if (boolM117850l == null) {
            boolM117850l = jSONObject.has("autoplay") ? Boolean.valueOf(jSONObject.optBoolean("autoplay")) : null;
        }
        c18018sM117795b.m117845i(boolM117850l);
        int iM117798C = this.f129555a.m117798C();
        if (iM117798C < 0) {
            iM117798C = jSONObject.optInt(TtmlNode.TAG_STYLE, c18018sM117795b.m117798C());
        }
        c18018sM117795b.m117838f(iM117798C);
        int iM117853n = this.f129555a.m117853n();
        if (iM117853n < 0) {
            iM117853n = jSONObject.optInt("clickArea", c18018sM117795b.m117853n());
        }
        c18018sM117795b.m117807a(iM117853n);
        Boolean boolM117802G = this.f129555a.m117802G();
        if (boolM117802G != null) {
            boolValueOf = boolM117802G;
        } else if (jSONObject.has("logErrors")) {
            boolValueOf = Boolean.valueOf(jSONObject.optBoolean("logErrors"));
        }
        c18018sM117795b.m117849k(boolValueOf);
        float fM117864y = this.f129555a.m117864y();
        if (fM117864y < 0.0f && jSONObject.has("point")) {
            fM117864y = (float) jSONObject.optDouble("point");
            if (fM117864y < 0.0f) {
                m118264a("Bad value", "Wrong value -1.0 for point in additionalData object");
                fM117864y = -1.0f;
            }
        }
        c18018sM117795b.m117816b(fM117864y);
        float fM117865z = this.f129555a.m117865z();
        if (fM117865z < 0.0f && jSONObject.has("pointP")) {
            fM117865z = (float) jSONObject.optDouble("pointP");
            if (fM117865z < 0.0f || fM117865z > 100.0f) {
                m118264a("Bad value", "Wrong value " + fM117865z + " for pointP in additionalData object");
                fM117865z = -1.0f;
            }
        }
        c18018sM117795b.m117823c(fM117865z);
        c18018sM117795b.m117813a(this.f129555a.m117859t());
        c18018sM117795b.m117810a(m118262a(this.f129555a.m117861v(), jSONObject.optJSONObject("omdata")));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("serviceStatistics");
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject2 != null && (c17743caMo116452a = this.f129558d.mo116452a(jSONObjectOptJSONObject2, -1.0f)) != null) {
                    c18018sM117795b.m117809a(c17743caMo116452a);
                }
            }
        }
        this.f129558d.m116870a(c18018sM117795b.m117852m(), jSONObject, String.valueOf(c18018sM117795b.m117858s()), -1.0f);
        C17732c c17732cM117804a = this.f129555a.m117804a();
        if (c17732cM117804a == null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("adChoices")) != null) {
            c17732cM117804a = C17819h.m116881a().m116883a(jSONObjectOptJSONObject, null, c18018sM117795b.f129082a, this.f129556b.getSlotId(), boolValueOf != null ? boolValueOf.booleanValue() : true, this.f129557c);
        }
        c18018sM117795b.m117808a(c17732cM117804a);
        String strM117815b = this.f129555a.m117815b();
        if (strM117815b == null && jSONObject.has("advertisingLabel")) {
            strM117815b = jSONObject.optString("advertisingLabel");
        }
        c18018sM117795b.m117826c(strM117815b);
        return c18018sM117795b;
    }

    /* JADX INFO: renamed from: a */
    public final void m118264a(String str, String str2) {
        String str3 = this.f129555a.f129082a;
        C17721b5 c17721b5M116491a = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f129556b.getSlotId());
        if (str3 == null) {
            str3 = this.f129555a.f129083b;
        }
        c17721b5M116491a.m116494b(str3).m116495b(this.f129557c);
    }
}
