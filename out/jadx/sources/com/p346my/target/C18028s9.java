package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.s9 */
/* JADX INFO: loaded from: classes2.dex */
public class C18028s9 {

    /* JADX INFO: renamed from: a */
    public final C18018s f129137a;

    /* JADX INFO: renamed from: b */
    public final C17853j f129138b;

    /* JADX INFO: renamed from: c */
    public final Context f129139c;

    /* JADX INFO: renamed from: d */
    public final C17695a1 f129140d;

    /* JADX INFO: renamed from: e */
    public boolean f129141e = true;

    public C18028s9(C18018s c18018s, C17853j c17853j, Context context) {
        this.f129137a = c18018s;
        this.f129138b = c17853j;
        this.f129139c = context;
        this.f129140d = C17695a1.m116396a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C18028s9 m117933a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C18028s9(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m117934a(String str, String str2, String str3) {
        if (this.f129141e) {
            String str4 = this.f129137a.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f129138b.getSlotId()).m116496c(str3);
            if (str4 == null) {
                str4 = this.f129137a.f129083b;
            }
            c17721b5M116496c.m116494b(str4).m116495b(this.f129139c);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m117935a(JSONObject jSONObject, C18011r9 c18011r9, String str, C17921n c17921n) {
        this.f129140d.m116401a(jSONObject, c18011r9);
        this.f129141e = c18011r9.isLogErrors();
        if (!"html".equals(c18011r9.getType())) {
            AbstractC17864ja.m117087a("StandardAdBannerParser: Standard banner with unsupported type " + c18011r9.getType());
            return false;
        }
        if (jSONObject.has("timeout")) {
            int iOptInt = jSONObject.optInt("timeout");
            if (iOptInt >= 5) {
                c18011r9.setTimeout(iOptInt);
            } else {
                m117934a("Required field", "Wrong banner timeout: " + iOptInt, c18011r9.getId());
            }
        }
        String strM116398a = C17695a1.m116398a(jSONObject, c17921n);
        if (TextUtils.isEmpty(strM116398a)) {
            c17921n.m117358a(C17904m.f128506q);
            m117934a("Required field", "Banner has no source field", c18011r9.getId());
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            c18011r9.setMraidJs(str);
            String strM116397a = C17695a1.m116397a(str, strM116398a);
            if (strM116397a != null) {
                c18011r9.setSource(strM116397a);
                c18011r9.setType(CampaignEx.JSON_KEY_MRAID);
                strM116398a = strM116397a;
            }
        }
        if (c18011r9.getOmData() != null) {
            strM116398a = C18009r7.m117751a(strM116398a);
        }
        c18011r9.setSource(strM116398a);
        return true;
    }
}
