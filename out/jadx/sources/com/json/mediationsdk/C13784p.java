package com.json.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.json.ApplicationGeneralSettings;
import com.json.C12909a4;
import com.json.C13288ah;
import com.json.C13290aj;
import com.json.C13315b7;
import com.json.C13361ch;
import com.json.C13371cr;
import com.json.C13419e1;
import com.json.C13439el;
import com.json.C13475fd;
import com.json.C13483fl;
import com.json.C13486fo;
import com.json.C13500g1;
import com.json.C13514gf;
import com.json.C13554hi;
import com.json.C13582i9;
import com.json.C13601is;
import com.json.C13608j;
import com.json.C13619ja;
import com.json.C13627ji;
import com.json.C13630jl;
import com.json.C13657kb;
import com.json.C13671kp;
import com.json.C13691l8;
import com.json.C13709lj;
import com.json.C13735m8;
import com.json.C13827n6;
import com.json.C13886os;
import com.json.C13920pp;
import com.json.C13923ps;
import com.json.C13989rk;
import com.json.C13994rp;
import com.json.C13995rq;
import com.json.C13998rt;
import com.json.C14072sl;
import com.json.C14080st;
import com.json.C14096t8;
import com.json.C14102te;
import com.json.C14112to;
import com.json.C14116ts;
import com.json.C14146ul;
import com.json.C14180vi;
import com.json.C14209wa;
import com.json.C14246xa;
import com.json.C14253xh;
import com.json.C14315z5;
import com.json.C14321zb;
import com.json.C14333zn;
import com.json.CachedResponse;
import com.json.EnumC13958qq;
import com.json.InterfaceC13286af;
import com.json.InterfaceC13354ca;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13391da;
import com.json.InterfaceC13441en;
import com.json.InterfaceC13625jg;
import com.json.InterfaceC13946qe;
import com.json.InterfaceC14019sd;
import com.json.InterfaceC14065se;
import com.json.InterfaceC14143ui;
import com.json.InterfaceC14221wm;
import com.json.PixelSettings;
import com.json.RunnableC14285yc;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.adquality.AdQualityBridge;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.demandOnly.C13752c;
import com.json.mediationsdk.demandOnly.C13755f;
import com.json.mediationsdk.demandOnly.C13760k;
import com.json.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.json.mediationsdk.demandOnly.InterfaceC13757h;
import com.json.mediationsdk.events.ISErrorListener;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.C13777b;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.logger.LogListener;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.metadata.MetaData;
import com.json.mediationsdk.metadata.MetaDataUtils;
import com.json.mediationsdk.model.InterstitialPlacement;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.InitializationListener;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.json.mediationsdk.sdk.SegmentListener;
import com.json.mediationsdk.server.HttpFunctions;
import com.json.mediationsdk.server.ServerURL;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceAES;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.p */
/* JADX INFO: loaded from: classes9.dex */
public class C13784p implements InterfaceC14143ui, InterfaceC13441en, InterfaceC13354ca, InterfaceC13354ca.b, InterfaceC13354ca.c, InterfaceC13354ca.a {

    /* JADX INFO: renamed from: t0 */
    private static boolean f101840t0;

    /* JADX INFO: renamed from: A */
    private Set<IronSource.AD_UNIT> f101841A;

    /* JADX INFO: renamed from: B */
    private boolean f101842B;

    /* JADX INFO: renamed from: C */
    private IronSourceSegment f101843C;

    /* JADX INFO: renamed from: D */
    private final String f101844D;

    /* JADX INFO: renamed from: E */
    private int f101845E;

    /* JADX INFO: renamed from: F */
    private boolean f101846F;

    /* JADX INFO: renamed from: G */
    private boolean f101847G;

    /* JADX INFO: renamed from: H */
    private boolean f101848H;

    /* JADX INFO: renamed from: I */
    private boolean f101849I;

    /* JADX INFO: renamed from: J */
    private boolean f101850J;

    /* JADX INFO: renamed from: K */
    private boolean f101851K;

    /* JADX INFO: renamed from: L */
    private boolean f101852L;

    /* JADX INFO: renamed from: M */
    private Boolean f101853M;

    /* JADX INFO: renamed from: N */
    private IronSourceBannerLayout f101854N;

    /* JADX INFO: renamed from: O */
    private String f101855O;

    /* JADX INFO: renamed from: P */
    private Boolean f101856P;

    /* JADX INFO: renamed from: Q */
    private InterfaceC14065se f101857Q;

    /* JADX INFO: renamed from: R */
    private C13795w f101858R;

    /* JADX INFO: renamed from: S */
    private C14253xh f101859S;

    /* JADX INFO: renamed from: T */
    private C13671kp f101860T;

    /* JADX INFO: renamed from: U */
    private C14315z5 f101861U;

    /* JADX INFO: renamed from: V */
    private InitializationListener f101862V;

    /* JADX INFO: renamed from: W */
    private InterfaceC14221wm f101863W;

    /* JADX INFO: renamed from: X */
    private AtomicBoolean f101864X;

    /* JADX INFO: renamed from: Y */
    private boolean f101865Y;

    /* JADX INFO: renamed from: Z */
    private boolean f101866Z;

    /* JADX INFO: renamed from: a */
    private final String f101867a;

    /* JADX INFO: renamed from: a0 */
    private boolean f101868a0;

    /* JADX INFO: renamed from: b */
    private final String f101869b;

    /* JADX INFO: renamed from: b0 */
    private boolean f101870b0;

    /* JADX INFO: renamed from: c */
    private final InterfaceC13358ce f101871c;

    /* JADX INFO: renamed from: c0 */
    private boolean f101872c0;

    /* JADX INFO: renamed from: d */
    private final InterfaceC13358ce.a f101873d;

    /* JADX INFO: renamed from: d0 */
    private int f101874d0;

    /* JADX INFO: renamed from: e */
    private final InterfaceC13946qe f101875e;

    /* JADX INFO: renamed from: e0 */
    private final ConcurrentHashMap<String, InterfaceC13757h.d> f101876e0;

    /* JADX INFO: renamed from: f */
    private final InterfaceC14019sd f101877f;

    /* JADX INFO: renamed from: f0 */
    private final ConcurrentHashMap<String, InterfaceC13757h.b> f101878f0;

    /* JADX INFO: renamed from: g */
    private final InterfaceC13625jg.a f101879g;

    /* JADX INFO: renamed from: g0 */
    private final ConcurrentHashMap<String, InterfaceC13757h.d> f101880g0;

    /* JADX INFO: renamed from: h */
    private IronSourceLoggerManager f101881h;

    /* JADX INFO: renamed from: h0 */
    private C13755f f101882h0;

    /* JADX INFO: renamed from: i */
    private C13989rk f101883i;

    /* JADX INFO: renamed from: i0 */
    private C13760k f101884i0;

    /* JADX INFO: renamed from: j */
    private C13777b f101885j;

    /* JADX INFO: renamed from: j0 */
    private C13752c f101886j0;

    /* JADX INFO: renamed from: k */
    private AtomicBoolean f101887k;

    /* JADX INFO: renamed from: k0 */
    private C14321zb f101888k0;

    /* JADX INFO: renamed from: l */
    private final Object f101889l;

    /* JADX INFO: renamed from: l0 */
    private C14180vi f101890l0;

    /* JADX INFO: renamed from: m */
    private C13371cr f101891m;

    /* JADX INFO: renamed from: m0 */
    private C13475fd f101892m0;

    /* JADX INFO: renamed from: n */
    private String f101893n;

    /* JADX INFO: renamed from: n0 */
    private boolean f101894n0;

    /* JADX INFO: renamed from: o */
    private String f101895o;

    /* JADX INFO: renamed from: o0 */
    private AdQualityBridge f101896o0;

    /* JADX INFO: renamed from: p */
    private String f101897p;

    /* JADX INFO: renamed from: p0 */
    private final AtomicBoolean f101898p0;

    /* JADX INFO: renamed from: q */
    private String f101899q;

    /* JADX INFO: renamed from: q0 */
    ISErrorListener f101900q0;

    /* JADX INFO: renamed from: r */
    private Map<String, String> f101901r;

    /* JADX INFO: renamed from: r0 */
    InterfaceC13286af<ISDemandOnlyInterstitialListener> f101902r0;

    /* JADX INFO: renamed from: s */
    private String f101903s;

    /* JADX INFO: renamed from: s0 */
    InterfaceC13286af<ISDemandOnlyRewardedVideoListener> f101904s0;

    /* JADX INFO: renamed from: t */
    private AtomicBoolean f101905t;

    /* JADX INFO: renamed from: u */
    private boolean f101906u;

    /* JADX INFO: renamed from: v */
    private List<IronSource.AD_UNIT> f101907v;

    /* JADX INFO: renamed from: w */
    private String f101908w;

    /* JADX INFO: renamed from: x */
    private Context f101909x;

    /* JADX INFO: renamed from: y */
    private Boolean f101910y;

    /* JADX INFO: renamed from: z */
    private Set<IronSource.AD_UNIT> f101911z;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.p$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements ISErrorListener {
        a() {
        }

        @Override // com.json.mediationsdk.events.ISErrorListener
        public void onError(Throwable th) {
            IronLog.INTERNAL.error(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.p$b */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f101913a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f101914b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f101915c;

        static {
            int[] iArr = new int[C13486fo.b.values().length];
            f101915c = iArr;
            try {
                iArr[C13486fo.b.CAPPED_PER_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101915c[C13486fo.b.CAPPED_PER_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101915c[C13486fo.b.CAPPED_PER_PACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101915c[C13486fo.b.NOT_CAPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C13787s.d.values().length];
            f101914b = iArr2;
            try {
                iArr2[C13787s.d.INIT_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101914b[C13787s.d.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[IronSource.AD_UNIT.values().length];
            f101913a = iArr3;
            try {
                iArr3[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f101913a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f101913a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f101913a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.p$c */
    /* JADX INFO: loaded from: classes5.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo96667a(String str);
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.p$d */
    /* JADX INFO: loaded from: classes5.dex */
    private static class d {

        /* JADX INFO: renamed from: a */
        static volatile C13784p f101916a = new C13784p(null);

        private d() {
        }
    }

    private C13784p() {
        this(C13439el.m94407N().mo94422f(), C13439el.m94402I().mo94418b(), C13439el.m94407N().mo94440x(), C13439el.m94407N().mo94436t(), C13439el.m94402I().mo94431o());
    }

    C13784p(InterfaceC13358ce interfaceC13358ce, InterfaceC13358ce.a aVar, InterfaceC13946qe interfaceC13946qe, InterfaceC14019sd interfaceC14019sd, InterfaceC13625jg.a aVar2) {
        this.f101867a = getClass().getName();
        this.f101869b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b8.4.0";
        this.f101889l = new Object();
        this.f101891m = null;
        this.f101893n = null;
        this.f101895o = "";
        this.f101897p = null;
        this.f101899q = null;
        this.f101901r = null;
        this.f101903s = null;
        this.f101906u = false;
        this.f101910y = null;
        this.f101842B = true;
        this.f101844D = "sessionDepth";
        this.f101856P = null;
        this.f101894n0 = false;
        this.f101871c = interfaceC13358ce;
        this.f101873d = aVar;
        this.f101875e = interfaceC13946qe;
        this.f101877f = interfaceC14019sd;
        this.f101879g = aVar2;
        m96588w();
        this.f101887k = new AtomicBoolean();
        this.f101911z = new HashSet();
        this.f101841A = new HashSet();
        this.f101847G = false;
        this.f101846F = false;
        this.f101848H = false;
        this.f101905t = new AtomicBoolean(true);
        this.f101864X = new AtomicBoolean(false);
        this.f101898p0 = new AtomicBoolean(false);
        this.f101845E = 0;
        this.f101849I = false;
        this.f101850J = false;
        this.f101851K = false;
        this.f101852L = false;
        this.f101908w = IronSourceUtils.getSessionId();
        this.f101853M = Boolean.FALSE;
        this.f101870b0 = false;
        this.f101855O = null;
        this.f101857Q = null;
        this.f101862V = null;
        this.f101863W = null;
        this.f101858R = null;
        this.f101865Y = false;
        this.f101876e0 = new ConcurrentHashMap<>();
        this.f101880g0 = new ConcurrentHashMap<>();
        this.f101878f0 = new ConcurrentHashMap<>();
        this.f101882h0 = null;
        this.f101884i0 = null;
        this.f101886j0 = null;
        this.f101874d0 = 1;
        this.f101888k0 = new C14321zb();
        C14180vi c14180vi = new C14180vi();
        this.f101890l0 = c14180vi;
        this.f101892m0 = new C13475fd(c14180vi);
        this.f101900q0 = new a();
        this.f101896o0 = null;
        this.f101902r0 = new InterfaceC13286af.a();
        this.f101904s0 = new InterfaceC13286af.b();
    }

    /* synthetic */ C13784p(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: A */
    private boolean m96516A() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94109j() == null || this.f101891m.m94109j().m97644a() == null || this.f101891m.m94109j().m97644a().size() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    private synchronized boolean m96517C() {
        return this.f101906u;
    }

    /* JADX INFO: renamed from: D */
    private boolean m96518D() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getInterstitialConfigurations() == null) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    private boolean m96519E() {
        return m96518D() && m96520G();
    }

    /* JADX INFO: renamed from: G */
    private boolean m96520G() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94109j() == null || this.f101891m.m94109j().m97646b() == null || this.f101891m.m94109j().m97646b().size() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    private boolean m96521H() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getNativeAdConfigurations() == null) ? false : true;
    }

    /* JADX INFO: renamed from: I */
    private boolean m96522I() {
        return m96521H() && m96523J();
    }

    /* JADX INFO: renamed from: J */
    private boolean m96523J() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94109j() == null || this.f101891m.m94109j().m97648c() == null || this.f101891m.m94109j().m97648c().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: L */
    private boolean m96524L() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getRewardedVideoConfigurations() == null) ? false : true;
    }

    /* JADX INFO: renamed from: M */
    private boolean m96525M() {
        return m96524L() && m96526N();
    }

    /* JADX INFO: renamed from: N */
    private boolean m96526N() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94109j() == null || this.f101891m.m94109j().m97650d() == null || this.f101891m.m94109j().m97650d().size() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: T */
    private void m96527T() {
        if (this.f101862V == null || !this.f101864X.compareAndSet(false, true)) {
            return;
        }
        IronLog.CALLBACK.verbose("onInitializationCompleted()");
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.TROUBLESHOOTING_INIT_COMPLETED, IronSourceUtils.getMediationAdditionalData(false)));
        this.f101862V.onInitializationComplete();
    }

    /* JADX INFO: renamed from: V */
    private void m96528V() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapM95909c = C13709lj.m95904b().m95909c();
        if (concurrentHashMapM95909c.containsKey(C13781a.f101792c)) {
            String str = concurrentHashMapM95909c.get(C13781a.f101792c).get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C13619ja.f100803a.m95482b(!MetaDataUtils.getMetaDataBooleanValue(str));
        }
    }

    /* JADX INFO: renamed from: W */
    private boolean m96529W() {
        return this.f101896o0 == null && this.f101898p0.get() && this.f101891m.m94103c().getAdQualityConfigurations().m93788a() && AdQualityBridge.adQualityAvailable();
    }

    /* JADX INFO: renamed from: X */
    private void m96530X() {
        if (this.f101848H) {
            m96532Z();
            return;
        }
        boolean zM94987h = this.f101891m.m94103c().getBannerConfigurations().m97073d().m94987h();
        this.f101872c0 = zM94987h;
        if (zM94987h) {
            m96531Y();
        } else {
            m96572f0();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m96531Y() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97644a());
        if (listM96538a.size() > 0) {
            this.f101861U = new C14315z5(listM96538a, this.f101891m.m94103c().getBannerConfigurations(), IronSourceUtils.getUserIdForNetworks(), C13709lj.m95904b(), this.f101843C);
            m96587v();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96539a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m96532Z() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.f101891m.m94109j().m97644a().size(); i3++) {
            String str = this.f101891m.m94109j().m97644a().get(i3);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f101891m.m94110k().m98267b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96539a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.BANNER, false);
            return;
        }
        synchronized (this.f101878f0) {
            try {
                C13827n6 c13827n6M96112c = this.f101891m.m94103c().getBannerConfigurations();
                InterfaceC13391da.a aVar = new InterfaceC13391da.a("Mediation");
                if (c13827n6M96112c.m97081l()) {
                    aVar.m94211a("isOneFlow", 1);
                }
                this.f101886j0 = new C13752c(arrayList, c13827n6M96112c, m96656n(), m96657o(), new InterfaceC13391da.b(C13627ji.m95518i(), aVar));
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC13757h.b bVar : this.f101878f0.values()) {
            this.f101886j0.mo96279a(bVar.getBanner(), bVar.getInstanceId());
        }
        this.f101878f0.clear();
    }

    /* JADX INFO: renamed from: a */
    private int m96533a(C13920pp c13920pp) {
        return (this.f101868a0 || this.f101865Y || !c13920pp.m97502k().m94984e()) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    private C13371cr m96534a(Context context, String str, c cVar) {
        C13371cr c13371cr = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String strMo96631b = mo96631b(context);
            if (TextUtils.isEmpty(strMo96631b)) {
                strMo96631b = this.f101871c.mo93912J(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = strMo96631b;
            IronSourceSegment ironSourceSegment = this.f101843C;
            String strSendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, m96656n(), str, str2, m96659q(), this.f101865Y, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, m96592B()), C13288ah.m93542a().toString(), cVar);
            if (strSendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(strSendPostRequest);
                String strOptString = jSONObject.optString(C13371cr.f99728n, null);
                if (TextUtils.isEmpty(strOptString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                strSendPostRequest = m96537a(strOptString, Boolean.valueOf(jSONObject.optBoolean("compression", false)));
                if (TextUtils.isEmpty(strSendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    m96600U();
                    return null;
                }
            }
            C13371cr c13371cr2 = new C13371cr(context, m96656n(), str, strSendPostRequest);
            try {
                c13371cr2.m94102a(C13371cr.a.SERVER);
                if (c13371cr2.m94112p()) {
                    return c13371cr2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e3) {
                e = e3;
                c13371cr = c13371cr2;
                C13582i9.m95343d().m95345a(e);
                IronLog.INTERNAL.warning("exception = " + e);
                return c13371cr;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    private C13755f m96535a(List<NetworkSettings> list) {
        C13554hi c13554hiM96113d = this.f101891m.m94103c().getInterstitialConfigurations();
        InterfaceC13391da.a aVar = new InterfaceC13391da.a("Mediation");
        if (c13554hiM96113d.m95191k()) {
            aVar.m94211a("isOneFlow", 1);
        }
        return new C13755f(list, c13554hiM96113d, C13747c.m96225b(), this.f101902r0, m96656n(), m96657o(), new InterfaceC13391da.b(C13627ji.m95518i(), aVar));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private IronSourceError m96536a(C13787s.d dVar) {
        if (!this.f101851K) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.f101848H) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == C13787s.d.INIT_FAILED) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar == C13787s.d.INIT_IN_PROGRESS && C13787s.m96763c().m96792d()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m96537a(String str, Boolean bool) {
        return bool.booleanValue() ? IronSourceAES.decryptAndDecompress(C14246xa.m98926b().m98928c(), str) : IronSourceAES.decode(C14246xa.m98926b().m98928c(), str);
    }

    /* JADX INFO: renamed from: a */
    private List<NetworkSettings> m96538a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            String str = arrayList.get(i3);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.f101891m.m94110k().m98267b(str));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    private void m96539a(int i3, JSONObject jSONObject) {
        C13627ji.m95518i().mo94818a(new C13657kb(i3, jSONObject));
    }

    /* JADX INFO: renamed from: a */
    private void m96540a(C12909a4 c12909a4, Context context, C13371cr c13371cr) {
        C13627ji.m95518i().mo94819a(c12909a4.m90667c(), context);
        C13627ji.m95518i().mo94823b(c12909a4.m90668d(), context);
        C13627ji.m95518i().mo94822b(c12909a4.m90670f());
        C13627ji.m95518i().mo94817a(c12909a4.m90669e());
        C13627ji.m95518i().mo94826c(c12909a4.m90665a());
        C13627ji.m95518i().mo94827c(c12909a4.m90673i(), context);
        C13627ji.m95518i().mo94821a(c12909a4.m90672h(), context);
        C13627ji.m95518i().mo94825b(c12909a4.m90674j(), context);
        C13627ji.m95518i().mo94829d(c12909a4.m90671g(), context);
        C13627ji.m95518i().m96089a(c13371cr.m94103c().getApplicationConfigurations().m98360i());
        C13627ji.m95518i().mo94820a(c12909a4.m90675k());
        C13627ji.m95518i().mo94828d(c12909a4.m90666b());
    }

    /* JADX INFO: renamed from: a */
    private void m96541a(C13371cr c13371cr) {
        this.f101885j.setDebugLevel(c13371cr.m94103c().getApplicationConfigurations().m98358g().m94975b());
        this.f101881h.setLoggerDebugLevel("console", c13371cr.m94103c().getApplicationConfigurations().m98358g().m94974a());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m96542a(C13371cr c13371cr, Context context) {
        C12909a4 c12909a4M95547g;
        C14333zn c14333zn;
        boolean zM90676l = m96524L() ? c13371cr.m94103c().getRewardedVideoConfigurations().m97505n().m90676l() : false;
        boolean zM90676l2 = m96518D() ? c13371cr.m94103c().getInterstitialConfigurations().m95190j().m90676l() : false;
        boolean zM90676l3 = m96590y() ? c13371cr.m94103c().getBannerConfigurations().m97077h().m90676l() : false;
        boolean zM90676l4 = m96521H() ? c13371cr.m94103c().getNativeAdConfigurations().getEventsConfigurations().m90676l() : false;
        PixelSettings pixelSettingsM98359h = c13371cr.m94103c().getApplicationConfigurations().m98359h();
        boolean zM93581i = pixelSettingsM98359h.m93581i();
        if (zM90676l) {
            m96558b(c13371cr.m94103c().getRewardedVideoConfigurations().m97505n(), context, c13371cr);
        } else {
            C13994rp.m97779i().mo94824b(false);
        }
        if (zM90676l2) {
            c12909a4M95547g = c13371cr.m94103c().getInterstitialConfigurations().m95190j();
        } else {
            if (!zM90676l3) {
                if (zM90676l4) {
                    c12909a4M95547g = c13371cr.m94103c().getNativeAdConfigurations().getEventsConfigurations();
                } else {
                    C13627ji.m95518i().mo94824b(false);
                }
                c14333zn = C14333zn.f104923P;
                c14333zn.mo94824b(zM93581i);
                if (zM93581i) {
                    c14333zn.mo94823b(pixelSettingsM98359h.m93582j(), context);
                    c14333zn.mo94827c(pixelSettingsM98359h.m93584l(), context);
                    c14333zn.mo94821a(pixelSettingsM98359h.m93583k(), context);
                    c14333zn.mo94820a(pixelSettingsM98359h.m93579g());
                    c14333zn.mo94828d(pixelSettingsM98359h.m93580h());
                }
            }
            c12909a4M95547g = c13371cr.m94103c().getBannerConfigurations().m97077h();
        }
        m96540a(c12909a4M95547g, context, c13371cr);
        c14333zn = C14333zn.f104923P;
        c14333zn.mo94824b(zM93581i);
        if (zM93581i) {
            c14333zn.mo94823b(pixelSettingsM98359h.m93582j(), context);
            c14333zn.mo94827c(pixelSettingsM98359h.m93584l(), context);
            c14333zn.mo94821a(pixelSettingsM98359h.m93583k(), context);
            c14333zn.mo94820a(pixelSettingsM98359h.m93579g());
            c14333zn.mo94828d(pixelSettingsM98359h.m93580h());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96543a(ApplicationGeneralSettings applicationGeneralSettings) {
        C13619ja c13619ja = C13619ja.f100803a;
        c13619ja.m95484c(applicationGeneralSettings.getShouldUseAppSet());
        c13619ja.m95480a(applicationGeneralSettings.getShouldReuseAdvId());
        c13619ja.m95479a(applicationGeneralSettings.getUserAgentExpirationThresholdInHours());
        this.f101877f.mo94596a(applicationGeneralSettings);
    }

    /* JADX INFO: renamed from: a */
    private void m96544a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    /* JADX INFO: renamed from: a */
    private void m96545a(IronSource.AD_UNIT ad_unit, boolean z2) {
        ConcurrentHashMap concurrentHashMap;
        int i3 = b.f101913a[ad_unit.ordinal()];
        if (i3 == 1) {
            if (!this.f101846F) {
                if (this.f101865Y) {
                    if (this.f101866Z) {
                        this.f101866Z = false;
                        C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    return;
                }
                if (z2 || m96524L() || this.f101841A.contains(ad_unit)) {
                    C14112to.m98407a().m98439a(false, (AdInfo) null);
                    return;
                }
                return;
            }
            Iterator<InterfaceC13757h.d> it = this.f101880g0.values().iterator();
            while (it.hasNext()) {
                String strMo96321c = it.next().getInstanceId();
                this.f101904s0.mo93537a(strMo96321c).onRewardedVideoAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            concurrentHashMap = this.f101880g0;
        } else if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            if (!this.f101848H) {
                if (this.f101853M.booleanValue()) {
                    this.f101853M = Boolean.FALSE;
                    C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, "init() had failed"));
                    this.f101854N = null;
                    this.f101855O = null;
                    return;
                }
                return;
            }
            for (InterfaceC13757h.b bVar : this.f101878f0.values()) {
                ISDemandOnlyBannerLayout iSDemandOnlyBannerLayoutM96325g = bVar.getBanner();
                if (iSDemandOnlyBannerLayoutM96325g != null) {
                    iSDemandOnlyBannerLayoutM96325g.getListener().m95830a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                }
            }
            concurrentHashMap = this.f101878f0;
        } else {
            if (!this.f101847G) {
                if (this.f101870b0) {
                    this.f101870b0 = false;
                    C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
                return;
            }
            Iterator<InterfaceC13757h.d> it2 = this.f101876e0.values().iterator();
            while (it2.hasNext()) {
                String strMo96321c2 = it2.next().getInstanceId();
                this.f101902r0.mo93537a(strMo96321c2).onInterstitialAdLoadFailed(strMo96321c2, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
            }
            concurrentHashMap = this.f101876e0;
        }
        concurrentHashMap.clear();
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m96546a(InterfaceC13757h.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String strMo96321c = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + strMo96321c);
        try {
            if (!this.f101850J) {
                ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
                return;
            }
            if (!this.f101847G) {
                ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
                return;
            }
            C13787s.d dVarM96784a = C13787s.m96763c().m96784a();
            if (dVarM96784a == C13787s.d.INIT_FAILED) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            IronSourceError ironSourceErrorMo96323a = dVar.mo96323a();
            if (ironSourceErrorMo96323a != null) {
                if (ironSourceErrorMo96323a.getErrorCode() == 1060) {
                    m96557b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                }
                ironLog.error(ironSourceErrorMo96323a.toString());
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, ironSourceErrorMo96323a);
                return;
            }
            m96569e(dVar.getActivity());
            if (dVarM96784a == C13787s.d.INIT_IN_PROGRESS) {
                if (C13787s.m96763c().m96792d()) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                } else {
                    synchronized (this.f101876e0) {
                        this.f101876e0.put(dVar.getInstanceId(), dVar);
                    }
                    if (!TextUtils.isEmpty(dVar.getInstanceId())) {
                        m96539a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                    }
                }
                return;
            }
            if (!m96519E()) {
                ironLog.error("No interstitial configurations found");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            synchronized (this.f101876e0) {
                try {
                    C13755f c13755f = this.f101882h0;
                    if (c13755f == null) {
                        this.f101876e0.put(dVar.getInstanceId(), dVar);
                        if (!TextUtils.isEmpty(dVar.getAdMarkup())) {
                            m96539a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                        }
                        return;
                    }
                    c13755f.mo96302a(dVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th2) {
            C13582i9.m95343d().m95345a(th2);
            IronLog.API.error(th2.getMessage());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strMo96321c, new IronSourceError(510, th2.getMessage()));
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m96547a(InterfaceC14221wm interfaceC14221wm) {
        this.f101863W = interfaceC14221wm;
    }

    /* JADX INFO: renamed from: a */
    private void m96548a(String str, C13691l8 c13691l8) {
        if (m96554a(str, 1, 128)) {
            return;
        }
        c13691l8.m95837a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    /* JADX INFO: renamed from: a */
    private void m96549a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e3), 3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96550a(boolean z2, String str) {
        if (z2) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.f101846F, true, this.f101874d0);
            if (str != null) {
                m96549a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            m96557b(IronSourceConstants.RV_API_IS_CAPPED_TRUE, mediationAdditionalData);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX INFO: renamed from: a */
    private void m96551a(boolean z2, boolean z3, int i3, JSONObject jSONObject, boolean z4) {
        String str;
        String str2;
        try {
            StringBuilder sb = new StringBuilder();
            if (!z3) {
                if (z2) {
                    sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(this.f101871c.mo93948q())));
                    jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
                    jSONObject.put("sessionDepth", i3);
                    if (z4) {
                        if (z3) {
                            str2 = "isMultipleAdObjects";
                        } else {
                            str2 = "isMultipleAdUnits";
                        }
                        jSONObject.put(str2, 1);
                    }
                } else {
                    sb.append(StringUtils.COMMA);
                    str = IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW;
                }
                C13994rp.m97779i().mo94818a(new C13657kb(14, jSONObject));
            }
            str = String.format(",Activity=%s", Boolean.valueOf(ContextProvider.getInstance().getCurrentActiveActivity() != null));
            sb.append(str);
            sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(this.f101871c.mo93948q())));
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
            jSONObject.put("sessionDepth", i3);
            if (z4) {
                if (z3) {
                    str2 = "isMultipleAdObjects";
                } else {
                    str2 = "isMultipleAdUnits";
                }
                jSONObject.put(str2, 1);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(14, jSONObject));
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m96552a(boolean z2, boolean z3, boolean z4, IronSource.AD_UNIT... ad_unitArr) {
        JSONObject mediationAdditionalData;
        try {
            int i3 = 0;
            for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
                if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    this.f101850J = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                    this.f101851K = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    this.f101849I = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                    this.f101852L = true;
                }
            }
            if (C13787s.m96763c().m96784a() == C13787s.d.INIT_FAILED) {
                try {
                    if (this.f101883i != null) {
                        int length = ad_unitArr.length;
                        while (i3 < length) {
                            IronSource.AD_UNIT ad_unit2 = ad_unitArr[i3];
                            if (!this.f101911z.contains(ad_unit2)) {
                                m96545a(ad_unit2, true);
                            }
                            i3++;
                        }
                    }
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            } else {
                if (!m96517C()) {
                    mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z3);
                    int length2 = ad_unitArr.length;
                    while (i3 < length2) {
                        IronSource.AD_UNIT ad_unit3 = ad_unitArr[i3];
                        if (this.f101911z.contains(ad_unit3)) {
                            this.f101881h.log(IronSourceLogger.IronSourceTag.API, ad_unit3 + " ad unit has started initializing.", 3);
                        } else {
                            this.f101911z.add(ad_unit3);
                            this.f101841A.add(ad_unit3);
                            try {
                                mediationAdditionalData.put(ad_unit3.toString(), true);
                            } catch (Exception e4) {
                                C13582i9.m95343d().m95345a(e4);
                                IronLog.INTERNAL.error(e4.toString());
                            }
                        }
                        i3++;
                    }
                } else {
                    if (this.f101907v == null) {
                        return;
                    }
                    try {
                        new C13483fl().m94706a(this.f101891m.m94103c().getApplicationConfigurations().m98355d().m93845b(), m96592B());
                    } catch (Exception e5) {
                        C13582i9.m95343d().m95345a(e5);
                        IronLog.INTERNAL.error(e5.toString());
                    }
                    mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z3);
                    for (IronSource.AD_UNIT ad_unit4 : ad_unitArr) {
                        if (this.f101911z.contains(ad_unit4)) {
                            m96544a(ad_unit4);
                        } else {
                            this.f101911z.add(ad_unit4);
                            this.f101841A.add(ad_unit4);
                            try {
                                mediationAdditionalData.put(ad_unit4.toString(), true);
                            } catch (Exception e6) {
                                C13582i9.m95343d().m95345a(e6);
                                IronLog.INTERNAL.error(e6.toString());
                            }
                            List<IronSource.AD_UNIT> list = this.f101907v;
                            if (list == null || !list.contains(ad_unit4)) {
                                m96545a(ad_unit4, false);
                            } else {
                                m96559b(ad_unit4);
                            }
                        }
                    }
                }
                JSONObject jSONObject = mediationAdditionalData;
                int i4 = 1 + this.f101845E;
                this.f101845E = i4;
                m96551a(z2, z3, i4, jSONObject, z4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m96553a(InterfaceC13757h.b bVar) {
        if (C13787s.m96763c().m96784a() != C13787s.d.INIT_IN_PROGRESS) {
            return false;
        }
        synchronized (this.f101878f0) {
            this.f101878f0.put(bVar.getInstanceId(), bVar);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m96554a(String str, int i3, int i4) {
        return str != null && str.length() >= i3 && str.length() <= i4;
    }

    /* JADX INFO: renamed from: a0 */
    private void m96555a0() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.f101891m.m94109j().m97646b().size(); i3++) {
            String str = this.f101891m.m94109j().m97646b().get(i3);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f101891m.m94110k().m98267b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96539a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        synchronized (this.f101876e0) {
            this.f101882h0 = m96535a((List<NetworkSettings>) arrayList);
        }
        Iterator<InterfaceC13757h.d> it = this.f101876e0.values().iterator();
        while (it.hasNext()) {
            this.f101882h0.mo96302a(it.next());
        }
        this.f101876e0.clear();
    }

    /* JADX INFO: renamed from: b */
    private C13760k m96556b(List<NetworkSettings> list) {
        C13920pp c13920ppM96115f = this.f101891m.m94103c().getRewardedVideoConfigurations();
        InterfaceC13391da.a aVar = new InterfaceC13391da.a("Mediation");
        if (c13920ppM96115f.m97495d()) {
            aVar.m94211a("isOneFlow", 1);
        }
        return new C13760k(list, c13920ppM96115f, C13747c.m96225b(), this.f101904s0, m96656n(), m96657o(), new InterfaceC13391da.b(C13994rp.m97779i(), aVar));
    }

    /* JADX INFO: renamed from: b */
    private void m96557b(int i3, JSONObject jSONObject) {
        C13994rp.m97779i().mo94818a(new C13657kb(i3, jSONObject));
    }

    /* JADX INFO: renamed from: b */
    private void m96558b(C12909a4 c12909a4, Context context, C13371cr c13371cr) {
        C13994rp.m97779i().mo94819a(c12909a4.m90667c(), context);
        C13994rp.m97779i().mo94823b(c12909a4.m90668d(), context);
        C13994rp.m97779i().mo94822b(c12909a4.m90670f());
        C13994rp.m97779i().mo94817a(c12909a4.m90669e());
        C13994rp.m97779i().mo94826c(c12909a4.m90665a());
        C13994rp.m97779i().mo94827c(c12909a4.m90673i(), context);
        C13994rp.m97779i().mo94821a(c12909a4.m90672h(), context);
        C13994rp.m97779i().mo94825b(c12909a4.m90674j(), context);
        C13994rp.m97779i().mo94829d(c12909a4.m90671g(), context);
        C13994rp.m97779i().m96089a(c13371cr.m94103c().getApplicationConfigurations().m98360i());
        C13994rp.m97779i().mo94820a(c12909a4.m90675k());
        C13994rp.m97779i().mo94828d(c12909a4.m90666b());
    }

    /* JADX INFO: renamed from: b */
    private void m96559b(IronSource.AD_UNIT ad_unit) {
        int i3 = b.f101913a[ad_unit.ordinal()];
        if (i3 == 1) {
            m96573g0();
        } else if (i3 == 2) {
            m96565c0();
        } else {
            if (i3 != 3) {
                return;
            }
            m96530X();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m96560b(C13371cr c13371cr) {
        return c13371cr != null && c13371cr.m94111o();
    }

    /* JADX INFO: renamed from: b */
    private boolean m96561b(InterfaceC13757h.b bVar) {
        synchronized (this.f101878f0) {
            try {
                if (this.f101886j0 != null) {
                    return false;
                }
                this.f101878f0.put(bVar.getInstanceId(), bVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m96562b(List<IronSource.AD_UNIT> list, boolean z2, C13735m8 c13735m8) {
        IronLog.INTERNAL.verbose();
        try {
            this.f101885j.m96494a(c13735m8.getApplicationConfigurations().m98358g().m94977d());
            this.f101907v = list;
            m96564c(true);
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z2) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
                C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.FIRST_INSTANCE_RESULT, mediationAdditionalData));
            }
            int cmpId = c13735m8.getApplicationConfigurations().m98356e().getCmpId();
            if (cmpId >= 0) {
                C14096t8 c14096t8 = new C14096t8();
                c14096t8.m98369a(cmpId);
                c14096t8.m98370a(cmpId, this.f101891m.m94110k().m98270d());
            }
            C13627ji.m95518i().m96104h();
            C13994rp.m97779i().m96104h();
            C13747c.m96225b().m96239b(m96656n(), m96657o());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.f101911z.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        m96559b(ad_unit);
                    } else {
                        m96545a(ad_unit, false);
                    }
                }
            }
            if (m96589x() && m96529W()) {
                AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), m96656n(), m96657o(), new C13419e1(), this.f101891m.m94103c().getApplicationConfigurations().m98358g().m94974a());
                this.f101896o0 = adQualityBridge;
                IronSourceSegment ironSourceSegment = this.f101843C;
                if (ironSourceSegment != null) {
                    adQualityBridge.setSegment(ironSourceSegment);
                }
            }
            m96527T();
            InterfaceC14221wm interfaceC14221wmM96584r = m96584r();
            if (interfaceC14221wmM96584r != null) {
                interfaceC14221wmM96584r.mo97527a(this.f101891m);
            }
            return true;
        } catch (Exception e4) {
            C13582i9.m95343d().m95345a(e4);
            IronLog.INTERNAL.error(e4.toString());
            InterfaceC14221wm interfaceC14221wmM96584r2 = m96584r();
            if (interfaceC14221wmM96584r2 != null) {
                interfaceC14221wmM96584r2.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "onInitSuccess() had failed"));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m96563b0() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.f101891m.m94109j().m97650d().size(); i3++) {
            String str = this.f101891m.m94109j().m97650d().get(i3);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f101891m.m94110k().m98267b(str));
            }
        }
        if (arrayList.isEmpty()) {
            m96545a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        synchronized (this.f101880g0) {
            this.f101884i0 = m96556b(arrayList);
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            m96545a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        Iterator<InterfaceC13757h.d> it = this.f101880g0.values().iterator();
        while (it.hasNext()) {
            this.f101884i0.mo96335a(it.next());
        }
        this.f101880g0.clear();
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m96564c(boolean z2) {
        this.f101906u = z2;
    }

    /* JADX INFO: renamed from: c0 */
    private void m96565c0() {
        if (this.f101847G) {
            m96555a0();
        } else {
            m96568d0();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m96566d(Activity activity, String str) {
        try {
            InterstitialPlacement interstitialPlacementM96580m = m96580m(str);
            if (interstitialPlacementM96580m == null) {
                interstitialPlacementM96580m = m96575i();
            }
            if (interstitialPlacementM96580m == null) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                C13514gf.m94830a().m94859a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), (AdInfo) null);
                return;
            }
            if (activity != null) {
                m96569e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                C13514gf.m94830a().m94859a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), (AdInfo) null);
                return;
            }
            this.f101859S.m94633a(activity, new Placement(interstitialPlacementM96580m));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m96567d(Context context) {
        AtomicBoolean atomicBoolean = this.f101887k;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        C13601is.m95407a().m95408a(new RunnableC14285yc(context));
        C13627ji.m95518i().m96088a(context, this.f101843C);
        C13994rp.m97779i().m96088a(context, this.f101843C);
        C14333zn.f104923P.m96088a(context, this.f101843C);
    }

    /* JADX INFO: renamed from: d0 */
    private void m96568d0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97646b());
        if (listM96538a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96539a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        C14253xh c14253xh = new C14253xh(listM96538a, this.f101891m.m94103c().getInterstitialConfigurations(), IronSourceUtils.getUserIdForNetworks(), C13709lj.m95904b(), this.f101843C);
        this.f101859S = c14253xh;
        Boolean bool = this.f101910y;
        if (bool != null) {
            c14253xh.m95047a(this.f101909x, bool.booleanValue());
        }
        if (this.f101870b0) {
            this.f101870b0 = false;
            this.f101859S.m95032A();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m96569e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog.INTERNAL.verbose("activity is updated to: " + activity.hashCode());
    }

    /* JADX INFO: renamed from: e */
    private void m96570e(Activity activity, String str) {
        Placement placementM96583p;
        try {
            placementM96583p = m96583p(str);
            if (placementM96583p == null) {
                try {
                    placementM96583p = m96576j();
                } catch (Exception e3) {
                    e = e3;
                    C13582i9.m95343d().m95345a(e);
                    this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo()", e);
                }
            }
            if (placementM96583p == null) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticRewardedVideo error: empty default placement in response", 3);
                C14112to.m98407a().m98436a(new IronSourceError(1021, "showProgrammaticRewardedVideo error: empty default placement in response"), (AdInfo) null);
                return;
            }
        } catch (Exception e4) {
            e = e4;
            placementM96583p = null;
        }
        if (activity != null) {
            m96569e(activity);
        } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showRewardedVideo when initializing SDK with context", 3);
            C14112to.m98407a().m98436a(ErrorBuilder.buildInitFailedError("Activity must be provided in showRewardedVideo when initializing SDK with context", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            return;
        }
        C13671kp c13671kp = this.f101860T;
        if (c13671kp != null && (this.f101865Y || this.f101868a0)) {
            c13671kp.m94633a(activity, placementM96583p);
            return;
        }
        InterfaceC14065se interfaceC14065se = this.f101857Q;
        if (interfaceC14065se != null) {
            interfaceC14065se.mo96710a(activity, placementM96583p);
            return;
        }
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet", 3);
        C14112to.m98407a().m98436a(new IronSourceError(1023, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"), (AdInfo) null);
    }

    /* JADX INFO: renamed from: e0 */
    private void m96571e0() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97650d());
        if (listM96538a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f101874d0);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96557b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        C13785q c13785q = new C13785q(listM96538a, this.f101891m.m94103c().getRewardedVideoConfigurations(), m96656n(), IronSourceUtils.getUserIdForNetworks(), C13709lj.m95904b().m95905a(), this.f101843C);
        this.f101857Q = c13785q;
        Boolean bool = this.f101910y;
        if (bool != null) {
            c13785q.mo96711a(this.f101909x, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m96572f0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97644a());
        if (listM96538a.size() > 0) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.f101858R = new C13795w(listM96538a, new C13774k(m96656n(), IronSourceUtils.getUserIdForNetworks(), this.f101891m.m94103c().getBannerConfigurations()), C13709lj.m95904b().m95905a(), this.f101843C);
            m96587v();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96539a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m96573g0() {
        if (this.f101846F) {
            m96563b0();
            return;
        }
        C13920pp c13920ppM96115f = this.f101891m.m94103c().getRewardedVideoConfigurations();
        this.f101868a0 = c13920ppM96115f.m97502k().m94987h();
        this.f101874d0 = m96533a(c13920ppM96115f);
        if (this.f101865Y || this.f101868a0) {
            m96574h0();
        } else {
            m96571e0();
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m96574h0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97650d());
        if (listM96538a.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f101874d0);
            m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            m96557b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            m96545a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        C13671kp c13671kp = new C13671kp(listM96538a, this.f101891m.m94103c().getRewardedVideoConfigurations(), IronSourceUtils.getUserIdForNetworks(), this.f101865Y, C13709lj.m95904b(), this.f101843C);
        this.f101860T = c13671kp;
        Boolean bool = this.f101910y;
        if (bool != null) {
            c13671kp.m95047a(this.f101909x, bool.booleanValue());
        }
        if (this.f101866Z && this.f101865Y) {
            this.f101866Z = false;
            this.f101860T.m95032A();
        }
    }

    /* JADX INFO: renamed from: i */
    private InterstitialPlacement m96575i() {
        C13554hi c13554hiM96113d = this.f101891m.m94103c().getInterstitialConfigurations();
        if (c13554hiM96113d != null) {
            return c13554hiM96113d.m95179a();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private Placement m96576j() {
        C13920pp c13920ppM96115f = this.f101891m.m94103c().getRewardedVideoConfigurations();
        if (c13920ppM96115f != null) {
            return c13920ppM96115f.m97490a();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private C13315b7 m96577k(String str) {
        C13315b7 c13315b7M97069a;
        C13827n6 c13827n6M96112c = this.f101891m.m94103c().getBannerConfigurations();
        if (c13827n6M96112c == null) {
            return new C14209wa();
        }
        return (TextUtils.isEmpty(str) || (c13315b7M97069a = c13827n6M96112c.m97069a(str)) == null) ? c13827n6M96112c.m97079j() : c13315b7M97069a;
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC13391da m96578k() {
        return new InterfaceC13391da.b(C13994rp.m97779i(), new InterfaceC13391da.a("IronSource"));
    }

    /* JADX INFO: renamed from: l */
    private C13486fo.b m96579l(String str) {
        InterstitialPlacement interstitialPlacementM96580m;
        C13371cr c13371cr = this.f101891m;
        if (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getInterstitialConfigurations() == null) {
            return C13486fo.b.NOT_CAPPED;
        }
        try {
            interstitialPlacementM96580m = m96580m(str);
            if (interstitialPlacementM96580m == null) {
                try {
                    interstitialPlacementM96580m = m96575i();
                    if (interstitialPlacementM96580m == null) {
                        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
                    }
                } catch (Exception e3) {
                    e = e3;
                    C13582i9.m95343d().m95345a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        } catch (Exception e4) {
            e = e4;
            interstitialPlacementM96580m = null;
        }
        return interstitialPlacementM96580m == null ? C13486fo.b.NOT_CAPPED : m96602a(interstitialPlacementM96580m);
    }

    /* JADX INFO: renamed from: m */
    private InterstitialPlacement m96580m(String str) {
        C13554hi c13554hiM96113d = this.f101891m.m94103c().getInterstitialConfigurations();
        if (c13554hiM96113d != null) {
            return c13554hiM96113d.m95180a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static C13784p m96581m() {
        return d.f101916a;
    }

    /* JADX INFO: renamed from: o */
    private C13486fo.b m96582o(String str) {
        Placement placementM96583p;
        C13371cr c13371cr = this.f101891m;
        if (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getRewardedVideoConfigurations() == null) {
            return C13486fo.b.NOT_CAPPED;
        }
        try {
            placementM96583p = m96583p(str);
            if (placementM96583p == null) {
                try {
                    placementM96583p = m96576j();
                    if (placementM96583p == null) {
                        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
                    }
                } catch (Exception e3) {
                    e = e3;
                    C13582i9.m95343d().m95345a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        } catch (Exception e4) {
            e = e4;
            placementM96583p = null;
        }
        return placementM96583p == null ? C13486fo.b.NOT_CAPPED : m96603a(placementM96583p);
    }

    /* JADX INFO: renamed from: p */
    private Placement m96583p(String str) {
        C13920pp c13920ppM96115f = this.f101891m.m94103c().getRewardedVideoConfigurations();
        if (c13920ppM96115f != null) {
            return c13920ppM96115f.m97491a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private synchronized InterfaceC14221wm m96584r() {
        return this.f101863W;
    }

    /* JADX INFO: renamed from: u */
    private boolean m96585u(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* JADX INFO: renamed from: v */
    private C13691l8 m96586v(String str) {
        IronSourceError ironSourceError;
        String str2;
        C13691l8 c13691l8 = new C13691l8();
        if (str != null) {
            if (m96554a(str, 5, 10)) {
                str2 = m96585u(str) ? "length should be between 5-10 characters" : "should contain only english characters and numbers";
                return c13691l8;
            }
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(506, "Init Fail - appKey is missing");
        }
        c13691l8.m95837a(ironSourceError);
        return c13691l8;
    }

    /* JADX INFO: renamed from: v */
    private void m96587v() {
        if (this.f101853M.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.f101853M = Boolean.FALSE;
            m96615a(this.f101854N, this.f101855O);
            this.f101854N = null;
            this.f101855O = null;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m96588w() {
        this.f101881h = IronSourceLoggerManager.getLogger(0);
        C13777b c13777b = new C13777b(null, 1);
        this.f101885j = c13777b;
        this.f101881h.addLogger(c13777b);
        this.f101883i = new C13989rk();
    }

    /* JADX INFO: renamed from: x */
    private boolean m96589x() {
        try {
            IronLog.INTERNAL.verbose("AdQuality SDK exist: " + IronSourceAdQuality.class.getName());
            return true;
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m96590y() {
        C13371cr c13371cr = this.f101891m;
        return (c13371cr == null || c13371cr.m94103c() == null || this.f101891m.m94103c().getBannerConfigurations() == null) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    private boolean m96591z() {
        return m96590y() && m96516A();
    }

    /* JADX INFO: renamed from: B */
    boolean m96592B() {
        return this.f101846F || this.f101847G || this.f101848H;
    }

    /* JADX INFO: renamed from: F */
    public boolean m96593F() {
        boolean z2;
        try {
            if (this.f101847G) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead", 3);
                return false;
            }
            C14253xh c14253xh = this.f101859S;
            boolean z3 = c14253xh != null && c14253xh.mo94634u();
            try {
                C13627ji.m95518i().mo94818a(new C13657kb(z3 ? IronSourceConstants.IS_CHECK_READY_TRUE : IronSourceConstants.IS_CHECK_READY_FALSE, IronSourceUtils.getMediationAdditionalData(false, true, 1)));
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "isInterstitialReady():" + z3, 1);
                return z3;
            } catch (Throwable th) {
                z2 = z3;
                th = th;
                C13582i9.m95343d().m95345a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isInterstitialReady():" + z2, 1);
                this.f101881h.logException(ironSourceTag, "isInterstitialReady()", th);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0037  */
    /* JADX INFO: renamed from: K */
    public boolean m96594K() {
        boolean z2;
        boolean z3;
        try {
            if (this.f101846F) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead", 3);
                return false;
            }
            if (this.f101865Y || this.f101868a0) {
                C13671kp c13671kp = this.f101860T;
                if (c13671kp == null || !c13671kp.mo94634u()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                InterfaceC14065se interfaceC14065se = this.f101857Q;
                if (interfaceC14065se == null || !interfaceC14065se.mo96719d()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            try {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                m96549a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.f101874d0)}});
                C13994rp.m97779i().mo94818a(new C13657kb(z3 ? IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE : IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, mediationAdditionalData));
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "isRewardedVideoAvailable():" + z3, 1);
                return z3;
            } catch (Throwable th) {
                z2 = z3;
                th = th;
                C13582i9.m95343d().m95345a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isRewardedVideoAvailable():" + z2, 1);
                this.f101881h.logException(ironSourceTag, "isRewardedVideoAvailable()", th);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = false;
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m96595O() {
        return m96517C();
    }

    /* JADX INFO: renamed from: P */
    public void m96596P() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.f101847G) {
                this.f101881h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
                return;
            }
            if (!this.f101850J) {
                this.f101881h.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
                return;
            }
            C13787s.d dVarM96784a = C13787s.m96763c().m96784a();
            if (dVarM96784a == C13787s.d.INIT_FAILED) {
                this.f101881h.log(ironSourceTag, "init() had failed", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            if (dVarM96784a == C13787s.d.INIT_IN_PROGRESS) {
                if (!C13787s.m96763c().m96792d()) {
                    this.f101870b0 = true;
                    return;
                } else {
                    this.f101881h.log(ironSourceTag, "init() had failed", 3);
                    C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
            }
            if (!m96519E()) {
                this.f101881h.log(ironSourceTag, "No interstitial configurations found", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            C14253xh c14253xh = this.f101859S;
            if (c14253xh == null) {
                this.f101870b0 = true;
            } else {
                c14253xh.m95032A();
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th.getMessage()));
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m96597Q() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.f101846F) {
                this.f101881h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (!this.f101865Y && !this.f101894n0) {
                this.f101881h.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
                return;
            }
            if (!this.f101849I) {
                this.f101881h.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            C13787s.d dVarM96784a = C13787s.m96763c().m96784a();
            if (dVarM96784a == C13787s.d.INIT_FAILED) {
                this.f101881h.log(ironSourceTag, "init() had failed", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (dVarM96784a == C13787s.d.INIT_IN_PROGRESS) {
                if (!C13787s.m96763c().m96792d()) {
                    this.f101866Z = true;
                    return;
                } else {
                    this.f101881h.log(ironSourceTag, "init() had failed", 3);
                    C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
            }
            if (!m96525M()) {
                this.f101881h.log(ironSourceTag, "No rewarded video configurations found", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            C13671kp c13671kp = this.f101860T;
            if (c13671kp == null) {
                this.f101866Z = true;
            } else {
                c13671kp.m95032A();
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th.getMessage()));
        }
    }

    /* JADX INFO: renamed from: R */
    public void m96598R() {
        C14253xh c14253xh = this.f101859S;
        if (c14253xh != null) {
            c14253xh.m95055a((C14116ts) null);
        }
        C13671kp c13671kp = this.f101860T;
        if (c13671kp != null) {
            c13671kp.m95055a((C14116ts) null);
        }
        C14315z5 c14315z5 = this.f101861U;
        if (c14315z5 != null) {
            c14315z5.m95055a((C14116ts) null);
        }
        this.f101894n0 = false;
    }

    /* JADX INFO: renamed from: S */
    public void m96599S() {
        IronLog.API.info("removing all impression data listeners");
        C13709lj.m95904b().m95910d();
        InterfaceC14065se interfaceC14065se = this.f101857Q;
        if (interfaceC14065se != null) {
            interfaceC14065se.m97733c();
        }
        C13795w c13795w = this.f101858R;
        if (c13795w != null) {
            c13795w.m96504c();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m96600U() {
        if (f101840t0) {
            return;
        }
        f101840t0 = true;
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put("status", "false");
            mediationAdditionalData.put("errorCode", 1);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.FIRST_INSTANCE_RESULT, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    public C13371cr m96601a(Context context, String str) {
        if (C13361ch.m93964a(context)) {
            CachedResponse cachedResponseM93966c = C13361ch.m93966c(context);
            String strM98922d = cachedResponseM93966c.m98922d();
            String strM98924f = cachedResponseM93966c.m98924f();
            String strM98923e = cachedResponseM93966c.m98923e();
            if (strM98922d.equals(str)) {
                C13371cr c13371cr = new C13371cr(context, strM98922d, strM98924f, strM98923e);
                c13371cr.m94102a(C13371cr.a.CACHE);
                return c13371cr;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    C13486fo.b m96602a(InterstitialPlacement interstitialPlacement) {
        return this.f101875e.mo94713a(ContextProvider.getInstance().getApplicationContext(), interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
    }

    /* JADX INFO: renamed from: a */
    C13486fo.b m96603a(Placement placement) {
        return this.f101875e.mo94713a(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    @Override // com.json.InterfaceC13354ca.a
    /* JADX INFO: renamed from: a */
    public ISDemandOnlyBannerLayout mo93880a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.f101881h.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    /* JADX INFO: renamed from: a */
    public synchronized IronSourceError m96604a(Context context, String str, boolean z2, InitializationListener initializationListener, InterfaceC14221wm interfaceC14221wm, IronSource.AD_UNIT... ad_unitArr) {
        IronLog.INTERNAL.verbose("GitHash: 8b48d21");
        C13608j.f100763a.m95422a(context);
        if (!C13290aj.m93547a((Object) context, "Init Failed - provided context is null")) {
            mo94467d("Provided context is null");
            return new IronSourceError(2000, "Provided context is null");
        }
        this.f101879g.mo95503a(context);
        boolean z3 = context instanceof Activity;
        if (z3) {
            m96569e((Activity) context);
        }
        if (initializationListener != null) {
            this.f101862V = initializationListener;
        }
        if (!z2) {
            this.f101898p0.set(true);
        }
        AtomicBoolean atomicBoolean = this.f101905t;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
            if (ad_unitArr != null) {
                m96552a(z3, z2, interfaceC14221wm != null, ad_unitArr);
                if (m96517C() && !z2) {
                    m96527T();
                }
            } else {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Multiple calls to init without ad units are not allowed", 3);
            }
            EnumC13958qq enumC13958qqM97783b = C13995rq.f102897a.m97783b();
            if (m96517C()) {
                return new IronSourceError(IronSourceError.ERROR_INIT_ALREADY_FINISHED, "Already finished init");
            }
            if (enumC13958qqM97783b == EnumC13958qq.INIT_FAILED) {
                return new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed");
            }
            if (enumC13958qqM97783b == EnumC13958qq.NOT_INIT) {
                return new IronSourceError(2020, "Already called new init");
            }
            if (interfaceC14221wm != null) {
                m96547a(interfaceC14221wm);
            }
            return new IronSourceError(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, "Old Api init in progress");
        }
        C13995rq.f102897a.m97782a(interfaceC14221wm == null);
        if ((ad_unitArr == null || ad_unitArr.length == 0) && interfaceC14221wm == null) {
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                this.f101911z.add(ad_unit);
            }
            this.f101849I = true;
            this.f101850J = true;
            this.f101851K = true;
            this.f101852L = true;
        } else {
            for (IronSource.AD_UNIT ad_unit2 : ad_unitArr) {
                this.f101911z.add(ad_unit2);
                this.f101841A.add(ad_unit2);
                if (ad_unit2.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    this.f101850J = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.BANNER)) {
                    this.f101851K = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                    this.f101852L = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    this.f101849I = true;
                }
            }
        }
        IronLog.API.info("init(appKey:" + str + ")");
        C13691l8 c13691l8M96586v = m96586v(str);
        if (c13691l8M96586v.m95838b()) {
            this.f101893n = str;
        }
        C13371cr c13371crM96601a = m96601a(context, this.f101893n);
        if (c13371crM96601a != null) {
            IronLog.INTERNAL.verbose("init cache exists");
            m96543a(c13371crM96601a.m94103c().getApplicationConfigurations().m98356e());
        } else {
            IronLog.INTERNAL.verbose("init cache does not exist");
        }
        ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
        this.f101873d.mo93961a(context.getApplicationContext(), TimeUnit.HOURS.toMillis(C13619ja.f100803a.m95486d()));
        this.f101890l0.m98710f(IronSourceUtils.getSDKVersion());
        this.f101890l0.m98697a(C14102te.m98380a());
        this.f101890l0.m98705b(IronSourceUtils.isGooglePlayInstalled(context));
        this.f101890l0.m98694a(C13500g1.m94767a());
        m96528V();
        m96567d(context);
        if (this.f101893n == null) {
            C13787s.m96763c().m96793f();
            if (this.f101911z.contains(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                C14112to.m98407a().m98439a(false, (AdInfo) null);
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, c13691l8M96586v.m95836a().toString(), 1);
            return new IronSourceError(IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL, "App key is null");
        }
        this.f101890l0.m98695a(context);
        this.f101890l0.m98703b(this.f101893n);
        this.f101890l0.m98712h(this.f101908w);
        this.f101890l0.m98711g(ConfigFile.getConfigFile().getPluginType());
        if (this.f101842B) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z2);
            if (ad_unitArr != null) {
                for (IronSource.AD_UNIT ad_unit3 : ad_unitArr) {
                    try {
                        mediationAdditionalData.put(ad_unit3.toString(), true);
                    } catch (Exception e3) {
                        C13582i9.m95343d().m95345a(e3);
                    }
                }
            }
            int i3 = this.f101845E + 1;
            this.f101845E = i3;
            m96551a(z3, z2, i3, mediationAdditionalData, interfaceC14221wm != null);
            this.f101842B = false;
        }
        return null;
    }

    @Override // com.json.InterfaceC13354ca
    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo93878a(@NotNull Context context) {
        C14080st c14080stM98361j;
        InterfaceC13391da interfaceC13391daM96578k = m96578k();
        EnumC13958qq enumC13958qqM97780a = C13995rq.f102897a.m97780a();
        interfaceC13391daM96578k.mo94208a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_IN_INIT_STATUS, enumC13958qqM97780a);
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            interfaceC13391daM96578k.mo94208a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_WITHOUT_CONTEXT, (EnumC13958qq) null);
            return null;
        }
        if (enumC13958qqM97780a == EnumC13958qq.NOT_INIT) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            return null;
        }
        C13787s.m96763c().m96794g();
        C13371cr c13371cr = this.f101891m;
        boolean zM98303e = (c13371cr == null || (c14080stM98361j = c13371cr.m94103c().getApplicationConfigurations().m98361j()) == null) ? true : c14080stM98361j.m98303e();
        JSONObject jSONObjectM97787a = new C13998rt().m97787a(context);
        C13748d.m96246b().m96253a(jSONObjectM97787a, true);
        String string = jSONObjectM97787a.toString();
        String strCompressAndEncrypt = zM98303e ? IronSourceAES.compressAndEncrypt(string) : IronSourceAES.encrypt(string);
        if (strCompressAndEncrypt == null) {
            interfaceC13391daM96578k.mo94208a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (EnumC13958qq) null);
        }
        return strCompressAndEncrypt;
    }

    /* JADX INFO: renamed from: a */
    String m96605a(String str, C13486fo.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i3 = b.f101915c[bVar.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            return null;
        }
        return "placement " + str + " is capped";
    }

    /* JADX INFO: renamed from: a */
    HashSet<String> m96606a(String str, String str2) {
        C13371cr c13371cr = this.f101891m;
        return c13371cr == null ? new HashSet<>() : c13371cr.m94110k().m98263a(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004a A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0054 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005c A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0073 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x007f A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x008a A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:23:0x0046, B:25:0x004a, B:27:0x0054, B:29:0x0058, B:30:0x005c, B:32:0x0064, B:33:0x0067, B:35:0x006f, B:37:0x0073, B:38:0x0077, B:40:0x007f, B:41:0x0082, B:43:0x008a, B:45:0x008e, B:46:0x0092, B:48:0x009a, B:49:0x009d, B:51:0x00a2, B:53:0x00a6, B:54:0x00ac, B:11:0x0012, B:13:0x0016, B:15:0x0023, B:17:0x0027, B:19:0x0034, B:21:0x0038, B:22:0x003e, B:18:0x002d, B:14:0x001c), top: B:59:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x009d A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0046, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public synchronized List<IronSource.AD_UNIT> m96607a(Context context, String str, boolean z2, IronSource.AD_UNIT... ad_unitArr) {
        ArrayList arrayList;
        int i3;
        try {
            arrayList = new ArrayList();
            if (ad_unitArr != null && ad_unitArr.length != 0) {
                for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
                    if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                        if (this.f101850J) {
                            m96544a(ad_unit);
                        } else {
                            this.f101847G = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                    if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                        if (this.f101849I) {
                            m96544a(ad_unit);
                        } else {
                            this.f101846F = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                    if (!ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                        if (this.f101851K) {
                            m96544a(ad_unit);
                        } else {
                            this.f101848H = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                }
            } else if (z2) {
                if (this.f101849I) {
                    m96544a(IronSource.AD_UNIT.REWARDED_VIDEO);
                } else {
                    this.f101846F = true;
                    arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
                }
                if (this.f101850J) {
                    m96544a(IronSource.AD_UNIT.INTERSTITIAL);
                } else {
                    this.f101847G = true;
                    arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
                }
                if (this.f101851K) {
                    m96544a(IronSource.AD_UNIT.BANNER);
                } else {
                    this.f101848H = true;
                    arrayList.add(IronSource.AD_UNIT.BANNER);
                }
            } else {
                while (i3 < r7) {
                    if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                        if (this.f101850J) {
                            m96544a(ad_unit);
                        } else {
                            this.f101847G = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                    if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                        if (this.f101849I) {
                            m96544a(ad_unit);
                        } else {
                            this.f101846F = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                    if (!ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                        if (this.f101851K) {
                            m96544a(ad_unit);
                        } else {
                            this.f101848H = true;
                            if (!arrayList.contains(ad_unit)) {
                                arrayList.add(ad_unit);
                            }
                        }
                    }
                }
            }
            if (context != null) {
                if (context instanceof Activity) {
                    m96569e((Activity) context);
                }
                ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: a */
    public void mo94465a() {
        if (this.f101853M.booleanValue()) {
            this.f101853M = Boolean.FALSE;
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
            this.f101854N = null;
            this.f101855O = null;
        }
        if (this.f101870b0) {
            this.f101870b0 = false;
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.f101866Z) {
            this.f101866Z = false;
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.f101876e0) {
            try {
                Iterator<InterfaceC13757h.d> it = this.f101876e0.values().iterator();
                while (it.hasNext()) {
                    String strMo96321c = it.next().getInstanceId();
                    this.f101902r0.mo93537a(strMo96321c).onInterstitialAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                }
                this.f101876e0.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f101880g0) {
            try {
                Iterator<InterfaceC13757h.d> it2 = this.f101880g0.values().iterator();
                while (it2.hasNext()) {
                    String strMo96321c2 = it2.next().getInstanceId();
                    this.f101904s0.mo93537a(strMo96321c2).onRewardedVideoAdLoadFailed(strMo96321c2, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                }
                this.f101880g0.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f101878f0) {
            try {
                for (InterfaceC13757h.b bVar : this.f101878f0.values()) {
                    ISDemandOnlyBannerLayout iSDemandOnlyBannerLayoutM96325g = bVar.getBanner();
                    if (iSDemandOnlyBannerLayoutM96325g != null) {
                        iSDemandOnlyBannerLayoutM96325g.getListener().m95830a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                    }
                }
                this.f101878f0.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96608a(long j3, C13371cr.a aVar) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(m96592B());
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j3);
            mediationAdditionalData.put("sessionDepth", this.f101845E);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, aVar.m94113a());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.INIT_COMPLETE, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    public void m96609a(Activity activity) {
        try {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th);
        }
    }

    @Override // com.json.InterfaceC13354ca.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo93881a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        InterfaceC13757h.b bVarM96326a = new InterfaceC13757h.c().m96333b(str).m96327a(activity).m96330a(iSDemandOnlyBannerLayout).m96329a(IronSource.AD_UNIT.BANNER).m96326a();
        IronSourceError ironSourceErrorMo96323a = bVarM96326a.mo96323a();
        if (ironSourceErrorMo96323a != null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorMo96323a.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorMo96323a);
            }
            return;
        }
        IronSourceError ironSourceErrorM96536a = m96536a(C13787s.m96763c().m96784a());
        if (ironSourceErrorM96536a != null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorM96536a.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorM96536a);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (m96553a(bVarM96326a)) {
            return;
        }
        if (!m96591z()) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().m95830a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (m96561b(bVarM96326a)) {
                return;
            }
            this.f101886j0.mo96279a(iSDemandOnlyBannerLayout, str);
        }
    }

    @Override // com.json.InterfaceC13354ca.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo93882a(@NotNull Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        InterfaceC13757h.b bVarM96326a = new InterfaceC13757h.c().m96333b(str).m96327a(activity).m96332a(true).m96331a(str2).m96330a(iSDemandOnlyBannerLayout).m96329a(IronSource.AD_UNIT.BANNER).m96326a();
        IronSourceError ironSourceErrorMo96323a = bVarM96326a.mo96323a();
        if (ironSourceErrorMo96323a != null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorMo96323a.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorMo96323a);
            }
            return;
        }
        IronSourceError ironSourceErrorM96536a = m96536a(C13787s.m96763c().m96784a());
        if (ironSourceErrorM96536a != null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorM96536a.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorM96536a);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (m96553a(bVarM96326a)) {
            return;
        }
        if (!m96591z()) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().m95830a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (m96561b(bVarM96326a)) {
                return;
            }
            this.f101886j0.mo96280a(iSDemandOnlyBannerLayout, str, str2);
        }
    }

    @Override // com.json.InterfaceC13354ca.b
    /* JADX INFO: renamed from: a */
    public synchronized void mo93884a(Activity activity, String str) {
        m96546a(new InterfaceC13757h.c().m96333b(str).m96328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m96329a(IronSource.AD_UNIT.INTERSTITIAL).m96334b(), this.f101902r0.mo93537a(str));
    }

    @Override // com.json.InterfaceC13354ca.c
    /* JADX INFO: renamed from: a */
    public synchronized void mo93889a(Activity activity, String str, String str2) {
        m96617a(new InterfaceC13757h.c().m96333b(str).m96331a(str2).m96328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m96332a(true).m96329a(IronSource.AD_UNIT.REWARDED_VIDEO).m96334b(), this.f101904s0.mo93537a(str));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96610a(Context context, String str, boolean z2, InitializationListener initializationListener, IronSource.AD_UNIT... ad_unitArr) {
        if (m96604a(context, str, z2, initializationListener, null, ad_unitArr) == null) {
            C13787s.m96763c().m96787a(this);
            C13787s.m96763c().m96787a(this.f101888k0);
            C13787s.m96763c().m96786a(context, str, this.f101895o, ad_unitArr);
        }
    }

    @Override // com.json.InterfaceC13354ca
    /* JADX INFO: renamed from: a */
    public synchronized void mo93879a(Context context, String str, IronSource.AD_UNIT... ad_unitArr) {
        List<IronSource.AD_UNIT> listM96607a = m96607a(context, str, true, ad_unitArr);
        if (!listM96607a.isEmpty()) {
            m96610a(context, str, true, (InitializationListener) null, (IronSource.AD_UNIT[]) listM96607a.toArray(new IronSource.AD_UNIT[listM96607a.size()]));
        }
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: a */
    public void mo96611a(Context context, boolean z2) {
        this.f101909x = context;
        this.f101910y = Boolean.valueOf(z2);
        C14253xh c14253xh = this.f101859S;
        if (c14253xh != null) {
            c14253xh.m95047a(context, z2);
        }
        if (this.f101868a0) {
            C13671kp c13671kp = this.f101860T;
            if (c13671kp != null) {
                c13671kp.m95047a(context, z2);
                return;
            }
            return;
        }
        InterfaceC14065se interfaceC14065se = this.f101857Q;
        if (interfaceC14065se != null) {
            interfaceC14065se.mo96711a(context, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96612a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog.API.info(String.format("(%s, %s)", ad_unit.name(), waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString()));
        C13657kb c13657kb = new C13657kb(53, IronSourceUtils.getMediationAdditionalData(false));
        c13657kb.m95695a(IronSourceConstants.EVENTS_EXT1, waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        C13994rp.m97779i().m96090a(c13657kb, ad_unit);
        this.f101890l0.m98696a(ad_unit, waterfallConfiguration);
    }

    /* JADX INFO: renamed from: a */
    public void m96613a(IronSource.AD_UNIT ad_unit, @Nullable C14116ts c14116ts) {
        C14315z5 c14315z5;
        C13671kp c13671kp;
        C14253xh c14253xh;
        if (this.f101894n0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (c14253xh = this.f101859S) != null) {
                c14253xh.m95055a(c14116ts);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (c13671kp = this.f101860T) != null) {
                c13671kp.m95055a(c14116ts);
            }
            if (ad_unit != IronSource.AD_UNIT.BANNER || (c14315z5 = this.f101861U) == null) {
                return;
            }
            c14315z5.m95055a(c14116ts);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96614a(IronSourceBannerLayout ironSourceBannerLayout) {
        C14315z5 c14315z5;
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.f101872c0 || (c14315z5 = this.f101861U) == null) {
                C13795w c13795w = this.f101858R;
                if (c13795w != null) {
                    c13795w.m96879a(ironSourceBannerLayout);
                }
            } else {
                c14315z5.m99131a(ironSourceBannerLayout);
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96615a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog.INTERNAL.verbose("placementName = " + str);
        if (this.f101848H) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
            return;
        }
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            StringBuilder sb = new StringBuilder();
            sb.append("loadBanner can't be called - ");
            sb.append(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            String string = sb.toString();
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, string, 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(string));
            return;
        }
        if (!this.f101851K) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
            return;
        }
        if (ironSourceBannerLayout.getSize().getDescription().equals(C13775l.f101747f) && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
            return;
        }
        C13787s.d dVarM96784a = C13787s.m96763c().m96784a();
        if (dVarM96784a == C13787s.d.INIT_FAILED) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            return;
        }
        if (dVarM96784a == C13787s.d.INIT_IN_PROGRESS) {
            if (C13787s.m96763c().m96792d()) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Init() had failed"));
                return;
            } else {
                this.f101854N = ironSourceBannerLayout;
                this.f101853M = Boolean.TRUE;
                this.f101855O = str;
                return;
            }
        }
        if (!m96591z()) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "the server response does not contain banner data"));
            return;
        }
        C13795w c13795w = this.f101858R;
        if (c13795w == null && this.f101861U == null) {
            this.f101854N = ironSourceBannerLayout;
            this.f101853M = Boolean.TRUE;
            this.f101855O = str;
        } else if (this.f101872c0) {
            this.f101861U.m99132a(ironSourceBannerLayout, new Placement(m96577k(str)));
        } else {
            c13795w.m96880a(ironSourceBannerLayout, m96577k(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96616a(IronSourceSegment ironSourceSegment) {
        this.f101843C = ironSourceSegment;
        C13671kp c13671kp = this.f101860T;
        if (c13671kp != null) {
            c13671kp.m95051a(ironSourceSegment);
        }
        InterfaceC14065se interfaceC14065se = this.f101857Q;
        if (interfaceC14065se != null) {
            interfaceC14065se.m97730a(ironSourceSegment);
        }
        C14253xh c14253xh = this.f101859S;
        if (c14253xh != null) {
            c14253xh.m95051a(ironSourceSegment);
        }
        C13795w c13795w = this.f101858R;
        if (c13795w != null) {
            c13795w.m96499a(ironSourceSegment);
        }
        C14315z5 c14315z5 = this.f101861U;
        if (c14315z5 != null) {
            c14315z5.m95051a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.f101896o0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        C13627ji.m95518i().m96091a(this.f101843C);
        C13994rp.m97779i().m96091a(this.f101843C);
        C14333zn.f104923P.m96091a(this.f101843C);
    }

    @Override // com.json.InterfaceC13354ca.b
    /* JADX INFO: renamed from: a */
    public void mo93885a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.f101902r0.mo93538a(iSDemandOnlyInterstitialListener);
    }

    @Override // com.json.InterfaceC13354ca.c
    /* JADX INFO: renamed from: a */
    public void mo93890a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.f101904s0.mo93538a(iSDemandOnlyRewardedVideoListener);
    }

    /* JADX INFO: renamed from: a */
    void m96617a(InterfaceC13757h.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String strMo96321c = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + strMo96321c);
        try {
            if (!this.f101849I) {
                ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
                return;
            }
            if (!this.f101846F) {
                ironLog.error("Rewarded video was initialized in mediation mode");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
                return;
            }
            C13787s.d dVarM96784a = C13787s.m96763c().m96784a();
            if (dVarM96784a == C13787s.d.INIT_FAILED) {
                ironLog.error("init() had failed");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            IronSourceError ironSourceErrorMo96323a = dVar.mo96323a();
            if (ironSourceErrorMo96323a != null) {
                if (ironSourceErrorMo96323a.getErrorCode() == 1060) {
                    m96557b(81321, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                }
                ironLog.error(ironSourceErrorMo96323a.toString());
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, ironSourceErrorMo96323a);
                return;
            }
            m96569e(dVar.getActivity());
            if (dVarM96784a == C13787s.d.INIT_IN_PROGRESS) {
                if (C13787s.m96763c().m96792d()) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
                synchronized (this.f101880g0) {
                    this.f101880g0.put(strMo96321c, dVar);
                }
                if (TextUtils.isEmpty(dVar.getAdMarkup())) {
                    return;
                }
                m96557b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                return;
            }
            if (!m96525M()) {
                ironLog.error("No rewarded video configurations found");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            synchronized (this.f101880g0) {
                try {
                    C13760k c13760k = this.f101884i0;
                    if (c13760k != null) {
                        c13760k.mo96335a(dVar);
                        return;
                    }
                    this.f101880g0.put(strMo96321c, dVar);
                    if (!TextUtils.isEmpty(dVar.getAdMarkup())) {
                        m96557b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getAdMarkup()), 1));
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            C13582i9.m95343d().m95345a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, new IronSourceError(510, th.getMessage()));
        } catch (Throwable th2) {
            C13582i9.m95343d().m95345a(th2);
            IronLog.API.error(th2.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strMo96321c, new IronSourceError(510, th2.getMessage()));
        }
    }

    @Override // com.json.InterfaceC14104tg
    /* JADX INFO: renamed from: a */
    public void mo96618a(@NotNull ImpressionDataListener impressionDataListener) {
        if (C13290aj.m93547a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            C13709lj.m95904b().m95908b(impressionDataListener);
            InterfaceC14065se interfaceC14065se = this.f101857Q;
            if (interfaceC14065se != null) {
                interfaceC14065se.m97731a(impressionDataListener);
            }
            C13795w c13795w = this.f101858R;
            if (c13795w != null) {
                c13795w.m96501a(impressionDataListener);
            }
            IronLog.API.info("remove impression data listener from " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.json.InterfaceC13292al
    /* JADX INFO: renamed from: a */
    public void mo93564a(LogListener logListener) {
        if (logListener == null) {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.f101885j.m96493a(logListener);
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
    }

    /* JADX INFO: renamed from: a */
    public void m96619a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog.API.info();
        C13514gf.m94830a().m94860a(levelPlayInterstitialListener);
    }

    /* JADX INFO: renamed from: a */
    public void m96620a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog.API.info();
        C14112to.m98407a().m98438a(levelPlayRewardedVideoListener);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96621a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        String str;
        try {
            IronLog ironLog = IronLog.API;
            ironLog.info();
            if (!this.f101849I) {
                if (levelPlayRewardedVideoManualListener == null) {
                    this.f101865Y = false;
                    str = "Disabling rewarded video manual mode";
                } else {
                    this.f101865Y = true;
                    str = "Enabling rewarded video manual mode";
                }
                ironLog.info(str);
            }
            C14112to.m98407a().m98438a(levelPlayRewardedVideoManualListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    void m96622a(SegmentListener segmentListener) {
        C13989rk c13989rk = this.f101883i;
        if (c13989rk != null) {
            c13989rk.m97753a(segmentListener);
            C13787s.m96763c().m96788a(this.f101883i);
        }
    }

    @Override // com.json.InterfaceC13354ca.c
    /* JADX INFO: renamed from: a */
    public synchronized void mo93891a(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + str);
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerMo93537a = this.f101904s0.mo93537a(str);
        try {
            if (!this.f101846F) {
                ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
                iSDemandOnlyRewardedVideoListenerMo93537a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
                return;
            }
            C13760k c13760k = this.f101884i0;
            if (c13760k != null) {
                c13760k.mo96337b(str);
            } else {
                ironLog.error("Rewarded video was not initiated");
                iSDemandOnlyRewardedVideoListenerMo93537a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was not initiated"));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.API.error(e3.getMessage());
            if (iSDemandOnlyRewardedVideoListenerMo93537a != null) {
                iSDemandOnlyRewardedVideoListenerMo93537a.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e3.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96623a(String str, List<String> list) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("key = " + str + ", values = " + list.toString());
        String strCheckMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String strCheckMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (strCheckMetaDataKeyValidity.length() > 0) {
            ironLog.verbose(strCheckMetaDataKeyValidity);
            return;
        }
        if (strCheckMetaDataValueValidity.length() > 0) {
            ironLog.verbose(strCheckMetaDataValueValidity);
            return;
        }
        MetaData metaData = MetaDataUtils.formatMetaData(str, list);
        String metaDataKey = metaData.getMetaDataKey();
        List<String> metaDataValue = metaData.getMetaDataValue();
        if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
            C13747c.m96225b().m96236a(metaDataKey, metaDataValue);
        } else if (m96517C() && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
            ironLog.error("setMetaData with key = " + metaDataKey + " must to be called before init");
        } else {
            C13709lj.m95904b().m95907a(metaDataKey, metaDataValue);
        }
        try {
            ConcurrentHashMap<String, List<String>> concurrentHashMapM96241c = C13747c.m96225b().m96241c();
            concurrentHashMapM96241c.putAll(C13709lj.m95904b().m95909c());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : concurrentHashMapM96241c.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.f101892m0.m94659a(jSONObject);
            this.f101890l0.m98700a(jSONObject);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("got the following error " + e3.getMessage());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(m96517C() ? 51 : 50, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
    }

    /* JADX INFO: renamed from: a */
    public void m96624a(String str, JSONObject jSONObject) {
        if (C13290aj.m93547a((Object) jSONObject, "setAdRevenueData - impressionData is null") && C13290aj.m93547a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.f101888k0.m99139a(str, jSONObject);
        }
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: a */
    public void mo94466a(List<IronSource.AD_UNIT> list, boolean z2, C13735m8 c13735m8) {
        m96562b(list, z2, c13735m8);
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: a */
    public void mo96625a(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, this.f101867a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                this.f101901r = new HashMap(map);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                this.f101881h.logException(IronSourceLogger.IronSourceTag.API, this.f101867a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e3);
            }
        }
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: a */
    public void mo96626a(boolean z2) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setAdaptersDebug : " + z2, 1);
        C13747c.m96225b().m96237a(z2);
    }

    /* JADX INFO: renamed from: a */
    boolean m96627a(C13315b7 c13315b7) {
        return this.f101875e.mo94715b(ContextProvider.getInstance().getApplicationContext(), c13315b7, IronSource.AD_UNIT.BANNER);
    }

    /* JADX INFO: renamed from: a */
    public boolean m96628a(boolean z2, C13371cr c13371cr) {
        if (m96517C()) {
            return true;
        }
        synchronized (this.f101889l) {
            this.f101891m = c13371cr;
        }
        return m96562b(c13371cr.m94106g(), z2, c13371cr.m94103c());
    }

    /* JADX INFO: renamed from: b */
    C13371cr m96629b(Context context, String str, c cVar) {
        synchronized (this.f101889l) {
            try {
                C13371cr c13371cr = this.f101891m;
                if (c13371cr != null) {
                    return new C13371cr(c13371cr);
                }
                C13371cr c13371crM96534a = m96534a(context, str, cVar);
                if (c13371crM96534a == null || !c13371crM96534a.m94112p()) {
                    IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                    logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                    c13371crM96534a = m96601a(context, m96656n());
                    if (c13371crM96534a != null) {
                        IronSourceError ironSourceErrorBuildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(m96656n(), str);
                        this.f101881h.log(ironSourceTag, ironSourceErrorBuildUsingCachedConfigurationError.toString() + ": " + c13371crM96534a.toString(), 1);
                        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.getMediationAdditionalData(false)));
                    }
                }
                if (c13371crM96534a != null) {
                    this.f101891m = c13371crM96534a;
                    IronSourceUtils.saveLastResponse(context, c13371crM96534a.toString());
                    m96634b(this.f101891m, context);
                    C13627ji.m95518i().m96100c(true);
                    C13994rp.m97779i().m96100c(true);
                    C14333zn.f104923P.m96100c(true);
                }
                return c13371crM96534a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public IronSourceBannerLayout m96630b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.f101881h.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: b */
    public String mo96631b(Context context) {
        String strMo93947p = this.f101871c.mo93947p(context);
        return !TextUtils.isEmpty(strMo93947p) ? strMo93947p : "";
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: b */
    public void mo96632b() {
        this.f101901r = null;
    }

    /* JADX INFO: renamed from: b */
    public void m96633b(Activity activity) {
        try {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "onResume()", 1);
            ContextProvider.getInstance().onResume(activity);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th);
        }
    }

    @Override // com.json.InterfaceC13354ca.c
    /* JADX INFO: renamed from: b */
    public synchronized void mo93892b(Activity activity, String str) {
        m96617a(new InterfaceC13757h.c().m96333b(str).m96328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m96329a(IronSource.AD_UNIT.REWARDED_VIDEO).m96334b(), this.f101904s0.mo93537a(str));
    }

    @Override // com.json.InterfaceC13354ca.b
    /* JADX INFO: renamed from: b */
    public synchronized void mo93886b(Activity activity, String str, String str2) {
        m96546a(new InterfaceC13757h.c().m96333b(str).m96328a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m96329a(IronSource.AD_UNIT.INTERSTITIAL).m96332a(true).m96331a(str2).m96334b(), this.f101902r0.mo93537a(str));
    }

    /* JADX INFO: renamed from: b */
    public void m96634b(C13371cr c13371cr, Context context) {
        m96541a(c13371cr);
        m96542a(c13371cr, context);
    }

    /* JADX INFO: renamed from: b */
    public void m96635b(IronSourceBannerLayout ironSourceBannerLayout) {
        m96615a(ironSourceBannerLayout, "");
    }

    @Override // com.json.InterfaceC14104tg
    /* JADX INFO: renamed from: b */
    public void mo96636b(@NotNull ImpressionDataListener impressionDataListener) {
        if (C13290aj.m93547a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            C13709lj.m95904b().m95906a(impressionDataListener);
            InterfaceC14065se interfaceC14065se = this.f101857Q;
            if (interfaceC14065se != null) {
                interfaceC14065se.m97732b(impressionDataListener);
            }
            C13795w c13795w = this.f101858R;
            if (c13795w != null) {
                c13795w.m96503b(impressionDataListener);
            }
            IronLog.API.info("add impression data listener to " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.json.InterfaceC13354ca.b
    /* JADX INFO: renamed from: b */
    public void mo93887b(String str) {
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerMo93537a = this.f101902r0.mo93537a(str);
        try {
            if (!this.f101847G) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                iSDemandOnlyInterstitialListenerMo93537a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            C13755f c13755f = this.f101882h0;
            if (c13755f != null) {
                c13755f.mo96303a(str);
            } else {
                IronLog.API.error("Interstitial was not initiated");
                iSDemandOnlyInterstitialListenerMo93537a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.API.error(e3.getMessage());
            if (iSDemandOnlyInterstitialListenerMo93537a != null) {
                iSDemandOnlyInterstitialListenerMo93537a.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96637b(@NotNull String str, @NotNull JSONObject jSONObject) {
        NetworkData c13794v = new NetworkData(str, jSONObject);
        IronLog.API.verbose(c13794v.toString());
        C13747c.m96225b().m96235a(c13794v);
    }

    /* JADX INFO: renamed from: b */
    public void m96638b(boolean z2) {
        this.f101856P = Boolean.valueOf(z2);
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setConsent : " + z2, 1);
        C13747c.m96225b().m96240b(z2);
        this.f101890l0.m98701a(z2);
        C13994rp.m97779i().mo94818a(new C13657kb(z2 ? 40 : 41, IronSourceUtils.getMediationAdditionalData(false)));
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: c */
    public void mo96639c() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        C14112to.m98407a().m98438a((LevelPlayRewardedVideoBaseListener) null);
    }

    /* JADX INFO: renamed from: c */
    public void m96640c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.f101847G) {
                this.f101881h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                C13514gf.m94830a().m94859a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else {
                if (!m96518D()) {
                    C13514gf.m94830a().m94859a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
                    return;
                }
                InterstitialPlacement interstitialPlacementM96575i = m96575i();
                if (interstitialPlacementM96575i != null) {
                    m96641c(activity, interstitialPlacementM96575i.getPlacementName());
                } else {
                    C13514gf.m94830a().m94859a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), (AdInfo) null);
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e3);
            C13514gf.m94830a().m94859a(new IronSourceError(510, e3.getMessage()), (AdInfo) null);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m96641c(Activity activity, String str) {
        String str2 = "showInterstitial(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.f101847G) {
                this.f101881h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                C13514gf.m94830a().m94859a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (m96518D()) {
                m96566d(activity, str);
            } else {
                C13514gf.m94830a().m94859a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, str2, e3);
            C13514gf.m94830a().m94859a(new IronSourceError(510, e3.getMessage()), (AdInfo) null);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m96642c(@NotNull Context context) {
        C13886os c13886os = C13886os.f102445a;
        c13886os.m97333b();
        if (!m96517C()) {
            c13886os.m97331a(IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
            return;
        }
        if (!m96560b(this.f101891m)) {
            c13886os.m97331a(IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
            return;
        }
        if (!IronSourceUtils.isNetworkConnected(context)) {
            c13886os.m97331a(IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
            return;
        }
        C14253xh c14253xh = this.f101859S;
        if (c14253xh != null) {
            c14253xh.m95036J();
        }
        C13671kp c13671kp = this.f101860T;
        if (c13671kp != null) {
            c13671kp.m95036J();
        }
        C14315z5 c14315z5 = this.f101861U;
        if (c14315z5 != null) {
            c14315z5.m95036J();
            this.f101861U.m99130T();
        }
        new C13923ps().m97535a(context, m96656n(), this.f101891m.m94108i(), IronSourceUtils.getSDKVersion(), this.f101891m.m94103c().getTestSuiteSettings().m94333b(), m96650g(), this.f101865Y);
        this.f101894n0 = true;
        c13886os.m97334c();
    }

    @Override // com.json.InterfaceC13354ca.a
    /* JADX INFO: renamed from: c */
    public void mo93883c(String str) {
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            C13752c c13752c = this.f101886j0;
            if (c13752c != null) {
                c13752c.mo96281a(str);
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: d */
    public void mo96643d() {
        this.f101881h.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        C13514gf.m94830a().m94860a((LevelPlayInterstitialListener) null);
    }

    /* JADX INFO: renamed from: d */
    public void m96644d(Activity activity) {
        if (!m96524L()) {
            C14112to.m98407a().m98436a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement placementM96576j = m96576j();
        if (placementM96576j != null) {
            m96648f(activity, placementM96576j.getPlacementName());
            return;
        }
        this.f101881h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
        C14112to.m98407a().m98436a(new IronSourceError(1021, "showRewardedVideo error: empty default placement in response"), (AdInfo) null);
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: d */
    public void mo94467d(String str) {
        try {
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.f101883i != null) {
                Iterator<IronSource.AD_UNIT> it = this.f101911z.iterator();
                while (it.hasNext()) {
                    m96545a(it.next(), true);
                }
            }
            InterfaceC14221wm interfaceC14221wmM96584r = m96584r();
            if (interfaceC14221wmM96584r != null) {
                interfaceC14221wmM96584r.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed"));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX INFO: renamed from: e */
    public String m96645e() {
        String str;
        if (this.f101852L) {
            C13787s c13787sM96763c = C13787s.m96763c();
            int i3 = b.f101914b[c13787sM96763c.m96784a().ordinal()];
            if (i3 == 1) {
                str = "init() had failed";
            } else if (i3 != 2) {
                str = "";
            } else if (c13787sM96763c.m96792d()) {
                str = "init() had failed";
            } else {
                str = "init() not finished yet";
            }
        } else {
            str = "init() must be called first";
        }
        return (m96522I() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: e */
    public boolean mo96646e(String str) {
        try {
            String str2 = this.f101867a + ":setDynamicUserId(dynamicUserId:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            C13691l8 c13691l8 = new C13691l8();
            m96548a(str, c13691l8);
            if (!c13691l8.m95838b()) {
                IronSourceLoggerManager.getLogger().log(ironSourceTag, c13691l8.m95836a().toString(), 2);
                return false;
            }
            this.f101899q = str;
            C13994rp.m97779i().mo94818a(new C13657kb(52, IronSourceUtils.getJsonForUserId(true)));
            return true;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, this.f101867a + ":setDynamicUserId(dynamicUserId:" + str + ")", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public C14072sl m96647f() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listM96538a = m96538a(this.f101891m.m94109j().m97648c());
        if (listM96538a.size() > 0) {
            return new C14072sl(listM96538a, this.f101891m.m94103c().getNativeAdConfigurations(), IronSourceUtils.getUserIdForNetworks(), C13709lj.m95904b(), this.f101843C);
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        m96549a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        m96539a(IronSourceConstants.TROUBLESHOOTING_NT_INIT_FAILED, mediationAdditionalData);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m96648f(Activity activity, String str) {
        String str2 = "showRewardedVideo(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.f101846F) {
                this.f101881h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                C14112to.m98407a().m98436a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else if (m96524L()) {
                m96570e(activity, str);
            } else {
                C14112to.m98407a().m98436a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, str2, e3);
            C14112to.m98407a().m98436a(new IronSourceError(510, e3.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.json.InterfaceC13354ca.b
    /* JADX INFO: renamed from: f */
    public synchronized boolean mo93888f(String str) {
        C13755f c13755f;
        c13755f = this.f101882h0;
        return c13755f != null && c13755f.mo96304b(str);
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: g */
    public InterstitialPlacement mo96649g(String str) {
        InterstitialPlacement interstitialPlacementM96580m;
        try {
            interstitialPlacementM96580m = m96580m(str);
            if (interstitialPlacementM96580m == null) {
                try {
                    this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    interstitialPlacementM96580m = m96575i();
                } catch (Exception e3) {
                    e = e3;
                    C13582i9.m95343d().m95345a(e);
                }
            }
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + interstitialPlacementM96580m, 1);
        } catch (Exception e4) {
            e = e4;
            interstitialPlacementM96580m = null;
        }
        return interstitialPlacementM96580m;
    }

    /* JADX INFO: renamed from: g */
    Boolean m96650g() {
        return this.f101856P;
    }

    /* JADX INFO: renamed from: h */
    public C13371cr m96651h() {
        return this.f101891m;
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: h */
    public void mo96652h(String str) {
        try {
            String str2 = this.f101867a + ":setMediationType(mediationType:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f101881h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            if (m96554a(str, 1, 64) && m96585u(str)) {
                this.f101903s = str;
                this.f101890l0.m98709e(str);
            } else {
                this.f101881h.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f101881h.logException(IronSourceLogger.IronSourceTag.API, this.f101867a + ":setMediationType(mediationType:" + str + ")", e3);
        }
    }

    @Override // com.json.InterfaceC14143ui
    /* JADX INFO: renamed from: i */
    public Placement mo96653i(String str) {
        Placement placementM96583p;
        try {
            placementM96583p = m96583p(str);
            if (placementM96583p == null) {
                try {
                    this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    placementM96583p = m96576j();
                } catch (Exception e3) {
                    e = e3;
                    C13582i9.m95343d().m95345a(e);
                }
            }
            this.f101881h.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + placementM96583p, 1);
        } catch (Exception e4) {
            e = e4;
            placementM96583p = null;
        }
        return placementM96583p;
    }

    @Override // com.json.InterfaceC13354ca.c
    /* JADX INFO: renamed from: j */
    public synchronized boolean mo93893j(String str) {
        C13760k c13760k;
        c13760k = this.f101884i0;
        return c13760k != null && c13760k.mo96336a(str);
    }

    /* JADX INFO: renamed from: l */
    public String m96654l() {
        return this.f101899q;
    }

    /* JADX INFO: renamed from: n */
    public C14146ul m96655n(String str) {
        C14146ul c14146ulM95529a;
        C13630jl c13630jlM96114e = this.f101891m.m94103c().getNativeAdConfigurations();
        if (c13630jlM96114e == null) {
            return null;
        }
        return (TextUtils.isEmpty(str) || (c14146ulM95529a = c13630jlM96114e.m95529a(str)) == null) ? c13630jlM96114e.m95545e() : c14146ulM95529a;
    }

    /* JADX INFO: renamed from: n */
    public String m96656n() {
        return this.f101893n;
    }

    /* JADX INFO: renamed from: o */
    public String m96657o() {
        return this.f101895o;
    }

    /* JADX INFO: renamed from: p */
    public List<IronSource.AD_UNIT> m96658p() {
        ArrayList arrayList = new ArrayList();
        Set<IronSource.AD_UNIT> set = this.f101911z;
        if (set != null) {
            arrayList.addAll(set);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public String m96659q() {
        return this.f101903s;
    }

    /* JADX INFO: renamed from: q */
    boolean m96660q(String str) {
        if (!m96590y()) {
            return false;
        }
        C13315b7 c13315b7M97069a = null;
        try {
            c13315b7M97069a = this.f101891m.m94103c().getBannerConfigurations().m97069a(str);
            if (c13315b7M97069a == null && (c13315b7M97069a = this.f101891m.m94103c().getBannerConfigurations().m97079j()) == null) {
                this.f101881h.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        if (c13315b7M97069a == null) {
            return false;
        }
        return m96627a(c13315b7M97069a);
    }

    /* JADX INFO: renamed from: r */
    boolean m96661r(String str) {
        if (this.f101847G) {
            return false;
        }
        boolean z2 = m96579l(str) != C13486fo.b.NOT_CAPPED;
        if (z2) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.f101847G, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
            }
            C13627ji.m95518i().mo94818a(new C13657kb(IronSourceConstants.IS_CHECK_CAPPED_TRUE, mediationAdditionalData));
        }
        return z2;
    }

    /* JADX INFO: renamed from: s */
    public Map<String, String> m96662s() {
        return this.f101901r;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX INFO: renamed from: s */
    boolean m96663s(String str) {
        boolean z2;
        C13486fo.b bVarM96582o = m96582o(str);
        if (bVarM96582o != null) {
            int i3 = b.f101915c[bVarM96582o.ordinal()];
            z2 = true;
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        m96550a(z2, str);
        return z2;
    }

    /* JADX INFO: renamed from: t */
    public IronSourceSegment m96664t() {
        return this.f101843C;
    }

    /* JADX INFO: renamed from: t */
    public void m96665t(String str) {
        IronLog.API.verbose("userId = " + str);
        this.f101895o = str;
        C13994rp.m97779i().mo94818a(new C13657kb(52, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.f101896o0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }

    /* JADX INFO: renamed from: u */
    public String m96666u() {
        return this.f101908w;
    }
}
