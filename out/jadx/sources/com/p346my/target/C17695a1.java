package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.common.models.ImageData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.a1 */
/* JADX INFO: loaded from: classes13.dex */
public class C17695a1 {

    /* JADX INFO: renamed from: a */
    public final Context f127836a;

    /* JADX INFO: renamed from: b */
    public final C18018s f127837b;

    /* JADX INFO: renamed from: c */
    public final C17853j f127838c;

    /* JADX INFO: renamed from: d */
    public final C17813ga f127839d;

    /* JADX INFO: renamed from: e */
    public String f127840e;

    /* JADX INFO: renamed from: f */
    public boolean f127841f = true;

    public C17695a1(C18018s c18018s, C17853j c17853j, Context context) {
        this.f127837b = c18018s;
        this.f127838c = c17853j;
        this.f127836a = context;
        this.f127839d = C17813ga.m116866a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17695a1 m116396a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17695a1(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static String m116397a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder(str2);
            if (sb.length() > 0) {
                Matcher matcher = Pattern.compile("<script\\s+[^>]*\\bsrc\\s*=\\s*(\\\\?[\\\"\\'])mraid\\.js\\1[^>]*>\\s*<\\/script>\\n*", 2).matcher(str2);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    sb.delete(iStart, matcher.end());
                    sb.insert(iStart, "<script src=\"" + str + "\"></script>");
                    return sb.toString();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m116398a(JSONObject jSONObject, C17921n c17921n) {
        String strM117363a = null;
        if (!jSONObject.has("src") && !jSONObject.has("source")) {
            c17921n.m117358a(C17904m.f128503n);
            return null;
        }
        String strOptString = jSONObject.optString("src", "");
        if (!TextUtils.isEmpty(strOptString) && (strM117363a = AbstractC17923n1.m117363a(strOptString)) != null) {
            return strM117363a;
        }
        String strOptString2 = jSONObject.optString("source", "");
        return !TextUtils.isEmpty(strOptString2) ? C17898la.m117273a(strOptString2) : strM117363a;
    }

    /* JADX INFO: renamed from: a */
    public final int m116399a(int i3) {
        if (i3 == 0 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6) {
            return i3;
        }
        switch (i3) {
            case 8:
            case 9:
            case 10:
                return i3;
            default:
                m116403b("Bad value", "Invalid disclaimerId");
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17976p7 m116400a(C17976p7 c17976p7, JSONObject jSONObject) {
        return jSONObject == null ? c17976p7 : C17993q7.m117679a(this.f127838c, this.f127837b.f129083b, this.f127841f, this.f127836a).m117680a(c17976p7, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x0302  */
    /* JADX WARN: Code duplicated, block: B:117:0x030c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0311  */
    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:52:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0190  */
    /* JADX WARN: Code duplicated, block: B:64:0x019f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:81:0x023a  */
    /* JADX WARN: Code duplicated, block: B:85:0x024a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0252  */
    /* JADX WARN: Code duplicated, block: B:89:0x0258  */
    /* JADX WARN: Code duplicated, block: B:90:0x026d A[PHI: r2
      0x026d: PHI (r2v49 int) = (r2v48 int), (r2v56 int) binds: [B:83:0x0247, B:88:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0275  */
    /* JADX WARN: Code duplicated, block: B:94:0x027d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0283  */
    /* JADX WARN: Code duplicated, block: B:97:0x0286  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x02e6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x0311, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01e2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0258, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public void m116401a(JSONObject jSONObject, AbstractC17715b abstractC17715b) {
        C17813ga c17813ga;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        Boolean boolM117863x;
        boolean zOptBoolean;
        Boolean boolM117856q;
        boolean zOptBoolean2;
        String strOptString9;
        String strOptString10;
        String strOptString11;
        String strOptString12;
        String strOptString13;
        String strOptString14;
        String strOptString15;
        String strOptString16;
        int iOptInt;
        int iOptInt2;
        String strOptString17;
        int iOptInt3;
        int iOptInt4;
        int iM117853n;
        C18100x0 c18100x0M118191a;
        C17732c c17732cM117804a;
        JSONObject jSONObjectOptJSONObject;
        C18110xa viewability;
        double dOptDouble;
        int iOptInt5;
        JSONObject jSONObjectOptJSONObject2;
        float fOptDouble;
        double d3;
        Boolean boolM117802G = this.f127837b.m117802G();
        if (boolM117802G == null) {
            if (jSONObject.has("logErrors")) {
                boolean zOptBoolean3 = jSONObject.optBoolean("logErrors", true);
                this.f127841f = zOptBoolean3;
                c17813ga = this.f127839d;
                boolM117802G = Boolean.valueOf(zOptBoolean3);
            }
            strOptString = jSONObject.optString("id");
            this.f127840e = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.f127840e = jSONObject.optString("bannerID", abstractC17715b.getId());
            }
            abstractC17715b.setId(this.f127840e);
            strOptString2 = jSONObject.optString("type");
            if (!TextUtils.isEmpty(strOptString2)) {
                abstractC17715b.setType(strOptString2);
            }
            abstractC17715b.setWidth(jSONObject.optInt("width", abstractC17715b.getWidth()));
            abstractC17715b.setHeight(jSONObject.optInt("height", abstractC17715b.getHeight()));
            strOptString3 = jSONObject.optString("ageRestrictions");
            if (!TextUtils.isEmpty(strOptString3)) {
                abstractC17715b.setAgeRestrictions(strOptString3);
            }
            strOptString4 = jSONObject.optString("deeplink");
            if (!TextUtils.isEmpty(strOptString4)) {
                abstractC17715b.setDeeplink(strOptString4);
            }
            strOptString5 = jSONObject.optString("trackingLink");
            if (!TextUtils.isEmpty(strOptString5)) {
                abstractC17715b.setTrackingLink(strOptString5);
            }
            strOptString6 = jSONObject.optString("ctaLink");
            if (!TextUtils.isEmpty(strOptString6)) {
                abstractC17715b.setCtaLink(strOptString6);
            }
            strOptString7 = jSONObject.optString("bundle_id");
            if (!TextUtils.isEmpty(strOptString7)) {
                abstractC17715b.setBundleId(strOptString7);
            }
            strOptString8 = jSONObject.optString("urlscheme");
            if (!TextUtils.isEmpty(strOptString8)) {
                abstractC17715b.setUrlscheme(strOptString8);
            }
            boolM117863x = this.f127837b.m117863x();
            if (boolM117863x != null) {
                zOptBoolean = boolM117863x.booleanValue();
            } else {
                zOptBoolean = jSONObject.optBoolean("openInBrowser", abstractC17715b.isOpenInBrowser());
            }
            abstractC17715b.setOpenInBrowser(zOptBoolean);
            boolM117856q = this.f127837b.m117856q();
            if (boolM117856q != null) {
                zOptBoolean2 = boolM117856q.booleanValue();
            } else {
                zOptBoolean2 = jSONObject.optBoolean("directLink", abstractC17715b.isDirectLink());
            }
            abstractC17715b.setDirectLink(zOptBoolean2);
            abstractC17715b.setPaidType(jSONObject.optString("paidType", abstractC17715b.getPaidType()));
            strOptString9 = jSONObject.optString("navigationType");
            if (!TextUtils.isEmpty(strOptString9)) {
                if ("deeplink".equals(strOptString9)) {
                    abstractC17715b.setNavigationType("store");
                } else {
                    abstractC17715b.setNavigationType(strOptString9);
                }
            }
            abstractC17715b.setStoreType(AbstractC17699a5.m116426a(jSONObject, "storeType"));
            strOptString10 = jSONObject.optString("title");
            if (!TextUtils.isEmpty(strOptString10)) {
                abstractC17715b.setTitle(strOptString10);
            }
            strOptString11 = jSONObject.optString("description");
            if (!TextUtils.isEmpty(strOptString11)) {
                abstractC17715b.setDescription(strOptString11);
            }
            strOptString12 = jSONObject.optString("disclaimer");
            if (!TextUtils.isEmpty(strOptString12)) {
                abstractC17715b.setDisclaimer(strOptString12);
            }
            if (jSONObject.has("disclaimer_id")) {
                abstractC17715b.setDisclaimerType(m116399a(jSONObject.optInt("disclaimer_id", -1)));
            }
            abstractC17715b.setVotes(jSONObject.optInt("votes", abstractC17715b.getVotes()));
            strOptString13 = jSONObject.optString("category");
            if (!TextUtils.isEmpty(strOptString13)) {
                abstractC17715b.setCategory(strOptString13);
            }
            strOptString14 = jSONObject.optString("subcategory");
            if (!TextUtils.isEmpty(strOptString14)) {
                abstractC17715b.setSubCategory(strOptString14);
            }
            strOptString15 = jSONObject.optString(C14170v8.i.f104218D);
            if (!TextUtils.isEmpty(strOptString15)) {
                abstractC17715b.setDomain(strOptString15);
            }
            abstractC17715b.setDuration((float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, abstractC17715b.getDuration()));
            if (jSONObject.has(CampaignEx.JSON_KEY_STAR)) {
                fOptDouble = (float) jSONObject.optDouble(CampaignEx.JSON_KEY_STAR, -1.0d);
                d3 = fOptDouble;
                if (d3 <= 5.0d || d3 < 0.0d) {
                    m116403b("Bad value", "unable to parse rating " + fOptDouble);
                } else {
                    abstractC17715b.setRating(fOptDouble);
                }
            }
            abstractC17715b.setCtaText(jSONObject.optString("ctaText", abstractC17715b.getCtaText()));
            strOptString16 = jSONObject.optString("iconLink");
            iOptInt = jSONObject.optInt("iconWidth");
            iOptInt2 = jSONObject.optInt("iconHeight");
            if (!TextUtils.isEmpty(strOptString16)) {
                abstractC17715b.setIcon(ImageData.newImageData(strOptString16, iOptInt, iOptInt2));
            }
            strOptString17 = jSONObject.optString("imageLink");
            iOptInt3 = jSONObject.optInt("imageWidth");
            iOptInt4 = jSONObject.optInt("imageHeight");
            if (!TextUtils.isEmpty(strOptString17)) {
                abstractC17715b.setImage(ImageData.newImageData(strOptString17, iOptInt3, iOptInt4));
            }
            iM117853n = this.f127837b.m117853n();
            if (iM117853n < 0) {
                c18100x0M118191a = C18100x0.m118191a(iM117853n);
                abstractC17715b.setClickArea(c18100x0M118191a);
            } else if (jSONObject.has("clickArea")) {
                iM117853n = jSONObject.optInt("clickArea");
                if (iM117853n <= 0) {
                    m116403b("Bad value", "Bad ClickArea mask " + iM117853n);
                } else {
                    c18100x0M118191a = C18100x0.m118191a(iM117853n);
                    abstractC17715b.setClickArea(c18100x0M118191a);
                }
            } else if (jSONObject.has("extendedClickArea")) {
                if (jSONObject.optBoolean("extendedClickArea", true)) {
                    c18100x0M118191a = C18100x0.f129429p;
                } else {
                    c18100x0M118191a = C18100x0.f129430q;
                }
                abstractC17715b.setClickArea(c18100x0M118191a);
            }
            abstractC17715b.setAdvertisingLabel(jSONObject.optString("advertisingLabel", ""));
            c17732cM117804a = this.f127837b.m117804a();
            if (c17732cM117804a == null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("adChoices")) != null) {
                c17732cM117804a = C17819h.m116881a().m116883a(jSONObjectOptJSONObject2, this.f127840e, this.f127837b.f129082a, this.f127838c.getSlotId(), this.f127841f, this.f127836a);
            }
            abstractC17715b.setAdChoices(c17732cM117804a);
            jSONObjectOptJSONObject = jSONObject.optJSONObject("viewability");
            if (jSONObjectOptJSONObject != null) {
                viewability = abstractC17715b.getViewability();
                if (jSONObjectOptJSONObject.has("percent")) {
                    iOptInt5 = jSONObjectOptJSONObject.optInt("percent");
                    if (iOptInt5 >= 5 || iOptInt5 > 100) {
                        m116403b("Bad value", "invalid viewability percent " + iOptInt5);
                    } else {
                        viewability.m118260c(iOptInt5 / 100.0f);
                    }
                }
                if (jSONObjectOptJSONObject.has("rate")) {
                    dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                    if (dOptDouble >= 0.5d) {
                        viewability.m118258b((float) dOptDouble);
                    } else {
                        m116403b("Bad value", "invalid viewability rate " + dOptDouble);
                    }
                }
                viewability.m118256a((float) jSONObjectOptJSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, viewability.m118255a()));
            }
            abstractC17715b.setAppInWhiteList(jSONObject.optBoolean("isAppInWhitelist", abstractC17715b.isAppInWhiteList()));
            abstractC17715b.setOmData(m116400a(this.f127837b.m117861v(), jSONObject.optJSONObject("omdata")));
            this.f127839d.m116870a(abstractC17715b.getStatHolder(), jSONObject, this.f127840e, abstractC17715b.getDuration());
        }
        this.f127841f = boolM117802G.booleanValue();
        c17813ga = this.f127839d;
        c17813ga.m116871a(boolM117802G);
        abstractC17715b.setLogErrors(this.f127841f);
        strOptString = jSONObject.optString("id");
        this.f127840e = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            this.f127840e = jSONObject.optString("bannerID", abstractC17715b.getId());
        }
        abstractC17715b.setId(this.f127840e);
        strOptString2 = jSONObject.optString("type");
        if (!TextUtils.isEmpty(strOptString2)) {
            abstractC17715b.setType(strOptString2);
        }
        abstractC17715b.setWidth(jSONObject.optInt("width", abstractC17715b.getWidth()));
        abstractC17715b.setHeight(jSONObject.optInt("height", abstractC17715b.getHeight()));
        strOptString3 = jSONObject.optString("ageRestrictions");
        if (!TextUtils.isEmpty(strOptString3)) {
            abstractC17715b.setAgeRestrictions(strOptString3);
        }
        strOptString4 = jSONObject.optString("deeplink");
        if (!TextUtils.isEmpty(strOptString4)) {
            abstractC17715b.setDeeplink(strOptString4);
        }
        strOptString5 = jSONObject.optString("trackingLink");
        if (!TextUtils.isEmpty(strOptString5)) {
            abstractC17715b.setTrackingLink(strOptString5);
        }
        strOptString6 = jSONObject.optString("ctaLink");
        if (!TextUtils.isEmpty(strOptString6)) {
            abstractC17715b.setCtaLink(strOptString6);
        }
        strOptString7 = jSONObject.optString("bundle_id");
        if (!TextUtils.isEmpty(strOptString7)) {
            abstractC17715b.setBundleId(strOptString7);
        }
        strOptString8 = jSONObject.optString("urlscheme");
        if (!TextUtils.isEmpty(strOptString8)) {
            abstractC17715b.setUrlscheme(strOptString8);
        }
        boolM117863x = this.f127837b.m117863x();
        if (boolM117863x != null) {
            zOptBoolean = boolM117863x.booleanValue();
        } else {
            zOptBoolean = jSONObject.optBoolean("openInBrowser", abstractC17715b.isOpenInBrowser());
        }
        abstractC17715b.setOpenInBrowser(zOptBoolean);
        boolM117856q = this.f127837b.m117856q();
        if (boolM117856q != null) {
            zOptBoolean2 = boolM117856q.booleanValue();
        } else {
            zOptBoolean2 = jSONObject.optBoolean("directLink", abstractC17715b.isDirectLink());
        }
        abstractC17715b.setDirectLink(zOptBoolean2);
        abstractC17715b.setPaidType(jSONObject.optString("paidType", abstractC17715b.getPaidType()));
        strOptString9 = jSONObject.optString("navigationType");
        if (!TextUtils.isEmpty(strOptString9)) {
            if ("deeplink".equals(strOptString9)) {
                abstractC17715b.setNavigationType("store");
            } else {
                abstractC17715b.setNavigationType(strOptString9);
            }
        }
        abstractC17715b.setStoreType(AbstractC17699a5.m116426a(jSONObject, "storeType"));
        strOptString10 = jSONObject.optString("title");
        if (!TextUtils.isEmpty(strOptString10)) {
            abstractC17715b.setTitle(strOptString10);
        }
        strOptString11 = jSONObject.optString("description");
        if (!TextUtils.isEmpty(strOptString11)) {
            abstractC17715b.setDescription(strOptString11);
        }
        strOptString12 = jSONObject.optString("disclaimer");
        if (!TextUtils.isEmpty(strOptString12)) {
            abstractC17715b.setDisclaimer(strOptString12);
        }
        if (jSONObject.has("disclaimer_id")) {
            abstractC17715b.setDisclaimerType(m116399a(jSONObject.optInt("disclaimer_id", -1)));
        }
        abstractC17715b.setVotes(jSONObject.optInt("votes", abstractC17715b.getVotes()));
        strOptString13 = jSONObject.optString("category");
        if (!TextUtils.isEmpty(strOptString13)) {
            abstractC17715b.setCategory(strOptString13);
        }
        strOptString14 = jSONObject.optString("subcategory");
        if (!TextUtils.isEmpty(strOptString14)) {
            abstractC17715b.setSubCategory(strOptString14);
        }
        strOptString15 = jSONObject.optString(C14170v8.i.f104218D);
        if (!TextUtils.isEmpty(strOptString15)) {
            abstractC17715b.setDomain(strOptString15);
        }
        abstractC17715b.setDuration((float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, abstractC17715b.getDuration()));
        if (jSONObject.has(CampaignEx.JSON_KEY_STAR)) {
            fOptDouble = (float) jSONObject.optDouble(CampaignEx.JSON_KEY_STAR, -1.0d);
            d3 = fOptDouble;
            if (d3 <= 5.0d) {
                m116403b("Bad value", "unable to parse rating " + fOptDouble);
            } else {
                m116403b("Bad value", "unable to parse rating " + fOptDouble);
            }
        }
        abstractC17715b.setCtaText(jSONObject.optString("ctaText", abstractC17715b.getCtaText()));
        strOptString16 = jSONObject.optString("iconLink");
        iOptInt = jSONObject.optInt("iconWidth");
        iOptInt2 = jSONObject.optInt("iconHeight");
        if (!TextUtils.isEmpty(strOptString16)) {
            abstractC17715b.setIcon(ImageData.newImageData(strOptString16, iOptInt, iOptInt2));
        }
        strOptString17 = jSONObject.optString("imageLink");
        iOptInt3 = jSONObject.optInt("imageWidth");
        iOptInt4 = jSONObject.optInt("imageHeight");
        if (!TextUtils.isEmpty(strOptString17)) {
            abstractC17715b.setImage(ImageData.newImageData(strOptString17, iOptInt3, iOptInt4));
        }
        iM117853n = this.f127837b.m117853n();
        if (iM117853n < 0) {
            c18100x0M118191a = C18100x0.m118191a(iM117853n);
            abstractC17715b.setClickArea(c18100x0M118191a);
        } else if (jSONObject.has("clickArea")) {
            iM117853n = jSONObject.optInt("clickArea");
            if (iM117853n <= 0) {
                m116403b("Bad value", "Bad ClickArea mask " + iM117853n);
            } else {
                c18100x0M118191a = C18100x0.m118191a(iM117853n);
                abstractC17715b.setClickArea(c18100x0M118191a);
            }
        } else if (jSONObject.has("extendedClickArea")) {
            if (jSONObject.optBoolean("extendedClickArea", true)) {
                c18100x0M118191a = C18100x0.f129429p;
            } else {
                c18100x0M118191a = C18100x0.f129430q;
            }
            abstractC17715b.setClickArea(c18100x0M118191a);
        }
        abstractC17715b.setAdvertisingLabel(jSONObject.optString("advertisingLabel", ""));
        c17732cM117804a = this.f127837b.m117804a();
        if (c17732cM117804a == null) {
            c17732cM117804a = C17819h.m116881a().m116883a(jSONObjectOptJSONObject2, this.f127840e, this.f127837b.f129082a, this.f127838c.getSlotId(), this.f127841f, this.f127836a);
        }
        abstractC17715b.setAdChoices(c17732cM117804a);
        jSONObjectOptJSONObject = jSONObject.optJSONObject("viewability");
        if (jSONObjectOptJSONObject != null) {
            viewability = abstractC17715b.getViewability();
            if (jSONObjectOptJSONObject.has("percent")) {
                iOptInt5 = jSONObjectOptJSONObject.optInt("percent");
                if (iOptInt5 >= 5) {
                    m116403b("Bad value", "invalid viewability percent " + iOptInt5);
                } else {
                    m116403b("Bad value", "invalid viewability percent " + iOptInt5);
                }
            }
            if (jSONObjectOptJSONObject.has("rate")) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                if (dOptDouble >= 0.5d) {
                    viewability.m118258b((float) dOptDouble);
                } else {
                    m116403b("Bad value", "invalid viewability rate " + dOptDouble);
                }
            }
            viewability.m118256a((float) jSONObjectOptJSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, viewability.m118255a()));
        }
        abstractC17715b.setAppInWhiteList(jSONObject.optBoolean("isAppInWhitelist", abstractC17715b.isAppInWhiteList()));
        abstractC17715b.setOmData(m116400a(this.f127837b.m117861v(), jSONObject.optJSONObject("omdata")));
        this.f127839d.m116870a(abstractC17715b.getStatHolder(), jSONObject, this.f127840e, abstractC17715b.getDuration());
    }

    /* JADX INFO: renamed from: b */
    public void m116402b(int i3) {
        this.f127839d.m116869a(i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m116403b(String str, String str2) {
        if (this.f127841f) {
            String str3 = this.f127837b.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f127838c.getSlotId()).m116496c(this.f127840e);
            if (str3 == null) {
                str3 = this.f127837b.f129083b;
            }
            c17721b5M116496c.m116494b(str3).m116495b(this.f127836a);
        }
    }
}
