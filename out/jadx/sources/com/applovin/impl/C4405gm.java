package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.network.C5056e;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.gm */
/* JADX INFO: loaded from: classes13.dex */
public class C4405gm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final C5056e f54762h;

    /* JADX INFO: renamed from: i */
    private final AppLovinPostbackListener f54763i;

    /* JADX INFO: renamed from: j */
    private final C5137tm.b f54764j;

    /* JADX INFO: renamed from: com.applovin.impl.gm$a */
    class a implements AppLovinPostbackListener {
        a() {
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i3) {
            C4405gm.this.m48308e();
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            if (C4405gm.this.f54763i != null) {
                C4405gm.this.f54763i.onPostbackSuccess(C4405gm.this.f54762h.m52268f());
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.gm$b */
    /* JADX INFO: loaded from: classes.dex */
    class b extends AbstractC4295dn {

        /* JADX INFO: renamed from: n */
        final String f54766n;

        b(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
            this.f54766n = C4405gm.this.f54762h.m52268f();
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a */
        public void mo47088a(String str, int i3, String str2, Object obj) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Failed to dispatch postback. Error code: " + i3 + " URL: " + this.f54766n);
            }
            if (C4405gm.this.f54763i != null) {
                C4405gm.this.f54763i.onPostbackFailure(this.f54766n, i3);
            }
            if (C4405gm.this.f54762h.m52369t()) {
                this.f60696a.m52079q().m51922a(C4405gm.this.f54762h.m52368s(), this.f54766n, i3, obj, str2, false);
            }
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a */
        public void mo47089a(String str, Object obj, int i3) {
            if (obj instanceof String) {
                for (String str2 : this.f60696a.m52049c(C5097sj.f59015o0)) {
                    if (str2.startsWith(str2)) {
                        String str3 = (String) obj;
                        if (TextUtils.isEmpty(str3)) {
                            continue;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(str3);
                                AbstractC4313e4.m47470c(jSONObject, this.f60696a);
                                AbstractC4313e4.m47468b(jSONObject, this.f60696a);
                                AbstractC4313e4.m47460a(jSONObject, this.f60696a);
                                break;
                            } catch (JSONException unused) {
                            }
                        }
                    }
                }
            }
            if (C4405gm.this.f54763i != null) {
                C4405gm.this.f54763i.onPostbackSuccess(this.f54766n);
            }
            if (C4405gm.this.f54762h.m52369t()) {
                this.f60696a.m52079q().m51922a(C4405gm.this.f54762h.m52368s(), this.f54766n, i3, obj, null, true);
            }
        }
    }

    public C4405gm(C5056e c5056e, C5137tm.b bVar, C5018j c5018j, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", c5018j);
        if (c5056e == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.f54762h = c5056e;
        this.f54763i = appLovinPostbackListener;
        this.f54764j = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m48308e() {
        b bVar = new b(this.f54762h, m54187b());
        bVar.m47370a(this.f54764j);
        m54187b().m52066i0().m52697a(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (StringUtils.isValidString(this.f54762h.m52268f())) {
            if (this.f54762h.m52370u()) {
                m54187b().m52078p0().m50929a(this.f54762h, new a());
                return;
            } else {
                m48308e();
                return;
            }
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52231d(this.f60697b, "Requested URL is not valid; nothing to do...");
        }
        AppLovinPostbackListener appLovinPostbackListener = this.f54763i;
        if (appLovinPostbackListener != null) {
            appLovinPostbackListener.onPostbackFailure(this.f54762h.m52268f(), AppLovinErrorCodes.INVALID_URL);
        }
    }
}
