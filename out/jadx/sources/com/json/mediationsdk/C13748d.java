package com.json.mediationsdk;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.AuctionRequestInstanceInfo;
import com.json.C12918ad;
import com.json.C13293am;
import com.json.C13439el;
import com.json.C13467f5;
import com.json.C13555hj;
import com.json.C13582i9;
import com.json.C13657kb;
import com.json.C13934q2;
import com.json.C13994rp;
import com.json.C14129u4;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13862o4;
import com.json.environment.ContextProvider;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.demandOnly.InterfaceC13765p;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.kursx.smartbook.p211db.model.Word;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.d */
/* JADX INFO: loaded from: classes.dex */
public class C13748d {

    /* JADX INFO: renamed from: A */
    private static C13748d f101429A = new C13748d();

    /* JADX INFO: renamed from: c */
    public static final String f101430c = "auctionId";

    /* JADX INFO: renamed from: d */
    public static final String f101431d = "armData";

    /* JADX INFO: renamed from: e */
    public static final String f101432e = "isAdUnitCapped";

    /* JADX INFO: renamed from: f */
    public static final String f101433f = "settings";

    /* JADX INFO: renamed from: g */
    public static final String f101434g = "waterfall";

    /* JADX INFO: renamed from: h */
    public static final String f101435h = "genericParams";

    /* JADX INFO: renamed from: i */
    public static final String f101436i = "configurations";

    /* JADX INFO: renamed from: j */
    public static final String f101437j = "instances";

    /* JADX INFO: renamed from: k */
    public static final String f101438k = "${AUCTION_LOSS}";

    /* JADX INFO: renamed from: l */
    public static final String f101439l = "${AUCTION_MBR}";

    /* JADX INFO: renamed from: m */
    public static final String f101440m = "${AUCTION_PRICE}";

    /* JADX INFO: renamed from: n */
    public static final String f101441n = "${DYNAMIC_DEMAND_SOURCE}";

    /* JADX INFO: renamed from: o */
    public static final String f101442o = "${INSTANCE}";

    /* JADX INFO: renamed from: p */
    public static final String f101443p = "${INSTANCE_TYPE}";

    /* JADX INFO: renamed from: q */
    public static final String f101444q = "${PLACEMENT_NAME}";

    /* JADX INFO: renamed from: r */
    private static final String f101445r = "adMarkup";

    /* JADX INFO: renamed from: s */
    private static final String f101446s = "dynamicDemandSource";

    /* JADX INFO: renamed from: t */
    private static final String f101447t = "params";

    /* JADX INFO: renamed from: u */
    public static final String f101448u = "dlpl";

    /* JADX INFO: renamed from: v */
    public static final String f101449v = "adUnit";

    /* JADX INFO: renamed from: w */
    public static final String f101450w = "parallelLoad";

    /* JADX INFO: renamed from: x */
    public static final String f101451x = "bidderExclusive";

    /* JADX INFO: renamed from: y */
    public static final String f101452y = "showPriorityEnabled";

    /* JADX INFO: renamed from: z */
    public static final boolean f101453z = false;

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f101454a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    private final InterfaceC13358ce f101455b = C13439el.m94407N().mo94422f();

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.d$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f101456a;

        /* JADX INFO: renamed from: b */
        private List<C13467f5> f101457b;

        /* JADX INFO: renamed from: c */
        private C13467f5 f101458c;

        /* JADX INFO: renamed from: d */
        private JSONObject f101459d;

        /* JADX INFO: renamed from: e */
        private JSONObject f101460e;

        /* JADX INFO: renamed from: f */
        private int f101461f;

        /* JADX INFO: renamed from: g */
        private String f101462g;

        /* JADX INFO: renamed from: h */
        private InterfaceC13862o4 f101463h;

        public a(String str) {
            this.f101456a = str;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC13765p m96264a(String str) {
            InterfaceC13862o4 interfaceC13862o4 = this.f101463h;
            return interfaceC13862o4 != null ? interfaceC13862o4.mo97191a(str) : new InterfaceC13765p.b();
        }

        /* JADX INFO: renamed from: a */
        public String m96265a() {
            return this.f101456a;
        }

        /* JADX INFO: renamed from: b */
        public JSONObject m96266b() {
            return this.f101460e;
        }

        /* JADX INFO: renamed from: c */
        public int m96267c() {
            return this.f101461f;
        }

        /* JADX INFO: renamed from: d */
        public String m96268d() {
            return this.f101462g;
        }

        /* JADX INFO: renamed from: e */
        public C13467f5 m96269e() {
            return this.f101458c;
        }

        /* JADX INFO: renamed from: f */
        public JSONObject m96270f() {
            return this.f101459d;
        }

        /* JADX INFO: renamed from: g */
        public InterfaceC13862o4 m96271g() {
            return this.f101463h;
        }

        /* JADX INFO: renamed from: h */
        public List<C13467f5> m96272h() {
            return this.f101457b;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.d$b */
    static class b implements Runnable {

        /* JADX INFO: renamed from: d */
        private static final int f101464d = 15000;

        /* JADX INFO: renamed from: a */
        private String f101465a;

        /* JADX INFO: renamed from: b */
        private String f101466b;

        /* JADX INFO: renamed from: c */
        private String f101467c;

        public b(String str, String str2, String str3) {
            this.f101465a = str;
            this.f101466b = str2;
            this.f101467c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f101465a + Word.TAGS_SPLITTER + this.f101466b + Word.TAGS_SPLITTER + this.f101467c;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f101467c).openConnection()));
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                httpURLConnection.disconnect();
                if (responseCode != 200 && responseCode != 204) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
                    jSONObject.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
                    jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
                    jSONObject.put("errorCode", responseCode);
                    jSONObject.put("reason", responseMessage);
                    C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.TROUBLESHOOTING_FAILED_TO_SEND_AUCTION_URL, jSONObject));
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("Send auction url failed with params - " + str + Word.TAGS_SPLITTER + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.d$c */
    /* JADX INFO: loaded from: classes3.dex */
    private enum c {
        NOT_SECURE,
        SECURE
    }

    /* JADX INFO: renamed from: a */
    private c m96244a() {
        c cVar = c.SECURE;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                return cVar;
            }
        } else if (i3 >= 23 && (ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & 134217728) == 0) {
            return cVar;
        }
        return c.NOT_SECURE;
    }

    /* JADX INFO: renamed from: a */
    private String m96245a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double d3 = Double.parseDouble(str);
        double d4 = Double.parseDouble(str2);
        return d4 == 0.0d ? "" : String.valueOf(Math.round((d3 / d4) * 1000.0d) / 1000.0d);
    }

    /* JADX INFO: renamed from: b */
    public static C13748d m96246b() {
        return f101429A;
    }

    /* JADX INFO: renamed from: a */
    public a m96247a(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(strOptString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(strOptString);
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject.has("settings")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
            aVar.f101458c = new C13467f5(jSONObject2);
            jSONObjectOptJSONObject = jSONObject2.has(f101431d) ? jSONObject2.optJSONObject(f101431d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f101459d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has("configurations")) {
                aVar.f101460e = jSONObject2.optJSONObject("configurations");
            }
            if (jSONObject2.has(f101437j)) {
                aVar.f101463h = new InterfaceC13862o4.a(jSONObject2.optJSONObject(f101437j));
            }
        }
        aVar.f101457b = new ArrayList();
        if (jSONObject.has(f101434g)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f101434g);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                C13467f5 c13467f5 = new C13467f5(jSONArray.getJSONObject(i3), i3, jSONObjectOptJSONObject);
                if (!c13467f5.m94614l()) {
                    aVar.f101461f = 1002;
                    aVar.f101462g = "waterfall " + i3;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i3 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f101457b.add(c13467f5);
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public String m96248a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception " + e3.getMessage());
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m96249a(String str, int i3, C13467f5 c13467f5, String str2, String str3, String str4) {
        String strM94610h = c13467f5.m94610h();
        return m96250a(str, c13467f5.m94605c(), i3, m96246b().m96255c(c13467f5.m94612j()), strM94610h, m96246b().m96245a(strM94610h, str2), str3, str4);
    }

    /* JADX INFO: renamed from: a */
    public String m96250a(String str, String str2, int i3, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f101440m, str4).replace(f101438k, str6).replace(f101439l, str5).replace(f101442o, str2).replace(f101443p, Integer.toString(i3)).replace(f101441n, str3).replace(f101444q, str7);
    }

    /* JADX INFO: renamed from: a */
    JSONObject m96251a(AuctionRequestParams auctionRequestParams) throws JSONException {
        boolean z2;
        boolean z3;
        ISBannerSize iSBannerSize;
        IronSource.AD_UNIT ad_unitM96422c = auctionRequestParams.m96422c();
        boolean isEncryptedResponse = auctionRequestParams.getIsEncryptedResponse();
        Map<String, Object> mapM96431g = auctionRequestParams.m96431g();
        List<String> listM96434k = auctionRequestParams.m96434k();
        C13770h auctionHistory = auctionRequestParams.getAuctionHistory();
        int sessionDepth = auctionRequestParams.getSessionDepth();
        ISBannerSize iSBannerSize2 = auctionRequestParams.getCom.ironsource.d6.u java.lang.String();
        IronSourceSegment ironSourceSegment = auctionRequestParams.getCom.ironsource.u3.i java.lang.String();
        boolean testSuiteLaunched = auctionRequestParams.getTestSuiteLaunched();
        boolean useTestAds = auctionRequestParams.getUseTestAds();
        ArrayList<AuctionRequestInstanceInfo> arrayListM96433j = auctionRequestParams.m96433j();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = mapM96431g.keySet().iterator();
        while (true) {
            z2 = testSuiteLaunched;
            z3 = isEncryptedResponse;
            String strMo95613a = "";
            iSBannerSize = iSBannerSize2;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Iterator<String> it2 = it;
            JSONObject jSONObject3 = new JSONObject();
            IronSourceSegment ironSourceSegment2 = ironSourceSegment;
            jSONObject3.put(C12918ad.f95474n0, 2);
            jSONObject3.put(C12918ad.f95450e0, new JSONObject((Map) mapM96431g.get(next)));
            if (auctionHistory != null) {
                strMo95613a = auctionHistory.mo95613a(next);
            }
            jSONObject3.put(C12918ad.f95480q0, strMo95613a);
            jSONObject3.put("ts", useTestAds ? 1 : 0);
            jSONObject2.put(next, jSONObject3);
            testSuiteLaunched = z2;
            isEncryptedResponse = z3 ? 1 : 0;
            iSBannerSize2 = iSBannerSize;
            it = it2;
            ironSourceSegment = ironSourceSegment2;
        }
        IronSourceSegment ironSourceSegment3 = ironSourceSegment;
        for (String str : listM96434k) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(C12918ad.f95474n0, 1);
            jSONObject4.put(C12918ad.f95480q0, auctionHistory != null ? auctionHistory.mo95613a(str) : "");
            jSONObject2.put(str, jSONObject4);
        }
        for (AuctionRequestInstanceInfo auctionRequestInstanceInfo : arrayListM96433j) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(C12918ad.f95474n0, auctionRequestInstanceInfo.m99019e() ? 2 : 1);
            Map<String, Object> mapM99020f = auctionRequestInstanceInfo.m99020f();
            if (!mapM99020f.isEmpty()) {
                jSONObject5.put(C12918ad.f95450e0, new JSONObject(mapM99020f));
            }
            jSONObject5.put(C12918ad.f95480q0, auctionHistory != null ? auctionHistory.mo95613a(auctionRequestInstanceInfo.m99021g()) : "");
            jSONObject5.put("ts", useTestAds ? 1 : 0);
            if (!auctionRequestInstanceInfo.getPlumbus().isEmpty()) {
                jSONObject5.put(f101448u, auctionRequestInstanceInfo.getPlumbus());
            }
            jSONObject2.put(auctionRequestInstanceInfo.m99021g(), jSONObject5);
        }
        jSONObject.put(C12918ad.f95472m0, jSONObject2);
        if (auctionRequestParams.getIsOneFlow()) {
            jSONObject.put(C12918ad.f95454f1, 1);
        }
        if (auctionRequestParams.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DEMAND_ONLY java.lang.String()) {
            jSONObject.put("do", 1);
        }
        JSONObject jSONObjectM98484a = new C14129u4(C13934q2.m97565a(ad_unitM96422c)).m98484a();
        m96253a(jSONObjectM98484a, false);
        jSONObjectM98484a.put(C12918ad.f95476o0, sessionDepth);
        jSONObjectM98484a.put(C12918ad.f95478p0, m96244a().ordinal());
        if (ironSourceSegment3 != null) {
            jSONObjectM98484a.put(C12918ad.f95420R0, ironSourceSegment3.toJson());
        }
        jSONObject.put(C12918ad.f95465j0, jSONObjectM98484a);
        if (iSBannerSize != null) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(C12918ad.f95456g0, iSBannerSize.getDescription());
            jSONObject6.put(C12918ad.f95462i0, iSBannerSize.getWidth());
            jSONObject6.put(C12918ad.f95459h0, iSBannerSize.getHeight());
            jSONObject.put(C12918ad.f95453f0, jSONObject6);
        }
        jSONObject.put(C12918ad.f95438a0, ad_unitM96422c.toString());
        if (auctionRequestParams.getAdFormat() != null) {
            jSONObject.put("adf", auctionRequestParams.getAdFormat());
        }
        if (auctionRequestParams.getAdUnitId() != null) {
            jSONObject.put("mediationAdUnitId", auctionRequestParams.getAdUnitId());
        }
        if (auctionRequestParams.getCom.ironsource.ad.d0 java.lang.String() != null) {
            jSONObject.put(C12918ad.f95447d0, auctionRequestParams.getCom.ironsource.ad.d0 java.lang.String());
        }
        jSONObject.put(C12918ad.f95468k0, !z3 ? 1 : 0);
        Object objRemove = jSONObjectM98484a.remove(C12918ad.f95442b1);
        if (objRemove != null) {
            jSONObject.put(C12918ad.f95442b1, objRemove);
        }
        if (z2) {
            jSONObject.put(C12918ad.f95436Z0, 1);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m96252a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    /* JADX INFO: renamed from: a */
    public void m96253a(JSONObject jSONObject, boolean z2) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(C12918ad.f95424T0)) || !this.f101454a.compareAndSet(false, true)) {
            return;
        }
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.getMediationAdditionalData(z2, true, -1)));
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m96254b(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        map.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception " + e3.getMessage());
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public String m96255c(String str) {
        String string = "";
        try {
            if (TextUtils.isEmpty(str) || !C13555hj.m95200a(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject2);
            if (!jSONObject2.has("dynamicDemandSource")) {
                return "";
            }
            string = jSONObject2.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + string);
            return string;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception " + e3.getMessage());
            return string;
        }
    }
}
