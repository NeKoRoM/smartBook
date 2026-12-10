package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.kp */
/* JADX INFO: loaded from: classes7.dex */
public class C13671kp extends AbstractC13580i7<C13809mp> {
    public C13671kp(List<NetworkSettings> list, C13920pp c13920pp, String str, boolean z2, C13709lj c13709lj, IronSourceSegment ironSourceSegment) {
        super(new RewardedVideoAdDataManager(str, list, c13920pp, z2), c13709lj, ironSourceSegment);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected /* bridge */ /* synthetic */ AbstractC13653k7 mo95037a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return m95735b(networkSettings, (BaseAdAdapter<?, AdapterAdRewardListener>) baseAdAdapter, i3, str, c13467f5);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected LoadWhileShowSupportState mo95038a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getLoadWhileShowSupportedState(networkSettings);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected void mo95052a(IronSourceError ironSourceError) {
        C13501g2.a aVarM94770a = this.f100502o.getLoadingData().m94770a();
        if (aVarM94770a == C13501g2.a.AUTOMATIC_LOAD_AFTER_CLOSE || aVarM94770a == C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            this.f100507t.mo94359a(false, (AdInfo) null);
        } else {
            super.mo95052a(ironSourceError);
        }
    }

    /* JADX INFO: renamed from: b */
    protected C13809mp m95735b(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return new C13809mp(this, new C13574i1(IronSource.AD_UNIT.REWARDED_VIDEO, this.f100502o.getUserId(), i3, this.f100494g, str, this.f100492e, this.f100493f, networkSettings, this.f100502o.getSmashLoadTimeout()), baseAdAdapter, c13467f5, this);
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: b */
    protected JSONObject mo95063b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: g */
    protected AbstractC13420e2 mo95071g() {
        return new C14076sp();
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: l */
    protected String mo95078l() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: o */
    protected String mo95081o() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: q */
    protected boolean mo95082q() {
        return this.f100502o.getLoadingData().m94770a() == C13501g2.a.MANUAL;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: t */
    protected boolean mo95083t() {
        return this.f100502o.getLoadingData().m94770a() == C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW;
    }
}
