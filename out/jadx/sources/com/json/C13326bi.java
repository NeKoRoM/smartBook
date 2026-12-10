package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.json.mediationsdk.adunit.adapter.listener.InterstitialAdListener;

/* JADX INFO: renamed from: com.ironsource.bi */
/* JADX INFO: loaded from: classes14.dex */
public class C13326bi extends AbstractC13506g7<InterfaceC13346c2> implements InterstitialAdListener {
    public C13326bi(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, C13467f5 c13467f5, InterfaceC13346c2 interfaceC13346c2) {
        super(interfaceC13670ko, c13574i1, baseAdAdapter, new C14164v2(c13574i1.m95284g(), c13574i1.m95284g().getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), c13467f5, interfaceC13346c2);
    }
}
