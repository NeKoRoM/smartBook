package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5359zm;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5056e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.b */
/* JADX INFO: loaded from: classes6.dex */
public class C5043b extends AbstractRunnableC5321yl implements C5042a.a, AppLovinAdLoadListener {

    /* JADX INFO: renamed from: A */
    private final List f58442A;

    /* JADX INFO: renamed from: B */
    private final List f58443B;

    /* JADX INFO: renamed from: C */
    private final List f58444C;

    /* JADX INFO: renamed from: h */
    private final JSONObject f58445h;

    /* JADX INFO: renamed from: i */
    private final JSONObject f58446i;

    /* JADX INFO: renamed from: j */
    private final AppLovinNativeAdLoadListener f58447j;

    /* JADX INFO: renamed from: k */
    private String f58448k;

    /* JADX INFO: renamed from: l */
    private String f58449l;

    /* JADX INFO: renamed from: m */
    private String f58450m;

    /* JADX INFO: renamed from: n */
    private Double f58451n;

    /* JADX INFO: renamed from: o */
    private String f58452o;

    /* JADX INFO: renamed from: p */
    private Uri f58453p;

    /* JADX INFO: renamed from: q */
    private Uri f58454q;

    /* JADX INFO: renamed from: r */
    private C4186aq f58455r;

    /* JADX INFO: renamed from: s */
    private Uri f58456s;

    /* JADX INFO: renamed from: t */
    private Uri f58457t;

    /* JADX INFO: renamed from: u */
    private Uri f58458u;

    /* JADX INFO: renamed from: v */
    private Uri f58459v;

    /* JADX INFO: renamed from: w */
    private final List f58460w;

    /* JADX INFO: renamed from: x */
    private final List f58461x;

    /* JADX INFO: renamed from: y */
    private final List f58462y;

    /* JADX INFO: renamed from: z */
    private final List f58463z;

    public C5043b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C5018j c5018j) {
        super("TaskRenderNativeAd", c5018j);
        this.f58448k = "";
        this.f58449l = "";
        this.f58450m = "";
        this.f58451n = null;
        this.f58452o = "";
        this.f58453p = null;
        this.f58454q = null;
        this.f58456s = null;
        this.f58457t = null;
        this.f58458u = null;
        this.f58459v = null;
        this.f58460w = new ArrayList();
        this.f58461x = new ArrayList();
        this.f58462y = new ArrayList();
        this.f58463z = new ArrayList();
        this.f58442A = new ArrayList();
        this.f58443B = new ArrayList();
        this.f58444C = new ArrayList();
        this.f58445h = jSONObject;
        this.f58446i = jSONObject2;
        this.f58447j = appLovinNativeAdLoadListener;
    }

    /* JADX INFO: renamed from: a */
    private void m52251a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, "url", null);
        if (StringUtils.isValidString(string)) {
            this.f58458u = Uri.parse(string);
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processed click destination URL: " + this.f58458u);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.f58459v = Uri.parse(string2);
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processed click destination backup URL: " + this.f58459v);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            if (!JsonUtils.getBoolean(this.f58445h, "use_requests_for_native_ad_click_postbacks", (Boolean) this.f60696a.m52027a(C5097sj.f58845R2)).booleanValue()) {
                try {
                    this.f58460w.addAll(JsonUtils.toList(jSONArray));
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed click tracking URLs: " + this.f58460w);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52228a(this.f60697b, "Failed to render click tracking URLs", th);
                        return;
                    }
                    return;
                }
            }
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i3, null);
                if (objectAtIndex instanceof String) {
                    String str = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str)) {
                        this.f58462y.add(new C5056e.a(this.f60696a).mo52290b(str).mo52292b(false).mo52287a(false).m52387h(m52257f()).mo52288a());
                    }
                }
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processed click tracking requests: " + this.f58462y);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52252b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().mo49568h();
            this.f58447j.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to prepare native ad view components", th);
            }
            m52253b(th.getMessage());
            this.f60696a.m51997D().m49517a(this.f60697b, "prepareNativeComponents", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m52253b(String str) {
        this.f58447j.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    /* JADX INFO: renamed from: c */
    private void m52254c(final AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f58470b.m52252b(appLovinNativeAdImpl);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m52255e() {
        AppLovinNativeAdImpl appLovinNativeAdImplBuild = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.f58445h), JsonUtils.shallowCopy(this.f58446i), this.f60696a).setTitle(this.f58448k).setAdvertiser(this.f58449l).setBody(this.f58450m).setCallToAction(this.f58452o).setStarRating(this.f58451n).setIconUri(this.f58453p).setMainImageUri(this.f58454q).setPrivacyIconUri(this.f58456s).setVastAd(this.f58455r).setPrivacyDestinationUri(this.f58457t).setClickDestinationUri(this.f58458u).setClickDestinationBackupUri(this.f58459v).setClickTrackingUrls(this.f58460w).setJsTrackers(this.f58461x).setClickTrackingRequests(this.f58462y).setImpressionRequests(this.f58463z).setViewableMRC50Requests(this.f58442A).setViewableMRC100Requests(this.f58443B).setViewableVideo50Requests(this.f58444C).build();
        appLovinNativeAdImplBuild.getAdEventTracker().m49565e();
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Starting cache task for type: " + appLovinNativeAdImplBuild.getType() + "...");
        }
        this.f60696a.m52066i0().m52699a((AbstractRunnableC5321yl) new C5042a(appLovinNativeAdImplBuild, this.f60696a, this), C5137tm.b.CORE);
    }

    /* JADX INFO: renamed from: f */
    private boolean m52257f() {
        return JsonUtils.getBoolean(this.f58445h, "fire_native_ad_postbacks_from_webview", (Boolean) this.f60696a.m52027a(C5097sj.f58838Q2)).booleanValue();
    }

    @Override // com.applovin.impl.sdk.nativeAd.C5042a.a
    /* JADX INFO: renamed from: a */
    public void mo52250a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Successfully cached and loaded ad");
        }
        m52254c(appLovinNativeAdImpl);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i3) {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "VAST ad failed to render");
        }
        m52255e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r3 = 0;
        String string = JsonUtils.getString(this.f58445h, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.f58456s = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.f58445h, CampaignEx.JSON_KEY_PRIVACY_URL, null);
        if (URLUtil.isValidUrl(string2)) {
            this.f58457t = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f58445h, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "No oRtb response provided: " + this.f58445h);
            }
            m52253b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Rendering native ad for oRTB version: " + string3);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        m52251a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to retrieve assets - failing ad load: " + this.f58445h);
            }
            m52253b("Unable to retrieve assets");
            return;
        }
        String str = "";
        int i3 = 0;
        while (i3 < jSONArray.length()) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) r3);
            if (jSONObject4.has("title")) {
                this.f58448k = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", (JSONObject) r3), "text", r3);
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, "Processed title: " + this.f58448k);
                }
            } else if (jSONObject4.has("link")) {
                m52251a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) r3));
            } else if (jSONObject4.has("img")) {
                int i4 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) r3);
                int i5 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", r3);
                if (i5 == 1 || 3 == i4) {
                    this.f58453p = Uri.parse(string4);
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed icon URL: " + this.f58453p);
                    }
                } else if (i5 == 3 || 2 == i4) {
                    this.f58454q = Uri.parse(string4);
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed main image URL: " + this.f58454q);
                    }
                } else {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52234k(this.f60697b, "Unrecognized image: " + jSONObject4);
                    }
                    int i6 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i7 = JsonUtils.getInt(jSONObject5, "h", -1);
                    if (i6 <= 0 || i7 <= 0) {
                        if (C5030n.m52216a()) {
                            this.f60698c.m52234k(this.f60697b, "Skipping...");
                        }
                    } else if (i6 / i7 > 1.0d) {
                        if (C5030n.m52216a()) {
                            this.f60698c.m52227a(this.f60697b, "Inferring main image from " + i6 + "x" + i7 + "...");
                        }
                        this.f58454q = Uri.parse(string4);
                    } else {
                        if (C5030n.m52216a()) {
                            this.f60698c.m52227a(this.f60697b, "Inferring icon image from " + i6 + "x" + i7 + "...");
                        }
                        this.f58453p = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(string5)) {
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed VAST video");
                    }
                } else if (C5030n.m52216a()) {
                    this.f60698c.m52234k(this.f60697b, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str = string5;
            } else if (jSONObject4.has("data")) {
                int i8 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i9 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, "value", null);
                if (i9 == 1 || i8 == 8) {
                    this.f58449l = string6;
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed advertiser: " + this.f58449l);
                    }
                } else if (i9 == 2 || i8 == 4) {
                    this.f58450m = string6;
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed body: " + this.f58450m);
                    }
                } else if (i9 == 12 || i8 == 5) {
                    this.f58452o = string6;
                    if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Processed cta: " + this.f58452o);
                    }
                } else if (i9 == 3 || i8 == 6) {
                    double dM54192a = AbstractC5325yp.m54192a(string6, -1.0d);
                    if (dM54192a != -1.0d) {
                        this.f58451n = Double.valueOf(dM54192a);
                        if (C5030n.m52216a()) {
                            this.f60698c.m52227a(this.f60697b, "Processed star rating: " + this.f58451n);
                        }
                    } else if (C5030n.m52216a()) {
                        this.f60698c.m52227a(this.f60697b, "Received invalid star rating: " + string6);
                    }
                } else if (C5030n.m52216a()) {
                    this.f60698c.m52234k(this.f60697b, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unsupported asset object: " + jSONObject4);
            }
            i3++;
            r3 = 0;
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string7)) {
            this.f58461x.add(string7);
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processed jstracker: " + string7);
            }
        }
        Object obj = null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            int i10 = 0;
            while (i10 < jSONArray2.length()) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i10, obj);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f58463z.add(new C5056e.a(this.f60696a).mo52290b(str2).mo52292b(false).mo52287a(false).m52387h(m52257f()).mo52288a());
                        if (C5030n.m52216a()) {
                            this.f60698c.m52227a(this.f60697b, "Processed imptracker URL: " + str2);
                        }
                    }
                }
                i10++;
                obj = null;
            }
        }
        ?? r4 = 0;
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i11 = 0;
            while (i11 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i11, (JSONObject) r4);
                int i12 = JsonUtils.getInt(jSONObject7, NotificationCompat.CATEGORY_EVENT, -1);
                int i13 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string8 = JsonUtils.getString(jSONObject7, "url", r4);
                if (!TextUtils.isEmpty(string8)) {
                    if (i13 == 1 || i13 == 2) {
                        if (i13 == 2 && string8.startsWith("<script")) {
                            this.f58461x.add(string8);
                        } else {
                            C5056e c5056eMo52288a = new C5056e.a(this.f60696a).mo52290b(string8).mo52292b(false).mo52287a(false).m52387h(m52257f() || i13 == 2).mo52288a();
                            if (i12 == 1) {
                                this.f58463z.add(c5056eMo52288a);
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52227a(this.f60697b, "Processed impression URL: " + string8);
                                }
                            } else if (i12 == 2) {
                                this.f58442A.add(c5056eMo52288a);
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52227a(this.f60697b, "Processed viewable MRC50 URL: " + string8);
                                }
                            } else if (i12 == 3) {
                                this.f58443B.add(c5056eMo52288a);
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52227a(this.f60697b, "Processed viewable MRC100 URL: " + string8);
                                }
                            } else if (i12 == 4) {
                                this.f58444C.add(c5056eMo52288a);
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52227a(this.f60697b, "Processed viewable video 50 URL: " + string8);
                                }
                            } else if (i12 == 555) {
                                if (C5030n.m52216a()) {
                                    this.f60698c.m52227a(this.f60697b, "Ignoring processing of OMID URL: " + string8);
                                }
                            } else if (C5030n.m52216a()) {
                                this.f60698c.m52230b(this.f60697b, "Unsupported event tracker: " + jSONObject7);
                            }
                        }
                    } else if (C5030n.m52216a()) {
                        this.f60698c.m52230b(this.f60697b, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i11++;
                r4 = 0;
            }
        }
        if (!StringUtils.isValidString(str)) {
            m52255e();
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Processing VAST video...");
        }
        this.f60696a.m52066i0().m52697a(AbstractC5359zm.m54515a(str, JsonUtils.shallowCopy(this.f58445h), JsonUtils.shallowCopy(this.f58446i), this, this.f60696a));
    }
}
