package com.json.mediationsdk;

import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C14164v2;
import com.json.InterfaceC13699lg;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13797y implements InterfaceC13699lg.b {

    /* JADX INFO: renamed from: a */
    protected AbstractAdapter f102137a;

    /* JADX INFO: renamed from: b */
    protected C14164v2 f102138b;

    /* JADX INFO: renamed from: c */
    private boolean f102139c;

    /* JADX INFO: renamed from: d */
    protected JSONObject f102140d;

    /* JADX INFO: renamed from: e */
    protected String f102141e;

    /* JADX INFO: renamed from: f */
    protected int f102142f;

    /* JADX INFO: renamed from: g */
    protected Long f102143g = null;

    AbstractC13797y(C14164v2 c14164v2, AbstractAdapter abstractAdapter) {
        this.f102138b = c14164v2;
        this.f102137a = abstractAdapter;
        this.f102140d = c14164v2.m98604c();
    }

    /* JADX INFO: renamed from: a */
    private void m96913a(String str, int i3) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, mo96746k() + " " + mo94947c() + " : " + str, i3);
    }

    /* JADX INFO: renamed from: a */
    public void m96914a(String str) {
        m96913a(str, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m96915a(boolean z2) {
        this.f102139c = z2;
    }

    @Override // com.json.InterfaceC13699lg.b
    /* JADX INFO: renamed from: b */
    public int mo94946b() {
        return this.f102138b.m98606e();
    }

    /* JADX INFO: renamed from: b */
    public void m96916b(String str) {
        m96913a(str, 3);
    }

    @Override // com.json.InterfaceC13699lg.b
    /* JADX INFO: renamed from: c */
    public String mo94947c() {
        return this.f102138b.m98607f();
    }

    /* JADX INFO: renamed from: c */
    public void m96917c(String str) {
        this.f102141e = C13748d.m96246b().m96255c(str);
    }

    /* JADX INFO: renamed from: d */
    public abstract IronSource.AD_UNIT mo96745d();

    /* JADX INFO: renamed from: e */
    public Long m96918e() {
        return this.f102143g;
    }

    /* JADX INFO: renamed from: f */
    public String m96919f() {
        return String.format("%s %s", m96922i(), Integer.valueOf(hashCode()));
    }

    /* JADX INFO: renamed from: g */
    public int m96920g() {
        return this.f102138b.m98605d();
    }

    /* JADX INFO: renamed from: h */
    public boolean m96921h() {
        return this.f102139c;
    }

    /* JADX INFO: renamed from: i */
    public String m96922i() {
        return this.f102138b.m98609h().isMultipleInstances() ? this.f102138b.m98609h().getProviderTypeForReflection() : this.f102138b.m98609h().getProviderName();
    }

    /* JADX INFO: renamed from: j */
    public String m96923j() {
        return this.f102138b.m98608g();
    }

    /* JADX INFO: renamed from: k */
    public abstract String mo96746k();

    /* JADX INFO: renamed from: l */
    public int mo96747l() {
        return 1;
    }

    /* JADX INFO: renamed from: m */
    public Map<String, Object> m96924m() {
        HashMap map = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f102137a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f102137a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            map.put("spId", this.f102138b.m98610i());
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f102138b.m98602a());
            map.put("instanceType", Integer.valueOf(m96927p() ? 2 : 1));
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(mo96747l()));
            if (!TextUtils.isEmpty(this.f102141e)) {
                map.put("dynamicDemandSource", this.f102141e);
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + mo94947c() + ")", th);
        }
        return map;
    }

    /* JADX INFO: renamed from: n */
    public int m96925n() {
        return this.f102142f;
    }

    /* JADX INFO: renamed from: o */
    public boolean m96926o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.f102137a.isUsingActivityBeforeImpression(mo96745d())) {
                return false;
            }
            ironLog.verbose(mo94947c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th.getLocalizedMessage());
            return true;
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m96927p() {
        return this.f102138b.m98611j();
    }

    /* JADX INFO: renamed from: q */
    public void mo96906q() {
        try {
            AbstractAdapter abstractAdapter = this.f102137a;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.f102138b.m98603b(), this.f102140d);
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error("exception - " + th.getMessage());
        }
        this.f102137a = null;
    }

    /* JADX INFO: renamed from: r */
    public boolean m96928r() {
        if (m96926o()) {
            return false;
        }
        return m96927p() || m96929s();
    }

    /* JADX INFO: renamed from: s */
    public boolean m96929s() {
        return this.f102138b.m98612k();
    }
}
