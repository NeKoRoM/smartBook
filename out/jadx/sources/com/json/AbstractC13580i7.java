package com.json;

import com.json.C13616j7;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;

/* JADX INFO: renamed from: com.ironsource.i7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13580i7<Smash extends C13616j7<?>> extends AbstractC13469f7<Smash, AdapterAdRewardListener> implements InterfaceC13823n2 {
    public AbstractC13580i7(C13932q0 c13932q0, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(c13932q0, c13709lj, ironSourceSegment);
    }

    @Override // com.json.InterfaceC13823n2
    /* JADX INFO: renamed from: a */
    public void mo95333a(C13616j7<?> c13616j7, Placement placement) {
        IronLog.INTERNAL.verbose(m95062b(c13616j7.m95658k()));
        this.f100507t.mo94362b(placement, c13616j7.m95653f());
    }
}
