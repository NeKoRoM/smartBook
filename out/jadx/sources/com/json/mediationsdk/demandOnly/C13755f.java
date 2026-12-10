package com.json.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.json.C13554hi;
import com.json.C13582i9;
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
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.f */
/* JADX INFO: loaded from: classes6.dex */
public class C13755f implements InterfaceC13758i.b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC13391da f101561a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap<String, C13756g> f101562b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC13286af<ISDemandOnlyInterstitialListener> f101563c;

    public C13755f(List<NetworkSettings> list, C13554hi c13554hi, C13747c c13747c, InterfaceC13286af<ISDemandOnlyInterstitialListener> interfaceC13286af, String str, String str2, InterfaceC13391da interfaceC13391da) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean zM95191k = c13554hi.m95191k();
        C13768f c13768f = new C13768f(c13554hi.m95187g(), sessionId);
        this.f101562b = new ConcurrentHashMap<>();
        this.f101561a = interfaceC13391da;
        this.f101563c = interfaceC13286af;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter abstractAdapterM96232a = c13747c.m96232a(networkSettings, networkSettings.getInterstitialSettings(), true);
                if (abstractAdapterM96232a != null) {
                    C13756g c13756g = new C13756g(str, str2, networkSettings, this.f101563c.mo93537a(networkSettings.getSubProviderId()), c13554hi.m95185e(), abstractAdapterM96232a, new C13767e(c13768f));
                    c13756g.m96361a(zM95191k);
                    this.f101562b.put(networkSettings.getSubProviderId(), c13756g);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, C13756g> m96301a() {
        return this.f101562b;
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.b
    /* JADX INFO: renamed from: a */
    public void mo96302a(@NotNull InterfaceC13757h.d dVar) {
        String instanceId = dVar.getInstanceId();
        String adMarkup = dVar.getAdMarkup();
        try {
            C13756g c13756g = this.f101562b.get(instanceId);
            if (c13756g == null) {
                this.f101561a.mo94209a(2503, instanceId);
                IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
                this.f101563c.mo93537a(instanceId).onInterstitialAdLoadFailed(instanceId, ironSourceErrorBuildNonExistentInstanceError);
                return;
            }
            if (TextUtils.isEmpty(adMarkup)) {
                c13756g.mo96319c();
            } else {
                c13756g.mo96315a(new InterfaceC13764o.a(IronSourceAES.decode(C14246xa.m98926b().m98928c(), adMarkup)));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial exception " + e3.getMessage());
            IronLog.API.error(ironSourceErrorBuildLoadFailedError.getErrorMessage());
            this.f101563c.mo93537a(instanceId).onInterstitialAdLoadFailed(instanceId, ironSourceErrorBuildLoadFailedError);
        }
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.b
    /* JADX INFO: renamed from: a */
    public void mo96303a(String str) {
        try {
            C13756g c13756g = this.f101562b.get(str);
            if (c13756g != null) {
                c13756g.mo96318b();
                return;
            }
            this.f101561a.mo94209a(2507, str);
            IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
            IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
            this.f101563c.mo93537a(str).onInterstitialAdShowFailed(str, ironSourceErrorBuildNonExistentInstanceError);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", "showInterstitial exception " + e3.getMessage());
            IronLog.API.error(ironSourceErrorBuildShowFailedError.getErrorMessage());
            this.f101563c.mo93537a(str).onInterstitialAdShowFailed(str, ironSourceErrorBuildShowFailedError);
        }
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.b
    /* JADX INFO: renamed from: b */
    public boolean mo96304b(String str) {
        C13756g c13756g = this.f101562b.get(str);
        if (c13756g != null) {
            return c13756g.mo96317a();
        }
        this.f101561a.mo94209a(2500, str);
        return false;
    }
}
