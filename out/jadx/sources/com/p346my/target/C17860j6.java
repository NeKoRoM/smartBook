package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.j6 */
/* JADX INFO: loaded from: classes14.dex */
public class C17860j6 {

    /* JADX INFO: renamed from: a */
    public final C18018s f128327a;

    /* JADX INFO: renamed from: b */
    public final C17853j f128328b;

    /* JADX INFO: renamed from: c */
    public final Context f128329c;

    /* JADX INFO: renamed from: d */
    public final C17695a1 f128330d;

    /* JADX INFO: renamed from: e */
    public String f128331e;

    /* JADX INFO: renamed from: f */
    public boolean f128332f = true;

    public C17860j6(C18018s c18018s, C17853j c17853j, Context context) {
        this.f128327a = c18018s;
        this.f128328b = c17853j;
        this.f128329c = context;
        this.f128330d = C17695a1.m116396a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17860j6 m117071a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17860j6(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public C17877k6 m117072a(JSONObject jSONObject, C17843i6 c17843i6) {
        String str;
        C17877k6 c17877k6NewCard = C17877k6.newCard(c17843i6);
        this.f128330d.m116401a(jSONObject, c17877k6NewCard);
        String strOptString = jSONObject.optString("discount");
        if (TextUtils.isEmpty(strOptString)) {
            AbstractC17864ja.m117087a("NativeAdBannerParser: no discount value or the value is empty.");
        } else {
            c17877k6NewCard.setDiscount(strOptString);
        }
        if (TextUtils.isEmpty(c17877k6NewCard.getTrackingLink())) {
            str = "no tracking link in nativeAdCard";
        } else {
            if (c17877k6NewCard.getImage() != null) {
                c17877k6NewCard.setId(jSONObject.optString("cardID", c17877k6NewCard.getId()));
                return c17877k6NewCard;
            }
            str = "no image in nativeAdCard";
        }
        m117073a("Required field", str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m117073a(String str, String str2) {
        if (this.f128332f) {
            String str3 = this.f128327a.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f128328b.getSlotId()).m116496c(this.f128331e);
            if (str3 == null) {
                str3 = this.f128327a.f129083b;
            }
            c17721b5M116496c.m116494b(str3).m116495b(this.f128329c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117074a(JSONObject jSONObject, C17843i6 c17843i6, C17921n c17921n) {
        C17877k6 c17877k6M117072a;
        this.f128330d.m116401a(jSONObject, c17843i6);
        this.f128332f = c17843i6.isLogErrors();
        this.f128331e = c17843i6.getId();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && C17881ka.m117179d()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && (c17877k6M117072a = m117072a(jSONObjectOptJSONObject, c17843i6)) != null) {
                    c17843i6.addNativeAdCard(c17877k6M117072a);
                }
            }
            return;
        }
        if (jSONObject.has("content")) {
            c17843i6.setCtcText(jSONObject.optString("ctcText", c17843i6.getCtcText()));
            String strOptString = jSONObject.optString("ctcIconLink");
            if (!TextUtils.isEmpty(strOptString)) {
                c17843i6.setCtcIcon(ImageData.newImageData(strOptString));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject2 != null) {
                c17843i6.setContent(m117075b(jSONObjectOptJSONObject2, c17843i6, c17921n));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject3 != null) {
            C17757d5 c17757d5NewVideoBanner = C17757d5.newVideoBanner();
            c17757d5NewVideoBanner.setId(c17843i6.getId());
            c17757d5NewVideoBanner.setLogErrors(c17843i6.isLogErrors());
            if (C17753d1.m116646a(this.f128327a, this.f128328b, this.f128329c).m116647a(jSONObjectOptJSONObject3, c17757d5NewVideoBanner)) {
                C17762da statHolder = c17757d5NewVideoBanner.getStatHolder();
                if (!statHolder.m116693b()) {
                    statHolder.m116691b(c17843i6.getStatHolder(), c17757d5NewVideoBanner.getDuration());
                }
                c17843i6.setVideoBanner(c17757d5NewVideoBanner);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C17911m6 m117075b(JSONObject jSONObject, C17843i6 c17843i6, C17921n c17921n) {
        String strOptString = jSONObject.optString("type");
        if (!"html".equals(strOptString)) {
            AbstractC17864ja.m117087a("NativeAdBannerParser: NativeAdContent banner has type " + strOptString);
            return null;
        }
        String strM116398a = C17695a1.m116398a(jSONObject, c17921n);
        if (TextUtils.isEmpty(strM116398a)) {
            m117073a("Required field", "NativeAdContent has no source field");
            return null;
        }
        C17911m6 c17911m6NewContent = C17911m6.newContent(c17843i6, strM116398a);
        this.f128330d.m116401a(jSONObject, c17911m6NewContent);
        return c17911m6NewContent;
    }
}
