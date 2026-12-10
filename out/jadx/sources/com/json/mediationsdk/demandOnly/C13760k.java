package com.json.mediationsdk.demandOnly;

import com.json.C13582i9;
import com.json.C13920pp;
import com.json.C14246xa;
import com.json.InterfaceC13286af;
import com.json.InterfaceC13391da;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.C13768f;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceAES;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.k */
/* JADX INFO: loaded from: classes12.dex */
public class C13760k implements InterfaceC13758i.c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC13391da f101626a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap<String, C13761l> f101627b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC13286af<ISDemandOnlyRewardedVideoListener> f101628c;

    public C13760k(List<NetworkSettings> list, C13920pp c13920pp, C13747c c13747c, InterfaceC13286af<ISDemandOnlyRewardedVideoListener> interfaceC13286af, String str, String str2, InterfaceC13391da interfaceC13391da) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean zM97495d = c13920pp.m97495d();
        C13768f c13768f = new C13768f(c13920pp.m97502k(), sessionId);
        this.f101627b = new ConcurrentHashMap<>();
        this.f101626a = interfaceC13391da;
        this.f101628c = interfaceC13286af;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter abstractAdapterM96232a = c13747c.m96232a(networkSettings, networkSettings.getRewardedVideoSettings(), true);
                if (abstractAdapterM96232a != null) {
                    C13761l c13761l = new C13761l(str, str2, networkSettings, this.f101628c.mo93537a(networkSettings.getSubProviderId()), c13920pp.m97500i(), abstractAdapterM96232a, new C13767e(c13768f));
                    c13761l.m96361a(zM97495d);
                    this.f101627b.put(networkSettings.getSubProviderId(), c13761l);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, C13761l> m96338a() {
        return this.f101627b;
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.c
    /* JADX INFO: renamed from: a */
    public void mo96335a(@NotNull InterfaceC13757h.d dVar) {
        String instanceId = dVar.getInstanceId();
        try {
            C13761l c13761l = this.f101627b.get(instanceId);
            if (c13761l == null) {
                this.f101626a.mo94209a(1503, instanceId);
                IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
                this.f101628c.mo93537a(instanceId).onRewardedVideoAdLoadFailed(instanceId, ironSourceErrorBuildNonExistentInstanceError);
                return;
            }
            if (dVar.getBidding()) {
                c13761l.mo96353b(new InterfaceC13764o.a(IronSourceAES.decode(C14246xa.m98926b().m98928c(), dVar.getAdMarkup())));
            } else {
                c13761l.mo96354d();
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo exception " + e3.getMessage());
            IronLog.API.error(ironSourceErrorBuildLoadFailedError.getErrorMessage());
            this.f101628c.mo93537a(instanceId).onRewardedVideoAdLoadFailed(instanceId, ironSourceErrorBuildLoadFailedError);
        }
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.c
    /* JADX INFO: renamed from: a */
    public boolean mo96336a(String str) {
        C13761l c13761l = this.f101627b.get(str);
        if (c13761l != null) {
            return c13761l.mo96352a();
        }
        this.f101626a.mo94209a(1500, str);
        return false;
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.c
    /* JADX INFO: renamed from: b */
    public void mo96337b(String str) {
        try {
            C13761l c13761l = this.f101627b.get(str);
            if (c13761l != null) {
                c13761l.mo96355e();
                return;
            }
            this.f101626a.mo94209a(1507, str);
            IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
            IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
            this.f101628c.mo93537a(str).onRewardedVideoAdShowFailed(str, ironSourceErrorBuildNonExistentInstanceError);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, "showRewardedVideo exception " + e3.getMessage());
            IronLog.API.error(ironSourceErrorBuildShowFailedError.getErrorMessage());
            this.f101628c.mo93537a(str).onRewardedVideoAdShowFailed(str, ironSourceErrorBuildShowFailedError);
        }
    }
}
