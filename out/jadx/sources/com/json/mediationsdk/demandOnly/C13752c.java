package com.json.mediationsdk.demandOnly;

import com.json.C13827n6;
import com.json.C14246xa;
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

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.c */
/* JADX INFO: loaded from: classes12.dex */
public class C13752c implements InterfaceC13758i.a {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap<String, C13753d> f101509a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private InterfaceC13391da f101510b;

    public C13752c(List<NetworkSettings> list, C13827n6 c13827n6, String str, String str2, InterfaceC13391da interfaceC13391da) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean zM97081l = c13827n6.m97081l();
        this.f101510b = interfaceC13391da;
        C13767e c13767e = new C13767e(new C13768f(c13827n6.m97073d(), sessionId));
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter abstractAdapterM96232a = C13747c.m96225b().m96232a(networkSettings, networkSettings.getBannerSettings(), true);
                if (abstractAdapterM96232a != null) {
                    C13753d c13753d = new C13753d(str, str2, networkSettings, c13827n6.m97071b(), abstractAdapterM96232a, c13767e);
                    c13753d.m96361a(zM97081l);
                    this.f101509a.put(c13753d.m96371l(), c13753d);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.a
    /* JADX INFO: renamed from: a */
    public void mo96279a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C13753d c13753d = this.f101509a.get(str);
        if (c13753d != null) {
            c13753d.m96295a(iSDemandOnlyBannerLayout);
            return;
        }
        this.f101510b.mo94209a(3503, str);
        IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
        IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
        iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorBuildNonExistentInstanceError);
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.a
    /* JADX INFO: renamed from: a */
    public void mo96280a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        C13753d c13753d = this.f101509a.get(str);
        if (c13753d != null) {
            c13753d.m96296a(iSDemandOnlyBannerLayout, new InterfaceC13764o.a(IronSourceAES.decode(C14246xa.m98926b().m98928c(), str2)));
            return;
        }
        this.f101510b.mo94209a(3503, str);
        IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
        IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
        iSDemandOnlyBannerLayout.getListener().m95830a(str, ironSourceErrorBuildNonExistentInstanceError);
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13758i.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo96281a(String str) {
        C13753d c13753d = this.f101509a.get(str);
        if (c13753d != null) {
            c13753d.m96299r();
            return;
        }
        this.f101510b.mo94209a(IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY, str);
        IronLog.API.error(ErrorBuilder.buildNonExistentInstanceError("Banner").getErrorMessage());
    }
}
