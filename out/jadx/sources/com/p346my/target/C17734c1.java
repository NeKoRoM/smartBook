package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C17734c1 extends AbstractC17717b1 {
    public C17734c1(C18018s c18018s, C17853j c17853j, Context context) {
        super(c18018s, c17853j, 1, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17734c1 m116554a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17734c1(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public C17908m3 m116555a(JSONObject jSONObject) {
        String strM116426a = AbstractC17699a5.m116426a(jSONObject, "text");
        if (TextUtils.isEmpty(strM116426a)) {
            return null;
        }
        return new C17908m3(strM116426a);
    }

    /* JADX INFO: renamed from: a */
    public List m116556a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        if (length <= 0) {
            AbstractC17864ja.m117087a("CommonVideoMotionParser: videoMotionItems size 0");
            return null;
        }
        for (int i3 = 0; i3 < length; i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                String strM116426a = AbstractC17699a5.m116426a(jSONObject, "id");
                if (!TextUtils.isEmpty(strM116426a)) {
                    String strM116426a2 = AbstractC17699a5.m116426a(jSONObject, "currency");
                    if (!TextUtils.isEmpty(strM116426a2)) {
                        String strM116426a3 = AbstractC17699a5.m116426a(jSONObject, "image");
                        if (!TextUtils.isEmpty(strM116426a3)) {
                            String strM116426a4 = AbstractC17699a5.m116426a(jSONObject, "text");
                            if (!TextUtils.isEmpty(strM116426a4)) {
                                String strM116426a5 = AbstractC17699a5.m116426a(jSONObject, "ctaText");
                                if (!TextUtils.isEmpty(strM116426a5) && jSONObject.has("statistics")) {
                                    C17813ga c17813ga = new C17813ga(this.f127872a, this.f127873b, this.f127874c);
                                    C17762da c17762daM116681c = C17762da.m116681c();
                                    c17813ga.m116870a(c17762daM116681c, jSONObject, strM116426a, 0.0f);
                                    arrayList.add(new C17989q3(strM116426a, AbstractC17699a5.m116426a(jSONObject, "price"), AbstractC17699a5.m116426a(jSONObject, "old_price"), strM116426a2, strM116426a3, strM116426a4, strM116426a5, c17762daM116681c, AbstractC17699a5.m116426a(jSONObject, "url"), AbstractC17699a5.m116426a(jSONObject, "deeplink"), AbstractC17699a5.m116426a(jSONObject, "deeplink_fallback_url")));
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public boolean m116557a(JSONObject jSONObject, C18046ta c18046ta) {
        if (m116483d(jSONObject, c18046ta)) {
            return true;
        }
        float duration = c18046ta.getDuration();
        if (duration <= 0.0f) {
            m116479a("Bad value", "wrong videoMotionBanner duration " + duration, c18046ta.getId());
            return false;
        }
        c18046ta.setCloseActionText(jSONObject.optString("closeActionText", "Close"));
        c18046ta.setReplayActionText(jSONObject.optString("replayActionText", c18046ta.getReplayActionText()));
        c18046ta.setCloseDelayActionText(jSONObject.optString("closeDelayActionText", c18046ta.getCloseDelayActionText()));
        Boolean boolM117848k = this.f127872a.m117848k();
        c18046ta.setAutoMute(boolM117848k != null ? boolM117848k.booleanValue() : jSONObject.optBoolean("automute", c18046ta.isAutoMute()));
        c18046ta.setShowPlayerControls(jSONObject.optBoolean("showPlayerControls", c18046ta.isShowPlayerControls()));
        Boolean boolM117850l = this.f127872a.m117850l();
        c18046ta.setAutoPlay(boolM117850l != null ? boolM117850l.booleanValue() : jSONObject.optBoolean("autoplay", c18046ta.isAutoPlay()));
        c18046ta.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", c18046ta.isHasCtaButton()));
        m116480a(jSONObject, (AbstractC17786f0) c18046ta);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shoppable");
        if (jSONObjectOptJSONObject != null) {
            c18046ta.setShoppableBanner(m116484e(jSONObjectOptJSONObject, c18046ta));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("shoppableAdsData");
        if (jSONObjectOptJSONObject2 != null) {
            c18046ta.setShoppableAdsData(C17846i9.m117014a(this.f127872a, this.f127873b, this.f127874c).m117015a(jSONObjectOptJSONObject2, c18046ta.getId()));
        }
        m116482c(jSONObject, c18046ta);
        try {
            return m116559b(jSONObject.getJSONObject("videoMotionData"), c18046ta);
        } catch (JSONException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public C17925n3 m116558b(JSONObject jSONObject) {
        String str;
        String strM116426a = AbstractC17699a5.m116426a(jSONObject, "icon");
        if (TextUtils.isEmpty(strM116426a)) {
            str = "CommonVideoMotionParser: can't parse header, icon is empty";
        } else {
            String strM116426a2 = AbstractC17699a5.m116426a(jSONObject, "title");
            if (TextUtils.isEmpty(strM116426a2)) {
                str = "CommonVideoMotionParser: can't parse header, title is empty";
            } else {
                String strM116426a3 = AbstractC17699a5.m116426a(jSONObject, "linkText");
                if (TextUtils.isEmpty(strM116426a3)) {
                    str = "CommonVideoMotionParser: can't parse header, link text is empty";
                } else {
                    String strM116426a4 = AbstractC17699a5.m116426a(jSONObject, "ageRestrictionText");
                    if (TextUtils.isEmpty(strM116426a4)) {
                        str = "CommonVideoMotionParser: can't parse header, age restriction is empty";
                    } else {
                        String strM116426a5 = AbstractC17699a5.m116426a(jSONObject, "adDisclaimerText");
                        if (TextUtils.isEmpty(strM116426a5)) {
                            str = "CommonVideoMotionParser: can't parse header, ad disclaimer text is empty";
                        } else {
                            if (jSONObject.has("statistics")) {
                                C17813ga c17813ga = new C17813ga(this.f127872a, this.f127873b, this.f127874c);
                                C17762da c17762daM116681c = C17762da.m116681c();
                                c17813ga.m116870a(c17762daM116681c, jSONObject, "0", 0.0f);
                                return new C17925n3(strM116426a, strM116426a2, strM116426a3, strM116426a4, strM116426a5, c17762daM116681c, AbstractC17699a5.m116426a(jSONObject, "url"), AbstractC17699a5.m116426a(jSONObject, "deeplink"), AbstractC17699a5.m116426a(jSONObject, "deeplink_fallback_url"));
                            }
                            str = "CommonVideoMotionParser: can't parse header, hasn't stats key";
                        }
                    }
                }
            }
        }
        AbstractC17864ja.m117087a(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m116559b(JSONObject jSONObject, C18046ta c18046ta) {
        C17925n3 c17925n3M116558b;
        try {
            List listM116556a = m116556a(jSONObject.getJSONArray("items"));
            if (listM116556a == null || listM116556a.isEmpty() || (c17925n3M116558b = m116558b(jSONObject.getJSONObject("header"))) == null) {
                return false;
            }
            c18046ta.setInternalVideoMotionData(new C17972p3(c17925n3M116558b, listM116556a, jSONObject.has("disclaimer") ? m116555a(jSONObject.getJSONObject("disclaimer")) : null));
            return true;
        } catch (JSONException unused) {
        }
        return false;
    }
}
