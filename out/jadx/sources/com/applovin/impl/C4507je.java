package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.je */
/* JADX INFO: loaded from: classes7.dex */
public class C4507je implements Comparable, AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: A */
    private final List f55470A;

    /* JADX INFO: renamed from: B */
    private final List f55471B;

    /* JADX INFO: renamed from: C */
    private final List f55472C;

    /* JADX INFO: renamed from: D */
    private final Map f55473D;

    /* JADX INFO: renamed from: E */
    private final boolean f55474E;

    /* JADX INFO: renamed from: F */
    private final boolean f55475F;

    /* JADX INFO: renamed from: G */
    private final C4919rn f55476G;

    /* JADX INFO: renamed from: H */
    private final boolean f55477H;

    /* JADX INFO: renamed from: I */
    private final String f55478I;

    /* JADX INFO: renamed from: J */
    private final Map f55479J;

    /* JADX INFO: renamed from: a */
    private final C5018j f55480a;

    /* JADX INFO: renamed from: b */
    private final a f55481b;

    /* JADX INFO: renamed from: c */
    private int f55482c;

    /* JADX INFO: renamed from: d */
    private final boolean f55483d;

    /* JADX INFO: renamed from: f */
    private final boolean f55484f;

    /* JADX INFO: renamed from: g */
    private final boolean f55485g;

    /* JADX INFO: renamed from: h */
    private final boolean f55486h;

    /* JADX INFO: renamed from: i */
    private final boolean f55487i;

    /* JADX INFO: renamed from: j */
    private final boolean f55488j;

    /* JADX INFO: renamed from: k */
    private final boolean f55489k;

    /* JADX INFO: renamed from: l */
    private final boolean f55490l;

    /* JADX INFO: renamed from: m */
    private final boolean f55491m;

    /* JADX INFO: renamed from: n */
    private final boolean f55492n;

    /* JADX INFO: renamed from: o */
    private final String f55493o;

    /* JADX INFO: renamed from: p */
    private final String f55494p;

    /* JADX INFO: renamed from: q */
    private String f55495q;

    /* JADX INFO: renamed from: r */
    private String f55496r;

    /* JADX INFO: renamed from: s */
    private final String f55497s;

    /* JADX INFO: renamed from: t */
    private final String f55498t;

    /* JADX INFO: renamed from: u */
    private final String f55499u;

    /* JADX INFO: renamed from: v */
    private final String f55500v;

    /* JADX INFO: renamed from: w */
    private final int f55501w;

    /* JADX INFO: renamed from: x */
    private final List f55502x;

    /* JADX INFO: renamed from: y */
    private final List f55503y;

    /* JADX INFO: renamed from: z */
    private final List f55504z;

    /* JADX INFO: renamed from: com.applovin.impl.je$a */
    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");


        /* JADX INFO: renamed from: a */
        private final String f55510a;

        a(String str) {
            this.f55510a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public String m49053b() {
            return this.f55510a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.je$b */
    /* JADX INFO: loaded from: classes.dex */
    public enum b {
        NOT_SUPPORTED("Not Supported", -65536, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", -65536, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");


        /* JADX INFO: renamed from: a */
        private final String f55517a;

        /* JADX INFO: renamed from: b */
        private final int f55518b;

        /* JADX INFO: renamed from: c */
        private final String f55519c;

        b(String str, int i3, String str2) {
            this.f55517a = str;
            this.f55518b = i3;
            this.f55519c = str2;
        }

        /* JADX INFO: renamed from: b */
        public String m49055b() {
            return this.f55519c;
        }

        /* JADX INFO: renamed from: c */
        public String m49056c() {
            return this.f55517a;
        }

        /* JADX INFO: renamed from: d */
        public int m49057d() {
            return this.f55518b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0244 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0248  */
    /* JADX WARN: Code duplicated, block: B:69:0x025a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0266  */
    /* JADX WARN: Code duplicated, block: B:73:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b9  */
    public C4507je(JSONObject jSONObject, C5018j c5018j) {
        String adapterVersion;
        String strM54460a;
        boolean zEquals;
        String string;
        boolean zIsBeta;
        boolean z2;
        boolean z3;
        int iLastIndexOf;
        String lowerCase;
        Integer numM49982a;
        JSONObject jSONObject2;
        String string2;
        boolean z4;
        this.f55480a = c5018j;
        String string3 = JsonUtils.getString(jSONObject, "name", "");
        this.f55493o = string3;
        this.f55494p = JsonUtils.getString(jSONObject, "display_name", "");
        this.f55495q = JsonUtils.getString(jSONObject, "adapter_class", "");
        this.f55498t = JsonUtils.getString(jSONObject, "latest_adapter_version", "");
        this.f55470A = m49013a(jSONObject);
        Boolean bool = Boolean.FALSE;
        this.f55489k = JsonUtils.getBoolean(jSONObject, "hide_if_missing", bool).booleanValue();
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject, "configuration", new JSONObject());
        this.f55503y = m49014a(jSONObject3, c5018j);
        this.f55492n = JsonUtils.getBoolean(jSONObject3, "java_8_required", bool).booleanValue();
        this.f55474E = JsonUtils.getBoolean(jSONObject3, "has_micro_sdk", bool).booleanValue();
        this.f55475F = JsonUtils.getBoolean(jSONObject3, "hide_initialization_status", bool).booleanValue();
        this.f55471B = JsonUtils.getList(jSONObject3, "live_network_filtering_names", null);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject3, "test_mode", new JSONObject());
        JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "network_names", (JSONObject) null);
        if (jSONObject5 == null || jSONObject5.length() <= 0) {
            this.f55472C = Arrays.asList(string3);
            this.f55473D = null;
        } else {
            ArrayList arrayList = new ArrayList(Arrays.asList(string3));
            HashMap map = new HashMap(jSONObject5.length());
            Iterator<String> itKeys = jSONObject5.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                MaxAdFormat fromString = MaxAdFormat.formatFromString(next);
                String string4 = JsonUtils.getString(jSONObject5, next, null);
                if (fromString != null && !TextUtils.isEmpty(string4)) {
                    arrayList.add(string4);
                    map.put(fromString, string4);
                }
            }
            this.f55472C = arrayList;
            this.f55473D = map;
        }
        JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject, "test_mode", new JSONObject());
        Boolean bool2 = Boolean.TRUE;
        this.f55487i = JsonUtils.getBoolean(jSONObject6, "supported", bool2).booleanValue();
        this.f55488j = JsonUtils.getBoolean(jSONObject, "test_mode_requires_init", Boolean.FALSE).booleanValue();
        this.f55499u = JsonUtils.getString(jSONObject6, PglCryptUtils.KEY_MESSAGE, null);
        this.f55476G = new C4919rn(JsonUtils.getJSONObject(jSONObject3, "tcf_config"), this.f55494p);
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.f55483d = AbstractC5325yp.m54241a(list);
        } else {
            this.f55483d = AbstractC5325yp.m54238a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
        List listEmptyList = Collections.emptyList();
        String str = this.f55495q;
        String string5 = JsonUtils.getString(jSONObject3, "init_adapter_class", null);
        if (string5 != null) {
            this.f55495q = string5;
        }
        MaxAdapter maxAdapterM54458a = AbstractC5351ze.m54458a(str, c5018j);
        if (maxAdapterM54458a != null) {
            this.f55484f = true;
            try {
                try {
                    adapterVersion = maxAdapterM54458a.getAdapterVersion();
                    try {
                        strM54460a = AbstractC5351ze.m54460a(maxAdapterM54458a);
                        try {
                            listEmptyList = m49012a(maxAdapterM54458a, JsonUtils.getBoolean(jSONObject4, "is_mrec_supported", bool2).booleanValue());
                            JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONObject3, "native_ad_view_config", (JSONObject) null);
                            if (jSONObject7 != null) {
                                String string6 = JsonUtils.getString(jSONObject7, "min_adapter_version", null);
                                z4 = string6 == null || AbstractC5325yp.m54196a(adapterVersion, string6) >= 0;
                                try {
                                    string = JsonUtils.getString(jSONObject7, "network_name", null);
                                } catch (Throwable th) {
                                    th = th;
                                    string = null;
                                    C5030n.m52223h("MediatedNetwork", "Failed to load adapter for network " + this.f55493o + ". Please check that you have a compatible network SDK integrated. Error: " + th);
                                    z2 = z4;
                                    zIsBeta = false;
                                    Class<?> cls = Class.forName(this.f55495q);
                                    zEquals = cls.getMethod("loadNativeAd", MaxAdapterResponseParameters.class, Activity.class, MaxNativeAdAdapterListener.class).getDeclaringClass().equals(cls);
                                    this.f55497s = adapterVersion;
                                    this.f55496r = strM54460a;
                                    this.f55502x = listEmptyList;
                                    this.f55490l = zEquals;
                                    this.f55491m = z2;
                                    this.f55500v = string;
                                    this.f55504z = m49015a(jSONObject3, adapterVersion, c5018j);
                                    this.f55486h = AbstractC5325yp.m54238a(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", (JSONObject) null), "adapter_class", ""));
                                    this.f55481b = m49011a();
                                    if (adapterVersion.equals(this.f55498t)) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    this.f55485g = z3;
                                    Context contextM51984m = C5018j.m51984m();
                                    iLastIndexOf = this.f55493o.lastIndexOf("_");
                                    if (iLastIndexOf != -1) {
                                        lowerCase = this.f55493o.toLowerCase().substring(0, iLastIndexOf);
                                    } else {
                                        lowerCase = this.f55493o.toLowerCase();
                                    }
                                    this.f55501w = contextM51984m.getResources().getIdentifier("applovin_ic_mediation_" + lowerCase, "drawable", contextM51984m.getPackageName());
                                    this.f55482c = MaxAdapter.InitializationStatus.NOT_INITIALIZED.getCode();
                                    AppLovinCommunicator.getInstance(contextM51984m).subscribe(this, "adapter_initialization_status");
                                    numM49982a = c5018j.m52005K().m49982a(this.f55495q);
                                    if (numM49982a != null) {
                                        this.f55482c = numM49982a.intValue();
                                    }
                                    jSONObject2 = JsonUtils.getJSONObject(jSONObject3, "amazon_marketplace", (JSONObject) null);
                                    if (jSONObject2 != null) {
                                    }
                                    this.f55477H = false;
                                    this.f55478I = null;
                                    this.f55479J = null;
                                    return;
                                }
                            } else {
                                string = null;
                                z4 = false;
                            }
                            try {
                                z2 = z4;
                                zIsBeta = maxAdapterM54458a.isBeta();
                            } catch (Throwable th2) {
                                th = th2;
                                C5030n.m52223h("MediatedNetwork", "Failed to load adapter for network " + this.f55493o + ". Please check that you have a compatible network SDK integrated. Error: " + th);
                                z2 = z4;
                                zIsBeta = false;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            string = null;
                            z4 = false;
                            C5030n.m52223h("MediatedNetwork", "Failed to load adapter for network " + this.f55493o + ". Please check that you have a compatible network SDK integrated. Error: " + th);
                            z2 = z4;
                            zIsBeta = false;
                            Class<?> cls2 = Class.forName(this.f55495q);
                            zEquals = cls2.getMethod("loadNativeAd", MaxAdapterResponseParameters.class, Activity.class, MaxNativeAdAdapterListener.class).getDeclaringClass().equals(cls2);
                            this.f55497s = adapterVersion;
                            this.f55496r = strM54460a;
                            this.f55502x = listEmptyList;
                            this.f55490l = zEquals;
                            this.f55491m = z2;
                            this.f55500v = string;
                            this.f55504z = m49015a(jSONObject3, adapterVersion, c5018j);
                            this.f55486h = AbstractC5325yp.m54238a(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", (JSONObject) null), "adapter_class", ""));
                            this.f55481b = m49011a();
                            if (adapterVersion.equals(this.f55498t)) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            this.f55485g = z3;
                            Context contextM51984m2 = C5018j.m51984m();
                            iLastIndexOf = this.f55493o.lastIndexOf("_");
                            if (iLastIndexOf != -1) {
                                lowerCase = this.f55493o.toLowerCase().substring(0, iLastIndexOf);
                            } else {
                                lowerCase = this.f55493o.toLowerCase();
                            }
                            this.f55501w = contextM51984m2.getResources().getIdentifier("applovin_ic_mediation_" + lowerCase, "drawable", contextM51984m2.getPackageName());
                            this.f55482c = MaxAdapter.InitializationStatus.NOT_INITIALIZED.getCode();
                            AppLovinCommunicator.getInstance(contextM51984m2).subscribe(this, "adapter_initialization_status");
                            numM49982a = c5018j.m52005K().m49982a(this.f55495q);
                            if (numM49982a != null) {
                                this.f55482c = numM49982a.intValue();
                            }
                            jSONObject2 = JsonUtils.getJSONObject(jSONObject3, "amazon_marketplace", (JSONObject) null);
                            if (jSONObject2 != null) {
                            }
                            this.f55477H = false;
                            this.f55478I = null;
                            this.f55479J = null;
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        strM54460a = "";
                    }
                } catch (Throwable th5) {
                    th = th5;
                    adapterVersion = "";
                    strM54460a = adapterVersion;
                }
                Class<?> cls3 = Class.forName(this.f55495q);
                zEquals = cls3.getMethod("loadNativeAd", MaxAdapterResponseParameters.class, Activity.class, MaxNativeAdAdapterListener.class).getDeclaringClass().equals(cls3);
            } catch (Throwable th6) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("MediatedNetwork", "Failed to check if adapter overrides MaxNativeAdAdapter", th6);
                }
                zEquals = false;
            }
        } else {
            this.f55484f = false;
            adapterVersion = "";
            strM54460a = adapterVersion;
            zEquals = false;
            string = null;
            zIsBeta = false;
            z2 = false;
        }
        this.f55497s = adapterVersion;
        this.f55496r = strM54460a;
        this.f55502x = listEmptyList;
        this.f55490l = zEquals;
        this.f55491m = z2;
        this.f55500v = string;
        this.f55504z = m49015a(jSONObject3, adapterVersion, c5018j);
        this.f55486h = AbstractC5325yp.m54238a(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", (JSONObject) null), "adapter_class", ""));
        this.f55481b = m49011a();
        if (adapterVersion.equals(this.f55498t) || zIsBeta) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f55485g = z3;
        Context contextM51984m3 = C5018j.m51984m();
        iLastIndexOf = this.f55493o.lastIndexOf("_");
        if (iLastIndexOf != -1) {
            lowerCase = this.f55493o.toLowerCase().substring(0, iLastIndexOf);
        } else {
            lowerCase = this.f55493o.toLowerCase();
        }
        this.f55501w = contextM51984m3.getResources().getIdentifier("applovin_ic_mediation_" + lowerCase, "drawable", contextM51984m3.getPackageName());
        this.f55482c = MaxAdapter.InitializationStatus.NOT_INITIALIZED.getCode();
        AppLovinCommunicator.getInstance(contextM51984m3).subscribe(this, "adapter_initialization_status");
        numM49982a = c5018j.m52005K().m49982a(this.f55495q);
        if (numM49982a != null) {
            this.f55482c = numM49982a.intValue();
        }
        jSONObject2 = JsonUtils.getJSONObject(jSONObject3, "amazon_marketplace", (JSONObject) null);
        if (jSONObject2 != null || !this.f55483d) {
            this.f55477H = false;
            this.f55478I = null;
            this.f55479J = null;
            return;
        }
        this.f55477H = true;
        this.f55478I = JsonUtils.getString(jSONObject2, "test_mode_app_id", null);
        JSONObject jSONObject8 = JsonUtils.getJSONObject(jSONObject2, "test_mode_slot_ids", new JSONObject());
        HashMap map2 = new HashMap(jSONObject8.length());
        Iterator<String> itKeys2 = jSONObject8.keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            MaxAdFormat fromString2 = MaxAdFormat.formatFromString(next2);
            JSONObject jSONObject9 = JsonUtils.getJSONObject(jSONObject8, next2, (JSONObject) null);
            if (fromString2 != null && jSONObject9 != null && (string2 = JsonUtils.getString(jSONObject9, CommonUrlParts.UUID, null)) != null) {
                map2.put(fromString2, new C4816p0(string2, jSONObject9, fromString2));
            }
        }
        this.f55479J = map2;
    }

    /* JADX INFO: renamed from: a */
    private a m49011a() {
        a aVar;
        if (!this.f55483d) {
            aVar = this.f55484f ? a.INCOMPLETE_INTEGRATION : a.MISSING;
        } else if (this.f55484f) {
            aVar = a.COMPLETE;
        } else {
            aVar = this.f55486h ? a.MISSING : a.INCOMPLETE_INTEGRATION;
        }
        if (aVar == a.MISSING) {
            return aVar;
        }
        Iterator it = this.f55503y.iterator();
        while (it.hasNext()) {
            if (!((C4400gh) it.next()).m48288c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        Iterator it2 = this.f55504z.iterator();
        while (it2.hasNext()) {
            if (!((C4785o6) it2.next()).m50376c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        return (!this.f55492n || C5018j.m51993w0()) ? aVar : a.INVALID_INTEGRATION;
    }

    /* JADX INFO: renamed from: a */
    private List m49012a(MaxAdapter maxAdapter, boolean z2) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add(MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxRewardedInterstitialAdapter) {
            arrayList.add(MaxAdFormat.REWARDED_INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            if (z2) {
                arrayList.add(MaxAdFormat.MREC);
            }
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add(MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m49013a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    /* JADX INFO: renamed from: a */
    private List m49014a(JSONObject jSONObject, C5018j c5018j) {
        ArrayList arrayList = new ArrayList();
        if (this.f55495q.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter")) {
            C4400gh c4400gh = new C4400gh("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", C5018j.m51984m());
            if (c4400gh.m48288c()) {
                arrayList.add(c4400gh);
            }
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                arrayList.add(new C4400gh(next, jSONObject2.getString(next), C5018j.m51984m()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m49015a(JSONObject jSONObject, String str, C5018j c5018j) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "dependencies", new JSONArray());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "dependencies_v2", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length() + jSONArray2.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C4785o6(jSONObject2, c5018j));
            }
        }
        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, i4, (JSONObject) null);
            if (jSONObject3 != null && C4785o6.m50373a(str, JsonUtils.getString(jSONObject3, "min_adapter_version", null), JsonUtils.getString(jSONObject3, "max_adapter_version", null))) {
                arrayList.add(new C4785o6(jSONObject3, c5018j));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public boolean m49016A() {
        return this.f55484f;
    }

    /* JADX INFO: renamed from: B */
    public boolean m49017B() {
        return this.f55485g;
    }

    /* JADX INFO: renamed from: C */
    public boolean m49018C() {
        return this.f55477H;
    }

    /* JADX INFO: renamed from: D */
    public boolean m49019D() {
        return this.f55492n;
    }

    /* JADX INFO: renamed from: E */
    public boolean m49020E() {
        return this.f55483d;
    }

    /* JADX INFO: renamed from: F */
    public boolean m49021F() {
        return this.f55481b == a.MISSING && this.f55489k;
    }

    /* JADX INFO: renamed from: G */
    public boolean m49022G() {
        return this.f55475F;
    }

    /* JADX INFO: renamed from: H */
    public boolean m49023H() {
        return this.f55490l;
    }

    /* JADX INFO: renamed from: I */
    public boolean m49024I() {
        return this.f55491m;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C4507je c4507je) {
        return this.f55494p.compareToIgnoreCase(c4507je.f55494p);
    }

    /* JADX INFO: renamed from: b */
    public String m49026b() {
        return this.f55495q;
    }

    /* JADX INFO: renamed from: c */
    public String m49027c() {
        return this.f55497s;
    }

    /* JADX INFO: renamed from: d */
    public Map m49028d() {
        return this.f55479J;
    }

    /* JADX INFO: renamed from: e */
    public String m49029e() {
        return this.f55478I;
    }

    /* JADX INFO: renamed from: f */
    public List m49030f() {
        return this.f55504z;
    }

    /* JADX INFO: renamed from: g */
    public String m49031g() {
        return this.f55494p;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    /* JADX INFO: renamed from: h */
    public int m49032h() {
        return this.f55501w;
    }

    /* JADX INFO: renamed from: i */
    public int m49033i() {
        return this.f55482c;
    }

    /* JADX INFO: renamed from: j */
    public final String m49034j() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n---------- ");
        sb.append(this.f55493o);
        sb.append(" ----------");
        sb.append("\nStatus  - ");
        sb.append(this.f55481b.m49053b());
        sb.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb.append((!this.f55483d || TextUtils.isEmpty(this.f55496r)) ? "UNAVAILABLE" : this.f55496r);
        sb.append("\nAdapter - ");
        if (this.f55484f && !TextUtils.isEmpty(this.f55497s)) {
            str = this.f55497s;
        }
        sb.append(str);
        for (C4400gh c4400gh : m49038n()) {
            if (!c4400gh.m48288c()) {
                sb.append("\n* MISSING ");
                sb.append(c4400gh.m48287b());
                sb.append(": ");
                sb.append(c4400gh.m48286a());
            }
        }
        for (C4785o6 c4785o6 : m49030f()) {
            if (!c4785o6.m50376c()) {
                sb.append("\n* MISSING ");
                sb.append(c4785o6.m50375b());
                sb.append(": ");
                sb.append(c4785o6.m50374a());
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: k */
    public String m49035k() {
        return this.f55498t;
    }

    /* JADX INFO: renamed from: l */
    public List m49036l() {
        return this.f55471B;
    }

    /* JADX INFO: renamed from: m */
    public String m49037m() {
        return this.f55493o;
    }

    /* JADX INFO: renamed from: n */
    public List m49038n() {
        return this.f55503y;
    }

    /* JADX INFO: renamed from: o */
    public final C5018j m49039o() {
        return this.f55480a;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.f55495q.equals(string)) {
            this.f55482c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter maxAdapterM54458a = AbstractC5351ze.m54458a(string, this.f55480a);
            if (maxAdapterM54458a != null) {
                String strM54460a = AbstractC5351ze.m54460a(maxAdapterM54458a);
                if (this.f55496r.equals(strM54460a)) {
                    return;
                }
                this.f55496r = strM54460a;
                this.f55480a.m52079q().m51921a(this.f55496r, string);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public String m49040p() {
        return this.f55496r;
    }

    /* JADX INFO: renamed from: q */
    public a m49041q() {
        return this.f55481b;
    }

    /* JADX INFO: renamed from: r */
    public List m49042r() {
        return this.f55502x;
    }

    /* JADX INFO: renamed from: s */
    public List m49043s() {
        return this.f55470A;
    }

    /* JADX INFO: renamed from: t */
    public C4919rn m49044t() {
        return this.f55476G;
    }

    public String toString() {
        return "MediatedNetwork{name=" + this.f55493o + ", displayName=" + this.f55494p + ", sdkAvailable=" + this.f55483d + ", sdkVersion=" + this.f55496r + ", adapterAvailable=" + this.f55484f + ", adapterVersion=" + this.f55497s + "}";
    }

    /* JADX INFO: renamed from: u */
    public List m49045u() {
        return this.f55472C;
    }

    /* JADX INFO: renamed from: v */
    public String m49046v() {
        return this.f55499u;
    }

    /* JADX INFO: renamed from: w */
    public String m49047w() {
        return this.f55500v;
    }

    /* JADX INFO: renamed from: x */
    public Map m49048x() {
        return this.f55473D;
    }

    /* JADX INFO: renamed from: y */
    public b m49049y() {
        if (!this.f55487i) {
            return b.NOT_SUPPORTED;
        }
        a aVar = this.f55481b;
        if (aVar != a.COMPLETE && (aVar != a.INCOMPLETE_INTEGRATION || !m49020E() || !m49016A())) {
            return b.INVALID_INTEGRATION;
        }
        if (this.f55480a.m52070k0().m53594c()) {
            return (this.f55488j && (this.f55482c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.f55482c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) ? b.NOT_INITIALIZED : b.READY;
        }
        return b.DISABLED;
    }

    /* JADX INFO: renamed from: z */
    public boolean m49050z() {
        return this.f55474E;
    }
}
