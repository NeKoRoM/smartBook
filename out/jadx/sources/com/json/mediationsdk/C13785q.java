package com.json.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.json.C13439el;
import com.json.C13467f5;
import com.json.C13541h5;
import com.json.C13563hr;
import com.json.C13582i9;
import com.json.C13657kb;
import com.json.C13665kj;
import com.json.C13920pp;
import com.json.C13994rp;
import com.json.C14095t7;
import com.json.C14112to;
import com.json.C14113tp;
import com.json.C14132u7;
import com.json.C14181vj;
import com.json.C14284yb;
import com.json.CallableC13939q7;
import com.json.InterfaceC13687l4;
import com.json.InterfaceC13857o;
import com.json.InterfaceC13946qe;
import com.json.InterfaceC14065se;
import com.json.InterfaceC14144uj;
import com.json.InterfaceC14150up;
import com.json.InterfaceC14184vm;
import com.json.environment.ContextProvider;
import com.json.environment.NetworkStateReceiver;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.kursx.smartbook.p211db.model.Word;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.q */
/* JADX INFO: loaded from: classes12.dex */
class C13785q extends AbstractC13780m implements InterfaceC14144uj, InterfaceC14150up, InterfaceC13687l4, InterfaceC14065se, InterfaceC14184vm, InterfaceC13857o {

    /* JADX INFO: renamed from: A */
    private long f101917A;

    /* JADX INFO: renamed from: B */
    private Boolean f101918B;

    /* JADX INFO: renamed from: C */
    private final Object f101919C;

    /* JADX INFO: renamed from: D */
    private C14284yb f101920D;

    /* JADX INFO: renamed from: E */
    private final boolean f101921E;

    /* JADX INFO: renamed from: F */
    private final long f101922F;

    /* JADX INFO: renamed from: G */
    private final InterfaceC13946qe.a f101923G;

    /* JADX INFO: renamed from: H */
    private final InterfaceC13946qe f101924H;

    /* JADX INFO: renamed from: e */
    private C14181vj f101925e;

    /* JADX INFO: renamed from: f */
    private ConcurrentHashMap<String, C13467f5> f101926f;

    /* JADX INFO: renamed from: g */
    private ConcurrentHashMap<String, C13770h.a> f101927g;

    /* JADX INFO: renamed from: h */
    private C13467f5 f101928h;

    /* JADX INFO: renamed from: i */
    private C13770h f101929i;

    /* JADX INFO: renamed from: j */
    private C13767e f101930j;

    /* JADX INFO: renamed from: k */
    private JSONObject f101931k;

    /* JADX INFO: renamed from: l */
    private C14113tp f101932l;

    /* JADX INFO: renamed from: m */
    private boolean f101933m;

    /* JADX INFO: renamed from: n */
    private long f101934n;

    /* JADX INFO: renamed from: o */
    private String f101935o;

    /* JADX INFO: renamed from: p */
    private int f101936p;

    /* JADX INFO: renamed from: q */
    private NetworkStateReceiver f101937q;

    /* JADX INFO: renamed from: r */
    private boolean f101938r;

    /* JADX INFO: renamed from: s */
    private final ConcurrentHashMap<String, C13786r> f101939s;

    /* JADX INFO: renamed from: t */
    private C13563hr f101940t;

    /* JADX INFO: renamed from: u */
    private int f101941u;

    /* JADX INFO: renamed from: v */
    private String f101942v;

    /* JADX INFO: renamed from: w */
    private int f101943w;

    /* JADX INFO: renamed from: x */
    private boolean f101944x;

    /* JADX INFO: renamed from: y */
    private boolean f101945y;

    /* JADX INFO: renamed from: z */
    private e f101946z;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.q$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NetworkSettings f101947a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13920pp f101948b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f101949c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f101950d;

        a(NetworkSettings networkSettings, C13920pp c13920pp, String str, String str2) {
            this.f101947a = networkSettings;
            this.f101948b = c13920pp;
            this.f101949c = str;
            this.f101950d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13785q.this.m96674a(this.f101947a, this.f101948b, this.f101949c, this.f101950d);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.q$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13785q.this.m96707j();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.q$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C13785q.this.m96702d("makeAuction()");
            C13785q.this.f101934n = new Date().getTime();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            C13785q.this.m96693b(map, arrayList, sb, arrayList2);
            if (C13785q.this.f101921E) {
                C13785q.this.m96687a(map, arrayList, sb, arrayList2);
            } else {
                C13785q.this.m96686a(map, arrayList, sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.q$d */
    /* JADX INFO: loaded from: classes10.dex */
    class d implements C14095t7.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f101954a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StringBuilder f101955b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f101956c;

        d(Map map, StringBuilder sb, List list) {
            this.f101954a = map;
            this.f101955b = sb;
            this.f101956c = list;
        }

        @Override // com.json.C14095t7.b
        /* JADX INFO: renamed from: a */
        public void mo95088a(@NotNull List<C14132u7> list, long j3, @NotNull List<String> list2) {
            C13785q.this.m96697c(IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}}));
            for (C14132u7 c14132u7 : list) {
                C13786r c13786r = (C13786r) C13785q.this.f101939s.get(c14132u7.m98504c());
                if (c14132u7.m98502a() != null) {
                    this.f101954a.put(c14132u7.m98504c(), c14132u7.m98502a());
                    StringBuilder sb = this.f101955b;
                    sb.append(c14132u7.m98505d());
                    sb.append(c14132u7.m98504c());
                    sb.append(StringUtils.COMMA);
                    if (c13786r != null) {
                        c13786r.m96739a(1021, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c14132u7.m98506e())}});
                    }
                } else if (c13786r != null) {
                    c13786r.m96739a(1022, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c14132u7.m98506e())}, new Object[]{"reason", c14132u7.m98503b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                C13786r c13786r2 = (C13786r) C13785q.this.f101939s.get(it.next());
                if (c13786r2 != null) {
                    c13786r2.m96739a(1023, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
                }
            }
            C13785q.this.m96686a((Map<String, Object>) this.f101954a, (List<String>) this.f101956c, this.f101955b.toString());
        }

        @Override // com.json.C14095t7.b
        public void onFailure(String str) {
            C13785q.this.m96697c(IronSourceConstants.RV_COLLECT_TOKENS_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"reason", str}}));
            C13785q.this.m96686a((Map<String, Object>) this.f101954a, (List<String>) this.f101956c, this.f101955b.toString());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.q$e */
    /* JADX INFO: loaded from: classes.dex */
    private enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public C13785q(List<NetworkSettings> list, C13920pp c13920pp, String str, String str2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f101935o = "";
        this.f101938r = false;
        this.f101941u = 1;
        this.f101919C = new Object();
        this.f101923G = C13439el.m94402I().mo94429m();
        this.f101924H = C13439el.m94407N().mo94440x();
        long time = new Date().getTime();
        m96697c(IronSourceConstants.RV_MANAGER_INIT_STARTED, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.LWS_RV_MANAGER_NAME}}));
        m96675a(e.RV_STATE_INITIATING);
        this.f101918B = null;
        this.f101943w = c13920pp.m97498g();
        this.f101944x = c13920pp.m97501j();
        this.f101942v = "";
        this.f101931k = null;
        C13541h5 c13541h5M97502k = c13920pp.m97502k();
        this.f101945y = false;
        this.f101925e = new C14181vj(c13920pp.m97502k().m94985f(), c13920pp.m97502k().m94988i());
        this.f101926f = new ConcurrentHashMap<>();
        this.f101927g = new ConcurrentHashMap<>();
        this.f101917A = new Date().getTime();
        boolean z2 = c13541h5M97502k.m94986g() > 0;
        this.f101933m = z2;
        if (z2) {
            this.f101930j = new C13767e(IronSource.AD_UNIT.REWARDED_VIDEO, c13541h5M97502k, this);
        }
        this.f101932l = new C14113tp(c13541h5M97502k, this);
        ConcurrentHashMap<String, C13786r> concurrentHashMap = new ConcurrentHashMap<>();
        this.f101939s = concurrentHashMap;
        m96684a(list, c13920pp, str, str2);
        this.f101929i = new C13770h(list, c13541h5M97502k.m94982c());
        C13563hr c13563hr = new C13563hr();
        this.f101940t = c13563hr;
        c13563hr.mo95263a(new ArrayList(concurrentHashMap.values()));
        this.f101920D = new C14284yb(c13920pp.m97494c(), this);
        this.f101921E = c13920pp.m97503l();
        this.f101922F = c13920pp.m97504m();
        m96697c(IronSourceConstants.RV_MANAGER_INIT_ENDED, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}}));
        m96673a(c13541h5M97502k.m94990k());
    }

    /* JADX INFO: renamed from: a */
    private String m96669a(C13467f5 c13467f5) {
        String string;
        C13786r c13786r = this.f101939s.get(c13467f5.m94605c());
        if (c13786r != null) {
            string = Integer.toString(c13786r.m96920g());
        } else {
            string = TextUtils.isEmpty(c13467f5.m94612j()) ? "1" : "2";
        }
        return string + c13467f5.m94605c();
    }

    /* JADX INFO: renamed from: a */
    private void m96670a(int i3) {
        m96672a(i3, (Map<String, Object>) null, true, true);
    }

    /* JADX INFO: renamed from: a */
    private void m96671a(int i3, Map<String, Object> map) {
        m96672a(i3, map, false, true);
    }

    /* JADX INFO: renamed from: a */
    private void m96672a(int i3, Map<String, Object> map, boolean z2, boolean z3) {
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        map2.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 2);
        if (z3 && !TextUtils.isEmpty(this.f101925e.m98722d())) {
            map2.put("auctionId", this.f101925e.m98722d());
        }
        JSONObject jSONObject = this.f101931k;
        if (jSONObject != null && jSONObject.length() > 0) {
            map2.put("genericParams", this.f101931k);
        }
        if (z2 && !TextUtils.isEmpty(this.f101942v)) {
            map2.put("placement", this.f101942v);
        }
        if (m96700c(i3)) {
            C13994rp.m97779i().m96096a(map2, this.f101936p, this.f101935o);
        }
        map2.put("sessionDepth", Integer.valueOf(this.f101941u));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    map2.putAll(map);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e3), 3);
            }
        }
        C13994rp.m97779i().mo94818a(new C13657kb(i3, new JSONObject(map2)));
    }

    /* JADX INFO: renamed from: a */
    private void m96673a(long j3) {
        Map<String, Object> mapM95716a;
        if (this.f101940t.mo95264a()) {
            m96702d("all smashes are capped");
            mapM95716a = C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED)}, new Object[]{"reason", "all smashes are capped"}});
        } else {
            m96498a(IronSource.AD_UNIT.REWARDED_VIDEO);
            if (this.f101933m) {
                if (!this.f101927g.isEmpty()) {
                    this.f101929i.m96403a(this.f101927g);
                    this.f101927g.clear();
                }
                new Timer().schedule(new b(), j3);
                return;
            }
            m96702d("auction fallback flow starting");
            m96708k();
            if (!this.f101925e.m98721c().isEmpty()) {
                m96689b(1000);
                m96706i();
                return;
            } else {
                m96702d("loadSmashes -  waterfall is empty");
                mapM95716a = C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{"reason", "waterfall is empty"}});
            }
        }
        m96671a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, mapM95716a);
        m96705h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96674a(NetworkSettings networkSettings, C13920pp c13920pp, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter abstractAdapterM96232a = C13747c.m96225b().m96232a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (abstractAdapterM96232a != null) {
            C13786r c13786r = new C13786r(str, str2, networkSettings, this, c13920pp.m97499h(), abstractAdapterM96232a, this.f101941u);
            this.f101939s.put(c13786r.mo94947c(), c13786r);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* JADX INFO: renamed from: a */
    private void m96675a(e eVar) {
        m96702d("current state=" + this.f101946z + ", new state=" + eVar);
        this.f101946z = eVar;
    }

    /* JADX INFO: renamed from: a */
    private void m96682a(C13786r c13786r, String str) {
        String str2 = c13786r.mo94947c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m96683a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    /* JADX INFO: renamed from: a */
    private void m96684a(List<NetworkSettings> list, C13920pp c13920pp, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next(), c13920pp, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(c13920pp.m97497f(), c13920pp.m97507p(), arrayList);
    }

    /* JADX INFO: renamed from: a */
    private void m96685a(List<C13467f5> list, String str, JSONObject jSONObject) {
        this.f101926f.clear();
        this.f101927g.clear();
        CopyOnWriteArrayList<C13786r> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (C13467f5 c13467f5 : list) {
            sb.append(m96669a(c13467f5) + StringUtils.COMMA);
            C13786r c13786r = this.f101939s.get(c13467f5.m94605c());
            if (c13786r != null) {
                AbstractAdapter abstractAdapterM96231a = C13747c.m96225b().m96231a(c13786r.f102138b.m98609h());
                if (abstractAdapterM96231a != null) {
                    C13786r c13786r2 = new C13786r(c13786r, this, abstractAdapterM96231a, this.f101941u, str, jSONObject, this.f101936p, this.f101935o);
                    c13786r2.m96915a(true);
                    copyOnWriteArrayList.add(c13786r2);
                    this.f101926f.put(c13786r2.mo94947c(), c13467f5);
                    this.f101927g.put(c13467f5.m94605c(), C13770h.a.ISAuctionPerformanceDidntAttemptToLoad);
                }
            } else {
                m96702d("updateWaterfall() - could not find matching smash for auction response item " + c13467f5.m94605c());
            }
        }
        this.f101925e.m98718a(copyOnWriteArrayList, str);
        if (this.f101925e.m98719a()) {
            m96671a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, C13665kj.m95716a(new Object[][]{new Object[]{"reason", "waterfalls hold too many with size=" + this.f101925e.m98723e()}}));
        }
        m96702d("updateWaterfall() - next waterfall is " + sb.toString());
        if (sb.length() == 0) {
            m96702d("Updated waterfall is empty");
        }
        m96671a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96686a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            m96697c(1301, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}}));
            m96702d("makeAuction() failed - No candidates available for auctioning");
            m96705h();
            return;
        }
        m96702d("makeAuction() - request waterfall is: " + str);
        m96689b(1000);
        m96689b(IronSourceConstants.RV_AUCTION_REQUEST);
        m96697c(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str.toString()}}));
        this.f101930j.m96383a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f101929i, this.f101941u, this.f101784c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96687a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        if (list2.isEmpty()) {
            m96686a(map, list, sb.toString());
            return;
        }
        C14095t7 c14095t7 = new C14095t7();
        d dVar = new d(map, sb, list);
        m96689b(IronSourceConstants.RV_COLLECT_TOKENS);
        c14095t7.m98364a(list2, dVar, this.f101922F, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    private void m96688a(boolean z2, Map<String, Object> map) {
        synchronized (this.f101919C) {
            try {
                Boolean bool = this.f101918B;
                if (bool == null || bool.booleanValue() != z2) {
                    this.f101918B = Boolean.valueOf(z2);
                    long time = new Date().getTime() - this.f101917A;
                    this.f101917A = new Date().getTime();
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(time));
                    m96671a(z2 ? IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE : IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, map);
                    C14112to c14112toM98407a = C14112to.m98407a();
                    C14181vj c14181vj = this.f101925e;
                    c14112toM98407a.m98439a(z2, c14181vj.m98715a(c14181vj.m98722d()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m96689b(int i3) {
        m96672a(i3, (Map<String, Object>) null, false, false);
    }

    /* JADX INFO: renamed from: b */
    private void m96690b(int i3, Map<String, Object> map) {
        m96672a(i3, map, true, true);
    }

    /* JADX INFO: renamed from: b */
    private void m96692b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public void m96693b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        for (C13786r c13786r : this.f101939s.values()) {
            if (!this.f101940t.mo95265b(c13786r) && this.f101925e.m98720b(c13786r)) {
                if (!c13786r.m96927p()) {
                    list.add(c13786r.mo94947c());
                    sb.append(c13786r.m96920g() + c13786r.mo94947c() + StringUtils.COMMA);
                } else if (this.f101921E) {
                    list2.add(new CallableC13939q7(c13786r.m96920g(), c13786r.mo94947c(), null, c13786r, null, null));
                } else {
                    try {
                        Map<String, Object> mapMo96737a = c13786r.mo96737a((AdData) null);
                        if (mapMo96737a != null) {
                            try {
                                map.put(c13786r.mo94947c(), mapMo96737a);
                                sb.append(c13786r.m96920g() + c13786r.mo94947c() + StringUtils.COMMA);
                            } catch (Exception e3) {
                                e = e3;
                                C13582i9.m95343d().m95345a(e);
                                String str = "prepareAuctionCandidates - exception while calling smash.getBiddingData - " + e.getMessage();
                                IronLog.INTERNAL.error(str);
                                c13786r.m96739a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str}});
                            } catch (NoClassDefFoundError e4) {
                                e = e4;
                                C13582i9.m95343d().m95345a(e);
                                String str2 = "prepareAuctionCandidates - error while calling smash.getBiddingData - " + e.getMessage();
                                IronLog.INTERNAL.error(str2);
                                c13786r.m96739a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str2}});
                            }
                        } else {
                            c13786r.m96739a(IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING, new Object[][]{new Object[]{"reason", "Missing bidding data"}});
                        }
                    } catch (Exception e5) {
                        e = e5;
                    } catch (NoClassDefFoundError e6) {
                        e = e6;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m96694b(boolean z2) {
        m96688a(z2, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m96697c(int i3, Map<String, Object> map) {
        m96672a(i3, map, false, false);
    }

    /* JADX INFO: renamed from: c */
    private void m96698c(C13786r c13786r, Placement placement) {
        m96702d("showVideo()");
        this.f101940t.mo95262a(c13786r);
        if (this.f101940t.mo95265b(c13786r)) {
            c13786r.m96736B();
            IronSourceUtils.sendAutomationLog(c13786r.mo94947c() + " rewarded video is now session capped");
        }
        InterfaceC13946qe.a aVar = this.f101923G;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String placementName = placement.getPlacementName();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        aVar.mo94714a(applicationContext, placementName, ad_unit);
        if (this.f101924H.mo94715b(ContextProvider.getInstance().getApplicationContext(), placement, ad_unit)) {
            m96670a(IronSourceConstants.RV_CAP_PLACEMENT);
        }
        this.f101920D.m99039a();
        c13786r.m96741a(placement);
    }

    /* JADX INFO: renamed from: c */
    private void m96699c(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 3);
    }

    /* JADX INFO: renamed from: c */
    private boolean m96700c(int i3) {
        return i3 == 1003 || i3 == 1302 || i3 == 1301 || i3 == 1303;
    }

    /* JADX INFO: renamed from: c */
    private boolean m96701c(boolean z2) {
        Boolean bool = this.f101918B;
        if (bool == null) {
            return false;
        }
        return (z2 && !bool.booleanValue() && mo96719d()) || (!z2 && this.f101918B.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m96702d(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 0);
    }

    /* JADX INFO: renamed from: g */
    private List<C13467f5> m96703g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C13786r c13786r : this.f101939s.values()) {
            if (!c13786r.m96927p() && !this.f101940t.mo95265b(c13786r) && this.f101925e.m98720b(c13786r)) {
                copyOnWriteArrayList.add(new C13467f5(c13786r.mo94947c()));
            }
        }
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: g */
    private void m96704g(C13786r c13786r) {
        String strM94612j = this.f101926f.get(c13786r.mo94947c()).m94612j();
        JSONObject jSONObjectM94603a = this.f101926f.get(c13786r.mo94947c()).m94603a();
        c13786r.m96917c(strM94612j);
        c13786r.m96742a(strM94612j, jSONObjectM94603a);
    }

    /* JADX INFO: renamed from: h */
    private void m96705h() {
        m96675a(e.RV_STATE_NOT_LOADED);
        if (!this.f101945y) {
            m96694b(false);
        }
        this.f101932l.m98449a();
    }

    /* JADX INFO: renamed from: i */
    private void m96706i() {
        if (this.f101925e.m98721c().isEmpty()) {
            m96702d("loadSmashes -  waterfall is empty");
            m96671a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{"reason", "waterfall is empty"}}));
            m96705h();
            return;
        }
        m96675a(e.RV_STATE_LOADING_SMASHES);
        int i3 = 0;
        for (int i4 = 0; i4 < this.f101925e.m98721c().size() && i3 < this.f101943w; i4++) {
            C13786r c13786r = this.f101925e.m98721c().get(i4);
            if (c13786r.m96921h()) {
                if (this.f101944x && c13786r.m96927p()) {
                    if (i3 != 0) {
                        String str = "Advanced Loading: Won't start loading bidder " + c13786r.mo94947c() + " as a non bidder is being loaded";
                        m96702d(str);
                        IronSourceUtils.sendAutomationLog(str);
                        return;
                    }
                    String str2 = "Advanced Loading: Starting to load bidder " + c13786r.mo94947c() + ". No other instances will be loaded at the same time.";
                    m96702d(str2);
                    IronSourceUtils.sendAutomationLog(str2);
                    m96704g(c13786r);
                    return;
                }
                m96704g(c13786r);
                i3++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m96707j() {
        synchronized (this.f101919C) {
            try {
                e eVar = this.f101946z;
                e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
                if (eVar != eVar2) {
                    m96675a(eVar2);
                    AsyncTask.execute(new c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m96708k() {
        m96685a(m96703g(), "fallback_" + System.currentTimeMillis(), this.f101931k);
    }

    @Override // com.json.InterfaceC14150up
    /* JADX INFO: renamed from: a */
    public void mo96709a() {
        m96702d("onLoadTriggered: RV load was triggered in " + this.f101946z + " state");
        m96673a(0L);
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i3 + " - " + str + ")";
        m96702d(str3);
        IronSourceUtils.sendAutomationLog("RV: " + str3);
        this.f101936p = i4;
        this.f101935o = str2;
        this.f101931k = null;
        m96708k();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        Integer numValueOf = Integer.valueOf(i3);
        m96671a(1301, zIsEmpty ? C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", numValueOf}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}}) : C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", numValueOf}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}}));
        m96706i();
    }

    @Override // com.json.InterfaceC14065se
    /* JADX INFO: renamed from: a */
    public void mo96710a(Activity activity, Placement placement) {
        synchronized (this.f101919C) {
            try {
                if (placement == null) {
                    m96683a("showRewardedVideo error: empty default placement");
                    IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement");
                    C14112to c14112toM98407a = C14112to.m98407a();
                    C14181vj c14181vj = this.f101925e;
                    c14112toM98407a.m98436a(ironSourceError, c14181vj.m98715a(c14181vj.m98722d()));
                    m96672a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1021}, new Object[]{"reason", "showRewardedVideo error: empty default placement"}}), false, true);
                    return;
                }
                this.f101942v = placement.getPlacementName();
                m96692b("showRewardedVideo(" + placement + ")");
                C13786r c13786r = null;
                m96690b(IronSourceConstants.RV_API_SHOW_CALLED, activity != null ? C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}}) : null);
                if (this.f101945y) {
                    m96683a("showRewardedVideo error: can't show ad while an ad is already showing");
                    IronSourceError ironSourceError2 = new IronSourceError(1022, "showRewardedVideo error: can't show ad while an ad is already showing");
                    C14112to c14112toM98407a2 = C14112to.m98407a();
                    C14181vj c14181vj2 = this.f101925e;
                    c14112toM98407a2.m98436a(ironSourceError2, c14181vj2.m98715a(c14181vj2.m98722d()));
                    m96690b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1022}, new Object[]{"reason", "showRewardedVideo error: can't show ad while an ad is already showing"}}));
                    return;
                }
                if (this.f101946z != e.RV_STATE_READY_TO_SHOW) {
                    m96683a("showRewardedVideo error: show called while no ads are available");
                    IronSourceError ironSourceError3 = new IronSourceError(1023, "showRewardedVideo error: show called while no ads are available");
                    C14112to c14112toM98407a3 = C14112to.m98407a();
                    C14181vj c14181vj3 = this.f101925e;
                    c14112toM98407a3.m98436a(ironSourceError3, c14181vj3.m98715a(c14181vj3.m98722d()));
                    m96690b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1023}, new Object[]{"reason", "showRewardedVideo error: show called while no ads are available"}}));
                    return;
                }
                if (this.f101924H.mo94715b(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    String str = "showRewardedVideo error: placement " + this.f101942v + " is capped";
                    m96683a(str);
                    IronSourceError ironSourceError4 = new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, str);
                    C14112to c14112toM98407a4 = C14112to.m98407a();
                    C14181vj c14181vj4 = this.f101925e;
                    c14112toM98407a4.m98436a(ironSourceError4, c14181vj4.m98715a(c14181vj4.m98722d()));
                    m96690b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_PLACEMENT_CAPPED)}, new Object[]{"reason", str}}));
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                for (C13786r c13786r2 : this.f101925e.m98721c()) {
                    if (c13786r2.m96735A()) {
                        this.f101945y = true;
                        c13786r2.m96744b(true);
                        m96675a(e.RV_STATE_NOT_LOADED);
                        c13786r = c13786r2;
                        break;
                    }
                    if (c13786r2.m96918e() != null) {
                        stringBuffer.append(c13786r2.mo94947c() + StringUtils.PROCESS_POSTFIX_DELIMITER + c13786r2.m96918e() + StringUtils.COMMA);
                    }
                    c13786r2.m96744b(false);
                }
                if (c13786r != null) {
                    m96698c(c13786r, placement);
                    return;
                }
                m96702d("showRewardedVideo(): No ads to show");
                C14112to c14112toM98407a5 = C14112to.m98407a();
                IronSourceError ironSourceErrorBuildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                C14181vj c14181vj5 = this.f101925e;
                c14112toM98407a5.m98436a(ironSourceErrorBuildNoAdsToShowError, c14181vj5.m98715a(c14181vj5.m98722d()));
                HashMap map = new HashMap();
                map.put("errorCode", Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW));
                map.put("reason", "showRewardedVideo(): No ads to show");
                if (stringBuffer.length() != 0) {
                    map.put(IronSourceConstants.EVENTS_EXT1, stringBuffer.toString());
                }
                m96690b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, map);
                this.f101932l.m98450b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.InterfaceC14065se
    /* JADX INFO: renamed from: a */
    public void mo96711a(Context context, boolean z2) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager Should Track Network State: " + z2, 0);
        try {
            this.f101938r = z2;
            if (z2) {
                if (this.f101937q == null) {
                    this.f101937q = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f101937q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f101937q != null) {
                context.getApplicationContext().unregisterReceiver(this.f101937q);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e3.getMessage());
        }
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: a */
    public void mo96712a(IronSourceError ironSourceError, C13786r c13786r) {
        C13467f5 c13467f5;
        if (this.f101933m && (c13467f5 = this.f101926f.get(c13786r.mo94947c())) != null) {
            C14181vj c14181vj = this.f101925e;
            c14181vj.m98717a(c14181vj.m98722d(), c13467f5.m94602a(this.f101942v));
        }
        m96682a(c13786r, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.f101945y = false;
        m96690b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}}));
        C14112to.m98407a().m98436a(ironSourceError, this.f101925e.m98715a(c13786r.m96748u()));
        this.f101927g.put(c13786r.mo94947c(), C13770h.a.ISAuctionPerformanceFailedToShow);
        if (this.f101946z != e.RV_STATE_READY_TO_SHOW) {
            m96694b(false);
        }
        this.f101932l.m98450b();
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: a */
    public void mo96713a(C13786r c13786r) {
        m96682a(c13786r, "onRewardedVideoAdStarted");
        C14112to.m98407a().m98444c();
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: a */
    public void mo96714a(C13786r c13786r, Placement placement) {
        m96682a(c13786r, "onRewardedVideoAdRewarded");
        C14112to.m98407a().m98442b(placement, this.f101925e.m98715a(c13786r.m96748u()));
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        m96702d("makeAuction(): success");
        this.f101928h = c13467f5;
        this.f101936p = i3;
        this.f101931k = jSONObject;
        this.f101935o = "";
        if (!TextUtils.isEmpty(str2)) {
            m96671a(88002, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i4)}, new Object[]{"reason", str2}}));
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        m96502a(jSONObject2, ad_unit);
        if (this.f101783b.mo97597a(ad_unit)) {
            m96671a(IronSourceConstants.RV_AD_UNIT_CAPPED, C13665kj.m95716a(new Object[][]{new Object[]{"auctionId", str}}));
            m96705h();
        } else {
            m96685a(list, str, this.f101931k);
            m96671a(IronSourceConstants.RV_AUCTION_SUCCESS, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}}));
            m96706i();
        }
    }

    @Override // com.json.InterfaceC14184vm
    /* JADX INFO: renamed from: a */
    public void mo95059a(boolean z2) {
        if (this.f101938r) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Network Availability Changed To: " + z2, 0);
            if (m96701c(z2)) {
                m96694b(z2);
            }
        }
    }

    @Override // com.json.InterfaceC13857o
    /* JADX INFO: renamed from: b */
    public void mo95064b() {
        m96675a(e.RV_STATE_NOT_LOADED);
        m96688a(false, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS)}, new Object[]{"reason", "loaded ads are expired"}}));
        m96673a(0L);
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: b */
    public void mo96715b(C13786r c13786r) {
        m96682a(c13786r, "onRewardedVideoAdClosed, mediation state: " + this.f101946z.name());
        C14112to.m98407a().m98441b(this.f101925e.m98715a(c13786r.m96748u()));
        this.f101945y = false;
        boolean z2 = this.f101946z == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            for (C13786r c13786r2 : this.f101925e.m98721c()) {
                if (c13786r2.m96751y()) {
                    sb.append(c13786r2.mo94947c() + Word.TAGS_SPLITTER);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("otherRVAvailable = ");
        sb2.append(sb.length() > 0 ? "true|" + ((Object) sb) : "false");
        c13786r.m96743b(1203, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}});
        if (c13786r.equals(this.f101925e.m98724f())) {
            this.f101925e.m98716a((C13786r) null);
            if (this.f101946z != e.RV_STATE_READY_TO_SHOW) {
                m96694b(false);
            }
        }
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: b */
    public void mo96716b(C13786r c13786r, Placement placement) {
        m96682a(c13786r, "onRewardedVideoAdClicked");
        C14112to.m98407a().m98437a(placement, this.f101925e.m98715a(c13786r.m96748u()));
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x005b A[SYNTHETIC] */
    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: c */
    public void mo96717c(C13786r c13786r) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this.f101919C) {
            try {
                m96682a(c13786r, "onLoadError mState=" + this.f101946z);
                if (c13786r.m96748u() == this.f101925e.m98722d() && this.f101946z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                    this.f101927g.put(c13786r.mo94947c(), C13770h.a.ISAuctionPerformanceFailedToLoad);
                    e eVar = this.f101946z;
                    if (eVar == e.RV_STATE_LOADING_SMASHES || eVar == e.RV_STATE_READY_TO_SHOW) {
                        boolean z2 = false;
                        boolean z3 = false;
                        for (C13786r c13786r2 : this.f101925e.m98721c()) {
                            if (c13786r2.m96921h()) {
                                if (this.f101944x && c13786r2.m96927p()) {
                                    if (z2 || z3) {
                                        String str = "Advanced Loading: Won't start loading bidder " + c13786r2.mo94947c() + " as " + (z2 ? "a non bidder is being loaded" : "a non bidder was already loaded successfully");
                                        m96702d(str);
                                        IronSourceUtils.sendAutomationLog(str);
                                        break;
                                    }
                                    String str2 = "Advanced Loading: Starting to load bidder " + c13786r2.mo94947c() + ". No other instances will be loaded at the same time.";
                                    m96702d(str2);
                                    IronSourceUtils.sendAutomationLog(str2);
                                    if (this.f101926f.get(c13786r2.mo94947c()) != null) {
                                        copyOnWriteArrayList.add(c13786r2);
                                        if (this.f101944x) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                    continue;
                                } else if (this.f101926f.get(c13786r2.mo94947c()) != null) {
                                    copyOnWriteArrayList.add(c13786r2);
                                    if (this.f101944x || !c13786r.m96927p() || c13786r2.m96927p() || copyOnWriteArrayList.size() >= this.f101943w) {
                                        break;
                                    } else {
                                        z2 = true;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (c13786r2.m96752z()) {
                                z2 = true;
                            } else if (c13786r2.m96735A()) {
                                z3 = true;
                            }
                        }
                        if (copyOnWriteArrayList.size() == 0 && !z3 && !z2) {
                            m96702d("onLoadError(): No other available smashes");
                            if (!this.f101945y) {
                                m96694b(false);
                            }
                            m96671a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}, new Object[]{"reason", "Mediation No fill"}}));
                            m96675a(e.RV_STATE_NOT_LOADED);
                            this.f101932l.m98449a();
                        }
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            m96704g((C13786r) it.next());
                        }
                        return;
                    }
                    return;
                }
                m96702d("onLoadError was invoked with auctionId:" + c13786r.m96748u() + " and the current id is " + this.f101925e.m98722d());
                StringBuilder sb = new StringBuilder();
                sb.append("loadError wrong auction ID ");
                sb.append(this.f101946z);
                c13786r.m96739a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 4}, new Object[]{"reason", sb.toString()}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: d */
    public void mo96718d(C13786r c13786r) {
        this.f101925e.m98716a(c13786r);
        this.f101941u++;
        m96682a(c13786r, "onRewardedVideoAdOpened");
        if (this.f101933m) {
            C13467f5 c13467f5 = this.f101926f.get(c13786r.mo94947c());
            if (c13467f5 != null) {
                C14181vj c14181vj = this.f101925e;
                c14181vj.m98717a(c14181vj.m98722d(), c13467f5.m94602a(this.f101942v));
                this.f101930j.m96386a(c13467f5, c13786r.m96920g(), this.f101928h, this.f101942v);
                this.f101927g.put(c13786r.mo94947c(), C13770h.a.ISAuctionPerformanceShowedSuccessfully);
                m96497a(c13467f5, this.f101942v);
            } else {
                String strMo94947c = c13786r.mo94947c();
                m96699c("onRewardedVideoAdOpened showing instance " + strMo94947c + " missing from waterfall");
                StringBuilder sb = new StringBuilder();
                sb.append("Showing missing ");
                sb.append(this.f101946z);
                m96671a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1011}, new Object[]{"reason", sb.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, strMo94947c}}));
            }
        }
        C14112to.m98407a().m98445c(this.f101925e.m98715a(c13786r.m96748u()));
        m96694b(false);
        this.f101932l.m98451c();
    }

    @Override // com.json.InterfaceC14065se
    /* JADX INFO: renamed from: d */
    public boolean mo96719d() {
        if ((!this.f101938r || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && this.f101946z == e.RV_STATE_READY_TO_SHOW && !this.f101945y) {
            Iterator<C13786r> it = this.f101925e.m98721c().iterator();
            while (it.hasNext()) {
                if (it.next().m96735A()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: e */
    public void mo96720e(C13786r c13786r) {
        synchronized (this.f101919C) {
            try {
                m96682a(c13786r, "onLoadSuccess mState=" + this.f101946z);
                if (c13786r.m96748u() == this.f101925e.m98722d() && this.f101946z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                    this.f101927g.put(c13786r.mo94947c(), C13770h.a.ISAuctionPerformanceLoadedSuccessfully);
                    e eVar = this.f101946z;
                    e eVar2 = e.RV_STATE_LOADING_SMASHES;
                    if (eVar == eVar2) {
                        m96675a(e.RV_STATE_READY_TO_SHOW);
                        m96671a(1003, C13665kj.m95716a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - this.f101934n)}}));
                        this.f101920D.m99040a(0L);
                        if (this.f101933m) {
                            C13467f5 c13467f5 = this.f101926f.get(c13786r.mo94947c());
                            if (c13467f5 != null) {
                                C14181vj c14181vj = this.f101925e;
                                c14181vj.m98717a(c14181vj.m98722d(), c13467f5.m94602a(""));
                                this.f101930j.m96385a(c13467f5, c13786r.m96920g(), this.f101928h);
                                this.f101930j.m96388a(this.f101925e.m98721c(), this.f101926f, c13786r.m96920g(), this.f101928h, c13467f5);
                            } else {
                                String strMo94947c = c13786r.mo94947c();
                                m96699c("onLoadSuccess winner instance " + strMo94947c + " missing from waterfall. auctionId: " + c13786r.m96748u() + " and the current id is " + this.f101925e.m98722d());
                                StringBuilder sb = new StringBuilder();
                                sb.append("Loaded missing ");
                                sb.append(eVar2);
                                m96671a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, C13665kj.m95716a(new Object[][]{new Object[]{"errorCode", 1010}, new Object[]{"reason", sb.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, strMo94947c}}));
                            }
                        }
                        m96694b(true);
                    }
                    return;
                }
                m96702d("onLoadSuccess was invoked with auctionId: " + c13786r.m96748u() + " and the current id is " + this.f101925e.m98722d());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onLoadSuccess wrong auction ID ");
                sb2.append(this.f101946z);
                c13786r.m96739a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 2}, new Object[]{"reason", sb2.toString()}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.InterfaceC14144uj
    /* JADX INFO: renamed from: f */
    public void mo96721f(C13786r c13786r) {
        m96682a(c13786r, "onRewardedVideoAdEnded");
        C14112to.m98407a().m98440b();
    }
}
