package com.json;

import android.text.TextUtils;
import com.json.InterfaceC13611j2;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.k7 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC13653k7<Listener extends InterfaceC13611j2> implements NetworkInitializationListener, C13527gs.a, InterfaceC14200w1, AdapterAdListener, InterfaceC13699lg.b {

    /* JADX INFO: renamed from: a */
    protected C13574i1 f100904a;

    /* JADX INFO: renamed from: b */
    protected Listener f100905b;

    /* JADX INFO: renamed from: c */
    protected BaseAdAdapter<?, AdapterAdListener> f100906c;

    /* JADX INFO: renamed from: d */
    protected C14237x1 f100907d;

    /* JADX INFO: renamed from: e */
    protected h f100908e;

    /* JADX INFO: renamed from: g */
    protected Placement f100910g;

    /* JADX INFO: renamed from: h */
    protected C14164v2 f100911h;

    /* JADX INFO: renamed from: i */
    protected JSONObject f100912i;

    /* JADX INFO: renamed from: j */
    protected String f100913j;

    /* JADX INFO: renamed from: k */
    protected AdData f100914k;

    /* JADX INFO: renamed from: l */
    protected Long f100915l;

    /* JADX INFO: renamed from: m */
    protected C14098ta f100916m;

    /* JADX INFO: renamed from: o */
    private final C13467f5 f100918o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC13670ko f100919p;

    /* JADX INFO: renamed from: f */
    private AtomicBoolean f100909f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n */
    private C13527gs f100917n = new C13527gs(TimeUnit.SECONDS.toMillis(m95641s()));

    /* JADX INFO: renamed from: q */
    protected final Object f100920q = new Object();

    /* JADX INFO: renamed from: com.ironsource.k7$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends AbstractRunnableC14298yp {
        a() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95628L();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$b */
    /* JADX INFO: loaded from: classes8.dex */
    class b extends AbstractRunnableC14298yp {
        b() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95627K();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$c */
    /* JADX INFO: loaded from: classes.dex */
    class c extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f100923a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f100924b;

        c(int i3, String str) {
            this.f100923a = i3;
            this.f100924b = str;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95629a(this.f100923a, this.f100924b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$d */
    /* JADX INFO: loaded from: classes5.dex */
    class d extends AbstractRunnableC14298yp {
        d() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95625I();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$e */
    /* JADX INFO: loaded from: classes8.dex */
    class e extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdapterErrorType f100927a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f100928b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f100929c;

        e(AdapterErrorType adapterErrorType, int i3, String str) {
            this.f100927a = adapterErrorType;
            this.f100928b = i3;
            this.f100929c = str;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95633a(this.f100927a, this.f100928b, this.f100929c);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$f */
    /* JADX INFO: loaded from: classes.dex */
    class f extends AbstractRunnableC14298yp {
        f() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95626J();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$g */
    /* JADX INFO: loaded from: classes3.dex */
    class g extends AbstractRunnableC14298yp {
        g() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13653k7.this.m95624H();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.k7$h */
    /* JADX INFO: loaded from: classes5.dex */
    protected enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC13653k7(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, ?> baseAdAdapter, C14164v2 c14164v2, C13467f5 c13467f5, Listener listener) {
        this.f100904a = c13574i1;
        this.f100905b = listener;
        this.f100907d = new C14237x1(c13574i1.m95278a(), C14237x1.b.PROVIDER, this);
        this.f100911h = c14164v2;
        this.f100912i = c14164v2.m98604c();
        this.f100906c = baseAdAdapter;
        this.f100918o = c13467f5;
        this.f100919p = interfaceC13670ko;
        m95648a(h.NONE);
    }

    /* JADX INFO: renamed from: D */
    private boolean m95622D() {
        return this.f100908e == h.INIT_IN_PROGRESS;
    }

    /* JADX INFO: renamed from: F */
    private void m95623F() {
        IronLog.INTERNAL.verbose(m95651d());
        m95648a(h.LOADING);
        m95649a(false);
        try {
            this.f100917n.m94948a((C13527gs.a) this);
            mo94195G();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.f100908e;
            IronLog.INTERNAL.error(m95647a(str));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m95624H() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95426a(m95657j());
        }
        this.f100905b.mo95070f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m95625I() {
        boolean zMo94196O = false;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95651d());
        C13527gs c13527gs = this.f100917n;
        if (c13527gs != null) {
            c13527gs.m94949e();
        }
        synchronized (this.f100920q) {
            try {
                h hVar = this.f100908e;
                if (hVar == h.LOADING) {
                    long jM98377a = C14098ta.m98377a(this.f100916m);
                    ironLog.verbose(m95647a("Load duration = " + jM98377a));
                    if (this.f100907d != null) {
                        if (mo94203v()) {
                            this.f100907d.f104513g.m98247a(jM98377a);
                        } else {
                            this.f100907d.f104513g.m98250a(jM98377a, false);
                        }
                    }
                    m95648a(h.LOADED);
                    zMo94196O = mo94196O();
                } else if (hVar != h.FAILED) {
                    ironLog.error(m95647a(String.format("unexpected load success for %s, state - %s", m95658k(), this.f100908e)));
                    String str = String.format("unexpected load success, state - %s", this.f100908e);
                    if (this.f100907d != null) {
                        if (mo94203v()) {
                            this.f100907d.f104517k.m98590q(str);
                        } else {
                            this.f100907d.f104517k.m98587n(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zMo94196O) {
            this.f100905b.mo95069e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m95626J() {
        IronLog.INTERNAL.verbose(m95651d());
        m95648a(h.SHOWING);
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95438g(m95657j());
        }
        this.f100905b.mo95066b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m95627K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95651d());
        if (m95622D()) {
            C13527gs c13527gs = this.f100917n;
            if (c13527gs != null) {
                c13527gs.m94949e();
            }
            m95648a(h.READY_TO_LOAD);
            m95623F();
            return;
        }
        if (this.f100908e == h.FAILED) {
            return;
        }
        ironLog.error(m95647a(String.format("unexpected init success for %s, state - %s", m95658k(), this.f100908e)));
        if (this.f100907d != null) {
            this.f100907d.f104517k.m98585l(String.format("unexpected init success, state - %s", this.f100908e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m95628L() {
        long jM98377a = C14098ta.m98377a(this.f100916m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95647a("Load duration = " + jM98377a + ", state = " + this.f100908e + ", isBidder = " + m95667w()));
        synchronized (this.f100920q) {
            try {
                if (!m95670z()) {
                    ironLog.error(m95647a(String.format("unexpected timeout for %s, state - %s, error - %s", m95658k(), this.f100908e, Integer.valueOf(IronSourceError.ERROR_LOAD_FAILED_TIMEOUT))));
                    if (this.f100907d != null) {
                        this.f100907d.f104517k.m98592s(String.format("unexpected timeout, state - %s, error - %s", this.f100908e, Integer.valueOf(IronSourceError.ERROR_LOAD_FAILED_TIMEOUT)));
                    }
                } else {
                    m95648a(h.FAILED);
                    C14237x1 c14237x1 = this.f100907d;
                    if (c14237x1 != null) {
                        c14237x1.f104513g.m98248a(jM98377a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT);
                        this.f100907d.f104513g.m98249a(jM98377a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out");
                    }
                    this.f100905b.mo95053a(ErrorBuilder.buildLoadFailedError("time out"), this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m95629a(int i3, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95647a("error = " + i3 + ", " + str));
        if (m95622D()) {
            C13527gs c13527gs = this.f100917n;
            if (c13527gs != null) {
                c13527gs.m94949e();
            }
            m95648a(h.FAILED);
            m95634a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i3, str, C14098ta.m98377a(this.f100916m));
            this.f100905b.mo95053a(new IronSourceError(i3, str), this);
            return;
        }
        if (this.f100908e == h.FAILED) {
            return;
        }
        ironLog.error(m95647a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", m95658k(), this.f100908e, Integer.valueOf(i3), str)));
        if (this.f100907d != null) {
            this.f100907d.f104517k.m98584k(String.format("unexpected init failed, state - %s, error - %s, %s", this.f100908e, Integer.valueOf(i3), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m95633a(@NotNull AdapterErrorType adapterErrorType, int i3, String str) {
        long jM98377a = C14098ta.m98377a(this.f100916m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95647a("Load duration = " + jM98377a + ", error = " + i3 + ", " + str));
        C13527gs c13527gs = this.f100917n;
        if (c13527gs != null) {
            c13527gs.m94949e();
        }
        synchronized (this.f100920q) {
            h hVar = this.f100908e;
            if (hVar == h.LOADING) {
                m95634a(adapterErrorType, i3, str, jM98377a);
                m95648a(h.FAILED);
                this.f100905b.mo95053a(new IronSourceError(i3, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                m95634a(adapterErrorType, i3, str, jM98377a);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f100915l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(m95647a(String.format("ad expired for %s, state = %s", this.f100911h.m98607f(), this.f100908e)));
                C14237x1 c14237x1 = this.f100907d;
                if (c14237x1 != null) {
                    c14237x1.f104517k.m98567a(String.format("ad expired, state = %s", this.f100908e));
                }
                return;
            }
            ironLog.error(m95647a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", m95658k(), this.f100908e, Integer.valueOf(i3), str)));
            String str2 = String.format("unexpected load failed, state - %s, error - %s, %s", this.f100908e, Integer.valueOf(i3), str);
            if (this.f100907d != null) {
                if (mo94203v()) {
                    this.f100907d.f104517k.m98589p(str2);
                } else if (this.f100904a.m95278a() != IronSource.AD_UNIT.REWARDED_VIDEO || this.f100908e != h.SHOWING) {
                    this.f100907d.f104517k.m98586m(str2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m95634a(AdapterErrorType adapterErrorType, int i3, String str, long j3) {
        if (this.f100907d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (mo94203v()) {
                    this.f100907d.f104513g.m98257c(j3, i3);
                    return;
                } else {
                    this.f100907d.f104513g.m98255b(j3, i3);
                    return;
                }
            }
            if (TextUtils.isEmpty(str)) {
                this.f100907d.f104513g.m98248a(j3, i3);
            } else if (mo94203v()) {
                this.f100907d.f104513g.m98256b(j3, i3, str);
            } else {
                this.f100907d.f104513g.m98249a(j3, i3, str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m95636b(EnumC14126u1 enumC14126u1) {
        return new ArrayList(Arrays.asList(EnumC14126u1.LOAD_AD, EnumC14126u1.LOAD_AD_SUCCESS, EnumC14126u1.LOAD_AD_FAILED, EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, EnumC14126u1.LOAD_AD_NO_FILL, EnumC14126u1.RELOAD_AD, EnumC14126u1.RELOAD_AD_SUCCESS, EnumC14126u1.RELOAD_AD_FAILED_WITH_REASON, EnumC14126u1.RELOAD_AD_NO_FILL, EnumC14126u1.DESTROY_AD, EnumC14126u1.AD_PRESENT_SCREEN, EnumC14126u1.AD_DISMISS_SCREEN, EnumC14126u1.AD_LEFT_APPLICATION, EnumC14126u1.AD_OPENED, EnumC14126u1.AD_CLOSED, EnumC14126u1.SHOW_AD, EnumC14126u1.SHOW_AD_FAILED, EnumC14126u1.AD_CLICKED, EnumC14126u1.AD_REWARDED)).contains(enumC14126u1);
    }

    /* JADX INFO: renamed from: o */
    private int m95640o() {
        return 1;
    }

    /* JADX INFO: renamed from: s */
    private int m95641s() {
        C13467f5 c13467f5 = this.f100918o;
        if (c13467f5 == null) {
            return this.f100904a.m95283f();
        }
        Integer numM94607e = c13467f5.m94607e();
        int iM95283f = (numM94607e == null || numM94607e.intValue() <= 0) ? this.f100904a.m95283f() : numM94607e.intValue();
        IronLog.INTERNAL.verbose(m95647a("Load timeout for " + this.f100918o.m94605c() + " - " + iM95283f + " seconds"));
        return iM95283f;
    }

    /* JADX INFO: renamed from: A */
    public AtomicBoolean m95642A() {
        return this.f100909f;
    }

    /* JADX INFO: renamed from: B */
    public boolean mo94796B() {
        return m95669y();
    }

    /* JADX INFO: renamed from: C */
    public boolean m95643C() {
        return this.f100908e == h.SHOWING;
    }

    /* JADX INFO: renamed from: E */
    public void m95644E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95651d());
        C13467f5 c13467f5M95656i = m95656i();
        String strM94612j = c13467f5M95656i.m94612j();
        Map<String, Object> mapM95197a = C13555hj.m95197a(c13467f5M95656i.m94603a());
        mapM95197a.put("adUnit", this.f100904a.m95278a());
        m95650b(strM94612j);
        try {
            boolean z2 = false;
            if (mo94203v()) {
                this.f100907d.f104513g.m98245a();
            } else {
                this.f100907d.f104513g.m98252a(false);
            }
            this.f100915l = null;
            this.f100916m = new C14098ta();
            this.f100914k = mo94200a(strM94612j, mapM95197a);
            synchronized (this.f100920q) {
                if (this.f100908e != h.NONE) {
                    z2 = true;
                } else {
                    m95648a(h.INIT_IN_PROGRESS);
                }
            }
            if (z2) {
                String str = "loadAd - incorrect state while loading, state = " + this.f100908e;
                ironLog.error(m95647a(str));
                this.f100907d.f104517k.m98579f(str);
                onInitFailed(C14089t1.m98317c(this.f100904a.m95278a()), str);
                return;
            }
            this.f100917n.m94948a((C13527gs.a) this);
            AdapterBaseInterface networkAdapter = this.f100906c.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.f100914k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + m95658k();
            ironLog.error(m95647a(str2));
            onInitFailed(C14089t1.m98317c(this.f100904a.m95278a()), str2);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m95647a(str3));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f(str3);
            }
            onInitFailed(C14089t1.m98317c(this.f100904a.m95278a()), str3);
        }
    }

    /* JADX INFO: renamed from: G */
    protected void mo94195G() {
        Object obj = this.f100906c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.f100914k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(m95647a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[Catch: all -> 0x000c, TryCatch #1 {, blocks: (B:3:0x0001, B:6:0x0006, B:14:0x0055, B:16:0x0059, B:17:0x005e, B:19:0x0062, B:20:0x0067, B:11:0x000f, B:13:0x0050), top: B:26:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[Catch: all -> 0x000c, TryCatch #1 {, blocks: (B:3:0x0001, B:6:0x0006, B:14:0x0055, B:16:0x0059, B:17:0x005e, B:19:0x0062, B:20:0x0067, B:11:0x000f, B:13:0x0050), top: B:26:0x0001, inners: #0 }] */
    /* JADX INFO: renamed from: M */
    public void m95645M() {
        C14237x1 c14237x1;
        C13527gs c13527gs;
        synchronized (this) {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f100906c;
            if (baseAdAdapter != null) {
                try {
                    baseAdAdapter.releaseMemory();
                    this.f100906c = null;
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    String str = "Exception while calling adapter.releaseMemory() from " + this.f100911h.m98607f() + " - " + e3.getMessage() + " - state = " + this.f100908e;
                    IronLog.INTERNAL.error(m95647a(str));
                    C14237x1 c14237x2 = this.f100907d;
                    if (c14237x2 != null) {
                        c14237x2.f104517k.m98579f(str);
                    }
                }
                c14237x1 = this.f100907d;
                if (c14237x1 != null) {
                    c14237x1.m98888f();
                    this.f100907d = null;
                }
                c13527gs = this.f100917n;
                if (c13527gs != null) {
                    c13527gs.m94508d();
                    this.f100917n = null;
                }
            } else {
                c14237x1 = this.f100907d;
                if (c14237x1 != null) {
                    c14237x1.m98888f();
                    this.f100907d = null;
                }
                c13527gs = this.f100917n;
                if (c13527gs != null) {
                    c13527gs.m94508d();
                    this.f100917n = null;
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: N */
    public void m95646N() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95424a();
        }
    }

    /* JADX INFO: renamed from: O */
    protected boolean mo94196O() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected AdData mo94200a(String str, Map<String, Object> map) {
        return new AdData(str, m95663q(), mo94202a(map));
    }

    /* JADX INFO: renamed from: a */
    protected String m95647a(String str) {
        String str2 = this.f100904a.m95278a().name() + " - " + m95658k() + " - state = " + this.f100908e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(EnumC14126u1 enumC14126u1) {
        HashMap map = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f100906c;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f100906c;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(m95647a("could not get adapter version for event data" + m95658k()));
        }
        map.put("spId", this.f100911h.m98610i());
        map.put(IronSourceConstants.EVENTS_PROVIDER, this.f100911h.m98602a());
        map.put("instanceType", Integer.valueOf(m95659l()));
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m95640o()));
        if (!TextUtils.isEmpty(this.f100913j)) {
            map.put("dynamicDemandSource", this.f100913j);
        }
        map.put("sessionDepth", m95664r());
        if (this.f100904a.m95282e() != null && this.f100904a.m95282e().length() > 0) {
            map.put("genericParams", this.f100904a.m95282e());
        }
        if (!TextUtils.isEmpty(this.f100904a.m95280c())) {
            map.put("auctionId", this.f100904a.m95280c());
        }
        if (m95636b(enumC14126u1)) {
            map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f100904a.m95281d()));
            if (!TextUtils.isEmpty(this.f100904a.m95279b())) {
                map.put(IronSourceConstants.AUCTION_FALLBACK, this.f100904a.m95279b());
            }
        }
        if (!TextUtils.isEmpty(this.f100904a.m95284g().getCustomNetwork())) {
            map.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f100904a.m95284g().getCustomNetwork());
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    protected Map<String, Object> mo94202a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f100904a.m95286i());
        return map;
    }

    @Override // com.json.C13527gs.a
    /* JADX INFO: renamed from: a */
    public void mo94950a() {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new a());
        } else {
            m95628L();
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m95648a(h hVar) {
        IronLog.INTERNAL.verbose(m95651d());
        this.f100908e = hVar;
    }

    /* JADX INFO: renamed from: a */
    public void m95649a(boolean z2) {
        this.f100909f.set(z2);
    }

    @Override // com.json.InterfaceC13699lg.b
    /* JADX INFO: renamed from: b */
    public int mo94946b() {
        return this.f100911h.m98606e();
    }

    /* JADX INFO: renamed from: b */
    public void m95650b(String str) {
        this.f100913j = C13748d.m96246b().m96255c(str);
    }

    @Override // com.json.InterfaceC13699lg.b
    /* JADX INFO: renamed from: c */
    public String mo94947c() {
        return this.f100911h.m98607f();
    }

    /* JADX INFO: renamed from: d */
    protected String m95651d() {
        return m95647a((String) null);
    }

    /* JADX INFO: renamed from: e */
    public Long m95652e() {
        return this.f100915l;
    }

    /* JADX INFO: renamed from: f */
    public AdInfo m95653f() {
        return new AdInfo(this.f100918o.m94602a(m95657j()));
    }

    /* JADX INFO: renamed from: g */
    public IronSource.AD_UNIT m95654g() {
        return this.f100904a.m95278a();
    }

    /* JADX INFO: renamed from: h */
    public String m95655h() {
        return this.f100904a.m95280c();
    }

    /* JADX INFO: renamed from: i */
    public C13467f5 m95656i() {
        return this.f100918o;
    }

    /* JADX INFO: renamed from: j */
    protected String m95657j() {
        Placement placement = this.f100910g;
        return placement == null ? "" : placement.getPlacementName();
    }

    /* JADX INFO: renamed from: k */
    public String m95658k() {
        return String.format("%s %s", mo94947c(), Integer.valueOf(hashCode()));
    }

    /* JADX INFO: renamed from: l */
    public int m95659l() {
        return this.f100911h.m98605d();
    }

    /* JADX INFO: renamed from: m */
    public String m95660m() {
        return this.f100911h.m98609h().isMultipleInstances() ? this.f100911h.m98609h().getProviderTypeForReflection() : this.f100911h.m98607f();
    }

    /* JADX INFO: renamed from: n */
    public String m95661n() {
        return this.f100911h.m98608g();
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new g());
        } else {
            m95624H();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(@NotNull AdapterErrorType adapterErrorType, int i3, String str) {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new e(adapterErrorType, i3, str));
        } else {
            m95633a(adapterErrorType, i3, str);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new d());
        } else {
            m95625I();
        }
    }

    public void onAdOpened() {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new f());
        } else {
            m95626J();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i3, String str) {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new c(i3, str));
        } else {
            m95629a(i3, str);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (this.f100919p.mo95068c()) {
            this.f100919p.mo95056a(new b());
        } else {
            m95627K();
        }
    }

    /* JADX INFO: renamed from: p */
    public NetworkSettings m95662p() {
        return this.f100904a.m95284g();
    }

    /* JADX INFO: renamed from: q */
    protected Map<String, Object> m95663q() {
        HashMap map = new HashMap();
        map.putAll(C13555hj.m95197a(this.f100912i));
        return map;
    }

    /* JADX INFO: renamed from: r */
    public Integer m95664r() {
        C13574i1 c13574i1 = this.f100904a;
        if (c13574i1 != null) {
            return Integer.valueOf(c13574i1.m95285h());
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public h m95665t() {
        return this.f100908e;
    }

    /* JADX INFO: renamed from: u */
    protected InterfaceC13670ko m95666u() {
        return this.f100919p;
    }

    /* JADX INFO: renamed from: v */
    protected boolean mo94203v() {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public boolean m95667w() {
        return this.f100911h.m98611j();
    }

    /* JADX INFO: renamed from: x */
    public boolean m95668x() {
        return this.f100908e == h.FAILED;
    }

    /* JADX INFO: renamed from: y */
    public boolean m95669y() {
        return this.f100908e == h.LOADED;
    }

    /* JADX INFO: renamed from: z */
    public boolean m95670z() {
        h hVar = this.f100908e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }
}
