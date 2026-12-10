package com.json.mediationsdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.json.C13315b7;
import com.json.C13439el;
import com.json.C13467f5;
import com.json.C13582i9;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.C13732m5;
import com.json.C13850nt;
import com.json.C13915pk;
import com.json.C14095t7;
import com.json.C14098ta;
import com.json.C14132u7;
import com.json.CallableC13939q7;
import com.json.InterfaceC13687l4;
import com.json.InterfaceC13697le;
import com.json.InterfaceC13741me;
import com.json.InterfaceC13800mg;
import com.json.InterfaceC13808mo;
import com.json.InterfaceC13946qe;
import com.json.InterfaceC14169v7;
import com.json.environment.ContextProvider;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.lifecycle.C13703b;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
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

/* JADX INFO: renamed from: com.ironsource.mediationsdk.w */
/* JADX INFO: loaded from: classes14.dex */
public class C13795w extends AbstractC13780m implements InterfaceC13808mo, InterfaceC13687l4 {

    /* JADX INFO: renamed from: A */
    private ConcurrentHashMap<String, C13770h.a> f102059A;

    /* JADX INFO: renamed from: B */
    private long f102060B;

    /* JADX INFO: renamed from: C */
    private final Object f102061C;

    /* JADX INFO: renamed from: D */
    private C14098ta f102062D;

    /* JADX INFO: renamed from: E */
    private boolean f102063E;

    /* JADX INFO: renamed from: F */
    private final boolean f102064F;

    /* JADX INFO: renamed from: G */
    private final long f102065G;

    /* JADX INFO: renamed from: H */
    private final Runnable f102066H;

    /* JADX INFO: renamed from: e */
    private final InterfaceC13800mg f102067e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC13800mg.a f102068f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC13946qe f102069g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC13946qe.a f102070h;

    /* JADX INFO: renamed from: i */
    private C13774k f102071i;

    /* JADX INFO: renamed from: j */
    private i f102072j;

    /* JADX INFO: renamed from: k */
    private C13915pk f102073k;

    /* JADX INFO: renamed from: l */
    private IronSourceBannerLayout f102074l;

    /* JADX INFO: renamed from: m */
    private C13315b7 f102075m;

    /* JADX INFO: renamed from: n */
    private int f102076n;

    /* JADX INFO: renamed from: o */
    private C13796x f102077o;

    /* JADX INFO: renamed from: p */
    private int f102078p;

    /* JADX INFO: renamed from: q */
    private final ConcurrentHashMap<String, C13796x> f102079q;

    /* JADX INFO: renamed from: r */
    private CopyOnWriteArrayList<C13796x> f102080r;

    /* JADX INFO: renamed from: s */
    private String f102081s;

    /* JADX INFO: renamed from: t */
    private JSONObject f102082t;

    /* JADX INFO: renamed from: u */
    private String f102083u;

    /* JADX INFO: renamed from: v */
    private int f102084v;

    /* JADX INFO: renamed from: w */
    private C13767e f102085w;

    /* JADX INFO: renamed from: x */
    private C13467f5 f102086x;

    /* JADX INFO: renamed from: y */
    private C13770h f102087y;

    /* JADX INFO: renamed from: z */
    private ConcurrentHashMap<String, C13467f5> f102088z;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements C13775l.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13315b7 f102089a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceBannerLayout f102090b;

        a(C13315b7 c13315b7, IronSourceBannerLayout ironSourceBannerLayout) {
            this.f102089a = c13315b7;
            this.f102090b = ironSourceBannerLayout;
        }

        @Override // com.json.mediationsdk.C13775l.b
        /* JADX INFO: renamed from: a */
        public void mo96483a() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("placement = " + this.f102089a.getPlacementName());
            C13775l.m96479b(this.f102090b);
            C13795w.this.f102074l = this.f102090b;
            C13795w.this.f102075m = this.f102089a;
            InterfaceC13946qe interfaceC13946qe = C13795w.this.f102069g;
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            C13315b7 c13315b7 = this.f102089a;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (!interfaceC13946qe.mo94715b(applicationContext, c13315b7, ad_unit)) {
                C13795w.this.m96847b(false);
                return;
            }
            ironLog.verbose("placement is capped");
            C13782n.m96508a().m96513b(ad_unit, new IronSourceError(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED, "placement " + this.f102089a.getPlacementName() + " is capped"));
            C13795w.this.m96823a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED)}});
            C13795w.this.m96827a(i.READY_TO_LOAD);
        }

        @Override // com.json.mediationsdk.C13775l.b
        /* JADX INFO: renamed from: a */
        public void mo96484a(String str) {
            IronLog.API.error("can't load banner - errorMessage = " + str);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements C13775l.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceBannerLayout f102092a;

        b(IronSourceBannerLayout ironSourceBannerLayout) {
            this.f102092a = ironSourceBannerLayout;
        }

        @Override // com.json.mediationsdk.C13775l.b
        /* JADX INFO: renamed from: a */
        public void mo96483a() {
            IronLog.INTERNAL.verbose("destroying banner");
            C13795w.this.f102073k.m97479b();
            C13795w.this.m96824a(IronSourceConstants.BN_DESTROY, (Object[][]) null, C13795w.this.f102077o != null ? C13795w.this.f102077o.m96925n() : C13795w.this.f102078p);
            C13795w.this.m96857h();
            this.f102092a.m96172a();
            C13795w.this.f102074l = null;
            C13795w.this.f102075m = null;
            C13795w.this.m96827a(i.READY_TO_LOAD);
        }

        @Override // com.json.mediationsdk.C13775l.b
        /* JADX INFO: renamed from: a */
        public void mo96484a(String str) {
            IronLog.API.error("destroy banner failed - errorMessage = " + str);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C13795w.this.f102074l == null) {
                    IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                    C13795w.this.m96823a(IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL)}});
                } else {
                    if (C13795w.this.m96889o()) {
                        C13795w.this.m96875v();
                        return;
                    }
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    C13795w.this.m96823a(IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE)}});
                    C13795w.this.f102073k.m97478a(TimeUnit.SECONDS.toMillis(C13795w.this.f102071i.m96456f()));
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                C13795w.this.m96823a(IronSourceConstants.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, new Object[][]{new Object[]{"reason", th.getMessage()}});
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C13795w.this.m96876w();
            if (C13795w.this.m96878y()) {
                return;
            }
            C13795w.this.m96822a(IronSourceConstants.BN_AUCTION_REQUEST);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            C13795w.this.m96846b(map, arrayList, sb, arrayList2);
            if (C13795w.this.f102064F) {
                C13795w.this.m96839a(map, arrayList, sb, arrayList2);
            } else {
                C13795w.this.m96838a(map, arrayList, sb);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$e */
    /* JADX INFO: loaded from: classes7.dex */
    class e implements C14095t7.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f102096a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StringBuilder f102097b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f102098c;

        e(Map map, StringBuilder sb, List list) {
            this.f102096a = map;
            this.f102097b = sb;
            this.f102098c = list;
        }

        @Override // com.json.C14095t7.b
        /* JADX INFO: renamed from: a */
        public void mo95088a(@NotNull List<C14132u7> list, long j3, @NotNull List<String> list2) {
            C13795w.this.m96823a(IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
            for (C14132u7 c14132u7 : list) {
                if (c14132u7.m98502a() != null) {
                    this.f102096a.put(c14132u7.m98504c(), c14132u7.m98502a());
                    StringBuilder sb = this.f102097b;
                    sb.append(c14132u7.m98505d());
                    sb.append(c14132u7.m98504c());
                    sb.append(StringUtils.COMMA);
                    ((C13796x) C13795w.this.f102079q.get(c14132u7.m98504c())).m96904a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c14132u7.m98506e())}});
                } else {
                    ((C13796x) C13795w.this.f102079q.get(c14132u7.m98504c())).m96904a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c14132u7.m98506e())}, new Object[]{"reason", c14132u7.m98503b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                ((C13796x) C13795w.this.f102079q.get(it.next())).m96904a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
            }
            C13795w.this.m96838a((Map<String, Object>) this.f102096a, (List<String>) this.f102098c, this.f102097b);
        }

        @Override // com.json.C14095t7.b
        public void onFailure(String str) {
            C13795w.this.m96823a(IronSourceConstants.BN_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, str}});
            C13795w.this.m96838a((Map<String, Object>) this.f102096a, (List<String>) this.f102098c, this.f102097b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$f */
    /* JADX INFO: loaded from: classes4.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NetworkSettings f102100a;

        f(NetworkSettings networkSettings) {
            this.f102100a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13795w.this.m96826a(this.f102100a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$g */
    /* JADX INFO: loaded from: classes5.dex */
    class g implements InterfaceC14169v7 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13796x f102102a;

        g(C13796x c13796x) {
            this.f102102a = c13796x;
        }

        @Override // com.json.InterfaceC14169v7
        /* JADX INFO: renamed from: a */
        public void mo96890a() {
            this.f102102a.m96901D();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$h */
    /* JADX INFO: loaded from: classes3.dex */
    class h extends TimerTask {
        h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13795w.this.m96874u();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.w$i */
    /* JADX INFO: loaded from: classes8.dex */
    enum i {
        NONE,
        READY_TO_LOAD,
        STARTED_LOADING,
        FIRST_AUCTION,
        AUCTION,
        LOADING,
        RELOADING,
        LOADED
    }

    C13795w(InterfaceC13741me interfaceC13741me, InterfaceC13697le interfaceC13697le, List<NetworkSettings> list, C13774k c13774k, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f102072j = i.NONE;
        this.f102083u = "";
        this.f102061C = new Object();
        this.f102063E = false;
        c cVar = new c();
        this.f102066H = cVar;
        InterfaceC13800mg interfaceC13800mgMo94427k = interfaceC13741me.mo94427k();
        this.f102067e = interfaceC13800mgMo94427k;
        this.f102068f = interfaceC13697le.mo94421e();
        this.f102069g = interfaceC13741me.mo94440x();
        this.f102070h = interfaceC13697le.mo94429m();
        long time = new Date().getTime();
        m96823a(IronSourceConstants.BN_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_BN_MANAGER_NAME}});
        IronLog.INTERNAL.verbose("isAuctionEnabled = " + c13774k.m96461k());
        this.f102071i = c13774k;
        this.f102079q = new ConcurrentHashMap<>();
        this.f102080r = new CopyOnWriteArrayList<>();
        this.f102088z = new ConcurrentHashMap<>();
        this.f102059A = new ConcurrentHashMap<>();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.f102078p = interfaceC13800mgMo94427k.mo95405a(ad_unit);
        C13782n.m96508a().m96512a(ad_unit, this.f102071i.m96454d());
        if (this.f102071i.m96461k()) {
            this.f102085w = new C13767e(ad_unit, this.f102071i.m96452b(), this);
        }
        this.f102087y = new C13770h(list, this.f102071i.m96452b().m94982c());
        m96837a(list, c13774k);
        this.f102060B = new Date().getTime();
        m96827a(i.READY_TO_LOAD);
        this.f102064F = c13774k.m96457g();
        this.f102065G = c13774k.m96458h();
        this.f102073k = new C13915pk(cVar, C13703b.m95887d(), new C13850nt());
        m96823a(IronSourceConstants.BN_MANAGER_INIT_ENDED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}});
    }

    public C13795w(List<NetworkSettings> list, C13774k c13774k, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(C13439el.m94407N(), C13439el.m94402I(), list, c13774k, hashSet, ironSourceSegment);
    }

    /* JADX INFO: renamed from: a */
    private String m96821a(List<C13467f5> list) {
        IronLog.INTERNAL.verbose("waterfall.size() = " + list.size());
        this.f102080r.clear();
        this.f102088z.clear();
        this.f102059A.clear();
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C13467f5 c13467f5 = list.get(i3);
            m96825a(c13467f5);
            sb.append(m96842b(c13467f5));
            if (i3 != list.size() - 1) {
                sb.append(StringUtils.COMMA);
            }
        }
        IronLog.INTERNAL.verbose("updateWaterfall() - next waterfall is " + sb.toString());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96822a(int i3) {
        m96823a(i3, (Object[][]) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96823a(int i3, Object[][] objArr) {
        m96824a(i3, objArr, this.f102078p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96824a(int i3, Object[][] objArr, int i4) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        try {
            ISBannerSize iSBannerSizeM96862k = m96862k();
            if (iSBannerSizeM96862k != null) {
                m96840a(mediationAdditionalData, iSBannerSizeM96862k);
            }
            if (this.f102075m != null) {
                mediationAdditionalData.put("placement", m96865l());
            }
            mediationAdditionalData.put("sessionDepth", i4);
            if (!TextUtils.isEmpty(this.f102081s)) {
                mediationAdditionalData.put("auctionId", this.f102081s);
            }
            JSONObject jSONObject = this.f102082t;
            if (jSONObject != null && jSONObject.length() > 0) {
                mediationAdditionalData.put("genericParams", this.f102082t);
            }
            if (m96848b(i3)) {
                mediationAdditionalData.put(IronSourceConstants.AUCTION_TRIALS, this.f102084v);
                if (!TextUtils.isEmpty(this.f102083u)) {
                    mediationAdditionalData.put(IronSourceConstants.AUCTION_FALLBACK, this.f102083u);
                }
            }
            if (objArr != null) {
                for (Object[] objArr2 : objArr) {
                    mediationAdditionalData.put(objArr2[0].toString(), objArr2[1]);
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(Log.getStackTraceString(e3));
        }
        C13627ji.m95518i().mo94818a(new C13657kb(i3, mediationAdditionalData));
    }

    /* JADX INFO: renamed from: a */
    private void m96825a(C13467f5 c13467f5) {
        C13796x c13796x = this.f102079q.get(c13467f5.m94605c());
        if (c13796x == null) {
            IronLog.INTERNAL.error("could not find matching smash for auction response item - item = " + c13467f5.m94605c());
            return;
        }
        AbstractAdapter abstractAdapterM96231a = C13747c.m96225b().m96231a(c13796x.f102138b.m98609h());
        if (abstractAdapterM96231a != null) {
            C13796x c13796x2 = new C13796x(this.f102071i, this, c13796x.f102138b.m98609h(), abstractAdapterM96231a, this.f102078p, this.f102081s, this.f102082t, this.f102084v, this.f102083u, m96869p());
            c13796x2.m96915a(true);
            this.f102080r.add(c13796x2);
            this.f102088z.put(c13796x2.mo94947c(), c13467f5);
            this.f102059A.put(c13467f5.m94605c(), C13770h.a.ISAuctionPerformanceDidntAttemptToLoad);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96826a(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter abstractAdapterM96232a = C13747c.m96225b().m96232a(networkSettings, networkSettings.getBannerSettings(), false);
        if (abstractAdapterM96232a != null) {
            C13796x c13796x = new C13796x(this.f102071i, this, networkSettings, abstractAdapterM96232a, this.f102078p, m96869p());
            this.f102079q.put(c13796x.mo94947c(), c13796x);
        } else {
            ironLog.verbose(networkSettings.getProviderInstanceName() + " can't load adapter");
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96827a(i iVar) {
        IronLog.INTERNAL.verbose("from '" + this.f102072j + "' to '" + iVar + "'");
        synchronized (this.f102061C) {
            this.f102072j = iVar;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96836a(C13796x c13796x, C13467f5 c13467f5) {
        this.f102085w.m96386a(c13467f5, c13796x.m96920g(), this.f102086x, m96865l());
        m96497a(this.f102088z.get(c13796x.mo94947c()), m96865l());
    }

    /* JADX INFO: renamed from: a */
    private void m96837a(List<NetworkSettings> list, C13774k c13774k) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f(it.next()));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(c13774k.m96453c().m97082m(), c13774k.m96453c().m97084o(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96838a(Map<String, Object> map, List<String> list, StringBuilder sb) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auction waterfallString = " + ((Object) sb));
        if (map.size() != 0 || list.size() != 0) {
            m96823a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}});
            C13767e c13767e = this.f102085w;
            if (c13767e != null) {
                c13767e.m96384a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f102087y, this.f102078p, this.f101784c, m96860j());
                return;
            } else {
                ironLog.error("mAuctionHandler is null");
                return;
            }
        }
        m96823a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{"errorCode", 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}});
        if (m96841a(i.AUCTION, i.LOADED)) {
            this.f102073k.m97478a(TimeUnit.SECONDS.toMillis(this.f102071i.m96456f()));
            return;
        }
        C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
        m96823a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", 1005}});
        m96827a(i.READY_TO_LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96839a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        if (list2.isEmpty()) {
            m96838a(map, list, sb);
            return;
        }
        C14095t7 c14095t7 = new C14095t7();
        e eVar = new e(map, sb, list);
        m96822a(IronSourceConstants.BN_COLLECT_TOKENS);
        c14095t7.m98364a(list2, eVar, this.f102065G, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static void m96840a(JSONObject jSONObject, ISBannerSize iSBannerSize) {
        byte b3;
        try {
            String description = iSBannerSize.getDescription();
            switch (description.hashCode()) {
                case -387072689:
                    if (!description.equals(C13775l.f101744c)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 72205083:
                    if (!description.equals(C13775l.f101743b)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 79011241:
                    if (!description.equals(C13775l.f101746e)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 1951953708:
                    if (!description.equals(C13775l.f101742a)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 1999208305:
                    if (!description.equals(C13775l.f101747f)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                jSONObject.put(C13775l.f101749h, 1);
            } else if (b3 == 1) {
                jSONObject.put(C13775l.f101749h, 2);
            } else if (b3 == 2) {
                jSONObject.put(C13775l.f101749h, 3);
            } else if (b3 == 3) {
                jSONObject.put(C13775l.f101749h, 5);
            } else if (b3 == 4) {
                jSONObject.put(C13775l.f101749h, 6);
                jSONObject.put("custom_banner_size", iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight());
            }
            if (iSBannerSize.isAdaptive()) {
                boolean zHas = jSONObject.has(IronSourceConstants.EVENTS_EXT1);
                String str = C13775l.f101758q;
                if (zHas) {
                    str = jSONObject.optString(IronSourceConstants.EVENTS_EXT1) + " , " + C13775l.f101758q;
                }
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(Log.getStackTraceString(e3));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m96841a(i iVar, i iVar2) {
        boolean z2;
        synchronized (this.f102061C) {
            try {
                if (this.f102072j == iVar) {
                    IronLog.INTERNAL.verbose("set state from '" + this.f102072j + "' to '" + iVar2 + "'");
                    this.f102072j = iVar2;
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    private String m96842b(C13467f5 c13467f5) {
        C13796x c13796x = this.f102079q.get(c13467f5.m94605c());
        return ((c13796x == null ? !TextUtils.isEmpty(c13467f5.m94612j()) : c13796x.m96927p()) ? "2" : "1") + c13467f5.m94605c();
    }

    /* JADX INFO: renamed from: b */
    private void m96845b(C13796x c13796x, View view, FrameLayout.LayoutParams layoutParams) {
        if (this.f102074l != null) {
            c13796x.m96902E();
            C13775l.m96471a(this.f102074l, view, layoutParams, new g(c13796x));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m96846b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC13939q7> list2) {
        if (this.f102069g.mo94715b(ContextProvider.getInstance().getApplicationContext(), this.f102075m, IronSource.AD_UNIT.BANNER)) {
            return;
        }
        for (C13796x c13796x : this.f102079q.values()) {
            AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(c13796x.f102140d, IronSource.AD_UNIT.BANNER, null, this.f102074l);
            if (c13796x.m96927p()) {
                if (this.f102064F) {
                    list2.add(new CallableC13939q7(c13796x.m96920g(), c13796x.mo94947c(), adDataCreateAdDataForNetworkAdapter, c13796x, null, null));
                } else {
                    try {
                        Map<String, Object> mapMo96737a = c13796x.mo96737a(adDataCreateAdDataForNetworkAdapter);
                        if (mapMo96737a != null) {
                            try {
                                map.put(c13796x.mo94947c(), mapMo96737a);
                                sb.append(c13796x.m96920g() + c13796x.mo94947c() + StringUtils.COMMA);
                            } catch (Exception e3) {
                                e = e3;
                                C13582i9.m95343d().m95345a(e);
                                String str = "prepareAuctionCandidates - exception while calling smash.getBiddingData - " + e.getMessage();
                                IronLog.INTERNAL.error(str);
                                c13796x.m96904a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str}});
                            } catch (NoClassDefFoundError e4) {
                                e = e4;
                                C13582i9.m95343d().m95345a(e);
                                String str2 = "prepareAuctionCandidates - error while calling smash.getBiddingData - " + e.getMessage();
                                IronLog.INTERNAL.error(str2);
                                c13796x.m96904a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str2}});
                            }
                        } else {
                            c13796x.m96904a(IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING, new Object[][]{new Object[]{"reason", "Missing bidding data"}});
                        }
                    } catch (Exception e5) {
                        e = e5;
                    } catch (NoClassDefFoundError e6) {
                        e = e6;
                    }
                }
            } else if (!c13796x.m96927p()) {
                list.add(c13796x.mo94947c());
                sb.append(c13796x.m96920g() + c13796x.mo94947c() + StringUtils.COMMA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m96847b(boolean z2) {
        i iVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("current state = " + this.f102072j);
        if (this.f102071i.m96461k()) {
            iVar = z2 ? i.AUCTION : i.FIRST_AUCTION;
        } else {
            iVar = z2 ? i.RELOADING : i.LOADING;
        }
        if (!m96841a(i.STARTED_LOADING, iVar)) {
            ironLog.error("wrong state - " + this.f102072j);
            return;
        }
        this.f102062D = new C14098ta();
        this.f102081s = "";
        this.f102082t = null;
        this.f102076n = 0;
        this.f102078p = this.f102067e.mo95405a(IronSource.AD_UNIT.BANNER);
        m96822a(z2 ? IronSourceConstants.BN_RELOAD : 3001);
        if (this.f102071i.m96461k()) {
            m96874u();
        } else {
            m96877x();
            m96873t();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m96848b(int i3) {
        return i3 == 3201 || i3 == 3110 || i3 == 3111 || i3 == 3116 || i3 == 3119 || i3 == 3112 || i3 == 3115 || i3 == 3501 || i3 == 3502 || i3 == 3506;
    }

    /* JADX INFO: renamed from: f */
    private void m96852f(C13796x c13796x) {
        String strM94612j;
        IronSourceBannerLayout ironSourceBannerLayout = this.f102074l;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            return;
        }
        IronSourceBannerLayout ironSourceBannerLayoutM96173b = null;
        if (c13796x.m96927p()) {
            strM94612j = this.f102088z.get(c13796x.mo94947c()).m94612j();
            c13796x.m96917c(strM94612j);
        } else {
            strM94612j = null;
        }
        JSONObject jSONObjectM94603a = this.f102088z.get(c13796x.mo94947c()).m94603a();
        try {
            ironSourceBannerLayoutM96173b = this.f102074l.m96173b();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.verbose("Failed to make copy of banner layout: " + e3.getMessage());
        }
        c13796x.m96905a(ironSourceBannerLayoutM96173b, this.f102075m, strM94612j, jSONObjectM94603a);
    }

    /* JADX INFO: renamed from: g */
    private boolean m96854g() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f102074l;
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m96857h() {
        if (this.f102077o != null) {
            IronLog.INTERNAL.verbose("mActiveSmash = " + this.f102077o.m96919f());
            this.f102077o.m96907t();
            this.f102077o = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private List<C13467f5> m96858i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C13796x c13796x : this.f102079q.values()) {
            if (!c13796x.m96927p() && !this.f102069g.mo94715b(ContextProvider.getInstance().getApplicationContext(), this.f102075m, IronSource.AD_UNIT.BANNER)) {
                copyOnWriteArrayList.add(new C13467f5(c13796x.mo94947c()));
            }
        }
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: j */
    private ISBannerSize m96860j() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f102074l;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        if (this.f102074l.getSize().isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? ISBannerSize.f101349e : ISBannerSize.BANNER;
        }
        return this.f102074l.getSize();
    }

    /* JADX INFO: renamed from: k */
    private ISBannerSize m96862k() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f102074l;
        if (ironSourceBannerLayout != null) {
            return ironSourceBannerLayout.getSize();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private String m96865l() {
        C13315b7 c13315b7 = this.f102075m;
        return c13315b7 != null ? c13315b7.getPlacementName() : "";
    }

    /* JADX INFO: renamed from: m */
    private void m96867m() {
        String str = this.f102080r.isEmpty() ? "Empty waterfall" : "Mediation No fill";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("errorReason = " + str);
        m96888g((C13796x) null);
        i iVar = i.LOADING;
        i iVar2 = i.READY_TO_LOAD;
        if (m96841a(iVar, iVar2)) {
            m96823a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", 606}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102062D))}});
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
        } else if (m96841a(i.RELOADING, i.LOADED)) {
            m96823a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102062D))}});
            C13782n.m96508a().m96513b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
            this.f102073k.m97478a(TimeUnit.SECONDS.toMillis(this.f102071i.m96456f()));
        } else {
            m96827a(iVar2);
            ironLog.error("wrong state = " + this.f102072j);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m96868n() {
        String strM96865l = m96865l();
        InterfaceC13946qe.a aVar = this.f102070h;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        aVar.mo94714a(applicationContext, strM96865l, ad_unit);
        if (this.f102069g.mo94715b(ContextProvider.getInstance().getApplicationContext(), this.f102075m, ad_unit)) {
            m96822a(IronSourceConstants.BN_PLACEMENT_CAPPED);
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m96869p() {
        i iVar = this.f102072j;
        return iVar == i.RELOADING || iVar == i.AUCTION;
    }

    /* JADX INFO: renamed from: q */
    private boolean m96870q() {
        boolean z2;
        synchronized (this.f102061C) {
            z2 = this.f102072j == i.LOADED;
        }
        return z2;
    }

    /* JADX INFO: renamed from: r */
    private boolean m96871r() {
        boolean z2;
        synchronized (this.f102061C) {
            try {
                i iVar = this.f102072j;
                z2 = iVar == i.FIRST_AUCTION || iVar == i.AUCTION;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: s */
    private boolean m96872s() {
        boolean z2;
        synchronized (this.f102061C) {
            try {
                i iVar = this.f102072j;
                z2 = iVar == i.LOADING || iVar == i.RELOADING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: t */
    private void m96873t() {
        try {
            for (int i3 = this.f102076n; i3 < this.f102080r.size(); i3++) {
                C13796x c13796x = this.f102080r.get(i3);
                if (c13796x.m96921h()) {
                    IronLog.INTERNAL.verbose("loading smash - " + c13796x.m96919f());
                    this.f102076n = i3 + 1;
                    m96852f(c13796x);
                    return;
                }
            }
            m96867m();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m96823a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, "loadNextSmash"}, new Object[]{"reason", Log.getStackTraceString(e3)}});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m96874u() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m96875v() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("");
        if (m96841a(i.LOADED, i.STARTED_LOADING)) {
            m96847b(true);
            return;
        }
        ironLog.error("wrong state = " + this.f102072j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m96876w() {
        if (this.f102059A.isEmpty()) {
            return;
        }
        this.f102087y.m96403a(this.f102059A);
        this.f102059A.clear();
    }

    /* JADX INFO: renamed from: x */
    private void m96877x() {
        List<C13467f5> listM96858i = m96858i();
        this.f102081s = m96505e();
        m96821a(listM96858i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public boolean m96878y() {
        long jM96463a = C13775l.m96463a(this.f102060B, this.f102071i.m96459i());
        if (jM96463a <= 0) {
            return false;
        }
        IronLog.INTERNAL.verbose("waiting before auction - timeToWaitBeforeAuction = " + jM96463a);
        new Timer().schedule(new h(), jM96463a);
        return true;
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i3 + " - " + str + ")";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(str3);
        IronSourceUtils.sendAutomationLog("BN: " + str3);
        if (!m96871r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f102072j);
            return;
        }
        this.f102083u = str2;
        this.f102084v = i4;
        this.f102082t = null;
        m96877x();
        m96823a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}, new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{"reason", str}});
        m96827a(this.f102072j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
        m96873t();
    }

    /* JADX INFO: renamed from: a */
    public void m96879a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronLog.INTERNAL.verbose();
        C13775l.m96474a(ironSourceBannerLayout, new b(ironSourceBannerLayout));
    }

    /* JADX INFO: renamed from: a */
    public void m96880a(IronSourceBannerLayout ironSourceBannerLayout, C13315b7 c13315b7) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        m96498a(ad_unit);
        m96506f();
        if (!m96841a(i.READY_TO_LOAD, i.STARTED_LOADING)) {
            IronLog.API.error("can't load banner - loadBanner already called and still in progress");
        } else if (C13782n.m96508a().m96514b(ad_unit)) {
            ironLog.verbose("can't load banner - already has pending invocation");
        } else {
            C13775l.m96473a(ironSourceBannerLayout, c13315b7, new a(c13315b7, ironSourceBannerLayout));
        }
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: a */
    public void mo96881a(IronSourceError ironSourceError, C13796x c13796x, boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError);
        if (c13796x.m96910x() == this.f102081s) {
            if (m96872s()) {
                this.f102059A.put(c13796x.mo94947c(), C13770h.a.ISAuctionPerformanceFailedToLoad);
                m96873t();
                return;
            } else {
                ironLog.warning("wrong state - mCurrentState = " + this.f102072j);
                return;
            }
        }
        ironLog.error("invoked with auctionId: " + c13796x.m96910x() + " and the current id is " + this.f102081s);
        c13796x.m96904a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 3}, new Object[]{"reason", "Wrong auction " + c13796x.m96910x() + " State - " + this.f102072j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c13796x.mo94947c()}});
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: a */
    public void mo96882a(C13796x c13796x) {
        C13467f5 c13467f5;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(c13796x.m96919f());
        if (m96870q()) {
            if (this.f102071i.m96461k() && this.f102071i.m96452b().m94995p() && (c13467f5 = this.f102088z.get(c13796x.mo94947c())) != null) {
                m96836a(c13796x, c13467f5);
            }
            m96822a(IronSourceConstants.BN_CALLBACK_SHOW);
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f102072j);
        m96823a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 1}, new Object[]{"reason", "Wrong State - " + this.f102072j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c13796x.mo94947c()}});
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: a */
    public void mo96883a(C13796x c13796x, View view, FrameLayout.LayoutParams layoutParams) {
        Object[][] objArr;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + c13796x.m96919f());
        if (c13796x.m96910x() != this.f102081s) {
            ironLog.error("invoked with auctionId: " + c13796x.m96910x() + " and the current id is " + this.f102081s);
            c13796x.m96904a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 2}, new Object[]{"reason", "Wrong auction id " + c13796x.m96910x() + " State - " + this.f102072j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c13796x.mo94947c()}});
            return;
        }
        if (!m96872s()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f102072j);
            return;
        }
        C13796x c13796x2 = this.f102077o;
        if (c13796x2 != null) {
            c13796x2.mo96906q();
        }
        m96888g(c13796x);
        this.f102077o = c13796x;
        m96845b(c13796x, view, layoutParams);
        this.f102059A.put(c13796x.mo94947c(), C13770h.a.ISAuctionPerformanceShowedSuccessfully);
        if (this.f102071i.m96461k()) {
            C13467f5 c13467f5 = this.f102088z.get(c13796x.mo94947c());
            if (c13467f5 != null) {
                m96500a(c13467f5.m94602a(m96865l()));
                this.f102085w.m96385a(c13467f5, c13796x.m96920g(), this.f102086x);
                this.f102085w.m96388a(this.f102080r, this.f102088z, c13796x.m96920g(), this.f102086x, c13467f5);
                if (!this.f102071i.m96452b().m94995p()) {
                    m96836a(c13796x, c13467f5);
                }
            } else {
                String strMo94947c = c13796x.mo94947c();
                ironLog.error("onLoadSuccess winner instance " + strMo94947c + " missing from waterfall. auctionId = " + this.f102081s);
                m96823a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{"errorCode", 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, strMo94947c}});
            }
        }
        if (this.f102072j == i.LOADING) {
            if (m96854g()) {
                C13732m5.m96006a().m96035d(this.f101785d);
                objArr = new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102062D))}};
            } else {
                objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102062D))}};
            }
            m96823a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, objArr);
        } else {
            if (m96854g()) {
                C13732m5.m96006a().m96035d(this.f101785d);
            }
            IronSourceUtils.sendAutomationLog("bannerReloadSucceeded");
            m96823a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102062D))}});
        }
        m96868n();
        this.f102068f.mo95406b(IronSource.AD_UNIT.BANNER);
        m96827a(i.LOADED);
        this.f102073k.m97478a(TimeUnit.SECONDS.toMillis(this.f102071i.m96456f()));
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auctionId = " + str);
        if (!m96871r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f102072j);
            return;
        }
        this.f102083u = "";
        this.f102081s = str;
        this.f102084v = i3;
        this.f102086x = c13467f5;
        this.f102082t = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            m96823a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i4)}, new Object[]{"reason", str2}});
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        m96502a(jSONObject2, ad_unit);
        if (!this.f101783b.mo97597a(ad_unit)) {
            m96823a(IronSourceConstants.BN_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
            m96827a(this.f102072j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
            m96823a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m96821a(list)}});
            m96873t();
            return;
        }
        m96823a(IronSourceConstants.BN_AD_UNIT_CAPPED, new Object[][]{new Object[]{"auctionId", str}});
        i iVar = this.f102072j;
        m96827a(i.READY_TO_LOAD);
        if (iVar == i.FIRST_AUCTION) {
            C13782n.m96508a().m96513b(ad_unit, new IronSourceError(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped"));
        }
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: b */
    public void mo96884b(C13796x c13796x) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c13796x.m96919f());
        if (m96854g()) {
            C13732m5.m96006a().m96032b(this.f101785d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m96824a(IronSourceConstants.BN_CALLBACK_CLICK, objArr, c13796x.m96925n());
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: c */
    public void mo96885c(C13796x c13796x) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c13796x.m96919f());
        if (m96854g()) {
            C13732m5.m96006a().m96034c(this.f101785d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m96824a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, objArr, c13796x.m96925n());
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: d */
    public void mo96886d(C13796x c13796x) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c13796x.m96919f());
        if (m96854g()) {
            C13732m5.m96006a().m96037f(this.f101785d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m96824a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, objArr, c13796x.m96925n());
    }

    @Override // com.json.InterfaceC13808mo
    /* JADX INFO: renamed from: e */
    public void mo96887e(C13796x c13796x) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c13796x.m96919f());
        if (m96854g()) {
            C13732m5.m96006a().m96036e(this.f101785d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m96824a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, objArr, c13796x.m96925n());
    }

    /* JADX INFO: renamed from: g */
    public void m96888g(C13796x c13796x) {
        for (C13796x c13796x2 : this.f102080r) {
            if (!c13796x2.equals(c13796x)) {
                c13796x2.mo96906q();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m96889o() {
        IronLog ironLog;
        String str;
        if (!this.f102074l.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else {
            if (this.f102074l.hasWindowFocus()) {
                boolean globalVisibleRect = this.f102074l.getGlobalVisibleRect(new Rect());
                IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
                return globalVisibleRect;
            }
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        }
        ironLog.verbose(str);
        return false;
    }
}
