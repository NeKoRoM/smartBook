package com.json;

import android.content.Context;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.controller.FeaturesManager;
import com.json.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.wu */
/* JADX INFO: loaded from: classes14.dex */
public class C14229wu {

    /* JADX INFO: renamed from: a */
    private final String f104460a;

    /* JADX INFO: renamed from: b */
    private Context f104461b;

    /* JADX INFO: renamed from: c */
    private C14281y8 f104462c;

    /* JADX INFO: renamed from: d */
    private C13583ia f104463d;

    /* JADX INFO: renamed from: e */
    private int f104464e;

    /* JADX INFO: renamed from: f */
    private C13979ra f104465f;

    /* JADX INFO: renamed from: g */
    private int f104466g;

    /* JADX INFO: renamed from: h */
    private int f104467h;

    /* JADX INFO: renamed from: i */
    private final String f104468i = C14229wu.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    private a f104469j;

    /* JADX INFO: renamed from: com.ironsource.wu$a */
    /* JADX INFO: loaded from: classes9.dex */
    protected enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public C14229wu(Context context, C14281y8 c14281y8, C13583ia c13583ia, int i3, C13979ra c13979ra, String str) {
        a aVarM98806h = m98806h();
        this.f104469j = aVarM98806h;
        if (aVarM98806h != a.NOT_ALLOWED) {
            this.f104461b = context;
            this.f104462c = c14281y8;
            this.f104463d = c13583ia;
            this.f104464e = i3;
            this.f104465f = c13979ra;
            this.f104466g = 0;
        }
        this.f104460a = str;
    }

    /* JADX INFO: renamed from: h */
    private a m98806h() {
        this.f104467h = FeaturesManager.getInstance().getInitRecoverTrials();
        Logger.m98226i(this.f104468i, "getInitialState mMaxAllowedTrials: " + this.f104467h);
        if (this.f104467h > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.m98226i(this.f104468i, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    /* JADX INFO: renamed from: j */
    private void m98807j() {
        if (this.f104466g != this.f104467h) {
            this.f104469j = a.NOT_RECOVERED;
            return;
        }
        Logger.m98226i(this.f104468i, "handleRecoveringEndedFailed | Reached max trials");
        this.f104469j = a.NOT_ALLOWED;
        m98809a();
    }

    /* JADX INFO: renamed from: k */
    private void m98808k() {
        m98809a();
        this.f104469j = a.RECOVERED;
    }

    /* JADX INFO: renamed from: a */
    public void m98809a() {
        this.f104461b = null;
        this.f104462c = null;
        this.f104463d = null;
        this.f104465f = null;
    }

    /* JADX INFO: renamed from: a */
    public void m98810a(boolean z2) {
        if (this.f104469j != a.IN_RECOVERING) {
            return;
        }
        if (z2) {
            m98808k();
        } else {
            m98807j();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m98811a(C13947qf.c cVar, C13947qf.b bVar) {
        Logger.m98226i(this.f104468i, "shouldRecoverWebController: ");
        a aVar = this.f104469j;
        if (aVar == a.NOT_ALLOWED) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        }
        if (cVar != C13947qf.c.Native) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        }
        if (bVar == C13947qf.b.Loading || bVar == C13947qf.b.None) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        }
        if (aVar == a.RECOVERED) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | already recovered");
            return false;
        }
        if (aVar == a.IN_RECOVERING) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | currently in recovering");
            return false;
        }
        if (this.f104461b == null || this.f104462c == null || this.f104463d == null) {
            Logger.m98226i(this.f104468i, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        }
        Logger.m98226i(this.f104468i, "shouldRecoverWebController: true | allow recovering ");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public Context m98812b() {
        return this.f104461b;
    }

    /* JADX INFO: renamed from: c */
    public String m98813c() {
        return this.f104460a;
    }

    /* JADX INFO: renamed from: d */
    public C14281y8 m98814d() {
        return this.f104462c;
    }

    /* JADX INFO: renamed from: e */
    public int m98815e() {
        return this.f104464e;
    }

    /* JADX INFO: renamed from: f */
    public C13583ia m98816f() {
        return this.f104463d;
    }

    /* JADX INFO: renamed from: g */
    public C13979ra m98817g() {
        return this.f104465f;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m98818i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C14170v8.h.f104126A0, m98820m());
            jSONObject.put(C14170v8.h.f104128B0, this.f104466g);
            jSONObject.put(C14170v8.h.f104130C0, this.f104467h);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: l */
    public boolean m98819l() {
        return this.f104469j == a.IN_RECOVERING;
    }

    /* JADX INFO: renamed from: m */
    public boolean m98820m() {
        return this.f104469j == a.RECOVERED;
    }

    /* JADX INFO: renamed from: n */
    public void m98821n() {
        a aVar = this.f104469j;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f104466g++;
            Logger.m98226i(this.f104468i, "recoveringStarted - trial number " + this.f104466g);
            this.f104469j = aVar2;
        }
    }
}
