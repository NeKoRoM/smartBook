package com.json;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.json.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d6 */
/* JADX INFO: loaded from: classes14.dex */
public class C13387d6 extends AbstractC13653k7<InterfaceC13859o1> implements BannerAdListener, InterfaceC14200w1 {

    /* JADX INFO: renamed from: t */
    public static final String f99838t = "bannerLayout";

    /* JADX INFO: renamed from: u */
    public static final String f99839u = "bannerSize";

    /* JADX INFO: renamed from: r */
    private final IronSourceBannerLayout f99840r;

    /* JADX INFO: renamed from: s */
    private final boolean f99841s;

    /* JADX INFO: renamed from: com.ironsource.d6$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f99842a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FrameLayout.LayoutParams f99843b;

        a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f99842a = view;
            this.f99843b = layoutParams;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            C13387d6.this.m94192a(this.f99842a, this.f99843b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.d6$b */
    /* JADX INFO: loaded from: classes6.dex */
    class b extends AbstractRunnableC14298yp {
        b() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            C13387d6.this.m94191J();
        }
    }

    public C13387d6(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z2, C13467f5 c13467f5, InterfaceC13859o1 interfaceC13859o1) {
        super(interfaceC13670ko, c13574i1, baseAdAdapter, new C14164v2(c13574i1.m95284g(), c13574i1.m95284g().getBannerSettings(), IronSource.AD_UNIT.BANNER), c13467f5, interfaceC13859o1);
        this.f99840r = ironSourceBannerLayout;
        this.f100910g = placement;
        this.f99841s = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m94191J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95651d());
        if (m95669y()) {
            super.onAdOpened();
        } else {
            if (this.f100908e == AbstractC13653k7.h.FAILED) {
                return;
            }
            ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", m95658k(), this.f100908e));
            if (this.f100907d != null) {
                this.f100907d.f104517k.m98588o(String.format("unexpected onAdOpened, state - %s", this.f100908e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m94192a(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!m95669y() || (listener = this.f100905b) == 0) {
            return;
        }
        ((InterfaceC13859o1) listener).mo97184a(this, view, layoutParams);
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: G */
    protected void mo94195G() {
        Object obj = this.f100906c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(this.f100914k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f99840r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(m95647a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: O */
    protected boolean mo94196O() {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public void m94197P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95658k());
        m95648a(AbstractC13653k7.h.NONE);
        Object obj = this.f100906c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(this.f100914k);
            } else {
                ironLog.error(m95647a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f100908e;
            IronLog.INTERNAL.error(m95647a(str));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f(str);
            }
        }
        C14237x1 c14237x2 = this.f100907d;
        if (c14237x2 != null) {
            c14237x2.f104513g.m98246a(m95664r().intValue());
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m94198Q() {
        Object obj = this.f100906c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewBound(this.f100914k);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m94199R() {
        Object obj = this.f100906c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewWillBind(this.f100914k);
        }
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: a */
    protected AdData mo94200a(String str, Map<String, Object> map) {
        return new AdData(str, m95663q(), mo94202a(map));
    }

    @Override // com.json.AbstractC13653k7, com.json.InterfaceC14200w1
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(EnumC14126u1 enumC14126u1) {
        Map<String, Object> mapMo94201a = super.mo94201a(enumC14126u1);
        IronSourceBannerLayout ironSourceBannerLayout = this.f99840r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            C13775l.m96475a(mapMo94201a, this.f99840r.getSize());
        }
        if (this.f100910g != null) {
            mapMo94201a.put("placement", m95657j());
        }
        return mapMo94201a;
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: a */
    protected Map<String, Object> mo94202a(Map<String, Object> map) {
        Map<String, Object> mapMo94202a = super.mo94202a(map);
        C13574i1 c13574i1 = this.f100904a;
        if (c13574i1 != null && this.f99840r != null && TextUtils.isEmpty(c13574i1.m95284g().getCustomNetwork())) {
            mapMo94202a.put("bannerLayout", this.f99840r);
        }
        return mapMo94202a;
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        C14237x1 c14237x1;
        Placement placement = this.f100910g;
        if (placement != null && (c14237x1 = this.f100907d) != null) {
            c14237x1.f104516j.m95437f(placement.getPlacementName());
        }
        Listener listener = this.f100905b;
        if (listener != 0) {
            ((InterfaceC13859o1) listener).mo96003d(this);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.BannerAdListener, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new a(view, layoutParams));
        } else {
            m94192a(view, layoutParams);
        }
    }

    @Override // com.json.AbstractC13653k7, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new b());
        } else {
            m94191J();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        C14237x1 c14237x1;
        Placement placement = this.f100910g;
        if (placement != null && (c14237x1 = this.f100907d) != null) {
            c14237x1.f104516j.m95434c(placement.getPlacementName());
        }
        Listener listener = this.f100905b;
        if (listener != 0) {
            ((InterfaceC13859o1) listener).mo96002c(this);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        C14237x1 c14237x1;
        Placement placement = this.f100910g;
        if (placement != null && (c14237x1 = this.f100907d) != null) {
            c14237x1.f104516j.m95439h(placement.getPlacementName());
        }
        Listener listener = this.f100905b;
        if (listener != 0) {
            ((InterfaceC13859o1) listener).mo96001a(this);
        }
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: v */
    protected boolean mo94203v() {
        return this.f99841s;
    }
}
