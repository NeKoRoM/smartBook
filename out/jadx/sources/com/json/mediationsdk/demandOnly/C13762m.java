package com.json.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.json.C13290aj;
import com.json.C13582i9;
import com.json.C14164v2;
import com.json.adapters.ironsource.IronSourceLoadParameters;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.m */
/* JADX INFO: loaded from: classes8.dex */
public class C13762m {

    /* JADX INFO: renamed from: a */
    protected AbstractAdapter f101638a;

    /* JADX INFO: renamed from: b */
    protected C14164v2 f101639b;

    /* JADX INFO: renamed from: c */
    protected JSONObject f101640c;

    /* JADX INFO: renamed from: d */
    private a f101641d;

    /* JADX INFO: renamed from: e */
    private Timer f101642e;

    /* JADX INFO: renamed from: f */
    long f101643f;

    /* JADX INFO: renamed from: g */
    protected String f101644g;

    /* JADX INFO: renamed from: h */
    protected JSONObject f101645h;

    /* JADX INFO: renamed from: i */
    protected List<String> f101646i;

    /* JADX INFO: renamed from: j */
    protected String f101647j;

    /* JADX INFO: renamed from: k */
    private final Object f101648k = new Object();

    /* JADX INFO: renamed from: l */
    private final Object f101649l = new Object();

    /* JADX INFO: renamed from: m */
    protected final IronSource.AD_UNIT f101650m;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.m$a */
    /* JADX INFO: loaded from: classes11.dex */
    protected enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public C13762m(C14164v2 c14164v2, AbstractAdapter abstractAdapter) {
        this.f101639b = c14164v2;
        this.f101650m = c14164v2.m98603b();
        this.f101638a = abstractAdapter;
        JSONObject jSONObjectM98604c = c14164v2.m98604c();
        this.f101640c = jSONObjectM98604c;
        try {
            jSONObjectM98604c.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        this.f101641d = a.NOT_LOADED;
        this.f101642e = null;
        this.f101644g = "";
        this.f101645h = null;
        this.f101646i = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    a m96356a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f101648k) {
            try {
                aVar2 = this.f101641d;
                if (Arrays.asList(aVarArr).contains(this.f101641d)) {
                    m96364b(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar2;
    }

    /* JADX INFO: renamed from: a */
    public void m96357a(String str) {
        this.f101644g = str;
    }

    /* JADX INFO: renamed from: a */
    protected void m96358a(List<String> list, String str, int i3, String str2, String str3) {
        Iterator it = ((List) C13290aj.m93545a((ArrayList) list, new ArrayList())).iterator();
        while (it.hasNext()) {
            C13748d.m96246b().m96252a(str3, str, C13748d.m96246b().m96250a((String) it.next(), str, i3, str2, "", "", "", ""));
        }
    }

    /* JADX INFO: renamed from: a */
    void m96359a(TimerTask timerTask) {
        synchronized (this.f101649l) {
            m96375p();
            Timer timer = new Timer();
            this.f101642e = timer;
            timer.schedule(timerTask, this.f101643f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96360a(JSONObject jSONObject) {
        this.f101645h = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m96361a(boolean z2) {
        try {
            this.f101640c.put("isOneFlow", z2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.verbose("Can't set isOneFlow = " + z2 + ". Error: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m96362a(a aVar) {
        boolean z2;
        synchronized (this.f101648k) {
            z2 = this.f101641d == aVar;
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    boolean m96363a(a aVar, a aVar2) {
        synchronized (this.f101648k) {
            try {
                if (this.f101641d != aVar) {
                    return false;
                }
                m96364b(aVar2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m96364b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f101639b.m98607f() + ": current state=" + this.f101641d + ", new state=" + aVar);
        synchronized (this.f101648k) {
            this.f101641d = aVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96365b(String str) {
        this.f101647j = C13748d.m96246b().m96255c(str);
    }

    /* JADX INFO: renamed from: f */
    public C14164v2 m96366f() {
        return this.f101639b;
    }

    /* JADX INFO: renamed from: g */
    public String m96367g() {
        return this.f101644g;
    }

    /* JADX INFO: renamed from: h */
    public String m96368h() {
        return this.f101639b.m98607f();
    }

    /* JADX INFO: renamed from: i */
    public int m96369i() {
        return this.f101639b.m98605d();
    }

    /* JADX INFO: renamed from: j */
    public Map<String, Object> mo96297j() {
        HashMap map = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f101638a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f101638a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            map.put("spId", this.f101639b.m98610i());
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f101639b.m98602a());
            map.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            map.put("instanceType", Integer.valueOf(this.f101639b.m98605d()));
            if (!TextUtils.isEmpty(this.f101644g)) {
                map.put("auctionId", this.f101644g);
            }
            JSONObject jSONObject = this.f101645h;
            if (jSONObject != null && jSONObject.length() > 0) {
                map.put("genericParams", this.f101645h);
            }
            if (!TextUtils.isEmpty(this.f101647j)) {
                map.put("dynamicDemandSource", this.f101647j);
            }
            if (m96374o()) {
                map.put("isOneFlow", 1);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + m96368h() + ")", e3);
        }
        return map;
    }

    /* JADX INFO: renamed from: k */
    String m96370k() {
        a aVar = this.f101641d;
        return aVar == null ? "null" : aVar.toString();
    }

    /* JADX INFO: renamed from: l */
    public String m96371l() {
        return this.f101639b.m98610i();
    }

    /* JADX INFO: renamed from: m */
    public List<String> m96372m() {
        return this.f101646i;
    }

    /* JADX INFO: renamed from: n */
    public boolean m96373n() {
        return this.f101639b.m98611j();
    }

    /* JADX INFO: renamed from: o */
    public boolean m96374o() {
        return this.f101640c.optBoolean("isOneFlow", false);
    }

    /* JADX INFO: renamed from: p */
    void m96375p() {
        synchronized (this.f101649l) {
            try {
                Timer timer = this.f101642e;
                if (timer != null) {
                    timer.cancel();
                    this.f101642e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
