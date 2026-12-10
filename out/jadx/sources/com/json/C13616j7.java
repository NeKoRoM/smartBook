package com.json;

import com.json.InterfaceC13823n2;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.j7 */
/* JADX INFO: loaded from: classes8.dex */
public class C13616j7<Listener extends InterfaceC13823n2> extends AbstractC13506g7<Listener> implements AdapterAdRewardListener {

    /* JADX INFO: renamed from: r */
    private C14098ta f100797r;

    /* JADX INFO: renamed from: com.ironsource.j7$a */
    class a extends AbstractRunnableC14298yp {
        a() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            C13616j7.this.m95477U();
        }
    }

    public C13616j7(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C14164v2 c14164v2, C13467f5 c13467f5, Listener listener) {
        super(interfaceC13670ko, c13574i1, baseAdAdapter, c14164v2, c13467f5, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m95477U() {
        if (this.f100910g == null) {
            IronLog.INTERNAL.verbose(m95647a("placement is null "));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null) {
                c14237x1.f104517k.m98579f("mCurrentPlacement is null state = " + this.f100908e);
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose(m95647a("placement name = " + m95657j()));
        if (this.f100907d != null) {
            HashMap map = new HashMap();
            if (C13784p.m96581m().m96662s() != null) {
                for (String str : C13784p.m96581m().m96662s().keySet()) {
                    map.put("custom_" + str, C13784p.m96581m().m96662s().get(str));
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f100907d.f104516j.m95429a(m95657j(), this.f100910g.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String(), this.f100910g.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_AMOUNT java.lang.String(), jCurrentTimeMillis, IronSourceUtils.getTransId(jCurrentTimeMillis, mo94947c()), C14098ta.m98377a(this.f100797r), map, C13784p.m96581m().m96654l());
        }
        ((InterfaceC13823n2) this.f100905b).mo95333a((C13616j7<?>) this, this.f100910g);
    }

    @Override // com.json.AbstractC13506g7, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        this.f100797r = new C14098ta();
        super.onAdClosed();
    }

    @Override // com.json.AbstractC13653k7, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        this.f100797r = null;
        super.onAdOpened();
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new a());
        } else {
            m95477U();
        }
    }
}
