package com.json;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.json.AbstractC13653k7;
import com.json.environment.ContextProvider;
import com.json.environment.NetworkStateReceiver;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.C13768f;
import com.json.mediationsdk.C13770h;
import com.json.mediationsdk.C13782n;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.h7 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC13543h7<Smash extends AbstractC13653k7<?>, Listener extends AdapterAdListener> implements InterfaceC13611j2, InterfaceC13687l4, InterfaceC14200w1, InterfaceC14256xk, InterfaceC14184vm, InterfaceC13857o, InterfaceC13925pu, InterfaceC13976r7, InterfaceC13670ko {

    /* JADX INFO: renamed from: A */
    private AdInfo f100478A;

    /* JADX INFO: renamed from: B */
    private C13709lj f100479B;

    /* JADX INFO: renamed from: C */
    final InterfaceC13800mg f100480C;

    /* JADX INFO: renamed from: D */
    final InterfaceC13800mg.a f100481D;

    /* JADX INFO: renamed from: E */
    protected final InterfaceC13946qe f100482E;

    /* JADX INFO: renamed from: F */
    private final InterfaceC13946qe.a f100483F;

    /* JADX INFO: renamed from: G */
    private boolean f100484G;

    /* JADX INFO: renamed from: H */
    private C14116ts f100485H;

    /* JADX INFO: renamed from: I */
    private AtomicBoolean f100486I;

    /* JADX INFO: renamed from: J */
    @Nullable
    private HandlerThreadC14106ti f100487J;

    /* JADX INFO: renamed from: a */
    protected C13888ou<Smash> f100488a;

    /* JADX INFO: renamed from: b */
    protected ConcurrentHashMap<String, C13770h.a> f100489b;

    /* JADX INFO: renamed from: c */
    protected C13767e f100490c;

    /* JADX INFO: renamed from: d */
    protected C13770h f100491d;

    /* JADX INFO: renamed from: e */
    protected int f100492e;

    /* JADX INFO: renamed from: f */
    protected String f100493f;

    /* JADX INFO: renamed from: g */
    protected JSONObject f100494g;

    /* JADX INFO: renamed from: h */
    protected C13467f5 f100495h;

    /* JADX INFO: renamed from: i */
    protected Placement f100496i;

    /* JADX INFO: renamed from: j */
    protected boolean f100497j;

    /* JADX INFO: renamed from: k */
    private NetworkStateReceiver f100498k;

    /* JADX INFO: renamed from: l */
    protected C13563hr f100499l;

    /* JADX INFO: renamed from: m */
    protected C14098ta f100500m;

    /* JADX INFO: renamed from: n */
    protected C14098ta f100501n;

    /* JADX INFO: renamed from: o */
    protected C13932q0 f100502o;

    /* JADX INFO: renamed from: p */
    protected f f100503p;

    /* JADX INFO: renamed from: q */
    protected C13575i2 f100504q;

    /* JADX INFO: renamed from: r */
    protected C14284yb f100505r;

    /* JADX INFO: renamed from: s */
    protected C14237x1 f100506s;

    /* JADX INFO: renamed from: t */
    protected AbstractC13420e2 f100507t;

    /* JADX INFO: renamed from: u */
    protected C13968r f100508u;

    /* JADX INFO: renamed from: v */
    protected IronSourceSegment f100509v;

    /* JADX INFO: renamed from: w */
    protected UUID f100510w;

    /* JADX INFO: renamed from: x */
    protected final Object f100511x;

    /* JADX INFO: renamed from: y */
    private long f100512y;

    /* JADX INFO: renamed from: z */
    private Boolean f100513z;

    /* JADX INFO: renamed from: com.ironsource.h7$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends AbstractRunnableC14298yp {
        a() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13543h7.this.m94999B();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h7$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NetworkSettings f100515a;

        b(NetworkSettings networkSettings) {
            this.f100515a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13543h7.this.m95023c(this.f100515a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h7$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC13543h7.this.m95001D();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h7$d */
    /* JADX INFO: loaded from: classes9.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13543h7.this.f100494g = new JSONObject();
            AbstractC13543h7.this.f100506s.f104515i.m95615a();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            AbstractC13543h7.this.m95020b(map, arrayList, sb, arrayList2);
            if (AbstractC13543h7.this.f100502o.getCollectBiddingDataAsyncEnabled()) {
                AbstractC13543h7.this.m95015a(map, arrayList, sb, arrayList2);
            } else {
                AbstractC13543h7.this.m95014a(map, arrayList, sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h7$e */
    /* JADX INFO: loaded from: classes7.dex */
    class e implements C14095t7.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f100519a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StringBuilder f100520b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f100521c;

        e(Map map, StringBuilder sb, List list) {
            this.f100519a = map;
            this.f100520b = sb;
            this.f100521c = list;
        }

        @Override // com.json.C14095t7.b
        /* JADX INFO: renamed from: a */
        public void mo95088a(@NotNull List<C14132u7> list, long j3, @NotNull List<String> list2) {
            AbstractC13543h7.this.f100506s.f104514h.m97537a(j3);
            for (C14132u7 c14132u7 : list) {
                NetworkSettings networkSettingsM97544a = AbstractC13543h7.this.f100502o.m97544a(c14132u7.m98504c());
                Map<String, Object> mapM95017b = AbstractC13543h7.this.m95017b(networkSettingsM97544a, C13747c.m96225b().m96238b(networkSettingsM97544a, AbstractC13543h7.this.f100502o.getAdUnit(), AbstractC13543h7.this.m95077k()));
                if (c14132u7.m98502a() != null) {
                    this.f100519a.put(c14132u7.m98504c(), c14132u7.m98502a());
                    StringBuilder sb = this.f100520b;
                    sb.append(c14132u7.m98505d());
                    sb.append(c14132u7.m98504c());
                    sb.append(StringUtils.COMMA);
                    AbstractC13543h7.this.f100506s.f104514h.m97540a(mapM95017b, c14132u7.m98506e());
                } else {
                    AbstractC13543h7.this.f100506s.f104514h.m97541a(mapM95017b, c14132u7.m98506e(), c14132u7.m98503b());
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                NetworkSettings networkSettingsM97544a2 = AbstractC13543h7.this.f100502o.m97544a(it.next());
                AbstractC13543h7.this.f100506s.f104514h.m97542b(AbstractC13543h7.this.m95017b(networkSettingsM97544a2, C13747c.m96225b().m96238b(networkSettingsM97544a2, AbstractC13543h7.this.f100502o.getAdUnit(), AbstractC13543h7.this.m95077k())), j3);
            }
            AbstractC13543h7.this.m95014a((Map<String, Object>) this.f100519a, (List<String>) this.f100521c, this.f100520b.toString());
        }

        @Override // com.json.C14095t7.b
        public void onFailure(String str) {
            AbstractC13543h7.this.f100506s.f104514h.m97538a(str);
            AbstractC13543h7.this.m95014a((Map<String, Object>) this.f100519a, (List<String>) this.f100521c, this.f100520b.toString());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.h7$f */
    /* JADX INFO: loaded from: classes10.dex */
    protected enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    AbstractC13543h7(InterfaceC13741me interfaceC13741me, InterfaceC13697le interfaceC13697le, C13932q0 c13932q0, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        this.f100493f = "";
        this.f100497j = false;
        this.f100511x = new Object();
        this.f100512y = 0L;
        this.f100486I = new AtomicBoolean(false);
        this.f100510w = UUID.randomUUID();
        this.f100480C = interfaceC13741me.mo94427k();
        this.f100481D = interfaceC13697le.mo94421e();
        this.f100482E = interfaceC13741me.mo94440x();
        this.f100483F = interfaceC13697le.mo94429m();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + c13932q0.getAdUnit() + ", loading mode = " + c13932q0.getLoadingData().m94770a());
        StringBuilder sb = new StringBuilder();
        sb.append(c13932q0.getAdUnit());
        sb.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(sb.toString());
        C14098ta c14098ta = new C14098ta();
        this.f100487J = m95007a(c13932q0);
        this.f100509v = ironSourceSegment;
        this.f100502o = c13932q0;
        this.f100506s = new C14237x1(c13932q0.getAdUnit(), C14237x1.b.MEDIATION, this);
        this.f100507t = mo95071g();
        this.f100504q = mo95073h();
        m95049a(f.NONE);
        this.f100479B = c13709lj;
        this.f100488a = new C13888ou<>(this.f100502o.getAuctionSettings().m94985f(), this.f100502o.getAuctionSettings().m94988i(), this);
        this.f100506s.f104512f.m98524a(mo95081o(), this.f100502o.getLoadingData().m94770a().toString());
        this.f100489b = new ConcurrentHashMap<>();
        this.f100496i = null;
        mo95033G();
        this.f100494g = new JSONObject();
        if (this.f100502o.m97562r()) {
            this.f100490c = new C13767e(new C13768f(this.f100502o.getAuctionSettings(), IronSourceUtils.getSessionId()));
        }
        this.f100491d = new C13770h(this.f100502o.mo90681k(), this.f100502o.getAuctionSettings().m94982c());
        m95031s();
        m95030r();
        this.f100500m = new C14098ta();
        m95049a(f.READY_TO_LOAD);
        this.f100505r = new C14284yb(c13932q0.getAdExpirationInMinutes(), this);
        this.f100508u = new C13968r();
        this.f100506s.f104512f.m98523a(C14098ta.m98377a(c14098ta));
        if (this.f100502o.getLoadingData().m94774e()) {
            ironLog.verbose("first automatic load");
            m95032A();
        }
    }

    public AbstractC13543h7(C13932q0 c13932q0, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        this(C13439el.m94407N(), C13439el.m94402I(), c13932q0, c13709lj, ironSourceSegment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m94999B() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95075i());
        synchronized (this.f100511x) {
            try {
                if (this.f100502o.getLoadingData().m94774e() && this.f100499l.mo95264a()) {
                    ironLog.verbose(m95062b("all smashes are capped"));
                    mo95045a(C14089t1.m98315a(this.f100502o.getAdUnit()), "all smashes are capped", false);
                    return;
                }
                if (!mo95083t() && this.f100503p == f.SHOWING) {
                    IronLog.API.error(m95062b("load cannot be invoked while showing an ad"));
                    mo95052a(new IronSourceError(C14089t1.m98318d(this.f100502o.getAdUnit()), "load cannot be invoked while showing an ad"));
                    return;
                }
                if (this.f100502o.getLoadingData().m94770a() != C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW && this.f100502o.getLoadingData().m94770a() != C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW && (((fVar = this.f100503p) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || C13782n.m96508a().m96514b(this.f100502o.getAdUnit()))) {
                    IronLog.API.error(m95062b("load is already in progress"));
                    return;
                }
                this.f100494g = new JSONObject();
                m95003F();
                if (mo94635v()) {
                    this.f100506s.f104513g.m98245a();
                } else {
                    this.f100506s.f104513g.m98252a(mo95082q());
                }
                this.f100501n = new C14098ta();
                if (this.f100502o.m97562r()) {
                    if (!this.f100489b.isEmpty()) {
                        this.f100491d.m96403a(this.f100489b);
                        this.f100489b.clear();
                    }
                    m95004K();
                } else {
                    m95049a(f.LOADING);
                }
                if (this.f100502o.m97562r()) {
                    return;
                }
                ironLog.verbose(m95062b("auction disabled"));
                m95005L();
                m95000C();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private void m95000C() {
        C14155uu<Smash> c14155uuM95002E = m95002E();
        if (c14155uuM95002E.m98596c()) {
            mo95045a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
        }
        Iterator<Smash> it = c14155uuM95002E.m98594a().iterator();
        while (it.hasNext()) {
            it.next().m95644E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m95001D() {
        IronLog.INTERNAL.verbose(m95075i());
        AsyncTask.execute(new d());
    }

    /* JADX INFO: renamed from: E */
    private C14155uu<Smash> m95002E() {
        IronLog.INTERNAL.verbose();
        return new C14118tu(this.f100502o).m98480d(this.f100488a.m97344b());
    }

    /* JADX INFO: renamed from: F */
    private void m95003F() {
        this.f100508u.mo97598a(this.f100502o.getAdUnit(), false);
    }

    /* JADX INFO: renamed from: K */
    private void m95004K() {
        IronLog.INTERNAL.verbose(m95075i());
        synchronized (this.f100511x) {
            try {
                f fVar = this.f100503p;
                f fVar2 = f.AUCTION;
                if (fVar == fVar2) {
                    return;
                }
                m95049a(fVar2);
                this.f100486I.set(false);
                long jM94990k = this.f100502o.getAuctionSettings().m94990k() - C14098ta.m98377a(this.f100500m);
                if (jM94990k > 0) {
                    new Timer().schedule(new c(), jM94990k);
                } else {
                    m95001D();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private void m95005L() {
        IronLog.INTERNAL.verbose(m95075i());
        m95008a(m95028j(), m95079m());
    }

    /* JADX INFO: renamed from: a */
    private Smash m95006a(C13467f5 c13467f5, String str) {
        NetworkSettings networkSettingsM97544a = this.f100502o.m97544a(c13467f5.m94605c());
        if (networkSettingsM97544a != null) {
            C13747c.m96225b().m96238b(networkSettingsM97544a, this.f100502o.getAdUnit(), m95077k());
            BaseAdAdapter<?, Listener> baseAdAdapterM95039a = m95039a(networkSettingsM97544a, this.f100502o.getAdUnit());
            if (baseAdAdapterM95039a != null) {
                Smash smash = (Smash) mo95037a(networkSettingsM97544a, baseAdAdapterM95039a, this.f100480C.mo95405a(this.f100502o.getAdUnit()), str, c13467f5);
                this.f100489b.put(c13467f5.m94605c(), C13770h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return smash;
            }
            IronLog.INTERNAL.error(m95062b("addSmashToWaterfall - could not load ad adapter for " + networkSettingsM97544a.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + c13467f5.m94605c() + " state = " + this.f100503p;
            IronLog.INTERNAL.error(m95062b(str2));
            this.f100506s.f104517k.m98580g(str2);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private HandlerThreadC14106ti m95007a(C13932q0 c13932q0) {
        if (c13932q0.getSharedManagersThread()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m95008a(List<C13467f5> list, String str) {
        IronLog.INTERNAL.verbose(m95062b("waterfall.size() = " + list.size()));
        this.f100489b.clear();
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C13467f5 c13467f5 = list.get(i3);
            AbstractC13653k7 abstractC13653k7M95006a = m95006a(c13467f5, str);
            if (abstractC13653k7M95006a != null) {
                copyOnWriteArrayList.add(abstractC13653k7M95006a);
                sb.append(m95041a(c13467f5, abstractC13653k7M95006a.m95659l()));
            }
            if (i3 != list.size() - 1) {
                sb.append(StringUtils.COMMA);
            }
        }
        this.f100488a.m97340a(this.f100502o.getLoadingData().m94770a(), (CopyOnWriteArrayList<Smash>) copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(m95062b("updateWaterfall() - next waterfall is " + ((Object) sb)));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m95014a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95062b("auction waterfallString = " + str));
        boolean z2 = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(m95062b("auction failed - no candidates"));
            this.f100506s.f104515i.m95616a(1005, "No candidates available for auctioning");
            mo95045a(C14089t1.m98319e(this.f100502o.getAdUnit()), "no available ad to load", false);
            return;
        }
        this.f100506s.f104515i.m95620b(str);
        if (this.f100490c == null) {
            ironLog.error(m95062b("mAuctionHandler is null"));
            return;
        }
        int iMo95405a = this.f100480C.mo95405a(this.f100502o.getAdUnit());
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(this.f100502o.getAdUnit());
        auctionRequestParams.m96421b(IronSourceUtils.isEncryptedResponse());
        auctionRequestParams.m96417a(map);
        auctionRequestParams.m96416a(list);
        auctionRequestParams.m96412a(this.f100491d);
        auctionRequestParams.m96409a(iMo95405a);
        auctionRequestParams.m96411a(this.f100509v);
        auctionRequestParams.m96427d(this.f100484G);
        C14116ts c14116ts = this.f100485H;
        if (c14116ts != null && c14116ts.m98458b()) {
            z2 = true;
        }
        auctionRequestParams.m96429e(z2);
        mo95046a(ContextProvider.getInstance().getApplicationContext(), auctionRequestParams, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m95015a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        if (list2.isEmpty()) {
            m95014a(map, list, sb.toString());
            return;
        }
        C14095t7 c14095t7 = new C14095t7();
        e eVar = new e(map, sb, list);
        this.f100506s.f104514h.m97536a();
        c14095t7.m98364a(list2, eVar, this.f100502o.getCollectBiddingDataTimeout(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    private void m95016a(JSONObject jSONObject) {
        this.f100508u.mo97598a(this.f100502o.getAdUnit(), jSONObject != null ? jSONObject.optBoolean(C13748d.f101432e, false) : false);
        m95021b(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public Map<String, Object> m95017b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap map = new HashMap();
        try {
            map.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            map.put("spId", networkSettings.getSubProviderId());
            map.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.f100502o.getAdUnit())));
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m95029p()));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e3);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m95020b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        StringBuilder sb2;
        String providerName;
        String string;
        StringBuilder sb3;
        String str;
        for (NetworkSettings networkSettings : this.f100502o.mo90681k()) {
            C14116ts c14116ts = this.f100485H;
            if (c14116ts == null || c14116ts.m98457a(networkSettings, this.f100502o.getAdUnit())) {
                if (!this.f100499l.mo95265b(new C13526gr(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f100502o.getAdUnit()))) && m95027d(networkSettings)) {
                    AdData adDataMo95040a = mo95040a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.f100502o.getAdUnit())) {
                        AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(networkSettings, this.f100502o.getAdUnit(), m95077k());
                        if (!(adapterBaseInterfaceM96238b instanceof InterfaceC14013s7)) {
                            if (adapterBaseInterfaceM96238b == null) {
                                sb2 = new StringBuilder();
                                sb2.append("prepareAuctionCandidates - could not load network adapter ");
                                providerName = networkSettings.getProviderName();
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append("network adapter ");
                                sb2.append(networkSettings.getProviderName());
                                providerName = " does not implementing BiddingDataInterface";
                            }
                            sb2.append(providerName);
                            string = sb2.toString();
                        } else if (this.f100502o.getCollectBiddingDataAsyncEnabled()) {
                            list2.add(new CallableC13939q7(networkSettings.getInstanceType(this.f100502o.getAdUnit()), networkSettings.getProviderInstanceName(), adDataMo95040a, (InterfaceC14013s7) adapterBaseInterfaceM96238b, this, networkSettings));
                        } else {
                            try {
                                Map<String, Object> mapMo96737a = ((InterfaceC14013s7) adapterBaseInterfaceM96238b).mo96737a(adDataMo95040a);
                                if (mapMo96737a != null) {
                                    map.put(networkSettings.getProviderInstanceName(), mapMo96737a);
                                    sb.append(networkSettings.getInstanceType(this.f100502o.getAdUnit()));
                                    sb.append(networkSettings.getProviderInstanceName());
                                    sb.append(StringUtils.COMMA);
                                } else {
                                    this.f100506s.f104517k.m98569a(m95017b(networkSettings, adapterBaseInterfaceM96238b), "Missing bidding data");
                                }
                            } catch (Exception e3) {
                                e = e3;
                                C13582i9.m95343d().m95345a(e);
                                sb3 = new StringBuilder();
                                str = "prepareAuctionCandidates - exception while calling networkAdapter.getBiddingData - ";
                                sb3.append(str);
                                sb3.append(e.getMessage());
                                string = sb3.toString();
                                IronLog.INTERNAL.error(string);
                                this.f100506s.f104517k.m98579f(string);
                            } catch (NoClassDefFoundError e4) {
                                e = e4;
                                C13582i9.m95343d().m95345a(e);
                                sb3 = new StringBuilder();
                                str = "prepareAuctionCandidates - error while calling networkAdapter.getBiddingData - ";
                                sb3.append(str);
                                sb3.append(e.getMessage());
                                string = sb3.toString();
                                IronLog.INTERNAL.error(string);
                                this.f100506s.f104517k.m98579f(string);
                            }
                        }
                        this.f100506s.f104517k.m98579f(string);
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb.append(networkSettings.getInstanceType(this.f100502o.getAdUnit()));
                        sb.append(networkSettings.getProviderInstanceName());
                        sb.append(StringUtils.COMMA);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m95021b(JSONObject jSONObject) {
        int i3;
        if (jSONObject == null) {
            this.f100502o.m97548b(false);
            IronLog.INTERNAL.verbose(m95062b("loading configuration from auction response is null, using the following: " + this.f100502o.m97563s()));
            return;
        }
        try {
            try {
                if (jSONObject.has(C13748d.f101450w) && (i3 = jSONObject.getInt(C13748d.f101450w)) > 0) {
                    this.f100502o.m97545a(i3);
                }
                if (jSONObject.has(C13748d.f101451x)) {
                    this.f100502o.m97546a(jSONObject.getBoolean(C13748d.f101451x));
                }
                this.f100502o.m97548b(jSONObject.optBoolean(C13748d.f101452y, false));
                IronLog.INTERNAL.verbose(m95062b(this.f100502o.m97563s()));
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f100502o.getAdUnit() + " Error: " + e3.getMessage());
                ironLog.verbose(m95062b(this.f100502o.m97563s()));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(m95062b(this.f100502o.m97563s()));
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m95022b(EnumC14126u1 enumC14126u1) {
        return !new ArrayList(Arrays.asList(EnumC14126u1.INIT_STARTED, EnumC14126u1.LOAD_AD, EnumC14126u1.AUCTION_REQUEST, EnumC14126u1.AUCTION_REQUEST_WATERFALL, EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, EnumC14126u1.COLLECT_TOKEN, EnumC14126u1.COLLECT_TOKENS_COMPLETED, EnumC14126u1.COLLECT_TOKENS_FAILED, EnumC14126u1.INSTANCE_COLLECT_TOKEN, EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT)).contains(enumC14126u1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m95023c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(m95062b(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
        AdData adDataMo95040a = mo95040a(networkSettings, this.f100502o.getUserId());
        AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(networkSettings, this.f100502o.getAdUnit(), m95077k());
        if (adapterBaseInterfaceM96238b != null) {
            try {
                adapterBaseInterfaceM96238b.init(adDataMo95040a, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                this.f100506s.f104517k.m98579f("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e3);
            }
        }
        IronLog.INTERNAL.verbose(m95062b(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
    }

    /* JADX INFO: renamed from: c */
    private boolean m95024c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.f100488a.m97343a(adapterBaseInterface, this.f100502o.getAdUnit(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f100502o.getAdUnit());
    }

    /* JADX INFO: renamed from: c */
    private boolean m95025c(EnumC14126u1 enumC14126u1) {
        return new ArrayList(Arrays.asList(EnumC14126u1.LOAD_AD_SUCCESS, EnumC14126u1.LOAD_AD_FAILED, EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, EnumC14126u1.AUCTION_SUCCESS, EnumC14126u1.AUCTION_FAILED, EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, EnumC14126u1.AD_FORMAT_CAPPED, EnumC14126u1.AD_OPENED, EnumC14126u1.SHOW_AD, EnumC14126u1.SHOW_AD_FAILED, EnumC14126u1.AD_CLICKED, EnumC14126u1.RELOAD_AD_FAILED_WITH_REASON, EnumC14126u1.RELOAD_AD_SUCCESS, EnumC14126u1.AD_LEFT_APPLICATION)).contains(enumC14126u1);
    }

    /* JADX INFO: renamed from: c */
    private boolean m95026c(boolean z2) {
        Boolean bool = this.f100513z;
        if (bool == null) {
            return false;
        }
        return (z2 && !bool.booleanValue() && mo94634u()) || (!z2 && this.f100513z.booleanValue());
    }

    /* JADX INFO: renamed from: d */
    private boolean m95027d(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(networkSettings, this.f100502o.getAdUnit(), m95077k());
        if (adapterBaseInterfaceM96238b instanceof AdapterSettingsInterface) {
            return this.f100488a.m97342a(this.f100502o.getLoadingData().m94770a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), mo95038a(networkSettings, adapterBaseInterfaceM96238b), adapterBaseInterfaceM96238b, this.f100502o.getAdUnit());
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    private List<C13467f5> m95028j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.f100502o.mo90681k()) {
            if (!networkSettings.isBidder(this.f100502o.getAdUnit()) && m95027d(networkSettings)) {
                C13526gr c13526gr = new C13526gr(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f100502o.getAdUnit()));
                if (!this.f100499l.mo95265b(c13526gr)) {
                    copyOnWriteArrayList.add(new C13467f5(c13526gr.mo94947c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: p */
    private int m95029p() {
        return 1;
    }

    /* JADX INFO: renamed from: r */
    private void m95030r() {
        IronLog.INTERNAL.verbose(m95075i());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f100502o.mo90681k()) {
            if (m95024c(networkSettings, C13747c.m96225b().m96238b(networkSettings, this.f100502o.getAdUnit(), m95077k()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.f100502o.getProvidersParallelInit(), this.f100502o.getWaitUntilAllProvidersFinishInit(), arrayList);
    }

    /* JADX INFO: renamed from: s */
    private void m95031s() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f100502o.mo90681k()) {
            arrayList.add(new C13526gr(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f100502o.getAdUnit())));
        }
        C13563hr c13563hr = new C13563hr();
        this.f100499l = c13563hr;
        c13563hr.mo95263a(arrayList);
    }

    /* JADX INFO: renamed from: A */
    public void m95032A() {
        if (mo95068c()) {
            mo95056a(new a());
        } else {
            m94999B();
        }
    }

    /* JADX INFO: renamed from: G */
    protected void mo95033G() {
        C13782n.m96508a().m96512a(this.f100502o.getAdUnit(), this.f100502o.getDelayLoadFailure());
    }

    /* JADX INFO: renamed from: H */
    protected boolean mo95034H() {
        return true;
    }

    /* JADX INFO: renamed from: I */
    protected boolean m95035I() {
        return true;
    }

    /* JADX INFO: renamed from: J */
    public void m95036J() {
        Iterator<NetworkSettings> it = this.f100502o.mo90681k().iterator();
        while (it.hasNext()) {
            C13747c.m96225b().m96238b(it.next(), this.f100502o.getAdUnit(), m95077k());
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract Smash mo95037a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i3, String str, C13467f5 c13467f5);

    /* JADX INFO: renamed from: a */
    protected LoadWhileShowSupportState mo95038a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    /* JADX INFO: renamed from: a */
    protected BaseAdAdapter<?, Listener> m95039a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        BaseAdAdapter<?, Listener> baseAdAdapter = (BaseAdAdapter<?, Listener>) C13747c.m96225b().m96233a(networkSettings, ad_unit, m95077k());
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    protected AdData mo95040a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(mo95063b(networkSettings), this.f100502o.getAdUnit(), str);
    }

    /* JADX INFO: renamed from: a */
    protected String m95041a(C13467f5 c13467f5, int i3) {
        return String.format("%s%s", Integer.valueOf(i3), c13467f5.m94605c());
    }

    @Override // com.json.InterfaceC14200w1
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(EnumC14126u1 enumC14126u1) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.f100494g;
        if (jSONObject != null && jSONObject.length() > 0) {
            map.put("genericParams", this.f100494g);
        }
        map.put("sessionDepth", Integer.valueOf(this.f100480C.mo95405a(this.f100502o.getAdUnit())));
        if (m95025c(enumC14126u1)) {
            map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f100492e));
            if (!TextUtils.isEmpty(this.f100493f)) {
                map.put(IronSourceConstants.AUCTION_FALLBACK, this.f100493f);
            }
        }
        if (m95022b(enumC14126u1) && !TextUtils.isEmpty(this.f100488a.m97346c())) {
            map.put("auctionId", this.f100488a.m97346c());
        }
        return map;
    }

    @Override // com.json.InterfaceC14256xk
    /* JADX INFO: renamed from: a */
    public void mo95042a() {
        IronLog.INTERNAL.verbose(m95075i());
        m95032A();
    }

    @Override // com.json.InterfaceC13925pu
    /* JADX INFO: renamed from: a */
    public void mo95043a(int i3) {
        this.f100506s.f104517k.m98593t("waterfalls hold too many with size = " + i3);
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95075i());
        if (!m95086y()) {
            String str3 = "unexpected auction fail - error = " + i3 + ", " + str + " state = " + this.f100503p;
            ironLog.error(m95062b(str3));
            this.f100506s.f104517k.m98581h(str3);
            return;
        }
        String str4 = "Auction failed | moving to fallback waterfall (error " + i3 + " - " + str + ")";
        ironLog.verbose(m95062b(str4));
        IronSourceUtils.sendAutomationLog(mo95078l() + ": " + str4);
        this.f100492e = i4;
        this.f100493f = str2;
        this.f100494g = new JSONObject();
        m95005L();
        this.f100506s.f104515i.m95617a(j3, i3, str);
        m95049a(f.LOADING);
        m95000C();
    }

    /* JADX INFO: renamed from: a */
    protected void mo95045a(int i3, String str, boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        m95049a(f.READY_TO_LOAD);
        ironLog.verbose(m95062b("errorCode = " + i3 + ", errorReason = " + str));
        if (this.f100502o.getLoadingData().m94775f()) {
            if (!z2) {
                this.f100506s.f104513g.m98249a(C14098ta.m98377a(this.f100501n), i3, str);
            }
            mo95052a(new IronSourceError(i3, str));
        } else {
            if (!z2) {
                this.f100506s.f104517k.m98571b(i3, str);
            }
            m95067b(false);
        }
        this.f100504q.m95295e();
    }

    /* JADX INFO: renamed from: a */
    protected void mo95046a(Context context, AuctionRequestParams auctionRequestParams, InterfaceC13687l4 interfaceC13687l4) {
        C13767e c13767e = this.f100490c;
        if (c13767e != null) {
            c13767e.m96382a(context, auctionRequestParams, interfaceC13687l4);
        } else {
            IronLog.INTERNAL.error(m95062b("mAuctionHandler is null"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95047a(Context context, boolean z2) {
        IronLog.INTERNAL.verbose(m95062b("track = " + z2));
        try {
            this.f100497j = z2;
            if (z2) {
                if (this.f100498k == null) {
                    this.f100498k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f100498k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f100498k != null) {
                context.getApplicationContext().unregisterReceiver(this.f100498k);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m95048a(AbstractC13420e2 abstractC13420e2) {
        this.f100507t = abstractC13420e2;
    }

    /* JADX INFO: renamed from: a */
    protected void m95049a(f fVar) {
        synchronized (this.f100511x) {
            IronLog.INTERNAL.verbose("set current state to = " + fVar);
            this.f100503p = fVar;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo95050a(AbstractC13653k7<?> abstractC13653k7, AdInfo adInfo) {
        this.f100507t.mo94363c(adInfo);
    }

    /* JADX INFO: renamed from: a */
    public void m95051a(IronSourceSegment ironSourceSegment) {
        this.f100509v = ironSourceSegment;
    }

    /* JADX INFO: renamed from: a */
    protected void mo95052a(IronSourceError ironSourceError) {
        C13782n.m96508a().m96513b(this.f100502o.getAdUnit(), ironSourceError);
    }

    @Override // com.json.InterfaceC13611j2
    /* JADX INFO: renamed from: a */
    public void mo95053a(IronSourceError ironSourceError, AbstractC13653k7<?> abstractC13653k7) {
        C14155uu<Smash> c14155uuM95002E;
        AbstractC13653k7<?> abstractC13653k7M98479c;
        synchronized (this.f100511x) {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose(m95062b(abstractC13653k7.m95658k() + " - error = " + ironSourceError));
                if (abstractC13653k7.m95655h().equals(this.f100488a.m97346c()) && this.f100503p != f.AUCTION) {
                    this.f100489b.put(abstractC13653k7.mo94947c(), C13770h.a.ISAuctionPerformanceFailedToLoad);
                    if (m95087z() || m95085x()) {
                        c14155uuM95002E = m95002E();
                        if (c14155uuM95002E.m98596c()) {
                            mo95045a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
                            return;
                        }
                    } else {
                        c14155uuM95002E = null;
                    }
                    if (c14155uuM95002E == null) {
                        return;
                    }
                    if (this.f100502o.getShowPriorityEnabled()) {
                        synchronized (this.f100511x) {
                            try {
                                if (c14155uuM95002E.m98595b() && m95084w() && (abstractC13653k7M98479c = new C14118tu(this.f100502o).m98479c(this.f100488a.m97344b())) != null) {
                                    m95076i(abstractC13653k7M98479c);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    Iterator<Smash> it = c14155uuM95002E.m98594a().iterator();
                    while (it.hasNext()) {
                        it.next().m95644E();
                    }
                    return;
                }
                ironLog.error(m95062b("onAdLoadFailed was invoked from " + abstractC13653k7.mo94947c() + " with state =" + this.f100503p + " auctionId: " + abstractC13653k7.m95655h() + " and the current id is " + this.f100488a.m97346c()));
                C14154ut c14154ut = this.f100506s.f104517k;
                StringBuilder sb = new StringBuilder();
                sb.append("onAdLoadFailed was invoked with state =");
                sb.append(this.f100503p);
                c14154ut.m98586m(sb.toString());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.json.InterfaceC13976r7
    /* JADX INFO: renamed from: a */
    public void mo95054a(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(networkSettings, this.f100502o.getAdUnit(), m95077k());
        if (adapterBaseInterfaceM96238b != null) {
            this.f100506s.f104514h.m97539a(m95017b(networkSettings, adapterBaseInterfaceM96238b));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95055a(C14116ts c14116ts) {
        this.f100485H = c14116ts;
        this.f100484G = c14116ts != null;
        this.f100513z = null;
    }

    @Override // com.json.InterfaceC13670ko
    /* JADX INFO: renamed from: a */
    public void mo95056a(Runnable runnable) {
        HandlerThreadC14106ti handlerThreadC14106ti = this.f100487J;
        if (handlerThreadC14106ti != null) {
            handlerThreadC14106ti.m98389a(runnable);
        }
    }

    @Override // com.json.InterfaceC13976r7
    /* JADX INFO: renamed from: a */
    public void mo95057a(String str) {
        this.f100506s.f104517k.m98579f(str);
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95075i());
        if (!m95086y()) {
            ironLog.error(m95062b("unexpected auction success for auctionId - " + str + " state = " + this.f100503p));
            C14154ut c14154ut = this.f100506s.f104517k;
            StringBuilder sb = new StringBuilder();
            sb.append("unexpected auction success, state = ");
            sb.append(this.f100503p);
            c14154ut.m98582i(sb.toString());
            return;
        }
        this.f100493f = "";
        this.f100492e = i3;
        this.f100495h = c13467f5;
        this.f100494g = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            this.f100506s.f104517k.m98563a(i4, str2);
        }
        m95016a(jSONObject2);
        if (this.f100508u.mo97597a(this.f100502o.getAdUnit())) {
            this.f100506s.f104515i.m95619a(str);
            mo95045a(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped", true);
            return;
        }
        String strM95008a = m95008a(list, str);
        this.f100506s.f104515i.m95618a(j3, this.f100502o.m97563s());
        this.f100506s.f104515i.m95621c(strM95008a);
        m95049a(f.LOADING);
        m95000C();
    }

    @Override // com.json.InterfaceC14184vm
    /* JADX INFO: renamed from: a */
    public void mo95059a(boolean z2) {
        if (!this.f100497j || this.f100502o.getLoadingData().m94775f()) {
            return;
        }
        IronLog.INTERNAL.verbose("network availability changed to - " + z2);
        if (m95026c(z2)) {
            m95060a(z2, false, (AbstractC13653k7<?>) null);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m95060a(boolean z2, boolean z3, AbstractC13653k7<?> abstractC13653k7) {
        synchronized (this.f100511x) {
            try {
                Boolean bool = this.f100513z;
                if (bool == null || bool.booleanValue() != z2) {
                    this.f100513z = Boolean.valueOf(z2);
                    long time = 0;
                    if (this.f100512y != 0) {
                        time = new Date().getTime() - this.f100512y;
                    }
                    this.f100512y = new Date().getTime();
                    this.f100506s.f104513g.m98253a(z2, time, z3);
                    AdInfo adInfoM95653f = abstractC13653k7 != null ? abstractC13653k7.m95653f() : this.f100478A;
                    this.f100478A = adInfoM95653f;
                    AbstractC13420e2 abstractC13420e2 = this.f100507t;
                    if (!z2) {
                        adInfoM95653f = null;
                    }
                    abstractC13420e2.mo94359a(z2, adInfoM95653f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m95061a(f fVar, f fVar2) {
        boolean z2;
        synchronized (this.f100511x) {
            try {
                if (this.f100503p == fVar) {
                    IronLog.INTERNAL.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                    this.f100503p = fVar2;
                    z2 = true;
                } else {
                    IronLog.INTERNAL.verbose("wrong state, current state = " + this.f100503p + ", expected state = " + fVar);
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    protected String m95062b(String str) {
        String str2 = this.f100502o.getAdUnit().name() + " state:" + this.f100503p;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX INFO: renamed from: b */
    protected abstract JSONObject mo95063b(NetworkSettings networkSettings);

    @Override // com.json.InterfaceC13857o
    /* JADX INFO: renamed from: b */
    public void mo95064b() {
        if (this.f100502o.getLoadingData().m94774e()) {
            m95049a(f.READY_TO_LOAD);
            m95067b(true);
            m95032A();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m95065b(C13467f5 c13467f5, String str) {
        if (c13467f5 == null) {
            IronLog.INTERNAL.error(m95062b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
            C14237x1 c14237x1 = this.f100506s;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f("reportImpressionDataToPublisher - no auctionResponseItem or listener");
                return;
            }
            return;
        }
        ImpressionData impressionDataM94602a = c13467f5.m94602a(str);
        if (impressionDataM94602a != null) {
            for (ImpressionDataListener impressionDataListener : new HashSet(this.f100479B.m95905a())) {
                IronLog.CALLBACK.info(m95062b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + impressionDataM94602a));
                impressionDataListener.onImpressionSuccess(impressionDataM94602a);
            }
        }
    }

    @Override // com.json.InterfaceC13611j2
    /* JADX INFO: renamed from: b */
    public void mo95066b(AbstractC13653k7<?> abstractC13653k7) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95062b(abstractC13653k7.m95658k()));
        this.f100506s.f104516j.m95438g(m95080n());
        this.f100488a.m97341a(abstractC13653k7);
        this.f100488a.m97345b(abstractC13653k7);
        this.f100499l.mo95262a(abstractC13653k7);
        if (this.f100499l.mo95265b(abstractC13653k7)) {
            ironLog.verbose(m95062b(abstractC13653k7.mo94947c() + " was session capped"));
            abstractC13653k7.m95646N();
            IronSourceUtils.sendAutomationLog(abstractC13653k7.mo94947c() + " was session capped");
        }
        this.f100483F.mo94714a(ContextProvider.getInstance().getApplicationContext(), m95080n(), this.f100502o.getAdUnit());
        if (this.f100482E.mo94715b(ContextProvider.getInstance().getApplicationContext(), this.f100496i, this.f100502o.getAdUnit())) {
            ironLog.verbose(m95062b("placement " + m95080n() + " is capped"));
            this.f100506s.f104516j.m95433b(m95080n(), null);
        }
        this.f100481D.mo95406b(this.f100502o.getAdUnit());
        if (this.f100502o.m97562r()) {
            C13467f5 c13467f5M95656i = abstractC13653k7.m95656i();
            this.f100490c.m96386a(c13467f5M95656i, abstractC13653k7.m95659l(), this.f100495h, m95080n());
            this.f100489b.put(abstractC13653k7.mo94947c(), C13770h.a.ISAuctionPerformanceShowedSuccessfully);
            if (mo95034H()) {
                m95065b(c13467f5M95656i, m95080n());
            }
        }
        mo95072g(abstractC13653k7);
        if (this.f100502o.getLoadingData().m94774e()) {
            m95067b(false);
        }
        this.f100504q.m95298h();
    }

    /* JADX INFO: renamed from: b */
    protected void m95067b(boolean z2) {
        m95060a(false, z2, (AbstractC13653k7<?>) null);
    }

    @Override // com.json.InterfaceC13670ko
    /* JADX INFO: renamed from: c */
    public boolean mo95068c() {
        HandlerThreadC14106ti handlerThreadC14106ti = this.f100487J;
        if (handlerThreadC14106ti == null || handlerThreadC14106ti == Thread.currentThread()) {
            return false;
        }
        return this.f100502o.getSharedManagersThread();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a2 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:11:0x0096, B:13:0x009c, B:19:0x00af, B:16:0x00a2, B:18:0x00a8), top: B:37:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a8 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:11:0x0096, B:13:0x009c, B:19:0x00af, B:16:0x00a2, B:18:0x00a8), top: B:37:0x0096 }] */
    @Override // com.json.InterfaceC13611j2
    /* JADX INFO: renamed from: e */
    public void mo95069e(AbstractC13653k7<?> abstractC13653k7) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95062b(abstractC13653k7.m95658k()));
        if (!abstractC13653k7.m95655h().equals(this.f100488a.m97346c())) {
            ironLog.error(m95062b("invoked from " + abstractC13653k7.mo94947c() + " with state = " + this.f100503p + " auctionId: " + abstractC13653k7.m95655h() + " and the current id is " + this.f100488a.m97346c()));
            C14154ut c14154ut = this.f100506s.f104517k;
            StringBuilder sb = new StringBuilder();
            sb.append("onAdLoadSuccess invoked with state = ");
            sb.append(this.f100503p);
            c14154ut.m98587n(sb.toString());
            return;
        }
        if (this.f100502o.getShowPriorityEnabled()) {
            List<Smash> listM97344b = this.f100488a.m97344b();
            C14118tu c14118tu = new C14118tu(this.f100502o);
            boolean zM98476a = c14118tu.m98476a(abstractC13653k7, listM97344b);
            synchronized (this.f100511x) {
                if (zM98476a) {
                    try {
                        if (m95084w()) {
                            m95076i(abstractC13653k7);
                        } else if (c14118tu.m98477a(listM97344b)) {
                            m95076i(c14118tu.m98479c(listM97344b));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (c14118tu.m98477a(listM97344b)) {
                    m95076i(c14118tu.m98479c(listM97344b));
                }
            }
        }
        this.f100489b.put(abstractC13653k7.mo94947c(), C13770h.a.ISAuctionPerformanceLoadedSuccessfully);
        if (m95061a(f.LOADING, f.READY_TO_SHOW)) {
            long jM98377a = C14098ta.m98377a(this.f100501n);
            if (mo94635v()) {
                this.f100506s.f104513g.m98247a(jM98377a);
            } else {
                this.f100506s.f104513g.m98250a(jM98377a, mo95082q());
            }
            if (this.f100502o.getLoadingData().m94774e()) {
                this.f100505r.m99040a(0L);
            }
            if (!this.f100502o.getShowPriorityEnabled()) {
                m95076i(abstractC13653k7);
            }
            mo95074h(abstractC13653k7);
        }
    }

    @Override // com.json.InterfaceC13611j2
    /* JADX INFO: renamed from: f */
    public void mo95070f(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13653k7.m95658k()));
        this.f100506s.f104516j.m95426a(m95080n());
        this.f100507t.mo94358a(this.f100496i, abstractC13653k7.m95653f());
    }

    /* JADX INFO: renamed from: g */
    protected abstract AbstractC13420e2 mo95071g();

    /* JADX INFO: renamed from: g */
    protected void mo95072g(AbstractC13653k7<?> abstractC13653k7) {
        this.f100507t.mo94364d(abstractC13653k7.m95653f());
    }

    /* JADX INFO: renamed from: h */
    protected C13575i2 mo95073h() {
        return new C13575i2(this.f100502o.getLoadingData(), this);
    }

    /* JADX INFO: renamed from: h */
    protected void mo95074h(AbstractC13653k7<?> abstractC13653k7) {
        if (this.f100502o.getLoadingData().m94775f()) {
            mo95050a(abstractC13653k7, abstractC13653k7.m95653f());
        } else {
            m95060a(true, false, abstractC13653k7);
        }
    }

    /* JADX INFO: renamed from: i */
    protected String m95075i() {
        return m95062b((String) null);
    }

    /* JADX INFO: renamed from: i */
    protected void m95076i(AbstractC13653k7<?> abstractC13653k7) {
        if (this.f100502o.m97562r() && this.f100486I.compareAndSet(false, true)) {
            C13467f5 c13467f5M95656i = abstractC13653k7.m95656i();
            this.f100490c.m96385a(c13467f5M95656i, abstractC13653k7.m95659l(), this.f100495h);
            ArrayList<String> arrayList = new ArrayList<>();
            ConcurrentHashMap<String, C13467f5> concurrentHashMap = new ConcurrentHashMap<>();
            for (Smash smash : this.f100488a.m97344b()) {
                arrayList.add(smash.mo94947c());
                concurrentHashMap.put(smash.mo94947c(), smash.m95656i());
            }
            this.f100490c.m96387a(arrayList, concurrentHashMap, abstractC13653k7.m95659l(), this.f100495h, c13467f5M95656i);
        }
    }

    /* JADX INFO: renamed from: k */
    public UUID m95077k() {
        return this.f100510w;
    }

    /* JADX INFO: renamed from: l */
    protected abstract String mo95078l();

    /* JADX INFO: renamed from: m */
    protected String m95079m() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: n */
    protected String m95080n() {
        Placement placement = this.f100496i;
        return placement == null ? "" : placement.getPlacementName();
    }

    /* JADX INFO: renamed from: o */
    abstract String mo95081o();

    /* JADX INFO: renamed from: q */
    protected boolean mo95082q() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    protected boolean mo95083t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    protected boolean mo94634u() {
        return false;
    }

    /* JADX INFO: renamed from: v */
    protected abstract boolean mo94635v();

    /* JADX INFO: renamed from: w */
    protected boolean m95084w() {
        boolean z2;
        synchronized (this.f100511x) {
            try {
                f fVar = this.f100503p;
                z2 = fVar == f.LOADING || fVar == f.READY_TO_SHOW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: x */
    protected boolean m95085x() {
        boolean z2;
        synchronized (this.f100511x) {
            z2 = this.f100503p == f.READY_TO_SHOW;
        }
        return z2;
    }

    /* JADX INFO: renamed from: y */
    protected boolean m95086y() {
        boolean z2;
        synchronized (this.f100511x) {
            z2 = this.f100503p == f.AUCTION;
        }
        return z2;
    }

    /* JADX INFO: renamed from: z */
    protected boolean m95087z() {
        boolean z2;
        synchronized (this.f100511x) {
            z2 = this.f100503p == f.LOADING;
        }
        return z2;
    }
}
