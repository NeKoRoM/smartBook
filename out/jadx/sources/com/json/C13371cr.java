package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.json.environment.StringUtils;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.InterstitialPlacement;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.cr */
/* JADX INFO: loaded from: classes8.dex */
public class C13371cr {

    /* JADX INFO: renamed from: A */
    protected static final boolean f99610A = false;

    /* JADX INFO: renamed from: A0 */
    protected static final String f99611A0 = "parallelInit";

    /* JADX INFO: renamed from: A1 */
    protected static final String f99612A1 = "adSourceName";

    /* JADX INFO: renamed from: B */
    protected static final int f99613B = 60;

    /* JADX INFO: renamed from: B0 */
    protected static final String f99614B0 = "waitUntilAllProvidersFinishInit";

    /* JADX INFO: renamed from: B1 */
    protected static final String f99615B1 = "providerNetworkKey";

    /* JADX INFO: renamed from: C */
    protected static final int f99616C = 10000;

    /* JADX INFO: renamed from: C0 */
    protected static final String f99617C0 = "sharedManagersThread";

    /* JADX INFO: renamed from: C1 */
    protected static final String f99618C1 = "spId";

    /* JADX INFO: renamed from: D */
    protected static final int f99619D = 10000;

    /* JADX INFO: renamed from: D0 */
    protected static final String f99620D0 = "parallelLoad";

    /* JADX INFO: renamed from: D1 */
    protected static final String f99621D1 = "mpis";

    /* JADX INFO: renamed from: E */
    protected static final int f99622E = -1;

    /* JADX INFO: renamed from: E0 */
    protected static final String f99623E0 = "bidderExclusive";

    /* JADX INFO: renamed from: E1 */
    protected static final String f99624E1 = "auction";

    /* JADX INFO: renamed from: F */
    protected static final int f99625F = 5000;

    /* JADX INFO: renamed from: F0 */
    protected static final String f99626F0 = "adapterTimeOutInSeconds";

    /* JADX INFO: renamed from: F1 */
    protected static final String f99627F1 = "auctionData";

    /* JADX INFO: renamed from: G */
    protected static final int f99628G = 3;

    /* JADX INFO: renamed from: G0 */
    protected static final String f99629G0 = "atim";

    /* JADX INFO: renamed from: G1 */
    protected static final String f99630G1 = "auctioneerURL";

    /* JADX INFO: renamed from: H */
    protected static final int f99631H = 3;

    /* JADX INFO: renamed from: H0 */
    protected static final String f99632H0 = "bannerInterval";

    /* JADX INFO: renamed from: H1 */
    protected static final String f99633H1 = "extAuctioneerURL";

    /* JADX INFO: renamed from: I */
    protected static final int f99634I = 3;

    /* JADX INFO: renamed from: I0 */
    protected static final String f99635I0 = "isOneFlow";

    /* JADX INFO: renamed from: I1 */
    protected static final String f99636I1 = "objectPerWaterfall";

    /* JADX INFO: renamed from: J */
    protected static final int f99637J = 0;

    /* JADX INFO: renamed from: J0 */
    protected static final String f99638J0 = "expiredDurationInMinutes";

    /* JADX INFO: renamed from: J1 */
    protected static final String f99639J1 = "minTimeBeforeFirstAuction";

    /* JADX INFO: renamed from: K */
    protected static final int f99640K = 2;

    /* JADX INFO: renamed from: K0 */
    protected static final String f99641K0 = "server";

    /* JADX INFO: renamed from: K1 */
    protected static final String f99642K1 = "timeToWaitBeforeAuction";

    /* JADX INFO: renamed from: L */
    protected static final int f99643L = 15;

    /* JADX INFO: renamed from: L0 */
    protected static final String f99644L0 = "publisher";

    /* JADX INFO: renamed from: L1 */
    protected static final String f99645L1 = "timeToWaitBeforeLoad";

    /* JADX INFO: renamed from: M */
    protected static final long f99646M = 10000;

    /* JADX INFO: renamed from: M0 */
    protected static final String f99647M0 = "console";

    /* JADX INFO: renamed from: M1 */
    protected static final String f99648M1 = "auctionRetryInterval";

    /* JADX INFO: renamed from: N */
    protected static final boolean f99649N = false;

    /* JADX INFO: renamed from: N0 */
    protected static final String f99650N0 = "sendUltraEvents";

    /* JADX INFO: renamed from: N1 */
    protected static final String f99651N1 = "isLoadWhileShow";

    /* JADX INFO: renamed from: O */
    protected static final long f99652O = 3000;

    /* JADX INFO: renamed from: O0 */
    protected static final String f99653O0 = "sendEventsToggle";

    /* JADX INFO: renamed from: O1 */
    protected static final String f99654O1 = "auctionTrials";

    /* JADX INFO: renamed from: P */
    protected static final boolean f99655P = false;

    /* JADX INFO: renamed from: P0 */
    protected static final String f99656P0 = "eventsCompression";

    /* JADX INFO: renamed from: P1 */
    protected static final String f99657P1 = "auctionTimeout";

    /* JADX INFO: renamed from: Q */
    protected static final boolean f99658Q = false;

    /* JADX INFO: renamed from: Q0 */
    protected static final String f99659Q0 = "eventsCompressionLevel";

    /* JADX INFO: renamed from: Q1 */
    protected static final String f99660Q1 = "auctionSavedHistory";

    /* JADX INFO: renamed from: R */
    protected static final int f99661R = 30000;

    /* JADX INFO: renamed from: R0 */
    protected static final String f99662R0 = "serverEventsURL";

    /* JADX INFO: renamed from: R1 */
    protected static final String f99663R1 = "disableLoadWhileShowSupportFor";

    /* JADX INFO: renamed from: S */
    protected static final int f99664S = -1;

    /* JADX INFO: renamed from: S0 */
    protected static final String f99665S0 = "serverEventsType";

    /* JADX INFO: renamed from: S1 */
    protected static final String f99666S1 = "timeToDeleteOldWaterfallAfterAuction";

    /* JADX INFO: renamed from: T */
    protected static final int f99667T = 5000;

    /* JADX INFO: renamed from: T0 */
    protected static final String f99668T0 = "backupThreshold";

    /* JADX INFO: renamed from: T1 */
    protected static final String f99669T1 = "compressAuctionRequest";

    /* JADX INFO: renamed from: U */
    protected static final int f99670U = 1;

    /* JADX INFO: renamed from: U0 */
    protected static final String f99671U0 = "maxNumberOfEvents";

    /* JADX INFO: renamed from: U1 */
    protected static final String f99672U1 = "compressAuctionResponse";

    /* JADX INFO: renamed from: V */
    protected static final boolean f99673V = false;

    /* JADX INFO: renamed from: V0 */
    protected static final String f99674V0 = "maxEventsPerBatch";

    /* JADX INFO: renamed from: V1 */
    protected static final String f99675V1 = "encryptionVersion";

    /* JADX INFO: renamed from: W */
    protected static final int f99676W = 15000;

    /* JADX INFO: renamed from: W0 */
    protected static final String f99677W0 = "optOut";

    /* JADX INFO: renamed from: W1 */
    protected static final String f99678W1 = "shouldSendBannerBURLFromImpression";

    /* JADX INFO: renamed from: X */
    protected static final int f99679X = 15000;

    /* JADX INFO: renamed from: X0 */
    protected static final String f99680X0 = "optIn";

    /* JADX INFO: renamed from: X1 */
    protected static final String f99681X1 = "impressionTimeout";

    /* JADX INFO: renamed from: Y */
    protected static final String f99682Y = "providerOrder";

    /* JADX INFO: renamed from: Y0 */
    protected static final String f99683Y0 = "triggerEvents";

    /* JADX INFO: renamed from: Y1 */
    protected static final String f99684Y1 = "optInKeys";

    /* JADX INFO: renamed from: Z */
    protected static final String f99685Z = "providerSettings";

    /* JADX INFO: renamed from: Z0 */
    protected static final String f99686Z0 = "nonConnectivityEvents";

    /* JADX INFO: renamed from: Z1 */
    protected static final String f99687Z1 = "tokenGenericParams";

    /* JADX INFO: renamed from: a0 */
    protected static final String f99688a0 = "configurations";

    /* JADX INFO: renamed from: a1 */
    protected static final String f99689a1 = "shouldSendPublisherLogsOnUIThread";

    /* JADX INFO: renamed from: a2 */
    protected static final String f99690a2 = "compressToken";

    /* JADX INFO: renamed from: b0 */
    protected static final String f99691b0 = "genericParams";

    /* JADX INFO: renamed from: b1 */
    protected static final String f99692b1 = "pixel";

    /* JADX INFO: renamed from: b2 */
    protected static final String f99693b2 = "compressExternalToken";

    /* JADX INFO: renamed from: c0 */
    protected static final String f99694c0 = "adUnits";

    /* JADX INFO: renamed from: c1 */
    protected static final String f99695c1 = "pixelEventsUrl";

    /* JADX INFO: renamed from: c2 */
    protected static final String f99696c2 = "instanceType";

    /* JADX INFO: renamed from: d0 */
    protected static final String f99697d0 = "providerLoadName";

    /* JADX INFO: renamed from: d1 */
    protected static final String f99698d1 = "pixelEventsEnabled";

    /* JADX INFO: renamed from: d2 */
    protected static final String f99699d2 = "maxAdsPerSession";

    /* JADX INFO: renamed from: e0 */
    protected static final String f99700e0 = "application";

    /* JADX INFO: renamed from: e1 */
    protected static final String f99701e1 = "placements";

    /* JADX INFO: renamed from: e2 */
    protected static final String f99702e2 = "reward";

    /* JADX INFO: renamed from: f0 */
    protected static final String f99703f0 = "rewardedVideo";

    /* JADX INFO: renamed from: f1 */
    protected static final String f99704f1 = "placementId";

    /* JADX INFO: renamed from: f2 */
    protected static final String f99705f2 = "name";

    /* JADX INFO: renamed from: g0 */
    protected static final String f99706g0 = "interstitial";

    /* JADX INFO: renamed from: g1 */
    protected static final String f99707g1 = "placementName";

    /* JADX INFO: renamed from: g2 */
    protected static final String f99708g2 = "amount";

    /* JADX INFO: renamed from: h0 */
    protected static final String f99709h0 = "banner";

    /* JADX INFO: renamed from: h1 */
    protected static final String f99710h1 = "delivery";

    /* JADX INFO: renamed from: h2 */
    protected static final String f99711h2 = "bannerRefreshRate";

    /* JADX INFO: renamed from: i0 */
    protected static final String f99712i0 = "nativeAd";

    /* JADX INFO: renamed from: i1 */
    protected static final String f99713i1 = "isDefault";

    /* JADX INFO: renamed from: i2 */
    protected static final String f99714i2 = "protocolVersion";

    /* JADX INFO: renamed from: j0 */
    protected static final String f99715j0 = "integration";

    /* JADX INFO: renamed from: j1 */
    protected static final String f99716j1 = "capping";

    /* JADX INFO: renamed from: j2 */
    protected static final String f99717j2 = "adFormats";

    /* JADX INFO: renamed from: k0 */
    protected static final String f99718k0 = "loggers";

    /* JADX INFO: renamed from: k1 */
    protected static final String f99719k1 = "pacing";

    /* JADX INFO: renamed from: k2 */
    protected static final String f99720k2 = "adUnits";

    /* JADX INFO: renamed from: l */
    public static final String f99721l = "appKey";

    /* JADX INFO: renamed from: l0 */
    protected static final String f99722l0 = "segment";

    /* JADX INFO: renamed from: l1 */
    protected static final String f99723l1 = "enabled";

    /* JADX INFO: renamed from: l2 */
    protected static final String f99724l2 = "rewarded";

    /* JADX INFO: renamed from: m */
    public static final String f99725m = "userId";

    /* JADX INFO: renamed from: m0 */
    protected static final String f99726m0 = "events";

    /* JADX INFO: renamed from: m1 */
    protected static final String f99727m1 = "maxImpressions";

    /* JADX INFO: renamed from: n */
    public static final String f99728n = "response";

    /* JADX INFO: renamed from: n0 */
    protected static final String f99729n0 = "crashReporter";

    /* JADX INFO: renamed from: n1 */
    protected static final String f99730n1 = "numOfSeconds";

    /* JADX INFO: renamed from: o */
    protected static final String f99731o = "error";

    /* JADX INFO: renamed from: o0 */
    protected static final String f99732o0 = "token";

    /* JADX INFO: renamed from: o1 */
    protected static final String f99733o1 = "unit";

    /* JADX INFO: renamed from: p */
    protected static final int f99734p = 3;

    /* JADX INFO: renamed from: p0 */
    protected static final String f99735p0 = "external";

    /* JADX INFO: renamed from: p1 */
    protected static final String f99736p1 = "virtualItemName";

    /* JADX INFO: renamed from: q */
    protected static final boolean f99737q = false;

    /* JADX INFO: renamed from: q0 */
    protected static final String f99738q0 = "mediationTypes";

    /* JADX INFO: renamed from: q1 */
    protected static final String f99739q1 = "virtualItemCount";

    /* JADX INFO: renamed from: r */
    protected static final boolean f99740r = true;

    /* JADX INFO: renamed from: r0 */
    protected static final String f99741r0 = "providerDefaultInstance";

    /* JADX INFO: renamed from: r1 */
    protected static final String f99742r1 = "uuidEnabled";

    /* JADX INFO: renamed from: s */
    protected static final boolean f99743s = true;

    /* JADX INFO: renamed from: s0 */
    protected static final String f99744s0 = "testSuite";

    /* JADX INFO: renamed from: s1 */
    protected static final String f99745s1 = "abt";

    /* JADX INFO: renamed from: t */
    protected static final int f99746t = 2;

    /* JADX INFO: renamed from: t0 */
    protected static final String f99747t0 = "controllerUrl";

    /* JADX INFO: renamed from: t1 */
    protected static final String f99748t1 = "delayLoadFailure";

    /* JADX INFO: renamed from: u */
    protected static final int f99749u = 2;

    /* JADX INFO: renamed from: u0 */
    protected static final String f99750u0 = "AdQuality";

    /* JADX INFO: renamed from: u1 */
    protected static final String f99751u1 = "keysToInclude";

    /* JADX INFO: renamed from: v */
    protected static final int f99752v = 1;

    /* JADX INFO: renamed from: v0 */
    protected static final String f99753v0 = "initSDK";

    /* JADX INFO: renamed from: v1 */
    protected static final String f99754v1 = "reporterURL";

    /* JADX INFO: renamed from: w */
    protected static final int f99755w = 1;

    /* JADX INFO: renamed from: w0 */
    protected static final String f99756w0 = "settings";

    /* JADX INFO: renamed from: w1 */
    protected static final String f99757w1 = "reporterKeyword";

    /* JADX INFO: renamed from: x */
    protected static final boolean f99758x = true;

    /* JADX INFO: renamed from: x0 */
    protected static final String f99759x0 = "collectBiddingDataTimeout";

    /* JADX INFO: renamed from: x1 */
    protected static final String f99760x1 = "includeANR";

    /* JADX INFO: renamed from: y */
    protected static final boolean f99761y = false;

    /* JADX INFO: renamed from: y0 */
    protected static final String f99762y0 = "collectBiddingDataAsyncEnabled";

    /* JADX INFO: renamed from: y1 */
    protected static final String f99763y1 = "timeout";

    /* JADX INFO: renamed from: z */
    protected static final boolean f99764z = false;

    /* JADX INFO: renamed from: z0 */
    protected static final String f99765z0 = "providers";

    /* JADX INFO: renamed from: z1 */
    protected static final String f99766z1 = "setIgnoreDebugger";

    /* JADX INFO: renamed from: a */
    private C13956qo f99767a;

    /* JADX INFO: renamed from: b */
    private C14075so f99768b;

    /* JADX INFO: renamed from: c */
    private C13735m8 f99769c;

    /* JADX INFO: renamed from: d */
    private String f99770d;

    /* JADX INFO: renamed from: e */
    private String f99771e;

    /* JADX INFO: renamed from: f */
    private JSONObject f99772f;

    /* JADX INFO: renamed from: g */
    private Context f99773g;

    /* JADX INFO: renamed from: h */
    private a f99774h;

    /* JADX INFO: renamed from: i */
    private InterfaceC13946qe.a f99775i;

    /* JADX INFO: renamed from: j */
    private boolean f99776j;

    /* JADX INFO: renamed from: k */
    private C14247xb f99777k;

    /* JADX INFO: renamed from: com.ironsource.cr$a */
    /* JADX INFO: loaded from: classes11.dex */
    public enum a {
        NOT_SET("0"),
        CACHE("1"),
        SERVER("2");


        /* JADX INFO: renamed from: a */
        private final String f99782a;

        a(String str) {
            this.f99782a = str;
        }

        /* JADX INFO: renamed from: a */
        public String m94113a() {
            return this.f99782a;
        }
    }

    public C13371cr(Context context, String str, String str2, String str3) {
        this.f99774h = a.NOT_SET;
        this.f99776j = false;
        this.f99773g = context;
        this.f99775i = C13439el.m94402I().mo94429m();
        try {
            this.f99772f = TextUtils.isEmpty(str3) ? new JSONObject() : new JSONObject(str3);
            this.f99776j = m94098n();
            m94101s();
            m94099q();
            m94100r();
            this.f99770d = TextUtils.isEmpty(str) ? "" : str;
            this.f99771e = TextUtils.isEmpty(str2) ? "" : str2;
            m94085b(this.f99772f);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            m94079a();
        }
    }

    public C13371cr(C13371cr c13371cr) {
        this.f99774h = a.NOT_SET;
        this.f99776j = false;
        try {
            this.f99773g = c13371cr.m94089d();
            this.f99772f = new JSONObject(c13371cr.f99772f.toString());
            this.f99770d = c13371cr.f99770d;
            this.f99771e = c13371cr.f99771e;
            this.f99776j = c13371cr.f99776j;
            this.f99767a = c13371cr.m94109j();
            this.f99768b = c13371cr.m94110k();
            this.f99769c = c13371cr.m94103c();
            this.f99774h = c13371cr.m94107h();
            this.f99775i = C13439el.m94402I().mo94429m();
            m94085b(this.f99772f);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m94079a();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m94074a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i3) {
        int iOptInt = 0;
        if (jSONObject.has(str)) {
            iOptInt = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            iOptInt = jSONObject2.optInt(str, 0);
        }
        return iOptInt == 0 ? i3 : iOptInt;
    }

    /* JADX INFO: renamed from: a */
    private long m94075a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j3) {
        long jOptLong;
        if (jSONObject.has(str)) {
            jOptLong = jSONObject.optLong(str, 0L);
        } else {
            jOptLong = jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        }
        return jOptLong == 0 ? j3 : jOptLong;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[PHI: r7
      0x0036: PHI (r7v3 com.ironsource.go) = (r7v1 com.ironsource.go), (r7v2 com.ironsource.go) binds: [B:10:0x0034, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    private C13368co m94076a(JSONObject jSONObject) {
        EnumC13523go enumC13523go = null;
        if (jSONObject == null) {
            return null;
        }
        C13368co.b bVar = new C13368co.b();
        bVar.m94064a(jSONObject.optBoolean("delivery", true));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("capping");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString(f99733o1);
            if (!TextUtils.isEmpty(strOptString)) {
                EnumC13523go enumC13523go2 = EnumC13523go.PER_DAY;
                if (enumC13523go2.toString().equals(strOptString)) {
                    enumC13523go = enumC13523go2;
                } else {
                    enumC13523go2 = EnumC13523go.PER_HOUR;
                    if (enumC13523go2.toString().equals(strOptString)) {
                        enumC13523go = enumC13523go2;
                    }
                }
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(f99727m1, 0);
            bVar.m94066a(jSONObjectOptJSONObject.optBoolean("enabled", false) && iOptInt > 0, enumC13523go, iOptInt);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("pacing");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt2 = jSONObjectOptJSONObject2.optInt(f99730n1, 0);
            bVar.m94065a(jSONObjectOptJSONObject2.optBoolean("enabled", false) && iOptInt2 > 0, iOptInt2);
        }
        return bVar.m94067a();
    }

    /* JADX INFO: renamed from: a */
    public static a m94077a(C13371cr c13371cr) {
        return c13371cr != null ? c13371cr.m94107h() : a.NOT_SET;
    }

    /* JADX INFO: renamed from: a */
    private String m94078a(String str) {
        try {
            JSONObject jSONObjectM94088c = m94088c(m94088c(m94088c(m94088c(this.f99772f, "configurations"), "adFormats"), str), C13971r2.f102796c);
            if (jSONObjectM94088c == null) {
                return null;
            }
            Iterator<String> itKeys = jSONObjectM94088c.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectM94088c2 = m94088c(jSONObjectM94088c, next);
                if (jSONObjectM94088c2 != null && jSONObjectM94088c2.optBoolean(f99713i1)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94079a() {
        this.f99772f = new JSONObject();
        this.f99770d = "";
        this.f99771e = "";
        this.f99767a = new C13956qo();
        this.f99768b = C14075so.m98262c();
        this.f99769c = new C13735m8.Builder().m96125a();
        this.f99775i = C13439el.m94402I().mo94429m();
        m94085b(this.f99772f);
    }

    /* JADX INFO: renamed from: a */
    private boolean m94080a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z2) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z2);
        }
        return jSONObject2.has(str) ? jSONObject2.optBoolean(str, z2) : z2;
    }

    /* JADX INFO: renamed from: a */
    private int[] m94081a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArrayOptJSONArray.length()];
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            iArr[i3] = jSONArrayOptJSONArray.optInt(i3);
        }
        return iArr;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static C14080st m94082b(@Nullable C13371cr c13371cr) {
        return (c13371cr == null || !c13371cr.m94112p()) ? C14080st.m98295a() : c13371cr.m94103c().getApplicationConfigurations().m98361j();
    }

    /* JADX INFO: renamed from: b */
    private String m94083b() {
        return this.f99776j ? "adFormats" : C13971r2.f102796c;
    }

    /* JADX INFO: renamed from: b */
    private JSONArray m94084b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        if (!this.f99776j) {
            return jSONObject.optJSONArray(str);
        }
        JSONObject jSONObjectM94088c = m94088c(jSONObject, str);
        String strM94078a = m94078a(str);
        if (jSONObjectM94088c == null || strM94078a == null) {
            return null;
        }
        return jSONObjectM94088c.optJSONArray(strM94078a);
    }

    /* JADX INFO: renamed from: b */
    private void m94085b(@NotNull JSONObject jSONObject) {
        this.f99777k = new C14247xb(jSONObject.optJSONObject(C13672kq.f100974d));
    }

    /* JADX INFO: renamed from: b */
    private boolean m94086b(String str) {
        return this.f99768b.m98266a("Mediation") && StringUtils.toLowerCase("IronSource").equals(StringUtils.toLowerCase(str));
    }

    /* JADX INFO: renamed from: c */
    private C13345c1 m94087c(JSONObject jSONObject) {
        C13345c1 c13345c1 = new C13345c1();
        JSONObject jSONObjectM94088c = m94088c(jSONObject, "AdQuality");
        if (jSONObjectM94088c != null) {
            c13345c1.m93787a(jSONObjectM94088c.optBoolean(f99753v0));
        }
        return c13345c1;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    private JSONObject m94088c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private Context m94089d() {
        return this.f99773g;
    }

    /* JADX INFO: renamed from: d */
    private C13315b7 m94090d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("placementId", -1);
            String strOptString = jSONObject.optString("placementName", "");
            boolean zOptBoolean = jSONObject.optBoolean(f99713i1, false);
            C13368co c13368coM94076a = m94076a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                C13315b7 c13315b7 = new C13315b7(iOptInt, strOptString, zOptBoolean, c13368coM94076a);
                if (c13368coM94076a == null) {
                    return c13315b7;
                }
                this.f99775i.mo94716c(this.f99773g, c13315b7, IronSource.AD_UNIT.BANNER);
                return c13315b7;
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    private JSONObject m94091d(JSONObject jSONObject, String str) {
        JSONObject jSONObjectM94088c = m94088c(jSONObject, str);
        return jSONObjectM94088c != null ? jSONObjectM94088c : new JSONObject();
    }

    /* JADX INFO: renamed from: e */
    private InterstitialPlacement m94092e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("placementId", -1);
            String strOptString = jSONObject.optString("placementName", "");
            boolean zOptBoolean = jSONObject.optBoolean(f99713i1, false);
            C13368co c13368coM94076a = m94076a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(iOptInt, strOptString, zOptBoolean, c13368coM94076a);
                if (c13368coM94076a == null) {
                    return interstitialPlacement;
                }
                this.f99775i.mo94716c(this.f99773g, interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
                return interstitialPlacement;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private C14146ul m94093f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("placementId", -1);
            String strOptString = jSONObject.optString("placementName", "");
            boolean zOptBoolean = jSONObject.optBoolean(f99713i1, false);
            C13368co c13368coM94076a = m94076a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                C14146ul c14146ul = new C14146ul(iOptInt, strOptString, zOptBoolean, c13368coM94076a);
                if (c13368coM94076a == null) {
                    return c14146ul;
                }
                this.f99775i.mo94716c(this.f99773g, c14146ul, IronSource.AD_UNIT.NATIVE_AD);
                return c14146ul;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private Placement m94094g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("placementId", -1);
            String strOptString = jSONObject.optString("placementName", "");
            boolean zOptBoolean = jSONObject.optBoolean(f99713i1, false);
            String strOptString2 = jSONObject.optString(f99736p1, "");
            int iOptInt2 = jSONObject.optInt(f99739q1, -1);
            C13368co c13368coM94076a = m94076a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && iOptInt2 > 0) {
                Placement placement = new Placement(iOptInt, strOptString, zOptBoolean, strOptString2, iOptInt2, c13368coM94076a);
                if (c13368coM94076a == null) {
                    return placement;
                }
                this.f99775i.mo94716c(this.f99773g, placement, IronSource.AD_UNIT.REWARDED_VIDEO);
                return placement;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private TestSuiteSettings m94095h(JSONObject jSONObject) {
        TestSuiteSettings testSuiteSettings = new TestSuiteSettings();
        JSONObject jSONObjectM94088c = m94088c(jSONObject, "testSuite");
        if (jSONObjectM94088c != null) {
            testSuiteSettings.m94334b(jSONObjectM94088c.optString("controllerUrl"));
        }
        return testSuiteSettings;
    }

    /* JADX INFO: renamed from: l */
    private String m94096l() {
        return this.f99776j ? "rewarded" : f99703f0;
    }

    /* JADX INFO: renamed from: m */
    private boolean m94097m() {
        JSONObject jSONObjectM94088c;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectM94088c2 = m94088c(this.f99772f, "providerOrder");
        JSONArray jSONArrayNames = jSONObjectM94088c2.names();
        if (jSONArrayNames == null) {
            return true;
        }
        JSONObject jSONObjectM94088c3 = m94088c(m94088c(this.f99772f, "configurations"), m94083b());
        for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
            String strOptString = jSONArrayNames.optString(i3);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectM94088c2.optJSONArray(strOptString);
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0 && (jSONObjectM94088c = m94088c(jSONObjectM94088c3, strOptString)) != null && ((jSONArrayOptJSONArray = jSONObjectM94088c.optJSONArray("placements")) == null || jSONArrayOptJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private boolean m94098n() {
        int iOptInt;
        try {
            iOptInt = this.f99772f.optInt(f99714i2, 0);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            iOptInt = 0;
        }
        return iOptInt == 1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:165:0x072d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0734 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0004, B:5:0x006f, B:11:0x008d, B:13:0x0099, B:18:0x00de, B:20:0x017c, B:21:0x0189, B:23:0x018f, B:27:0x01a6, B:29:0x01ac, B:30:0x01b5, B:32:0x01bb, B:35:0x01cb, B:37:0x01d3, B:38:0x01da, B:40:0x01e0, B:43:0x01ee, B:45:0x01f6, B:46:0x01fd, B:48:0x0203, B:51:0x0211, B:53:0x021a, B:56:0x02c5, B:58:0x02cb, B:61:0x02e9, B:64:0x02f3, B:66:0x02f9, B:68:0x0303, B:69:0x0306, B:73:0x0323, B:75:0x03c6, B:76:0x03d3, B:78:0x03d9, B:82:0x03f0, B:84:0x03f6, B:85:0x03ff, B:87:0x0405, B:90:0x0415, B:92:0x041d, B:93:0x0424, B:95:0x042a, B:98:0x0438, B:100:0x0440, B:101:0x0447, B:103:0x044d, B:106:0x045b, B:108:0x0466, B:110:0x04dd, B:113:0x04e7, B:115:0x04ed, B:117:0x04f7, B:118:0x04fa, B:122:0x050f, B:124:0x05d5, B:125:0x05e0, B:127:0x05e6, B:131:0x05fb, B:133:0x0601, B:134:0x060a, B:136:0x0610, B:139:0x0620, B:141:0x0628, B:142:0x062f, B:144:0x0635, B:147:0x0643, B:149:0x064b, B:150:0x0652, B:152:0x0658, B:155:0x0666, B:157:0x0671, B:159:0x067b, B:163:0x0720, B:166:0x072e, B:168:0x0734, B:170:0x0740, B:171:0x0743, B:175:0x0771, B:177:0x080e, B:178:0x0815, B:180:0x081b, B:184:0x082c, B:186:0x0832, B:187:0x0839, B:189:0x083f, B:192:0x084d, B:194:0x0855, B:195:0x085c, B:197:0x0862, B:200:0x0870, B:202:0x0878, B:203:0x087f, B:205:0x0885, B:208:0x0893, B:210:0x08a0, B:212:0x08aa, B:216:0x0918, B:219:0x0928, B:221:0x092e, B:223:0x0938, B:224:0x093b, B:226:0x0952, B:228:0x0959, B:231:0x0966, B:233:0x096c, B:234:0x0976, B:236:0x097e, B:237:0x0981, B:239:0x098e, B:241:0x0997, B:243:0x09af, B:245:0x09b4, B:246:0x09d2, B:248:0x09fa, B:251:0x0a40, B:253:0x0a46, B:256:0x0a54, B:258:0x0a72, B:262:0x0a7f, B:264:0x0a8b, B:266:0x0a98, B:267:0x0a9c, B:268:0x0aa1, B:270:0x0aaa, B:271:0x0ab3, B:273:0x0b0e, B:275:0x0b16, B:277:0x0b2d, B:261:0x0a79, B:213:0x0908, B:215:0x0910, B:160:0x0704, B:162:0x0714, B:109:0x04d2, B:60:0x02d8), top: B:281:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0740 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0004, B:5:0x006f, B:11:0x008d, B:13:0x0099, B:18:0x00de, B:20:0x017c, B:21:0x0189, B:23:0x018f, B:27:0x01a6, B:29:0x01ac, B:30:0x01b5, B:32:0x01bb, B:35:0x01cb, B:37:0x01d3, B:38:0x01da, B:40:0x01e0, B:43:0x01ee, B:45:0x01f6, B:46:0x01fd, B:48:0x0203, B:51:0x0211, B:53:0x021a, B:56:0x02c5, B:58:0x02cb, B:61:0x02e9, B:64:0x02f3, B:66:0x02f9, B:68:0x0303, B:69:0x0306, B:73:0x0323, B:75:0x03c6, B:76:0x03d3, B:78:0x03d9, B:82:0x03f0, B:84:0x03f6, B:85:0x03ff, B:87:0x0405, B:90:0x0415, B:92:0x041d, B:93:0x0424, B:95:0x042a, B:98:0x0438, B:100:0x0440, B:101:0x0447, B:103:0x044d, B:106:0x045b, B:108:0x0466, B:110:0x04dd, B:113:0x04e7, B:115:0x04ed, B:117:0x04f7, B:118:0x04fa, B:122:0x050f, B:124:0x05d5, B:125:0x05e0, B:127:0x05e6, B:131:0x05fb, B:133:0x0601, B:134:0x060a, B:136:0x0610, B:139:0x0620, B:141:0x0628, B:142:0x062f, B:144:0x0635, B:147:0x0643, B:149:0x064b, B:150:0x0652, B:152:0x0658, B:155:0x0666, B:157:0x0671, B:159:0x067b, B:163:0x0720, B:166:0x072e, B:168:0x0734, B:170:0x0740, B:171:0x0743, B:175:0x0771, B:177:0x080e, B:178:0x0815, B:180:0x081b, B:184:0x082c, B:186:0x0832, B:187:0x0839, B:189:0x083f, B:192:0x084d, B:194:0x0855, B:195:0x085c, B:197:0x0862, B:200:0x0870, B:202:0x0878, B:203:0x087f, B:205:0x0885, B:208:0x0893, B:210:0x08a0, B:212:0x08aa, B:216:0x0918, B:219:0x0928, B:221:0x092e, B:223:0x0938, B:224:0x093b, B:226:0x0952, B:228:0x0959, B:231:0x0966, B:233:0x096c, B:234:0x0976, B:236:0x097e, B:237:0x0981, B:239:0x098e, B:241:0x0997, B:243:0x09af, B:245:0x09b4, B:246:0x09d2, B:248:0x09fa, B:251:0x0a40, B:253:0x0a46, B:256:0x0a54, B:258:0x0a72, B:262:0x0a7f, B:264:0x0a8b, B:266:0x0a98, B:267:0x0a9c, B:268:0x0aa1, B:270:0x0aaa, B:271:0x0ab3, B:273:0x0b0e, B:275:0x0b16, B:277:0x0b2d, B:261:0x0a79, B:213:0x0908, B:215:0x0910, B:160:0x0704, B:162:0x0714, B:109:0x04d2, B:60:0x02d8), top: B:281:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0927  */
    /* JADX WARN: Code duplicated, block: B:221:0x092e A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0004, B:5:0x006f, B:11:0x008d, B:13:0x0099, B:18:0x00de, B:20:0x017c, B:21:0x0189, B:23:0x018f, B:27:0x01a6, B:29:0x01ac, B:30:0x01b5, B:32:0x01bb, B:35:0x01cb, B:37:0x01d3, B:38:0x01da, B:40:0x01e0, B:43:0x01ee, B:45:0x01f6, B:46:0x01fd, B:48:0x0203, B:51:0x0211, B:53:0x021a, B:56:0x02c5, B:58:0x02cb, B:61:0x02e9, B:64:0x02f3, B:66:0x02f9, B:68:0x0303, B:69:0x0306, B:73:0x0323, B:75:0x03c6, B:76:0x03d3, B:78:0x03d9, B:82:0x03f0, B:84:0x03f6, B:85:0x03ff, B:87:0x0405, B:90:0x0415, B:92:0x041d, B:93:0x0424, B:95:0x042a, B:98:0x0438, B:100:0x0440, B:101:0x0447, B:103:0x044d, B:106:0x045b, B:108:0x0466, B:110:0x04dd, B:113:0x04e7, B:115:0x04ed, B:117:0x04f7, B:118:0x04fa, B:122:0x050f, B:124:0x05d5, B:125:0x05e0, B:127:0x05e6, B:131:0x05fb, B:133:0x0601, B:134:0x060a, B:136:0x0610, B:139:0x0620, B:141:0x0628, B:142:0x062f, B:144:0x0635, B:147:0x0643, B:149:0x064b, B:150:0x0652, B:152:0x0658, B:155:0x0666, B:157:0x0671, B:159:0x067b, B:163:0x0720, B:166:0x072e, B:168:0x0734, B:170:0x0740, B:171:0x0743, B:175:0x0771, B:177:0x080e, B:178:0x0815, B:180:0x081b, B:184:0x082c, B:186:0x0832, B:187:0x0839, B:189:0x083f, B:192:0x084d, B:194:0x0855, B:195:0x085c, B:197:0x0862, B:200:0x0870, B:202:0x0878, B:203:0x087f, B:205:0x0885, B:208:0x0893, B:210:0x08a0, B:212:0x08aa, B:216:0x0918, B:219:0x0928, B:221:0x092e, B:223:0x0938, B:224:0x093b, B:226:0x0952, B:228:0x0959, B:231:0x0966, B:233:0x096c, B:234:0x0976, B:236:0x097e, B:237:0x0981, B:239:0x098e, B:241:0x0997, B:243:0x09af, B:245:0x09b4, B:246:0x09d2, B:248:0x09fa, B:251:0x0a40, B:253:0x0a46, B:256:0x0a54, B:258:0x0a72, B:262:0x0a7f, B:264:0x0a8b, B:266:0x0a98, B:267:0x0a9c, B:268:0x0aa1, B:270:0x0aaa, B:271:0x0ab3, B:273:0x0b0e, B:275:0x0b16, B:277:0x0b2d, B:261:0x0a79, B:213:0x0908, B:215:0x0910, B:160:0x0704, B:162:0x0714, B:109:0x04d2, B:60:0x02d8), top: B:281:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0938 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0004, B:5:0x006f, B:11:0x008d, B:13:0x0099, B:18:0x00de, B:20:0x017c, B:21:0x0189, B:23:0x018f, B:27:0x01a6, B:29:0x01ac, B:30:0x01b5, B:32:0x01bb, B:35:0x01cb, B:37:0x01d3, B:38:0x01da, B:40:0x01e0, B:43:0x01ee, B:45:0x01f6, B:46:0x01fd, B:48:0x0203, B:51:0x0211, B:53:0x021a, B:56:0x02c5, B:58:0x02cb, B:61:0x02e9, B:64:0x02f3, B:66:0x02f9, B:68:0x0303, B:69:0x0306, B:73:0x0323, B:75:0x03c6, B:76:0x03d3, B:78:0x03d9, B:82:0x03f0, B:84:0x03f6, B:85:0x03ff, B:87:0x0405, B:90:0x0415, B:92:0x041d, B:93:0x0424, B:95:0x042a, B:98:0x0438, B:100:0x0440, B:101:0x0447, B:103:0x044d, B:106:0x045b, B:108:0x0466, B:110:0x04dd, B:113:0x04e7, B:115:0x04ed, B:117:0x04f7, B:118:0x04fa, B:122:0x050f, B:124:0x05d5, B:125:0x05e0, B:127:0x05e6, B:131:0x05fb, B:133:0x0601, B:134:0x060a, B:136:0x0610, B:139:0x0620, B:141:0x0628, B:142:0x062f, B:144:0x0635, B:147:0x0643, B:149:0x064b, B:150:0x0652, B:152:0x0658, B:155:0x0666, B:157:0x0671, B:159:0x067b, B:163:0x0720, B:166:0x072e, B:168:0x0734, B:170:0x0740, B:171:0x0743, B:175:0x0771, B:177:0x080e, B:178:0x0815, B:180:0x081b, B:184:0x082c, B:186:0x0832, B:187:0x0839, B:189:0x083f, B:192:0x084d, B:194:0x0855, B:195:0x085c, B:197:0x0862, B:200:0x0870, B:202:0x0878, B:203:0x087f, B:205:0x0885, B:208:0x0893, B:210:0x08a0, B:212:0x08aa, B:216:0x0918, B:219:0x0928, B:221:0x092e, B:223:0x0938, B:224:0x093b, B:226:0x0952, B:228:0x0959, B:231:0x0966, B:233:0x096c, B:234:0x0976, B:236:0x097e, B:237:0x0981, B:239:0x098e, B:241:0x0997, B:243:0x09af, B:245:0x09b4, B:246:0x09d2, B:248:0x09fa, B:251:0x0a40, B:253:0x0a46, B:256:0x0a54, B:258:0x0a72, B:262:0x0a7f, B:264:0x0a8b, B:266:0x0a98, B:267:0x0a9c, B:268:0x0aa1, B:270:0x0aaa, B:271:0x0ab3, B:273:0x0b0e, B:275:0x0b16, B:277:0x0b2d, B:261:0x0a79, B:213:0x0908, B:215:0x0910, B:160:0x0704, B:162:0x0714, B:109:0x04d2, B:60:0x02d8), top: B:281:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0743 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x093b A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    private void m94099q() {
        String str;
        String str2;
        String str3;
        C13920pp c13920pp;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C13554hi c13554hi;
        String str9;
        String str10;
        String str11;
        JSONObject jSONObject;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        C13827n6 c13827n6;
        String str18;
        String str19;
        String str20;
        JSONObject jSONObject2;
        String str21;
        JSONObject jSONObject3;
        String str22;
        String str23;
        C13827n6 c13827n7;
        String str24;
        C13630jl c13630jl;
        boolean zOptBoolean;
        String str25;
        JSONObject jSONObjectM94088c;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        C13541h5 c13541h5;
        C13541h5 c13541h6;
        int i3;
        C14146ul c14146ulM94093f;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        C13541h5 c13541h7;
        C13541h5 c13541h8;
        C13827n6 c13827n8;
        int i4;
        C13315b7 c13315b7M94090d;
        int[] iArr9;
        int[] iArr10;
        int[] iArr11;
        int[] iArr12;
        C13541h5 c13541h9;
        int[] iArr13;
        int[] iArr14;
        int[] iArr15;
        int[] iArr16;
        C13541h5 c13541h10;
        try {
            JSONObject jSONObjectM94088c2 = m94088c(this.f99772f, "configurations");
            JSONObject jSONObjectM94088c3 = m94088c(jSONObjectM94088c2, m94083b());
            JSONObject jSONObjectM94088c4 = m94088c(jSONObjectM94088c2, "application");
            JSONObject jSONObjectM94088c5 = m94088c(jSONObjectM94088c3, m94096l());
            JSONObject jSONObjectM94088c6 = m94088c(jSONObjectM94088c3, "interstitial");
            JSONObject jSONObjectM94088c7 = m94088c(jSONObjectM94088c3, "banner");
            JSONObject jSONObjectM94088c8 = m94088c(jSONObjectM94088c3, "nativeAd");
            JSONObject jSONObjectM94088c9 = m94088c(jSONObjectM94088c4, "events");
            JSONObject jSONObjectM94088c10 = m94088c(jSONObjectM94088c4, "loggers");
            JSONObject jSONObjectM94088c11 = m94088c(jSONObjectM94088c4, "token");
            JSONObject jSONObjectM94088c12 = m94088c(jSONObjectM94088c4, "segment");
            JSONObject jSONObjectM94088c13 = m94088c(jSONObjectM94088c4, "auction");
            JSONObject jSONObjectM94088c14 = m94088c(jSONObjectM94088c4, "crashReporter");
            JSONObject jSONObjectM94088c15 = m94088c(jSONObjectM94088c4, "settings");
            JSONObject jSONObjectM94088c16 = m94088c(jSONObjectM94088c4, "external");
            JSONObject jSONObjectM94088c17 = m94088c(jSONObjectM94088c9, f99692b1);
            if (jSONObjectM94088c4 != null) {
                IronSourceUtils.saveBooleanToSharedPrefs(this.f99773g, "uuidEnabled", jSONObjectM94088c4.optBoolean("uuidEnabled", true));
            }
            if (jSONObjectM94088c9 != null) {
                String strOptString = jSONObjectM94088c9.optString("abt");
                if (TextUtils.isEmpty(strOptString)) {
                    str = null;
                } else {
                    C13627ji.m95518i().m96093a(strOptString);
                    C13994rp.m97779i().m96093a(strOptString);
                    str = strOptString;
                }
            } else {
                str = null;
            }
            String str26 = f99617C0;
            String str27 = f99759x0;
            String str28 = f99627F1;
            JSONObject jSONObject4 = jSONObjectM94088c13;
            String str29 = "eventsCompressionLevel";
            String str30 = "optIn";
            String str31 = "eventsCompression";
            String str32 = "optOut";
            if (jSONObjectM94088c5 != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectM94088c5.optJSONArray("placements");
                JSONObject jSONObjectM94088c18 = m94088c(jSONObjectM94088c5, "events");
                JSONObject jSONObjectM94091d = m94091d(jSONObjectM94088c5, f99765z0);
                boolean zOptBoolean2 = jSONObjectM94088c5.optBoolean(f99762y0, false);
                long jOptLong = jSONObjectM94088c5.optLong(f99759x0, f99652O);
                boolean zOptBoolean3 = jSONObjectM94091d.optBoolean(f99611A0, false);
                boolean zOptBoolean4 = jSONObjectM94091d.optBoolean(f99614B0, false);
                boolean zOptBoolean5 = jSONObjectM94088c5.optBoolean(f99617C0, true);
                jSONObjectM94088c4 = jSONObjectM94088c4;
                int iM94074a = m94074a(jSONObjectM94088c5, jSONObjectM94088c4, "parallelLoad", 2);
                boolean zM94080a = m94080a(jSONObjectM94088c5, jSONObjectM94088c4, "bidderExclusive", true);
                int iM94074a2 = m94074a(jSONObjectM94088c5, jSONObjectM94088c4, f99626F0, 60);
                int iM94074a3 = m94074a(jSONObjectM94088c5, jSONObjectM94088c4, "expiredDurationInMinutes", -1);
                int iM94074a4 = m94074a(jSONObjectM94088c5, jSONObjectM94088c4, f99748t1, 3);
                boolean zM94080a2 = m94080a(jSONObjectM94088c5, jSONObjectM94088c4, "isOneFlow", false);
                JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(jSONObjectM94088c18, jSONObjectM94088c9);
                boolean zOptBoolean6 = jSONObjectMergeJsons.optBoolean("sendUltraEvents", false);
                boolean zOptBoolean7 = jSONObjectMergeJsons.optBoolean("sendEventsToggle", false);
                boolean zOptBoolean8 = jSONObjectMergeJsons.optBoolean("eventsCompression", false);
                int iOptInt = jSONObjectMergeJsons.optInt("eventsCompressionLevel", -1);
                String strOptString2 = jSONObjectMergeJsons.optString("serverEventsURL", "");
                String strOptString3 = jSONObjectMergeJsons.optString("serverEventsType", "");
                int iOptInt2 = jSONObjectMergeJsons.optInt("backupThreshold", -1);
                int iOptInt3 = jSONObjectMergeJsons.optInt("maxNumberOfEvents", -1);
                int iOptInt4 = jSONObjectMergeJsons.optInt("maxEventsPerBatch", 5000);
                str32 = str32;
                JSONArray jSONArrayOptJSONArray2 = jSONObjectMergeJsons.optJSONArray(str32);
                if (jSONArrayOptJSONArray2 != null) {
                    int[] iArr17 = new int[jSONArrayOptJSONArray2.length()];
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                        iArr17[i5] = jSONArrayOptJSONArray2.optInt(i5);
                    }
                    iArr13 = iArr17;
                } else {
                    iArr13 = null;
                }
                str30 = str30;
                JSONArray jSONArrayOptJSONArray3 = jSONObjectMergeJsons.optJSONArray(str30);
                if (jSONArrayOptJSONArray3 != null) {
                    int[] iArr18 = new int[jSONArrayOptJSONArray3.length()];
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                        iArr18[i6] = jSONArrayOptJSONArray3.optInt(i6);
                    }
                    iArr14 = iArr18;
                } else {
                    iArr14 = null;
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObjectMergeJsons.optJSONArray("triggerEvents");
                if (jSONArrayOptJSONArray4 != null) {
                    int[] iArr19 = new int[jSONArrayOptJSONArray4.length()];
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray4.length(); i7++) {
                        iArr19[i7] = jSONArrayOptJSONArray4.optInt(i7);
                    }
                    iArr15 = iArr19;
                } else {
                    iArr15 = null;
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectMergeJsons.optJSONArray("nonConnectivityEvents");
                if (jSONArrayOptJSONArray5 != null) {
                    int[] iArr20 = new int[jSONArrayOptJSONArray5.length()];
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray5.length(); i8++) {
                        iArr20[i8] = jSONArrayOptJSONArray5.optInt(i8);
                    }
                    iArr16 = iArr20;
                } else {
                    iArr16 = null;
                }
                C12909a4 c12909a4 = new C12909a4(zOptBoolean6, zOptBoolean7, zOptBoolean8, iOptInt, strOptString2, strOptString3, iOptInt2, iOptInt3, iOptInt4, iArr13, iArr14, iArr15, iArr16);
                if (jSONObject4 != null) {
                    JSONObject jSONObjectM94088c19 = m94088c(jSONObject4, m94096l());
                    String strOptString4 = jSONObject4.optString(str28, "");
                    String strOptString5 = jSONObject4.optString(f99630G1, "");
                    String strOptString6 = jSONObject4.optString(f99633H1, "");
                    int iOptInt5 = jSONObject4.optInt("auctionTrials", 2);
                    str28 = str28;
                    long jOptLong2 = jSONObject4.optLong(f99657P1, f99646M);
                    int iOptInt6 = jSONObject4.optInt(f99660Q1, 15);
                    boolean zOptBoolean9 = jSONObject4.optBoolean(f99669T1, false);
                    boolean zOptBoolean10 = jSONObject4.optBoolean(f99672U1, false);
                    int iOptInt7 = jSONObject4.optInt(f99675V1, 1);
                    int iOptInt8 = jSONObjectM94088c19.optInt(f99639J1, 2000);
                    int iOptInt9 = jSONObjectM94088c19.optInt(f99648M1, 30000);
                    jSONObject4 = jSONObject4;
                    int iOptInt10 = jSONObjectM94088c19.optInt(f99642K1, 5000);
                    str3 = "";
                    int iOptInt11 = jSONObjectM94088c19.optInt(f99645L1, 50);
                    boolean zOptBoolean11 = jSONObjectM94088c19.optBoolean(f99636I1, false);
                    boolean zOptBoolean12 = jSONObjectM94088c19.optBoolean("isLoadWhileShow", true);
                    int iOptInt12 = jSONObjectM94088c19.optInt(f99666S1, 30000);
                    str2 = f99614B0;
                    C13541h5 c13541h11 = new C13541h5(strOptString4, strOptString5, strOptString6, iOptInt5, iOptInt6, jOptLong2, iOptInt8, iOptInt9, iOptInt10, iOptInt11, zOptBoolean12, iOptInt12, zOptBoolean9, zOptBoolean10, zOptBoolean11, iOptInt7, false);
                    JSONArray jSONArrayOptJSONArray6 = jSONObjectM94088c19.optJSONArray(f99663R1);
                    if (jSONArrayOptJSONArray6 != null) {
                        for (int i9 = 0; i9 < jSONArrayOptJSONArray6.length(); i9++) {
                            c13541h11.m94980a(jSONArrayOptJSONArray6.optString(i9));
                        }
                    }
                    c13541h10 = c13541h11;
                } else {
                    str2 = f99614B0;
                    str3 = "";
                    c13541h10 = new C13541h5();
                }
                C13920pp c13920pp2 = new C13920pp(iM94074a, zM94080a, iM94074a2, iM94074a3, c12909a4, c13541h10, iM94074a4, zM94080a2, zOptBoolean2, jOptLong, zOptBoolean3, zOptBoolean4, zOptBoolean5);
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        Placement placementM94094g = m94094g(jSONArrayOptJSONArray.optJSONObject(i10));
                        if (placementM94094g != null) {
                            c13920pp2.m97492a(placementM94094g);
                        }
                    }
                }
                c13920pp = c13920pp2;
            } else {
                str31 = "eventsCompression";
                str2 = f99614B0;
                str26 = f99617C0;
                jSONObjectM94088c9 = jSONObjectM94088c9;
                str27 = f99759x0;
                str3 = "";
                str29 = "eventsCompressionLevel";
                c13920pp = null;
            }
            if (jSONObjectM94088c6 != null) {
                str5 = "placements";
                JSONArray jSONArrayOptJSONArray7 = jSONObjectM94088c6.optJSONArray(str5);
                str6 = "events";
                JSONObject jSONObjectM94088c20 = m94088c(jSONObjectM94088c6, str6);
                str7 = f99765z0;
                JSONObject jSONObjectM94091d2 = m94091d(jSONObjectM94088c6, str7);
                boolean zOptBoolean13 = jSONObjectM94088c6.optBoolean(f99762y0, false);
                str27 = str27;
                long jOptLong3 = jSONObjectM94088c6.optLong(str27, f99652O);
                boolean zOptBoolean14 = jSONObjectM94091d2.optBoolean(f99611A0, false);
                str8 = str2;
                boolean zOptBoolean15 = jSONObjectM94091d2.optBoolean(str8, false);
                str26 = str26;
                boolean zOptBoolean16 = jSONObjectM94088c6.optBoolean(str26, true);
                int iM94074a5 = m94074a(jSONObjectM94088c6, jSONObjectM94088c4, "parallelLoad", 2);
                boolean zM94080a3 = m94080a(jSONObjectM94088c6, jSONObjectM94088c4, "bidderExclusive", false);
                int iM94074a6 = m94074a(jSONObjectM94088c6, jSONObjectM94088c4, f99626F0, 60);
                int iM94074a7 = m94074a(jSONObjectM94088c6, jSONObjectM94088c4, f99748t1, 3);
                boolean zM94080a4 = m94080a(jSONObjectM94088c6, jSONObjectM94088c4, "isOneFlow", false);
                JSONObject jSONObject5 = jSONObjectM94088c9;
                JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectM94088c20, jSONObject5);
                boolean zOptBoolean17 = jSONObjectMergeJsons2.optBoolean("sendEventsToggle", false);
                String str33 = str31;
                boolean zOptBoolean18 = jSONObjectMergeJsons2.optBoolean(str33, false);
                jSONObjectM94088c9 = jSONObject5;
                String str34 = str29;
                int iOptInt13 = jSONObjectMergeJsons2.optInt(str34, -1);
                str29 = str34;
                str3 = str3;
                String strOptString7 = jSONObjectMergeJsons2.optString("serverEventsURL", str3);
                String strOptString8 = jSONObjectMergeJsons2.optString("serverEventsType", str3);
                str31 = str33;
                int iOptInt14 = jSONObjectMergeJsons2.optInt("backupThreshold", -1);
                int iOptInt15 = jSONObjectMergeJsons2.optInt("maxNumberOfEvents", -1);
                int iOptInt16 = jSONObjectMergeJsons2.optInt("maxEventsPerBatch", 5000);
                str32 = str32;
                JSONArray jSONArrayOptJSONArray8 = jSONObjectMergeJsons2.optJSONArray(str32);
                if (jSONArrayOptJSONArray8 != null) {
                    int[] iArr21 = new int[jSONArrayOptJSONArray8.length()];
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray8.length(); i11++) {
                        iArr21[i11] = jSONArrayOptJSONArray8.optInt(i11);
                    }
                    iArr9 = iArr21;
                } else {
                    iArr9 = null;
                }
                str30 = str30;
                JSONArray jSONArrayOptJSONArray9 = jSONObjectMergeJsons2.optJSONArray(str30);
                if (jSONArrayOptJSONArray9 != null) {
                    int[] iArr22 = new int[jSONArrayOptJSONArray9.length()];
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray9.length(); i12++) {
                        iArr22[i12] = jSONArrayOptJSONArray9.optInt(i12);
                    }
                    iArr10 = iArr22;
                } else {
                    iArr10 = null;
                }
                JSONArray jSONArrayOptJSONArray10 = jSONObjectMergeJsons2.optJSONArray("triggerEvents");
                if (jSONArrayOptJSONArray10 != null) {
                    int[] iArr23 = new int[jSONArrayOptJSONArray10.length()];
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray10.length(); i13++) {
                        iArr23[i13] = jSONArrayOptJSONArray10.optInt(i13);
                    }
                    iArr11 = iArr23;
                } else {
                    iArr11 = null;
                }
                JSONArray jSONArrayOptJSONArray11 = jSONObjectMergeJsons2.optJSONArray("nonConnectivityEvents");
                if (jSONArrayOptJSONArray11 != null) {
                    int[] iArr24 = new int[jSONArrayOptJSONArray11.length()];
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray11.length(); i14++) {
                        iArr24[i14] = jSONArrayOptJSONArray11.optInt(i14);
                    }
                    iArr12 = iArr24;
                } else {
                    iArr12 = null;
                }
                C12909a4 c12909a5 = new C12909a4(false, zOptBoolean17, zOptBoolean18, iOptInt13, strOptString7, strOptString8, iOptInt14, iOptInt15, iOptInt16, iArr9, iArr10, iArr11, iArr12);
                if (jSONObject4 != null) {
                    JSONObject jSONObject6 = jSONObject4;
                    str4 = str28;
                    jSONObject4 = jSONObject6;
                    c13541h9 = new C13541h5(jSONObject6.optString(str4, str3), jSONObject6.optString(f99630G1, str3), jSONObject6.optString(f99633H1, str3), jSONObject6.optInt("auctionTrials", 2), jSONObject6.optInt(f99660Q1, 15), jSONObject6.optLong(f99657P1, f99646M), m94088c(jSONObject6, "interstitial").optInt(f99639J1, 2000), 0L, 0L, 0L, true, 0, jSONObject6.optBoolean(f99669T1, false), jSONObject6.optBoolean(f99672U1, false), true, jSONObject6.optInt(f99675V1, 1), false);
                } else {
                    str4 = str28;
                    c13541h9 = new C13541h5();
                }
                C13554hi c13554hi2 = new C13554hi(iM94074a5, zM94080a3, iM94074a6, c12909a5, c13541h9, iM94074a7, zM94080a4, zOptBoolean13, jOptLong3, zOptBoolean14, zOptBoolean15, zOptBoolean16);
                if (jSONArrayOptJSONArray7 != null) {
                    for (int i15 = 0; i15 < jSONArrayOptJSONArray7.length(); i15++) {
                        InterstitialPlacement interstitialPlacementM94092e = m94092e(jSONArrayOptJSONArray7.optJSONObject(i15));
                        if (interstitialPlacementM94092e != null) {
                            c13554hi2.m95181a(interstitialPlacementM94092e);
                        }
                    }
                }
                c13554hi = c13554hi2;
            } else {
                str4 = str28;
                str5 = r12;
                str6 = r8;
                str7 = r9;
                str8 = str2;
                c13554hi = null;
            }
            if (jSONObjectM94088c7 != null) {
                JSONArray jSONArrayOptJSONArray12 = jSONObjectM94088c7.optJSONArray(str5);
                JSONObject jSONObjectM94088c21 = m94088c(jSONObjectM94088c7, str6);
                JSONObject jSONObjectM94091d3 = m94091d(jSONObjectM94088c7, str7);
                JSONObject jSONObject7 = jSONObjectM94088c9;
                String str35 = str30;
                str15 = str8;
                JSONArray jSONArray = jSONArrayOptJSONArray12;
                str9 = str4;
                str17 = str3;
                str12 = str27;
                str13 = str26;
                str16 = str29;
                long jM94075a = m94075a(jSONObjectM94088c7, jSONObjectM94088c4, f99629G0, f99646M);
                int iM94074a8 = m94074a(jSONObjectM94088c7, jSONObjectM94088c4, f99748t1, 3);
                int iOptInt17 = jSONObjectM94088c7.optInt("bannerInterval", 60);
                long jOptLong4 = jSONObjectM94088c7.optLong(f99681X1, 15000L);
                boolean zM94080a5 = m94080a(jSONObjectM94088c7, jSONObjectM94088c4, "isOneFlow", false);
                boolean zOptBoolean19 = jSONObjectM94088c7.optBoolean(f99762y0, false);
                long jOptLong5 = jSONObjectM94088c7.optLong(str12, f99652O);
                str10 = f99611A0;
                boolean zOptBoolean20 = jSONObjectM94091d3.optBoolean(str10, false);
                boolean zOptBoolean21 = jSONObjectM94091d3.optBoolean(str15, false);
                boolean zOptBoolean22 = jSONObjectM94088c7.optBoolean(str13, true);
                jSONObject = jSONObject7;
                JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectM94088c21, jSONObject);
                boolean zOptBoolean23 = jSONObjectMergeJsons3.optBoolean("sendEventsToggle", false);
                str14 = str31;
                boolean zOptBoolean24 = jSONObjectMergeJsons3.optBoolean(str14, false);
                int iOptInt18 = jSONObjectMergeJsons3.optInt(str16, -1);
                String strOptString9 = jSONObjectMergeJsons3.optString("serverEventsURL", str17);
                String strOptString10 = jSONObjectMergeJsons3.optString("serverEventsType", str17);
                int iOptInt19 = jSONObjectMergeJsons3.optInt("backupThreshold", -1);
                int iOptInt20 = jSONObjectMergeJsons3.optInt("maxNumberOfEvents", -1);
                int iOptInt21 = jSONObjectMergeJsons3.optInt("maxEventsPerBatch", 5000);
                str32 = str32;
                JSONArray jSONArrayOptJSONArray13 = jSONObjectMergeJsons3.optJSONArray(str32);
                if (jSONArrayOptJSONArray13 != null) {
                    int[] iArr25 = new int[jSONArrayOptJSONArray13.length()];
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray13.length(); i16++) {
                        iArr25[i16] = jSONArrayOptJSONArray13.optInt(i16);
                    }
                    iArr5 = iArr25;
                } else {
                    iArr5 = null;
                }
                str11 = str35;
                JSONArray jSONArrayOptJSONArray14 = jSONObjectMergeJsons3.optJSONArray(str11);
                if (jSONArrayOptJSONArray14 != null) {
                    int[] iArr26 = new int[jSONArrayOptJSONArray14.length()];
                    for (int i17 = 0; i17 < jSONArrayOptJSONArray14.length(); i17++) {
                        iArr26[i17] = jSONArrayOptJSONArray14.optInt(i17);
                    }
                    iArr6 = iArr26;
                } else {
                    iArr6 = null;
                }
                JSONArray jSONArrayOptJSONArray15 = jSONObjectMergeJsons3.optJSONArray("triggerEvents");
                if (jSONArrayOptJSONArray15 != null) {
                    int[] iArr27 = new int[jSONArrayOptJSONArray15.length()];
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray15.length(); i18++) {
                        iArr27[i18] = jSONArrayOptJSONArray15.optInt(i18);
                    }
                    iArr7 = iArr27;
                } else {
                    iArr7 = null;
                }
                JSONArray jSONArrayOptJSONArray16 = jSONObjectMergeJsons3.optJSONArray("nonConnectivityEvents");
                if (jSONArrayOptJSONArray16 != null) {
                    int[] iArr28 = new int[jSONArrayOptJSONArray16.length()];
                    for (int i19 = 0; i19 < jSONArrayOptJSONArray16.length(); i19++) {
                        iArr28[i19] = jSONArrayOptJSONArray16.optInt(i19);
                    }
                    iArr8 = iArr28;
                } else {
                    iArr8 = null;
                }
                C12909a4 c12909a6 = new C12909a4(false, zOptBoolean23, zOptBoolean24, iOptInt18, strOptString9, strOptString10, iOptInt19, iOptInt20, iOptInt21, iArr5, iArr6, iArr7, iArr8);
                if (jSONObject4 != null) {
                    JSONObject jSONObject8 = jSONObject4;
                    JSONObject jSONObjectM94088c22 = m94088c(jSONObject8, "banner");
                    if (jSONObjectM94088c22 != null) {
                        str9 = str9;
                        jSONObject4 = jSONObject8;
                        str14 = str14;
                        jSONObject = jSONObject;
                        str13 = str13;
                        c13541h8 = new C13541h5(jSONObject8.optString(str9, str17), jSONObject8.optString(f99630G1, str17), jSONObject8.optString(f99633H1, str17), jSONObject8.optInt("auctionTrials", 2), jSONObject8.optInt(f99660Q1, 15), jSONObject8.optLong(f99657P1, f99646M), jSONObjectM94088c22.optInt(f99639J1, 2000), jSONObjectM94088c22.optInt(f99648M1, DefaultLoadControl.DEFAULT_MIN_BUFFER_MS), jSONObjectM94088c22.optInt(f99642K1, 50), 0L, jSONObjectM94088c22.optBoolean("isLoadWhileShow", false), 0, jSONObject8.optBoolean(f99669T1, false), jSONObject8.optBoolean(f99672U1, false), jSONObjectM94088c22.optBoolean(f99636I1, true), jSONObject8.optInt(f99675V1, 1), jSONObjectM94088c22.optBoolean(f99678W1, true));
                    } else {
                        jSONObject4 = jSONObject8;
                        c13541h7 = new C13541h5();
                    }
                    c13827n8 = new C13827n6(1, jM94075a, false, c12909a6, iOptInt17, c13541h8, iM94074a8, zM94080a5, zOptBoolean19, jOptLong5, zOptBoolean20, zOptBoolean21, zOptBoolean22, jOptLong4);
                    if (jSONArray != null) {
                        i4 = 0;
                        while (i4 < jSONArray.length()) {
                            JSONArray jSONArray2 = jSONArray;
                            c13315b7M94090d = m94090d(jSONArray2.optJSONObject(i4));
                            if (c13315b7M94090d != null) {
                                c13827n8.m97070a(c13315b7M94090d);
                            }
                            i4++;
                            jSONArray = jSONArray2;
                        }
                    }
                    c13827n6 = c13827n8;
                } else {
                    c13541h7 = new C13541h5();
                }
                c13541h8 = c13541h7;
                c13827n8 = new C13827n6(1, jM94075a, false, c12909a6, iOptInt17, c13541h8, iM94074a8, zM94080a5, zOptBoolean19, jOptLong5, zOptBoolean20, zOptBoolean21, zOptBoolean22, jOptLong4);
                if (jSONArray != null) {
                    i4 = 0;
                    while (i4 < jSONArray.length()) {
                        JSONArray jSONArray3 = jSONArray;
                        c13315b7M94090d = m94090d(jSONArray3.optJSONObject(i4));
                        if (c13315b7M94090d != null) {
                            c13827n8.m97070a(c13315b7M94090d);
                        }
                        i4++;
                        jSONArray = jSONArray3;
                    }
                }
                c13827n6 = c13827n8;
            } else {
                str9 = str4;
                str10 = r1;
                str11 = str30;
                jSONObject = jSONObjectM94088c9;
                str12 = str27;
                str13 = str26;
                str14 = str31;
                str15 = str8;
                str16 = str29;
                str17 = str3;
                c13827n6 = null;
            }
            if (jSONObjectM94088c8 != null) {
                JSONArray jSONArrayOptJSONArray17 = jSONObjectM94088c8.optJSONArray(str5);
                String str36 = str6;
                JSONObject jSONObjectM94088c23 = m94088c(jSONObjectM94088c8, str36);
                JSONObject jSONObjectM94091d4 = m94091d(jSONObjectM94088c8, str7);
                c13827n7 = c13827n6;
                str20 = str36;
                String str37 = str16;
                JSONObject jSONObject9 = jSONObject4;
                String str38 = str11;
                str23 = str14;
                long jM94075a2 = m94075a(jSONObjectM94088c8, jSONObjectM94088c4, f99629G0, f99646M);
                int iM94074a9 = m94074a(jSONObjectM94088c8, jSONObjectM94088c4, f99748t1, 0);
                boolean zOptBoolean25 = jSONObjectM94088c8.optBoolean(f99762y0, false);
                long jOptLong6 = jSONObjectM94088c8.optLong(str12, f99652O);
                boolean zOptBoolean26 = jSONObjectM94091d4.optBoolean(str10, false);
                boolean zOptBoolean27 = jSONObjectM94091d4.optBoolean(str15, false);
                boolean zOptBoolean28 = jSONObjectM94088c8.optBoolean(str13, true);
                jSONObject3 = jSONObject;
                JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectM94088c23, jSONObject3);
                boolean zOptBoolean29 = jSONObjectMergeJsons4.optBoolean("sendEventsToggle", false);
                boolean zOptBoolean30 = jSONObjectMergeJsons4.optBoolean(str23, false);
                str18 = str37;
                int iOptInt22 = jSONObjectMergeJsons4.optInt(str18, -1);
                str19 = str17;
                String strOptString11 = jSONObjectMergeJsons4.optString("serverEventsURL", str19);
                String strOptString12 = jSONObjectMergeJsons4.optString("serverEventsType", str19);
                int iOptInt23 = jSONObjectMergeJsons4.optInt("backupThreshold", -1);
                int iOptInt24 = jSONObjectMergeJsons4.optInt("maxNumberOfEvents", -1);
                int iOptInt25 = jSONObjectMergeJsons4.optInt("maxEventsPerBatch", 5000);
                str21 = str32;
                JSONArray jSONArrayOptJSONArray18 = jSONObjectMergeJsons4.optJSONArray(str21);
                if (jSONArrayOptJSONArray18 != null) {
                    int[] iArr29 = new int[jSONArrayOptJSONArray18.length()];
                    for (int i20 = 0; i20 < jSONArrayOptJSONArray18.length(); i20++) {
                        iArr29[i20] = jSONArrayOptJSONArray18.optInt(i20);
                    }
                    iArr = iArr29;
                } else {
                    iArr = null;
                }
                str22 = str38;
                JSONArray jSONArrayOptJSONArray19 = jSONObjectMergeJsons4.optJSONArray(str22);
                if (jSONArrayOptJSONArray19 != null) {
                    int[] iArr30 = new int[jSONArrayOptJSONArray19.length()];
                    for (int i21 = 0; i21 < jSONArrayOptJSONArray19.length(); i21++) {
                        iArr30[i21] = jSONArrayOptJSONArray19.optInt(i21);
                    }
                    iArr2 = iArr30;
                } else {
                    iArr2 = null;
                }
                JSONArray jSONArrayOptJSONArray20 = jSONObjectMergeJsons4.optJSONArray("triggerEvents");
                if (jSONArrayOptJSONArray20 != null) {
                    int[] iArr31 = new int[jSONArrayOptJSONArray20.length()];
                    for (int i22 = 0; i22 < jSONArrayOptJSONArray20.length(); i22++) {
                        iArr31[i22] = jSONArrayOptJSONArray20.optInt(i22);
                    }
                    iArr3 = iArr31;
                } else {
                    iArr3 = null;
                }
                JSONArray jSONArrayOptJSONArray21 = jSONObjectMergeJsons4.optJSONArray("nonConnectivityEvents");
                if (jSONArrayOptJSONArray21 != null) {
                    int[] iArr32 = new int[jSONArrayOptJSONArray21.length()];
                    for (int i23 = 0; i23 < jSONArrayOptJSONArray21.length(); i23++) {
                        iArr32[i23] = jSONArrayOptJSONArray21.optInt(i23);
                    }
                    iArr4 = iArr32;
                } else {
                    iArr4 = null;
                }
                C12909a4 c12909a7 = new C12909a4(false, zOptBoolean29, zOptBoolean30, iOptInt22, strOptString11, strOptString12, iOptInt23, iOptInt24, iOptInt25, iArr, iArr2, iArr3, iArr4);
                jSONObject2 = jSONObject9;
                if (jSONObject2 != null) {
                    JSONObject jSONObjectM94088c24 = m94088c(jSONObject2, "nativeAd");
                    str24 = str9;
                    if (jSONObjectM94088c24 != null) {
                        c13541h6 = new C13541h5(jSONObject2.optString(str24, str19), jSONObject2.optString(f99630G1, str19), jSONObject2.optString(f99633H1, str19), jSONObject2.optInt("auctionTrials", 2), jSONObject2.optInt(f99660Q1, 15), jSONObject2.optLong(f99657P1, f99646M), jSONObjectM94088c24.optInt(f99639J1, 2000), 0L, 0L, 0L, true, 0, jSONObject2.optBoolean(f99669T1, false), jSONObject2.optBoolean(f99672U1, false), true, jSONObject2.optInt(f99675V1, 1), false);
                    } else {
                        c13541h5 = new C13541h5();
                    }
                    c13630jl = new C13630jl(1, jM94075a2, false, c12909a7, c13541h6, iM94074a9, zOptBoolean25, jOptLong6, zOptBoolean26, zOptBoolean27, zOptBoolean28);
                    if (jSONArrayOptJSONArray17 != null) {
                        for (i3 = 0; i3 < jSONArrayOptJSONArray17.length(); i3++) {
                            c14146ulM94093f = m94093f(jSONArrayOptJSONArray17.optJSONObject(i3));
                            if (c14146ulM94093f != null) {
                                c13630jl.m95534a(c14146ulM94093f);
                            }
                        }
                    }
                } else {
                    str24 = str9;
                    c13541h5 = new C13541h5();
                }
                c13541h6 = c13541h5;
                c13630jl = new C13630jl(1, jM94075a2, false, c12909a7, c13541h6, iM94074a9, zOptBoolean25, jOptLong6, zOptBoolean26, zOptBoolean27, zOptBoolean28);
                if (jSONArrayOptJSONArray17 != null) {
                    while (i3 < jSONArrayOptJSONArray17.length()) {
                        c14146ulM94093f = m94093f(jSONArrayOptJSONArray17.optJSONObject(i3));
                        if (c14146ulM94093f != null) {
                            c13630jl.m95534a(c14146ulM94093f);
                        }
                    }
                }
            } else {
                str18 = str16;
                str19 = str17;
                str20 = str6;
                jSONObject2 = jSONObject4;
                str21 = str32;
                jSONObject3 = jSONObject;
                str22 = str11;
                str23 = str14;
                c13827n7 = c13827n6;
                str24 = str9;
                c13630jl = null;
            }
            C14080st c14080st = new C14080st();
            if (jSONObjectM94088c11 != null) {
                JSONArray jSONArrayOptJSONArray22 = jSONObjectM94088c11.optJSONArray(f99684Y1);
                if (jSONArrayOptJSONArray22 != null) {
                    for (int i24 = 0; i24 < jSONArrayOptJSONArray22.length(); i24++) {
                        c14080st.m98297a(jSONArrayOptJSONArray22.optString(i24));
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectM94088c11.optJSONObject(f99687Z1);
                if (jSONObjectOptJSONObject != null) {
                    c14080st.m98298a(jSONObjectOptJSONObject);
                }
                c14080st.m98299a(jSONObjectM94088c11.optBoolean(f99690a2, true));
            }
            PixelSettings pixelSettings = new PixelSettings();
            if (jSONObjectM94088c17 != null) {
                String strOptString13 = jSONObjectM94088c17.optString(f99695c1, C13332bo.f99435a);
                zOptBoolean = jSONObjectM94088c17.optBoolean(f99698d1, true);
                pixelSettings.m93568a(strOptString13);
            } else {
                zOptBoolean = true;
            }
            pixelSettings.m93573b(zOptBoolean);
            if (zOptBoolean) {
                pixelSettings.m93574b(m94081a(jSONObject3, str21));
                pixelSettings.m93570a(m94081a(jSONObject3, str22));
                pixelSettings.m93569a(jSONObject3.optBoolean(str23, false));
                pixelSettings.m93567a(jSONObject3.optInt(str18, -1));
            }
            C13540h4 c13540h4 = new C13540h4(jSONObjectM94088c10.optInt("server", 3), jSONObjectM94088c10.optInt("publisher", 3), jSONObjectM94088c10.optInt("console", 3), jSONObjectM94088c10.optBoolean("shouldSendPublisherLogsOnUIThread", false));
            C14239x3 c14239x3 = new C14239x3();
            if (jSONObjectM94088c14 != 0) {
                c14239x3.m98893a(jSONObjectM94088c14.optBoolean("enabled", false));
                c14239x3.m98898c(jSONObjectM94088c14.optString("reporterURL", str19));
                c14239x3.m98895b(jSONObjectM94088c14.optString("reporterKeyword", str19));
                c14239x3.m98899c(jSONObjectM94088c14.optBoolean("includeANR", false));
                c14239x3.m98891a(jSONObjectM94088c14.optInt("timeout", 5000));
                c14239x3.m98896b(jSONObjectM94088c14.optBoolean("setIgnoreDebugger", false));
                JSONArray jSONArrayOptJSONArray23 = jSONObjectM94088c14.optJSONArray("keysToInclude");
                if (jSONArrayOptJSONArray23 != null) {
                    for (int i25 = 0; i25 < jSONArrayOptJSONArray23.length(); i25++) {
                        c14239x3.m98892a(jSONArrayOptJSONArray23.optString(i25));
                    }
                }
            }
            C13408dr c13408dr = jSONObjectM94088c12 != null ? new C13408dr(jSONObjectM94088c12.optString("name", str19), jSONObjectM94088c12.optString("id", "-1"), jSONObjectM94088c12.optJSONObject("custom")) : null;
            if (jSONObjectM94088c15 == null) {
                jSONObjectM94088c15 = new JSONObject();
            }
            ApplicationGeneralSettings applicationGeneralSettings = new ApplicationGeneralSettings(jSONObjectM94088c15);
            ApplicationExternalSettings applicationExternalSettings = new ApplicationExternalSettings();
            if (jSONObjectM94088c16 != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectM94088c16.optJSONObject(f99738q0);
                Map map = new HashMap();
                if (jSONObjectOptJSONObject2 != null) {
                    map = IronSourceUtils.parseJsonToStringMap(jSONObjectOptJSONObject2);
                }
                applicationExternalSettings = new ApplicationExternalSettings(map);
            }
            ApplicationExternalSettings applicationExternalSettings2 = applicationExternalSettings;
            ApplicationAuctionSettings applicationAuctionSettings = new ApplicationAuctionSettings();
            if (jSONObject2 != null) {
                applicationAuctionSettings = new ApplicationAuctionSettings(jSONObject2.optString(str24));
            }
            C14091t3 c14091t3 = new C14091t3(c13540h4, c13408dr, c14080st, jSONObjectM94088c4.optBoolean("integration", false), c14239x3, applicationGeneralSettings, applicationExternalSettings2, pixelSettings, applicationAuctionSettings, str);
            TestSuiteSettings testSuiteSettingsM94095h = m94095h(jSONObjectM94088c2);
            C13345c1 c13345c1M94087c = m94087c(jSONObjectM94088c2);
            C13735m8.Builder aVar = new C13735m8.Builder();
            aVar.m96122a(c13920pp);
            aVar.m96119a(c13554hi);
            aVar.m96121a(c13827n7);
            aVar.m96120a(c13630jl);
            aVar.m96124a(c14091t3);
            aVar.m96127b(testSuiteSettingsM94095h);
            aVar.m96118a(c13345c1M94087c);
            C13735m8 c13735m8M96125a = aVar.m96125a();
            this.f99769c = c13735m8M96125a;
            IronLog.INTERNAL.verbose(c13735m8M96125a.toString());
            JSONObject jSONObjectM94088c25 = m94088c(jSONObject3, "genericParams");
            if (jSONObjectM94088c25 != null && (jSONObjectM94088c = m94088c(jSONObjectM94088c25, (str25 = str20))) != null) {
                jSONObjectM94088c25.remove(str25);
                Map<String, String> jsonToStringMap = IronSourceUtils.parseJsonToStringMap(jSONObjectM94088c);
                C13994rp.m97779i().m96098b(jsonToStringMap);
                C13627ji.m95518i().m96098b(jsonToStringMap);
            }
            if (jSONObjectM94088c25 != null) {
                Map<String, String> jsonToStringMap2 = IronSourceUtils.parseJsonToStringMap(jSONObjectM94088c25);
                C13994rp.m97779i().m96095a(jsonToStringMap2);
                C13627ji.m95518i().m96095a(jsonToStringMap2);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: r */
    private void m94100r() {
        try {
            JSONObject jSONObjectM94088c = m94088c(this.f99772f, "providerOrder");
            JSONArray jSONArrayM94084b = m94084b(jSONObjectM94088c, m94096l());
            JSONArray jSONArrayM94084b2 = m94084b(jSONObjectM94088c, "interstitial");
            JSONArray jSONArrayM94084b3 = m94084b(jSONObjectM94088c, "banner");
            JSONArray jSONArrayM94084b4 = m94084b(jSONObjectM94088c, "nativeAd");
            this.f99767a = new C13956qo();
            if (jSONArrayM94084b != null && m94103c() != null && m94103c().getRewardedVideoConfigurations() != null) {
                for (int i3 = 0; i3 < jSONArrayM94084b.length(); i3++) {
                    String strOptString = jSONArrayM94084b.optString(i3);
                    this.f99767a.m97651d(strOptString);
                    NetworkSettings networkSettingsM98267b = C14075so.m98262c().m98267b(strOptString);
                    if (networkSettingsM98267b != null) {
                        networkSettingsM98267b.setRewardedVideoPriority(i3);
                    }
                }
            }
            if (jSONArrayM94084b2 != null && m94103c() != null && m94103c().getInterstitialConfigurations() != null) {
                for (int i4 = 0; i4 < jSONArrayM94084b2.length(); i4++) {
                    String strOptString2 = jSONArrayM94084b2.optString(i4);
                    this.f99767a.m97647b(strOptString2);
                    NetworkSettings networkSettingsM98267b2 = C14075so.m98262c().m98267b(strOptString2);
                    if (networkSettingsM98267b2 != null) {
                        networkSettingsM98267b2.setInterstitialPriority(i4);
                    }
                }
            }
            if (jSONArrayM94084b3 != null) {
                for (int i5 = 0; i5 < jSONArrayM94084b3.length(); i5++) {
                    String strOptString3 = jSONArrayM94084b3.optString(i5);
                    this.f99767a.m97645a(strOptString3);
                    NetworkSettings networkSettingsM98267b3 = C14075so.m98262c().m98267b(strOptString3);
                    if (networkSettingsM98267b3 != null) {
                        networkSettingsM98267b3.setBannerPriority(i5);
                    }
                }
            }
            if (jSONArrayM94084b4 != null) {
                for (int i6 = 0; i6 < jSONArrayM94084b4.length(); i6++) {
                    String strOptString4 = jSONArrayM94084b4.optString(i6);
                    this.f99767a.m97649c(strOptString4);
                    NetworkSettings networkSettingsM98267b4 = C14075so.m98262c().m98267b(strOptString4);
                    if (networkSettingsM98267b4 != null) {
                        networkSettingsM98267b4.setNativeAdPriority(i6);
                    }
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: s */
    private void m94101s() {
        C13371cr c13371cr;
        NetworkSettings networkSettings;
        C13371cr c13371cr2 = this;
        try {
            c13371cr2.f99768b = C14075so.m98262c();
            JSONObject jSONObjectM94088c = c13371cr2.m94088c(c13371cr2.f99772f, "providerSettings");
            Iterator<String> itKeys = jSONObjectM94088c.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObjectM94088c.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("mpis", false);
                    String strOptString = jSONObjectOptJSONObject.optString("spId", "0");
                    String strOptString2 = jSONObjectOptJSONObject.optString("adSourceName", null);
                    String strOptString3 = jSONObjectOptJSONObject.optString("providerNetworkKey", null);
                    String strOptString4 = jSONObjectOptJSONObject.optString("providerLoadName", next);
                    String strOptString5 = jSONObjectOptJSONObject.optString("providerDefaultInstance", strOptString4);
                    JSONObject jSONObjectM94088c2 = c13371cr2.m94088c(jSONObjectOptJSONObject, m94083b());
                    JSONObject jSONObjectM94088c3 = c13371cr2.m94088c(jSONObjectOptJSONObject, "application");
                    JSONObject jSONObjectM94088c4 = c13371cr2.m94088c(jSONObjectM94088c2, m94096l());
                    JSONObject jSONObjectM94088c5 = c13371cr2.m94088c(jSONObjectM94088c2, "interstitial");
                    JSONObject jSONObjectM94088c6 = c13371cr2.m94088c(jSONObjectM94088c2, "banner");
                    JSONObject jSONObjectM94088c7 = c13371cr2.m94088c(jSONObjectM94088c2, "nativeAd");
                    JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(jSONObjectM94088c4, jSONObjectM94088c3);
                    JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectM94088c5, jSONObjectM94088c3);
                    JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectM94088c6, jSONObjectM94088c3);
                    JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectM94088c7, jSONObjectM94088c3);
                    if (c13371cr2.f99768b.m98266a(next)) {
                        NetworkSettings networkSettingsM98267b = c13371cr2.f99768b.m98267b(next);
                        JSONObject rewardedVideoSettings = networkSettingsM98267b.getRewardedVideoSettings();
                        JSONObject interstitialSettings = networkSettingsM98267b.getInterstitialSettings();
                        JSONObject bannerSettings = networkSettingsM98267b.getBannerSettings();
                        JSONObject nativeAdSettings = networkSettingsM98267b.getNativeAdSettings();
                        networkSettingsM98267b.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, jSONObjectMergeJsons));
                        networkSettingsM98267b.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, jSONObjectMergeJsons2));
                        networkSettingsM98267b.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, jSONObjectMergeJsons3));
                        networkSettingsM98267b.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, jSONObjectMergeJsons4));
                        networkSettingsM98267b.setIsMultipleInstances(zOptBoolean);
                        networkSettingsM98267b.setSubProviderId(strOptString);
                        networkSettingsM98267b.setAdSourceNameForEvents(strOptString2);
                        networkSettingsM98267b.setProviderNetworkKey(strOptString3);
                    } else {
                        if (c13371cr2.m94086b(strOptString4)) {
                            NetworkSettings networkSettingsM98267b2 = c13371cr2.f99768b.m98267b("Mediation");
                            JSONObject rewardedVideoSettings2 = networkSettingsM98267b2.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = networkSettingsM98267b2.getInterstitialSettings();
                            JSONObject bannerSettings2 = networkSettingsM98267b2.getBannerSettings();
                            JSONObject nativeAdSettings2 = networkSettingsM98267b2.getNativeAdSettings();
                            JSONObject jSONObject = new JSONObject(rewardedVideoSettings2.toString());
                            JSONObject jSONObject2 = new JSONObject(interstitialSettings2.toString());
                            try {
                                networkSettings = new NetworkSettings(next, strOptString4, strOptString5, strOptString3, jSONObjectM94088c3, IronSourceUtils.mergeJsons(jSONObject, jSONObjectMergeJsons), IronSourceUtils.mergeJsons(jSONObject2, jSONObjectMergeJsons2), IronSourceUtils.mergeJsons(new JSONObject(bannerSettings2.toString()), jSONObjectMergeJsons3), IronSourceUtils.mergeJsons(new JSONObject(nativeAdSettings2.toString()), jSONObjectMergeJsons4));
                                networkSettings.setIsMultipleInstances(zOptBoolean);
                                networkSettings.setSubProviderId(strOptString);
                                networkSettings.setAdSourceNameForEvents(strOptString2);
                                c13371cr = this;
                            } catch (Exception e3) {
                                e = e3;
                                C13582i9.m95343d().m95345a(e);
                                IronLog.INTERNAL.error(e.toString());
                                return;
                            }
                        } else {
                            c13371cr = c13371cr2;
                            networkSettings = new NetworkSettings(next, strOptString4, strOptString5, strOptString3, jSONObjectM94088c3, jSONObjectMergeJsons, jSONObjectMergeJsons2, jSONObjectMergeJsons3, jSONObjectMergeJsons4);
                            networkSettings.setIsMultipleInstances(zOptBoolean);
                            networkSettings.setSubProviderId(strOptString);
                            networkSettings.setAdSourceNameForEvents(strOptString2);
                        }
                        try {
                            c13371cr.f99768b.m98265a(networkSettings);
                            c13371cr2 = c13371cr;
                            jSONObjectM94088c = jSONObjectM94088c;
                            itKeys = itKeys;
                        } catch (Exception e4) {
                            e = e4;
                            C13582i9.m95343d().m95345a(e);
                            IronLog.INTERNAL.error(e.toString());
                            return;
                        }
                    }
                }
            }
            c13371cr2.f99768b.m98268b();
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94102a(a aVar) {
        this.f99774h = aVar;
    }

    /* JADX INFO: renamed from: c */
    public C13735m8 m94103c() {
        return this.f99769c;
    }

    /* JADX INFO: renamed from: e */
    public C14247xb m94104e() {
        return this.f99777k;
    }

    /* JADX INFO: renamed from: f */
    public InitConfig m94105f() {
        return new InitConfig(this.f99770d, this.f99771e);
    }

    /* JADX INFO: renamed from: g */
    public List<IronSource.AD_UNIT> m94106g() {
        C13956qo c13956qo;
        C13956qo c13956qo2;
        C13956qo c13956qo3;
        C13956qo c13956qo4;
        if (this.f99772f == null || this.f99769c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f99769c.getRewardedVideoConfigurations() != null && (c13956qo4 = this.f99767a) != null && !c13956qo4.m97650d().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (this.f99769c.getInterstitialConfigurations() != null && (c13956qo3 = this.f99767a) != null && !c13956qo3.m97646b().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (this.f99769c.getBannerConfigurations() != null && (c13956qo2 = this.f99767a) != null && !c13956qo2.m97644a().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (this.f99769c.getNativeAdConfigurations() != null && (c13956qo = this.f99767a) != null && !c13956qo.m97648c().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public a m94107h() {
        return this.f99774h;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m94108i() {
        return this.f99772f;
    }

    /* JADX INFO: renamed from: j */
    public C13956qo m94109j() {
        return this.f99767a;
    }

    /* JADX INFO: renamed from: k */
    public C14075so m94110k() {
        return this.f99768b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m94111o() {
        return !TextUtils.isEmpty(m94103c().getTestSuiteSettings().m94333b());
    }

    /* JADX INFO: renamed from: p */
    public boolean m94112p() {
        JSONObject jSONObject = this.f99772f;
        return (jSONObject == null || jSONObject.has("error") || this.f99767a == null || this.f99768b == null || this.f99769c == null || !m94097m()) ? false : true;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", this.f99770d);
            jSONObject.put("userId", this.f99771e);
            jSONObject.put(f99728n, this.f99772f);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject.toString();
    }
}
