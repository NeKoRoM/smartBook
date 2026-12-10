package com.json;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AdapterUtils;
import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.C13782n;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.z5 */
/* JADX INFO: loaded from: classes12.dex */
public class C14315z5 extends AbstractC13543h7<C13387d6, AdapterAdViewListener> implements InterfaceC13859o1, InterfaceC14278y5 {

    /* JADX INFO: renamed from: K */
    private C14131u6 f104825K;

    /* JADX INFO: renamed from: L */
    private boolean f104826L;

    /* JADX INFO: renamed from: M */
    private IronSourceBannerLayout f104827M;

    /* JADX INFO: renamed from: N */
    private View f104828N;

    /* JADX INFO: renamed from: O */
    private AbstractC13653k7<?> f104829O;

    /* JADX INFO: renamed from: P */
    private FrameLayout.LayoutParams f104830P;

    /* JADX INFO: renamed from: Q */
    private final AtomicBoolean f104831Q;

    /* JADX INFO: renamed from: R */
    private final AtomicBoolean f104832R;

    /* JADX INFO: renamed from: com.ironsource.z5$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements InterfaceC14169v7 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC13653k7 f104833a;

        a(AbstractC13653k7 abstractC13653k7) {
            this.f104833a = abstractC13653k7;
        }

        @Override // com.json.InterfaceC14169v7
        /* JADX INFO: renamed from: a */
        public void mo96890a() {
            ((C13387d6) this.f104833a).m94198Q();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.z5$b */
    /* JADX INFO: loaded from: classes7.dex */
    class b implements InterfaceC14169v7 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC13653k7 f104835a;

        b(AbstractC13653k7 abstractC13653k7) {
            this.f104835a = abstractC13653k7;
        }

        @Override // com.json.InterfaceC14169v7
        /* JADX INFO: renamed from: a */
        public void mo96890a() {
            ((C13387d6) this.f104835a).m94198Q();
            C14315z5 c14315z5 = C14315z5.this;
            c14315z5.f100506s.f104516j.m95441j(c14315z5.m95080n());
            C14315z5.this.f104831Q.set(false);
            C14315z5.this.m99123W();
            IronLog.INTERNAL.verbose("start binding timer after impression, expected interval = " + C14315z5.this.f100502o.getLoadingData().m94771b() + ", current timestamp = " + System.currentTimeMillis());
            C14315z5.this.m99117O().m98495h();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.z5$c */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f104837a;

        static {
            int[] iArr = new int[C13501g2.a.values().length];
            f104837a = iArr;
            try {
                iArr[C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104837a[C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C14315z5(List<NetworkSettings> list, C13827n6 c13827n6, String str, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(new BannerAdManagerData(str, list, c13827n6), c13709lj, ironSourceSegment);
        this.f104826L = false;
        this.f104831Q = new AtomicBoolean(true);
        this.f104832R = new AtomicBoolean(false);
        this.f104825K = m99116N();
    }

    /* JADX INFO: renamed from: M */
    private void m99115M() {
        int i3 = c.f104837a[this.f100504q.m95293b().m94770a().ordinal()];
        if (i3 == 1) {
            m99118P().m95291a();
        } else {
            if (i3 != 2) {
                return;
            }
            m99118P().m90689l();
            m99118P().m90690m();
            m99117O().m98492a();
            m99117O().m98493b();
        }
    }

    /* JADX INFO: renamed from: N */
    private C14131u6 m99116N() {
        return new C14131u6(this.f100502o.getLoadingData(), this.f100502o.getInteractionData(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public C14131u6 m99117O() {
        return this.f104825K;
    }

    /* JADX INFO: renamed from: P */
    private C12912a7 m99118P() {
        return (C12912a7) this.f100504q;
    }

    /* JADX INFO: renamed from: Q */
    private ISBannerSize m99119Q() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f104827M;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        if (this.f104827M.getSize().isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? C13775l.m96464a() : ISBannerSize.BANNER;
        }
        return this.f104827M.getSize();
    }

    /* JADX INFO: renamed from: S */
    private boolean m99120S() {
        IronLog.INTERNAL.verbose(m95062b(this.f104828N + ", " + this.f104830P + ", " + this.f104829O));
        return (this.f104828N == null || this.f104830P == null || this.f104829O == null) ? false : true;
    }

    /* JADX INFO: renamed from: U */
    private void m99121U() {
        int i3 = c.f104837a[this.f100504q.m95293b().m94770a().ordinal()];
        if (i3 == 1) {
            m99118P().m95300k();
        } else {
            if (i3 != 2) {
                return;
            }
            m99118P().m90693r();
        }
    }

    /* JADX INFO: renamed from: V */
    private void m99122V() {
        int i3 = c.f104837a[this.f100504q.m95293b().m94770a().ordinal()];
        if (i3 == 1) {
            m99118P().m95300k();
        } else {
            if (i3 != 2) {
                return;
            }
            m99118P().m90692q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m99123W() {
        this.f104829O = null;
        this.f104828N = null;
        this.f104830P = null;
    }

    /* JADX INFO: renamed from: b */
    private void m99125b(AbstractC13653k7<?> abstractC13653k7, View view, FrameLayout.LayoutParams layoutParams) {
        ((C13387d6) abstractC13653k7).m94199R();
        C13775l.m96471a(this.f104827M, view, layoutParams, new a(abstractC13653k7));
    }

    /* JADX INFO: renamed from: c */
    private void m99128c(AbstractC13653k7<?> abstractC13653k7, View view, FrameLayout.LayoutParams layoutParams) {
        if (m95061a(AbstractC13543h7.f.READY_TO_SHOW, AbstractC13543h7.f.SHOWING)) {
            this.f104832R.set(false);
            m99117O().m98494e();
            ((C13387d6) abstractC13653k7).m94199R();
            C13775l.m96471a(this.f104827M, view, layoutParams, new b(abstractC13653k7));
            return;
        }
        IronLog.INTERNAL.verbose("wrong state = " + this.f100503p);
    }

    /* JADX INFO: renamed from: R */
    boolean m99129R() {
        IronLog ironLog;
        String str;
        if (!this.f104827M.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else {
            if (this.f104827M.hasWindowFocus()) {
                boolean globalVisibleRect = this.f104827M.getGlobalVisibleRect(new Rect());
                IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
                return globalVisibleRect;
            }
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        }
        ironLog.verbose(str);
        return false;
    }

    /* JADX INFO: renamed from: T */
    public void m99130T() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f104827M;
        if (ironSourceBannerLayout != null) {
            m99131a(ironSourceBannerLayout);
        }
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected /* bridge */ /* synthetic */ AbstractC13653k7 mo95037a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return m99133b(networkSettings, (BaseAdAdapter<?, AdapterAdViewListener>) baseAdAdapter, i3, str, c13467f5);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected LoadWhileShowSupportState mo95038a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getBannerLoadWhileShowSupportedState(networkSettings);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected AdData mo95040a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(mo95063b(networkSettings), this.f100502o.getAdUnit(), str, this.f104827M);
    }

    @Override // com.json.AbstractC13543h7, com.json.InterfaceC14200w1
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(EnumC14126u1 enumC14126u1) {
        Map<String, Object> mapMo94201a = super.mo94201a(enumC14126u1);
        if (m99134b(this.f104827M)) {
            C13775l.m96475a(mapMo94201a, this.f104827M.getSize());
        }
        if (this.f100496i != null) {
            mapMo94201a.put("placement", m95080n());
        }
        return mapMo94201a;
    }

    @Override // com.json.AbstractC13543h7, com.json.InterfaceC14256xk
    /* JADX INFO: renamed from: a */
    public void mo95042a() {
        boolean z2;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95075i());
        try {
            if (this.f104827M == null) {
                ironLog.error("mIronSourceBanner is null");
                this.f100506s.f104513g.m98254b(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL);
                return;
            }
            if (!m99129R()) {
                if (this.f100502o.getLoadingData().m94770a() == C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
                    ironLog.verbose("banner is not visible, reload skipped");
                    this.f100506s.f104513g.m98254b(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE);
                }
                m99121U();
                return;
            }
            synchronized (this.f100511x) {
                try {
                    if (m95061a(AbstractC13543h7.f.SHOWING, AbstractC13543h7.f.READY_TO_LOAD)) {
                        ironLog.verbose("start reload");
                        z2 = true;
                        this.f104826L = true;
                    } else {
                        ironLog.error("wrong state = " + this.f100503p);
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                m99132a(this.f104827M, this.f100496i);
            }
        } catch (Throwable th2) {
            C13582i9.m95343d().m95345a(th2);
            this.f100506s.f104517k.m98575c(th2.getMessage());
        }
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected void mo95045a(int i3, String str, boolean z2) {
        if (!mo94635v()) {
            super.mo95045a(i3, str, z2);
            return;
        }
        if (!z2) {
            this.f100506s.f104513g.m98256b(C14098ta.m98377a(this.f100501n), i3, str);
            C13782n.m96508a().m96513b(this.f100502o.getAdUnit(), new IronSourceError(i3, str));
        }
        if (mo94635v()) {
            m95049a(AbstractC13543h7.f.SHOWING);
            m99122V();
        }
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected void mo95046a(Context context, AuctionRequestParams auctionRequestParams, InterfaceC13687l4 interfaceC13687l4) {
        if (this.f100490c == null) {
            IronLog.INTERNAL.error(m95062b("mAuctionHandler is null"));
        } else {
            auctionRequestParams.m96410a(m99119Q());
            this.f100490c.m96382a(context, auctionRequestParams, interfaceC13687l4);
        }
    }

    @Override // com.json.InterfaceC13729m2
    /* JADX INFO: renamed from: a */
    public void mo96001a(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13653k7.m95658k()));
        this.f100507t.mo94366f(abstractC13653k7.m95653f());
    }

    @Override // com.json.InterfaceC13859o1
    /* JADX INFO: renamed from: a */
    public void mo97184a(AbstractC13653k7<?> abstractC13653k7, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose("mState = " + this.f100503p);
        super.mo95069e(abstractC13653k7);
        if (this.f100502o.getLoadingData().m94770a() == C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            if (!m95061a(AbstractC13543h7.f.READY_TO_SHOW, AbstractC13543h7.f.SHOWING)) {
                return;
            }
            this.f100488a.m97341a(abstractC13653k7);
            this.f100488a.m97345b(abstractC13653k7);
            m99125b(abstractC13653k7, view, layoutParams);
            m99118P().m95300k();
        } else {
            if (!m99118P().m90691o()) {
                return;
            }
            this.f100488a.m97345b(abstractC13653k7);
            if (this.f104831Q.get()) {
                m99128c(abstractC13653k7, view, layoutParams);
            } else {
                this.f104829O = abstractC13653k7;
                this.f104828N = view;
                this.f104830P = layoutParams;
            }
        }
        this.f100507t.mo94363c(abstractC13653k7.m95653f());
    }

    /* JADX INFO: renamed from: a */
    public void m99131a(IronSourceBannerLayout ironSourceBannerLayout) {
        try {
            if (!m99134b(ironSourceBannerLayout)) {
                String str = String.format("can't destroy banner - %s", ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed");
                IronLog.API.error("destroy banner failed - errorMessage = " + str);
                return;
            }
            IronLog.INTERNAL.verbose("destroying banner");
            m99115M();
            C13387d6 c13387d6 = (C13387d6) this.f100488a.m97347d();
            if (c13387d6 != null) {
                this.f100506s.f104513g.m98246a(c13387d6.m95664r() != null ? c13387d6.m95664r().intValue() : this.f100480C.mo95405a(this.f100502o.getAdUnit()));
                c13387d6.m94197P();
                this.f100488a.m97341a(null);
                this.f100488a.m97345b(null);
            }
            C13775l.m96468a(ironSourceBannerLayout);
            this.f104827M = null;
            this.f100496i = null;
            this.f104826L = false;
            if (m99118P().m90691o()) {
                this.f104831Q.set(true);
                this.f104832R.set(false);
                m99123W();
            }
            m95049a(AbstractC13543h7.f.READY_TO_LOAD);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str2 = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f100503p;
            IronLog.INTERNAL.error(m95062b(str2));
            C14237x1 c14237x1 = this.f100506s;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m99132a(IronSourceBannerLayout ironSourceBannerLayout, Placement placement) {
        String str;
        IronLog.INTERNAL.verbose("placement = " + placement);
        int iM98316b = 510;
        if (!m99134b(ironSourceBannerLayout)) {
            str = String.format("can't load banner - %s", ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed");
        } else if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            str = String.format("can't load banner - %s", placement == null ? "placement is null" : "placement name is empty");
            iM98316b = C14089t1.m98316b(this.f100502o.getAdUnit());
        } else if (this.f100482E.mo94715b(ContextProvider.getInstance().getApplicationContext(), placement, this.f100502o.getAdUnit())) {
            str = String.format("placement %s is capped", placement.getPlacementName());
            iM98316b = C14089t1.m98320f(this.f100502o.getAdUnit());
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            IronLog.API.error(m95062b(str));
            mo95045a(iM98316b, str, false);
        } else {
            C13775l.m96479b(ironSourceBannerLayout);
            this.f104827M = ironSourceBannerLayout;
            this.f100496i = placement;
            m95032A();
        }
    }

    /* JADX INFO: renamed from: b */
    protected C13387d6 m99133b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return new C13387d6(this, new C13574i1(IronSource.AD_UNIT.BANNER, this.f100502o.getUserId(), i3, this.f100494g, str, this.f100492e, this.f100493f, networkSettings, this.f100502o.getSmashLoadTimeout()), baseAdAdapter, this.f104827M, this.f100496i, mo94635v(), c13467f5, this);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: b */
    protected JSONObject mo95063b(NetworkSettings networkSettings) {
        return networkSettings.getBannerSettings();
    }

    @Override // com.json.AbstractC13543h7, com.json.InterfaceC13611j2
    /* JADX INFO: renamed from: b */
    public void mo95066b(AbstractC13653k7<?> abstractC13653k7) {
        super.mo95066b(abstractC13653k7);
        if (m99118P().m90691o()) {
            if (!this.f104832R.compareAndSet(false, true)) {
                IronLog.INTERNAL.verbose("Impression already recorded as receive, it can occur from network onAdOpened or from impression timeout timer - loading next ad already in progress");
            } else {
                m99117O().m98493b();
                m99121U();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    boolean m99134b(IronSourceBannerLayout ironSourceBannerLayout) {
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    @Override // com.json.InterfaceC13729m2
    /* JADX INFO: renamed from: c */
    public void mo96002c(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13653k7.m95658k()));
        this.f100507t.mo94365e(abstractC13653k7.m95653f());
    }

    @Override // com.json.InterfaceC13729m2
    /* JADX INFO: renamed from: d */
    public void mo96003d(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose(m95062b(abstractC13653k7.m95658k()));
        this.f100507t.mo94361b(abstractC13653k7.m95653f());
    }

    @Override // com.json.InterfaceC14278y5
    /* JADX INFO: renamed from: e */
    public void mo99024e() {
        if (!m99129R()) {
            IronLog.INTERNAL.verbose("banner is not visible, binding skipped");
            m99117O().m98495h();
            this.f100506s.f104513g.m98254b(IronSourceError.ERROR_BN_BINDING_SKIP_INVISIBLE);
        } else {
            if (!m99120S()) {
                IronLog.INTERNAL.verbose("Cannot bind banner view after interval, the next ad is not ready yet");
                this.f104831Q.set(true);
                return;
            }
            IronLog.INTERNAL.verbose("done binding timer, binding view now, current timestamp = " + System.currentTimeMillis());
            m99128c(this.f104829O, this.f104828N, this.f104830P);
        }
    }

    @Override // com.json.InterfaceC14278y5
    /* JADX INFO: renamed from: f */
    public void mo99025f() {
        if (!m99129R()) {
            IronLog.INTERNAL.verbose("banner is not visible, starting the impression timeout timer again");
            m99117O().m98494e();
        } else if (this.f104832R.compareAndSet(false, true)) {
            IronLog.INTERNAL.verbose("banner impression timeout reached, reloading banner manually");
            m99121U();
            this.f100506s.f104517k.m98572b("banner impression timeout reached, reloading banner manually");
        }
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: g */
    protected AbstractC13420e2 mo95071g() {
        return new C14168v6();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: g */
    protected void mo95072g(AbstractC13653k7<?> abstractC13653k7) {
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: h */
    protected C13575i2 mo95073h() {
        return new C12912a7(this.f100502o.getLoadingData(), this);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: h */
    protected void mo95074h(AbstractC13653k7<?> abstractC13653k7) {
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: l */
    protected String mo95078l() {
        return "BN";
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: o */
    protected String mo95081o() {
        return IronSourceConstants.OPW_BN_MANAGER_NAME;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: v */
    protected boolean mo94635v() {
        return this.f104826L;
    }
}
