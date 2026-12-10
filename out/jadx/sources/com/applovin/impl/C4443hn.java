package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.json.C13293am;

/* JADX INFO: renamed from: com.applovin.impl.hn */
/* JADX INFO: loaded from: classes7.dex */
class C4443hn extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final AbstractC4335eq f54982h;

    /* JADX INFO: renamed from: i */
    private final AppLovinAdLoadListener f54983i;

    /* JADX INFO: renamed from: com.applovin.impl.hn$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, C4337es c4337es) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to resolve VAST wrapper. Server returned " + i3);
            }
            C4443hn.this.m48587a(i3);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, C4337es c4337es, int i3) {
            this.f60696a.m52066i0().m52697a(AbstractC5359zm.m54514a(c4337es, C4443hn.this.f54982h, C4443hn.this.f54983i, C4443hn.this.f60696a));
        }
    }

    C4443hn(AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskResolveVastWrapper", c5018j);
        this.f54983i = appLovinAdLoadListener;
        this.f54982h = abstractC4335eq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48587a(int i3) {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Failed to resolve VAST wrapper due to error code " + i3);
        }
        if (i3 != -1009) {
            AbstractC4731mq.m50171a(this.f54982h, this.f54983i, i3 == -1001 ? EnumC4372fq.TIMED_OUT : EnumC4372fq.GENERAL_WRAPPER_ERROR, i3, this.f60696a);
            return;
        }
        AppLovinAdLoadListener appLovinAdLoadListener = this.f54983i;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(i3);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String strM50167a = AbstractC4731mq.m50167a(this.f54982h);
        if (!StringUtils.isValidString(strM50167a)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Resolving VAST failed. Could not find resolution URL");
            }
            m48587a(-1);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Resolving VAST ad with depth " + this.f54982h.m47690d() + " at " + strM50167a);
        }
        try {
            this.f60696a.m52066i0().m52697a(new a(C5052a.m52259a(this.f60696a).mo52290b(strM50167a).mo52294c(C13293am.f99294a).mo52283a(C4337es.f54302f).mo52281a(((Integer) this.f60696a.m52027a(C5097sj.f58798K4)).intValue()).mo52293c(((Integer) this.f60696a.m52027a(C5097sj.f58805L4)).intValue()).mo52287a(false).mo52288a(), this.f60696a));
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Unable to resolve VAST wrapper", th);
            }
            m48587a(-1);
        }
    }
}
