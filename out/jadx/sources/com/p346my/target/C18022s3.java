package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.p346my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.s3 */
/* JADX INFO: loaded from: classes13.dex */
public class C18022s3 {

    /* JADX INFO: renamed from: a */
    public final C18018s f129110a;

    /* JADX INFO: renamed from: b */
    public final C17853j f129111b;

    /* JADX INFO: renamed from: c */
    public final Context f129112c;

    /* JADX INFO: renamed from: d */
    public final C17695a1 f129113d;

    /* JADX INFO: renamed from: e */
    public boolean f129114e = true;

    public C18022s3(C18018s c18018s, C17853j c17853j, Context context) {
        this.f129110a = c18018s;
        this.f129111b = c17853j;
        this.f129112c = context;
        this.f129113d = C17695a1.m116396a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C18022s3 m117877a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C18022s3(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC18005r3 m117878a(JSONObject jSONObject, String str, C17921n c17921n) {
        String strOptString = jSONObject.optString("type", "");
        strOptString.hashCode();
        switch (strOptString) {
            case "banner":
            case "fullscreen":
                C18119y3 c18119y3NewBanner = C18119y3.newBanner();
                if (m117884a(jSONObject, c18119y3NewBanner, c17921n)) {
                    return c18119y3NewBanner;
                }
                return null;
            case "html":
                C18087w3 c18087w3NewBanner = C18087w3.newBanner();
                if (m117883a(jSONObject, c18087w3NewBanner, str, c17921n)) {
                    return c18087w3NewBanner;
                }
                return null;
            case "promo":
                C17720b4 c17720b4NewBanner = C17720b4.newBanner();
                if (m117882a(jSONObject, c17720b4NewBanner, str, c17921n)) {
                    return c17720b4NewBanner;
                }
                return null;
            default:
                c17921n.m117358a(C17904m.f128508s);
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117879a(String str, String str2, String str3) {
        if (this.f129114e) {
            String str4 = this.f129110a.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f129111b.getSlotId()).m116496c(str3);
            if (str4 == null) {
                str4 = this.f129110a.f129083b;
            }
            c17721b5M116496c.m116494b(str4).m116495b(this.f129112c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117880a(JSONObject jSONObject, AbstractC18005r3 abstractC18005r3) {
        this.f129113d.m116401a(jSONObject, abstractC18005r3);
        this.f129114e = abstractC18005r3.isLogErrors();
        Boolean boolM117822c = this.f129110a.m117822c();
        abstractC18005r3.setAllowBackButton(boolM117822c != null ? boolM117822c.booleanValue() : jSONObject.optBoolean("allowBackButton", abstractC18005r3.isAllowBackButton()));
        abstractC18005r3.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", abstractC18005r3.getAllowCloseDelay()));
        String strOptString = jSONObject.optString("close_icon_hd");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        abstractC18005r3.setCloseIcon(ImageData.newImageData(strOptString));
    }

    /* JADX INFO: renamed from: a */
    public final void m117881a(JSONObject jSONObject, C18010r8 c18010r8) {
        c18010r8.m117773c(AbstractC18136z4.m118397a(jSONObject, "ctaButtonColor", c18010r8.m117774d()));
        c18010r8.m117777e(AbstractC18136z4.m118397a(jSONObject, "ctaButtonTouchColor", c18010r8.m117778f()));
        c18010r8.m117775d(AbstractC18136z4.m118397a(jSONObject, "ctaButtonTextColor", c18010r8.m117776e()));
        c18010r8.m117768a(AbstractC18136z4.m118397a(jSONObject, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, c18010r8.m117766a()));
        c18010r8.m117783h(AbstractC18136z4.m118397a(jSONObject, "textColor", c18010r8.m117786j()));
        c18010r8.m117785i(AbstractC18136z4.m118397a(jSONObject, "titleTextColor", c18010r8.m117786j()));
        c18010r8.m117779f(AbstractC18136z4.m118397a(jSONObject, "domainTextColor", c18010r8.m117780g()));
        c18010r8.m117781g(AbstractC18136z4.m118397a(jSONObject, "progressBarColor", c18010r8.m117782h()));
        c18010r8.m117771b(AbstractC18136z4.m118397a(jSONObject, "barColor", c18010r8.m117770b()));
        float fOptDouble = (float) jSONObject.optDouble("barOverlayAlpha", c18010r8.m117772c());
        if (0.0f <= fOptDouble && fOptDouble <= 1.0f) {
            c18010r8.m117767a(fOptDouble);
        }
        String strOptString = jSONObject.optString("storeIcon");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        c18010r8.m117769a(ImageData.newImageData(strOptString));
    }

    /* JADX INFO: renamed from: a */
    public boolean m117882a(JSONObject jSONObject, C17720b4 c17720b4, String str, C17921n c17921n) {
        JSONObject jSONObjectOptJSONObject;
        C18039t3 c18039t3M117885b;
        m117880a(jSONObject, c17720b4);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("styleSettings");
        if (jSONObjectOptJSONObject2 != null) {
            m117881a(jSONObjectOptJSONObject2, c17720b4.getPromoStyleSettings());
        }
        int iM117798C = this.f129110a.m117798C();
        if (iM117798C <= 0) {
            iM117798C = jSONObject.optInt(TtmlNode.TAG_STYLE, c17720b4.getStyle());
        }
        c17720b4.setStyle(iM117798C);
        c17720b4.setCloseOnClick(jSONObject.optBoolean("closeOnClick", c17720b4.isCloseOnClick()));
        c17720b4.setVideoRequired(jSONObject.optBoolean("videoRequired", c17720b4.isVideoRequired()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && C17881ka.m117179d()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject3 != null && (c18039t3M117885b = m117885b(jSONObjectOptJSONObject3, c17720b4)) != null) {
                    c17720b4.addInterstitialAdCard(c18039t3M117885b);
                }
            }
        }
        if (c17720b4.getInterstitialAdCards().isEmpty() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("video")) != null) {
            C17757d5 c17757d5NewVideoBanner = C17757d5.newVideoBanner();
            c17757d5NewVideoBanner.setId(c17720b4.getId());
            c17757d5NewVideoBanner.setLogErrors(c17720b4.isLogErrors());
            if (C17753d1.m116646a(this.f129110a, this.f129111b, this.f129112c).m116647a(jSONObjectOptJSONObject, c17757d5NewVideoBanner)) {
                C17762da statHolder = c17757d5NewVideoBanner.getStatHolder();
                if (!statHolder.m116693b()) {
                    statHolder.m116691b(c17720b4.getStatHolder(), c17757d5NewVideoBanner.getDuration());
                }
                c17720b4.setVideoBanner(c17757d5NewVideoBanner);
                if (c17757d5NewVideoBanner.isAutoPlay()) {
                    c17720b4.setAllowClose(c17757d5NewVideoBanner.isAllowClose());
                    c17720b4.setAllowCloseDelay(c17757d5NewVideoBanner.getAllowCloseDelay());
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
            if (jSONObjectOptJSONObject4 != null) {
                AbstractC18005r3 abstractC18005r3M117878a = m117878a(jSONObjectOptJSONObject4, str, c17921n);
                if (abstractC18005r3M117878a != null && abstractC18005r3M117878a.getId().length() == 0) {
                    abstractC18005r3M117878a.setId(c17720b4.getId());
                }
                c17720b4.setEndCard(abstractC18005r3M117878a);
            }
        }
        String strOptString = jSONObject.optString("adIconLink");
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        c17720b4.setAdIcon(ImageData.newImageData(strOptString));
        c17720b4.setAdIconClickLink(jSONObject.optString("adIconClickLink"));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m117883a(JSONObject jSONObject, C18087w3 c18087w3, String str, C17921n c17921n) {
        String strM116397a;
        m117880a(jSONObject, c18087w3);
        String strM116398a = C17695a1.m116398a(jSONObject, c17921n);
        if (TextUtils.isEmpty(strM116398a)) {
            c17921n.m117358a(C17904m.f128506q);
            m117879a("Required field", "Banner with type 'html' has no source field", c18087w3.getId());
            return false;
        }
        if (!TextUtils.isEmpty(str) && (strM116397a = C17695a1.m116397a(str, strM116398a)) != null) {
            c18087w3.setType(CampaignEx.JSON_KEY_MRAID);
            strM116398a = strM116397a;
        }
        if (c18087w3.getOmData() != null) {
            strM116398a = C18009r7.m117751a(strM116398a);
        }
        c18087w3.setForceMediaPlayback(jSONObject.optBoolean("forceWebMediaPlayback"));
        c18087w3.setSource(strM116398a);
        c18087w3.setTimeToReward((float) jSONObject.optDouble("timeToReward", c18087w3.getTimeToReward()));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m117884a(JSONObject jSONObject, C18119y3 c18119y3, C17921n c17921n) {
        m117880a(jSONObject, c18119y3);
        return C18135z3.m118393a(this.f129110a, this.f129111b, this.f129112c).m118396a(jSONObject, c18119y3, c17921n);
    }

    /* JADX INFO: renamed from: b */
    public C18039t3 m117885b(JSONObject jSONObject, AbstractC18005r3 abstractC18005r3) {
        String id;
        String str;
        C18039t3 c18039t3NewCard = C18039t3.newCard(abstractC18005r3);
        c18039t3NewCard.setClickArea(abstractC18005r3.getClickArea());
        this.f129113d.m116401a(jSONObject, c18039t3NewCard);
        if (!jSONObject.has("title")) {
            c18039t3NewCard.setImageOnly(true);
        }
        if (TextUtils.isEmpty(c18039t3NewCard.getTrackingLink())) {
            id = abstractC18005r3.getId();
            str = "no tracking link in interstitialAdCard";
        } else {
            if (c18039t3NewCard.getImage() != null) {
                c18039t3NewCard.setId(jSONObject.optString("cardID", c18039t3NewCard.getId()));
                return c18039t3NewCard;
            }
            id = abstractC18005r3.getId();
            str = "no image in interstitialAdCard";
        }
        m117879a("Required field", str, id);
        return null;
    }
}
