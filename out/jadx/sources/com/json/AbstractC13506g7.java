package com.json;

import android.app.Activity;
import com.json.InterfaceC13346c2;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import java.util.Locale;

/* JADX INFO: renamed from: com.ironsource.g7 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC13506g7<Listener extends InterfaceC13346c2> extends AbstractC13653k7<Listener> implements AdapterAdInteractionListener {

    /* JADX INFO: renamed from: com.ironsource.g7$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends AbstractRunnableC14298yp {
        a() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94783P();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.g7$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b extends AbstractRunnableC14298yp {
        b() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94786S();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.g7$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c extends AbstractRunnableC14298yp {
        c() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94784Q();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.g7$d */
    /* JADX INFO: loaded from: classes9.dex */
    class d extends AbstractRunnableC14298yp {
        d() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94787T();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.g7$e */
    /* JADX INFO: loaded from: classes7.dex */
    class e extends AbstractRunnableC14298yp {
        e() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94785R();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.g7$f */
    /* JADX INFO: loaded from: classes4.dex */
    class f extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f100299a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f100300b;

        f(int i3, String str) {
            this.f100299a = i3;
            this.f100300b = str;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            AbstractC13506g7.this.m94791b(this.f100299a, this.f100300b);
        }
    }

    public AbstractC13506g7(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, ?> baseAdAdapter, C14164v2 c14164v2, C13467f5 c13467f5, Listener listener) {
        super(interfaceC13670ko, c13574i1, baseAdAdapter, c14164v2, c13467f5, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m94783P() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95651d());
        synchronized (this.f100920q) {
            try {
                if (this.f100908e != AbstractC13653k7.h.SHOWING) {
                    ironLog.error("unexpected ad closed for " + m95658k() + " - state = " + this.f100908e);
                    C14237x1 c14237x1 = this.f100907d;
                    if (c14237x1 != null) {
                        c14237x1.f104517k.m98583j("unexpected ad closed - state = " + this.f100908e);
                    }
                    return;
                }
                m95648a(AbstractC13653k7.h.NONE);
                if (this.f100907d != null) {
                    String string = "";
                    if (this.f100904a.m95278a() == IronSource.AD_UNIT.REWARDED_VIDEO) {
                        String strMo93793d = ((InterfaceC13346c2) this.f100905b).mo93793d();
                        StringBuilder sb = new StringBuilder();
                        sb.append("otherInstanceAvailable = ");
                        if (strMo93793d.length() > 0) {
                            str = "true|" + strMo93793d;
                        } else {
                            str = "false";
                        }
                        sb.append(str);
                        string = sb.toString();
                    }
                    this.f100907d.f104516j.m95428a(m95657j(), string);
                }
                ((InterfaceC13346c2) this.f100905b).mo93789a(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m94784Q() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95435d(m95657j());
        }
        ((InterfaceC13346c2) this.f100905b).mo93792c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m94785R() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95443l(m95657j());
        }
        ((InterfaceC13346c2) this.f100905b).mo93791b((AbstractC13506g7<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m94786S() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95440i(m95657j());
        }
        ((InterfaceC13346c2) this.f100905b).mo93794d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m94787T() {
        IronLog.INTERNAL.verbose(m95651d());
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95442k(m95657j());
        }
    }

    /* JADX INFO: renamed from: a */
    static String m94788a(AbstractC13653k7.h hVar, int i3, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i3), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m94791b(int i3, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95647a("error = " + i3 + ", " + str));
        AbstractC13653k7.h hVar = this.f100908e;
        if (hVar == AbstractC13653k7.h.SHOWING) {
            m95648a(AbstractC13653k7.h.FAILED);
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104516j.m95427a(m95657j(), i3, str, "");
            }
            ((InterfaceC13346c2) this.f100905b).mo93790a(new IronSourceError(i3, str), (AbstractC13506g7<?>) this);
            return;
        }
        String strM94788a = m94788a(hVar, i3, str);
        ironLog.error(m95647a(strM94788a));
        C14237x1 c14237x2 = this.f100907d;
        if (c14237x2 != null) {
            c14237x2.f104517k.m98591r(strM94788a);
        }
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: B */
    public boolean mo94796B() {
        if (this.f100914k == null || !m95669y()) {
            return false;
        }
        try {
            Object obj = this.f100906c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                return ((AdapterAdFullScreenInterface) obj).isAdAvailable(this.f100914k);
            }
            IronLog.INTERNAL.error(m95647a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
            }
            return false;
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "isReadyToShow - exception = " + th.getMessage() + " - state = " + this.f100908e;
            IronLog.INTERNAL.error(m95647a(str));
            C14237x1 c14237x2 = this.f100907d;
            if (c14237x2 != null) {
                c14237x2.f104517k.m98579f(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94797a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95647a("placementName = " + placement.getPlacementName()));
        try {
            this.f100910g = placement;
            m95648a(AbstractC13653k7.h.SHOWING);
            this.f100907d.f104516j.m95425a(activity, m95657j());
            Object obj = this.f100906c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) obj).showAd(this.f100914k, this);
            } else {
                ironLog.error(m95647a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                C14237x1 c14237x1 = this.f100907d;
                if (c14237x1 != null) {
                    c14237x1.f104517k.m98579f("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m95648a(AbstractC13653k7.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.f100908e;
            IronLog.INTERNAL.error(m95647a(str));
            C14237x1 c14237x2 = this.f100907d;
            if (c14237x2 != null) {
                c14237x2.f104517k.m98579f(str);
            }
            onAdShowFailed(C14089t1.m98322h(this.f100904a.m95278a()), str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m94798b(boolean z2) {
        C14237x1 c14237x1 = this.f100907d;
        if (c14237x1 != null) {
            c14237x1.f104516j.m95431a(z2);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new a());
        } else {
            m94783P();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new c());
        } else {
            m94784Q();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(int i3, String str) {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new f(i3, str));
        } else {
            m94791b(i3, str);
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new e());
        } else {
            m94785R();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new b());
        } else {
            m94786S();
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new d());
        } else {
            m94787T();
        }
    }
}
