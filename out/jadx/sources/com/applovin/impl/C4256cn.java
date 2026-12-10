package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;

/* JADX INFO: renamed from: com.applovin.impl.cn */
/* JADX INFO: loaded from: classes13.dex */
class C4256cn extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final AbstractC4335eq f53709h;

    /* JADX INFO: renamed from: i */
    private final AppLovinAdLoadListener f53710i;

    C4256cn(AbstractC4335eq abstractC4335eq, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskRenderVastAd", c5018j);
        this.f53710i = appLovinAdLoadListener;
        this.f53709h = abstractC4335eq;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Rendering VAST ad...");
        }
        int size = this.f53709h.m47687a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String strM50168a = "";
        C4519jq c4519jqM49141a = null;
        C4768nq c4768nqM50320a = null;
        C4298dq c4298dqM47386a = null;
        C4261cq c4261cqM47017a = null;
        String strM50168a2 = "";
        for (C4337es c4337es : this.f53709h.m47687a()) {
            C4337es c4337esM47705b = c4337es.m47705b(AbstractC4731mq.m50181b(c4337es) ? "Wrapper" : "InLine");
            if (c4337esM47705b != null) {
                C4337es c4337esM47705b2 = c4337esM47705b.m47705b("AdSystem");
                if (c4337esM47705b2 != null) {
                    c4519jqM49141a = C4519jq.m49141a(c4337esM47705b2, c4519jqM49141a, this.f60696a);
                }
                strM50168a = AbstractC4731mq.m50168a(c4337esM47705b, "AdTitle", strM50168a);
                strM50168a2 = AbstractC4731mq.m50168a(c4337esM47705b, "Description", strM50168a2);
                AbstractC4731mq.m50173a(c4337esM47705b.m47703a("Impression"), hashSet, this.f53709h, this.f60696a);
                C4337es c4337esM47707c = c4337esM47705b.m47707c("ViewableImpression");
                if (c4337esM47707c != null) {
                    AbstractC4731mq.m50173a(c4337esM47707c.m47703a("Viewable"), hashSet, this.f53709h, this.f60696a);
                }
                C4337es c4337esM47705b3 = c4337esM47705b.m47705b("AdVerifications");
                if (c4337esM47705b3 != null) {
                    c4261cqM47017a = C4261cq.m47017a(c4337esM47705b3, c4261cqM47017a, this.f53709h, this.f60696a);
                }
                AbstractC4731mq.m50173a(c4337esM47705b.m47703a("Error"), hashSet2, this.f53709h, this.f60696a);
                C4337es c4337esM47707c2 = c4337esM47705b.m47707c("Creatives");
                if (c4337esM47707c2 != null) {
                    for (C4337es c4337es2 : c4337esM47707c2.m47706b()) {
                        C4337es c4337esM47707c3 = c4337es2.m47707c("Linear");
                        if (c4337esM47707c3 != null) {
                            c4768nqM50320a = C4768nq.m50320a(c4337esM47707c3, c4768nqM50320a, this.f53709h, this.f60696a);
                        } else {
                            C4337es c4337esM47705b4 = c4337es2.m47705b("CompanionAds");
                            if (c4337esM47705b4 != null) {
                                C4337es c4337esM47705b5 = c4337esM47705b4.m47705b("Companion");
                                if (c4337esM47705b5 != null) {
                                    c4298dqM47386a = C4298dq.m47386a(c4337esM47705b5, c4298dqM47386a, this.f53709h, this.f60696a);
                                }
                            } else if (C5030n.m52216a()) {
                                this.f60698c.m52230b(this.f60697b, "Received and will skip rendering for an unidentified creative: " + c4337es2);
                            }
                        }
                    }
                }
            } else if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Did not find wrapper or inline response for node: " + c4337es);
            }
        }
        C4186aq c4186aqM46310a = new C4186aq.b().m46306a(this.f60696a).m46309a(this.f53709h.m47688b()).m46313b(this.f53709h.m47691e()).m46301a(this.f53709h.m47689c()).m46311b(strM50168a).m46307a(strM50168a2).m46304a(c4519jqM49141a).m46305a(c4768nqM50320a).m46303a(c4298dqM47386a).m46302a(c4261cqM47017a).m46312b(hashSet).m46302a(c4261cqM47017a).m46308a(hashSet2).m46310a();
        EnumC4372fq enumC4372fqM50182c = AbstractC4731mq.m50182c(c4186aqM46310a);
        if (enumC4372fqM50182c != null) {
            AbstractC4731mq.m50171a(this.f53709h, this.f53710i, enumC4372fqM50182c, -6, this.f60696a);
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finished rendering VAST ad: " + c4186aqM46310a);
        }
        c4186aqM46310a.getAdEventTracker().m49565e();
        this.f60696a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4294dm(c4186aqM46310a, this.f60696a, this.f53710i), C5137tm.b.CACHING);
    }
}
