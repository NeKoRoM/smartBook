package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xh */
/* JADX INFO: loaded from: classes14.dex */
public class C14253xh extends AbstractC13469f7<C13326bi, AdapterAdInteractionListener> {
    C14253xh(InterfaceC13741me interfaceC13741me, InterfaceC13697le interfaceC13697le, List<NetworkSettings> list, C13554hi c13554hi, String str, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(interfaceC13741me, interfaceC13697le, new InterstitialAdManagerData(str, list, c13554hi), c13709lj, ironSourceSegment);
    }

    public C14253xh(List<NetworkSettings> list, C13554hi c13554hi, String str, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(new InterstitialAdManagerData(str, list, c13554hi), c13709lj, ironSourceSegment);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected /* bridge */ /* synthetic */ AbstractC13653k7 mo95037a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return m98943b(networkSettings, (BaseAdAdapter<?, AdapterAdInteractionListener>) baseAdAdapter, i3, str, c13467f5);
    }

    /* JADX INFO: renamed from: b */
    protected C13326bi m98943b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return new C13326bi(this, new C13574i1(IronSource.AD_UNIT.INTERSTITIAL, this.f100502o.getUserId(), i3, this.f100494g, str, this.f100492e, this.f100493f, networkSettings, this.f100502o.getSmashLoadTimeout()), baseAdAdapter, c13467f5, this);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: b */
    protected JSONObject mo95063b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: g */
    protected AbstractC13420e2 mo95071g() {
        return new C13701li();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: l */
    protected String mo95078l() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: o */
    protected String mo95081o() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }
}
