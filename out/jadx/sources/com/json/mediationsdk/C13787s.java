package com.json.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import com.json.ApplicationGeneralSettings;
import com.json.C13371cr;
import com.json.C13408dr;
import com.json.C13439el;
import com.json.C13483fl;
import com.json.C13489fr;
import com.json.C13582i9;
import com.json.C13619ja;
import com.json.C13657kb;
import com.json.C13994rp;
import com.json.C13995rq;
import com.json.C14075so;
import com.json.C14091t3;
import com.json.C14149uo;
import com.json.C14180vi;
import com.json.C14239x3;
import com.json.C14248xc;
import com.json.C14333zn;
import com.json.EnumC13958qq;
import com.json.InterfaceC13441en;
import com.json.InterfaceC14019sd;
import com.json.InterfaceC14184vm;
import com.json.environment.ContextProvider;
import com.json.environment.NetworkStateReceiver;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.integration.IntegrationHelper;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.sdk.SegmentListener;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.s */
/* JADX INFO: loaded from: classes10.dex */
class C13787s implements InterfaceC14184vm {

    /* JADX INFO: renamed from: A */
    private static C13787s f101989A;

    /* JADX INFO: renamed from: a */
    private C13489fr f101990a;

    /* JADX INFO: renamed from: p */
    private NetworkStateReceiver f102005p;

    /* JADX INFO: renamed from: q */
    private CountDownTimer f102006q;

    /* JADX INFO: renamed from: t */
    private String f102009t;

    /* JADX INFO: renamed from: u */
    private C13371cr f102010u;

    /* JADX INFO: renamed from: v */
    private SegmentListener f102011v;

    /* JADX INFO: renamed from: x */
    private long f102013x;

    /* JADX INFO: renamed from: b */
    private int f101991b = e.f102030f;

    /* JADX INFO: renamed from: c */
    private InterfaceC14019sd f101992c = C13439el.m94407N().mo94436t();

    /* JADX INFO: renamed from: d */
    private final String f101993d = "appKey";

    /* JADX INFO: renamed from: e */
    private final String f101994e = getClass().getSimpleName();

    /* JADX INFO: renamed from: l */
    private boolean f102001l = false;

    /* JADX INFO: renamed from: n */
    private boolean f102003n = false;

    /* JADX INFO: renamed from: r */
    private List<InterfaceC13441en> f102007r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private String f102008s = "";

    /* JADX INFO: renamed from: z */
    private f f102015z = new a();

    /* JADX INFO: renamed from: m */
    private Handler f102002m = IronSourceThreadManager.INSTANCE.getInitHandler();

    /* JADX INFO: renamed from: f */
    private int f101995f = 1;

    /* JADX INFO: renamed from: g */
    private int f101996g = 0;

    /* JADX INFO: renamed from: h */
    private int f101997h = 62;

    /* JADX INFO: renamed from: i */
    private int f101998i = 12;

    /* JADX INFO: renamed from: j */
    private int f101999j = 5;

    /* JADX INFO: renamed from: o */
    private AtomicBoolean f102004o = new AtomicBoolean(true);

    /* JADX INFO: renamed from: k */
    private boolean f102000k = false;

    /* JADX INFO: renamed from: w */
    private boolean f102012w = false;

    /* JADX INFO: renamed from: y */
    private C14180vi f102014y = new C14180vi();

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends f {
        a() {
            super();
        }

        @Override // java.lang.Runnable
        public void run() {
            C13408dr c13408drM98360i;
            try {
                C13784p c13784pM96581m = C13784p.m96581m();
                if (!TextUtils.isEmpty(C13787s.this.f102008s)) {
                    C14248xc.m98933a().m98935a("userId", C13787s.this.f102008s);
                }
                if (!TextUtils.isEmpty(C13787s.this.f102009t)) {
                    C14248xc.m98933a().m98935a("appKey", C13787s.this.f102009t);
                }
                C13787s.this.f102014y.m98713i(C13787s.this.f102008s);
                C13787s.this.f102013x = new Date().getTime();
                C14075so.m98262c().m98264a();
                C13787s.this.f102010u = c13784pM96581m.m96629b(ContextProvider.getInstance().getApplicationContext(), C13787s.this.f102008s, this.f102033c);
                if (C13787s.this.f102010u != null) {
                    C13787s.this.f102002m.removeCallbacks(this);
                    if (C13787s.this.f102010u.m94112p()) {
                        C13787s.this.m96791b(d.INITIATED);
                        new C13483fl().m94706a(C13787s.this.f102010u.m94103c().getApplicationConfigurations().m98355d().m93845b(), c13784pM96581m.m96592B());
                        ApplicationGeneralSettings applicationGeneralSettingsM98356e = C13787s.this.f102010u.m94103c().getApplicationConfigurations().m98356e();
                        if (applicationGeneralSettingsM98356e != null) {
                            C13619ja c13619ja = C13619ja.f100803a;
                            c13619ja.m95484c(applicationGeneralSettingsM98356e.getShouldUseAppSet());
                            c13619ja.m95480a(applicationGeneralSettingsM98356e.getShouldReuseAdvId());
                            c13619ja.m95479a(applicationGeneralSettingsM98356e.getUserAgentExpirationThresholdInHours());
                            IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(applicationGeneralSettingsM98356e.getShouldUseSharedThreadPool());
                            C13787s.this.f101992c.mo94596a(applicationGeneralSettingsM98356e);
                        }
                        C13787s.this.m96785a(ContextProvider.getInstance().getApplicationContext(), C13787s.this.f102010u);
                        c13784pM96581m.m96608a(new Date().getTime() - C13787s.this.f102013x, C13787s.this.f102010u.m94107h());
                        if (applicationGeneralSettingsM98356e != null && applicationGeneralSettingsM98356e.getShouldRegisterTrigger()) {
                            new C14149uo(C13994rp.m97779i(), new Function0() { // from class: com.ironsource.mediationsdk.b0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Long.valueOf(System.currentTimeMillis());
                                }
                            }, C13439el.m94407N(), IronSourceThreadManager.INSTANCE.getThreadPoolExecutor()).m98558c(ContextProvider.getInstance().getApplicationContext());
                        }
                        C13787s.this.f101990a = new C13489fr();
                        C13787s.this.f101990a.m94727a(C13787s.this.f101992c);
                        if (C13787s.this.f102010u.m94103c().getApplicationConfigurations().m98357f() && ContextProvider.getInstance().getApplicationContext() != null) {
                            IntegrationHelper.validateIntegration(ContextProvider.getInstance().getApplicationContext());
                        }
                        List<IronSource.AD_UNIT> listM94106g = C13787s.this.f102010u.m94106g();
                        Iterator it = C13787s.this.f102007r.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC13441en) it.next()).mo94466a(listM94106g, C13787s.this.m96772h(), C13787s.this.f102010u.m94103c());
                        }
                        new C14333zn.a().m99203a();
                        if (C13787s.this.f102011v != null && (c13408drM98360i = C13787s.this.f102010u.m94103c().getApplicationConfigurations().m98360i()) != null && !TextUtils.isEmpty(c13408drM98360i.m94327c())) {
                            C13787s.this.f102011v.onSegmentReceived(c13408drM98360i.m94327c());
                        }
                        C14239x3 c14239x3M98354c = C13787s.this.f102010u.m94103c().getApplicationConfigurations().m98354c();
                        if (c14239x3M98354c.m98902f()) {
                            C13582i9.m95343d().m95346a(c14239x3M98354c.m98894b(), c14239x3M98354c.m98900d(), c14239x3M98354c.m98897c(), c14239x3M98354c.m98901e(), IronSourceUtils.getSessionId(), c14239x3M98354c.m98890a(), c14239x3M98354c.m98903g());
                        }
                    } else if (!C13787s.this.f102001l) {
                        C13787s.this.m96791b(d.INIT_FAILED);
                        C13787s.this.f102001l = true;
                        Iterator it2 = C13787s.this.f102007r.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC13441en) it2.next()).mo94467d("serverResponseIsNotValid");
                        }
                    }
                } else {
                    if (C13787s.this.f101996g == 3) {
                        C13787s.this.f102012w = true;
                        Iterator it3 = C13787s.this.f102007r.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC13441en) it3.next()).mo94465a();
                        }
                    }
                    if (this.f102031a && C13787s.this.f101996g < C13787s.this.f101997h) {
                        C13787s.this.f102000k = true;
                        C13787s.this.f102002m.postDelayed(this, C13787s.this.f101995f * 1000);
                        if (C13787s.this.f101996g < C13787s.this.f101998i) {
                            C13787s.m96754a(C13787s.this, 2);
                        }
                    }
                    if ((!this.f102031a || C13787s.this.f101996g == C13787s.this.f101999j) && !C13787s.this.f102001l) {
                        C13787s.this.f102001l = true;
                        if (TextUtils.isEmpty(this.f102032b)) {
                            this.f102032b = "noServerResponse";
                        }
                        Iterator it4 = C13787s.this.f102007r.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC13441en) it4.next()).mo94467d(this.f102032b);
                        }
                        C13787s.this.m96791b(d.INIT_FAILED);
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No server response", 1);
                    }
                    C13787s.m96769f(C13787s.this);
                }
                C13787s.this.m96768e();
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$b$a */
        /* JADX INFO: loaded from: classes3.dex */
        class a extends CountDownTimer {
            a(long j3, long j4) {
                super(j3, j4);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (C13787s.this.f102001l) {
                    return;
                }
                C13787s.this.f102001l = true;
                Iterator it = C13787s.this.f102007r.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13441en) it.next()).mo94467d("noInternetConnection");
                }
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j3) {
                if (j3 <= 45000) {
                    C13787s.this.f102012w = true;
                    Iterator it = C13787s.this.f102007r.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC13441en) it.next()).mo94465a();
                    }
                }
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C13787s.this.f102006q = new a(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, 15000L).start();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$c */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f102019a;

        static {
            int[] iArr = new int[d.values().length];
            f102019a = iArr;
            try {
                iArr[d.INIT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102019a[d.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102019a[d.INITIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$d */
    /* JADX INFO: loaded from: classes5.dex */
    enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$e */
    /* JADX INFO: loaded from: classes4.dex */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static int f102025a = 0;

        /* JADX INFO: renamed from: b */
        public static int f102026b = 1;

        /* JADX INFO: renamed from: c */
        public static int f102027c = 2;

        /* JADX INFO: renamed from: d */
        public static int f102028d = 3;

        /* JADX INFO: renamed from: e */
        public static int f102029e = 4;

        /* JADX INFO: renamed from: f */
        public static int f102030f = 5;
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$f */
    /* JADX INFO: loaded from: classes5.dex */
    abstract class f implements Runnable {

        /* JADX INFO: renamed from: b */
        String f102032b;

        /* JADX INFO: renamed from: a */
        boolean f102031a = true;

        /* JADX INFO: renamed from: c */
        protected C13784p.c f102033c = new a();

        /* JADX INFO: renamed from: com.ironsource.mediationsdk.s$f$a */
        /* JADX INFO: loaded from: classes4.dex */
        class a implements C13784p.c {
            a() {
            }

            @Override // com.json.mediationsdk.C13784p.c
            /* JADX INFO: renamed from: a */
            public void mo96667a(String str) {
                f fVar = f.this;
                fVar.f102031a = false;
                fVar.f102032b = str;
            }
        }

        f() {
        }
    }

    private C13787s() {
    }

    /* JADX INFO: renamed from: a */
    private static int m96753a(d dVar) {
        int i3 = c.f102019a[dVar.ordinal()];
        if (i3 == 1) {
            return e.f102028d;
        }
        if (i3 != 2) {
            return i3 != 3 ? e.f102025a : e.f102026b;
        }
        return e.f102029e;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ int m96754a(C13787s c13787s, int i3) {
        int i4 = c13787s.f101995f * i3;
        c13787s.f101995f = i4;
        return i4;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C13787s m96763c() {
        try {
            if (f101989A == null) {
                f101989A = new C13787s();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f101989A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m96768e() {
        if (C13439el.m94407N().mo94420d().mo90708b()) {
            C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.EP_CONFIG_RECEIVED, null));
        }
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ int m96769f(C13787s c13787s) {
        int i3 = c13787s.f101996g;
        c13787s.f101996g = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m96772h() {
        return this.f102000k;
    }

    /* JADX INFO: renamed from: a */
    public synchronized d m96784a() {
        return d.values()[C13995rq.f102897a.m97780a().ordinal()];
    }

    /* JADX INFO: renamed from: a */
    public void m96785a(Context context, C13371cr c13371cr) {
        this.f102014y.m98713i(c13371cr.m94105f().m98689h());
        this.f102014y.m98703b(c13371cr.m94105f().m98685d());
        C14091t3 applicationConfigurations = c13371cr.m94103c().getApplicationConfigurations();
        this.f102014y.m98699a(applicationConfigurations.m98352a());
        this.f102014y.m98707c(applicationConfigurations.m98353b().m97673b());
        this.f102014y.m98704b(applicationConfigurations.m98361j().m98300b());
        this.f102014y.m98698a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        ApplicationGeneralSettings applicationGeneralSettingsM98356e = c13371cr.m94103c().getApplicationConfigurations().m98356e();
        this.f102014y.m98702b(applicationGeneralSettingsM98356e.getCmpId());
        C13439el.m94402I().mo94438v().mo90707a(applicationGeneralSettingsM98356e.getEpConfig());
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96786a(Context context, String str, String str2, IronSource.AD_UNIT... ad_unitArr) {
        try {
            try {
                AtomicBoolean atomicBoolean = this.f102004o;
                if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, this.f101994e + ": Multiple calls to init are not allowed", 2);
                } else {
                    m96791b(d.INIT_IN_PROGRESS);
                    this.f102008s = str2;
                    this.f102009t = str;
                    if (IronSourceUtils.isNetworkConnected(context)) {
                        this.f102002m.post(this.f102015z);
                    } else {
                        this.f102003n = true;
                        if (this.f102005p == null) {
                            this.f102005p = new NetworkStateReceiver(context, this);
                        }
                        context.registerReceiver(this.f102005p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                    }
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96787a(InterfaceC13441en interfaceC13441en) {
        if (interfaceC13441en == null) {
            return;
        }
        this.f102007r.add(interfaceC13441en);
    }

    /* JADX INFO: renamed from: a */
    public void m96788a(SegmentListener segmentListener) {
        this.f102011v = segmentListener;
    }

    @Override // com.json.InterfaceC14184vm
    /* JADX INFO: renamed from: a */
    public void mo95059a(boolean z2) {
        if (this.f102003n && z2) {
            CountDownTimer countDownTimer = this.f102006q;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f102003n = false;
            this.f102000k = true;
            C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.INIT_AFTER_REACHABILITY_CHANGE, IronSourceUtils.getMediationAdditionalData(false)));
            this.f102002m.post(this.f102015z);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m96789b() {
        return this.f101991b;
    }

    /* JADX INFO: renamed from: b */
    public void m96790b(InterfaceC13441en interfaceC13441en) {
        if (interfaceC13441en == null || this.f102007r.size() == 0) {
            return;
        }
        this.f102007r.remove(interfaceC13441en);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m96791b(d dVar) {
        IronLog.INTERNAL.verbose("old status: " + m96784a() + ", new status: " + dVar + ")");
        C13995rq.f102897a.m97781a(EnumC13958qq.values()[dVar.ordinal()]);
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m96792d() {
        return this.f102012w;
    }

    /* JADX INFO: renamed from: f */
    void m96793f() {
        m96791b(d.INIT_FAILED);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m96794g() {
        int iM96753a = m96753a(m96784a());
        this.f101991b = iM96753a;
        this.f102014y.m98706c(iM96753a);
    }
}
