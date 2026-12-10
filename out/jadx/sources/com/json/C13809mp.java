package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.json.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;

/* JADX INFO: renamed from: com.ironsource.mp */
/* JADX INFO: loaded from: classes13.dex */
public class C13809mp extends C13616j7<InterfaceC13823n2> implements RewardedVideoAdListener {
    public C13809mp(InterfaceC13670ko interfaceC13670ko, C13574i1 c13574i1, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C13467f5 c13467f5, InterfaceC13823n2 interfaceC13823n2) {
        super(interfaceC13670ko, c13574i1, baseAdAdapter, new C14164v2(c13574i1.m95284g(), c13574i1.m95284g().getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), c13467f5, interfaceC13823n2);
    }
}
