package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.ironsource.rp */
/* JADX INFO: loaded from: classes13.dex */
public class C13994rp extends AbstractC13734m7 {

    /* JADX INFO: renamed from: R */
    private static C13994rp f102894R;

    /* JADX INFO: renamed from: P */
    private String f102895P;

    /* JADX INFO: renamed from: Q */
    private final InterfaceC13800mg f102896Q = C13439el.m94407N().mo94427k();

    private C13994rp() {
        this.f101258H = "outcome";
        this.f101257G = 3;
        this.f101259I = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.f102895P = "";
    }

    /* JADX INFO: renamed from: i */
    public static synchronized C13994rp m97779i() {
        try {
            if (f102894R == null) {
                C13994rp c13994rp = new C13994rp();
                f102894R = c13994rp;
                c13994rp.m96101e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102894R;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: c */
    protected int mo95519c(C13657kb c13657kb) {
        return this.f102896Q.mo95405a(IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected void mo95520d() {
        this.f101260J.add(1000);
        this.f101260J.add(1001);
        this.f101260J.add(1002);
        this.f101260J.add(1003);
        this.f101260J.add(1200);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.f101260J.add(1210);
        this.f101260J.add(1211);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.f101260J.add(1213);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.RV_MEDIATION_LOAD_ERROR));
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected boolean mo95521d(C13657kb c13657kb) {
        int iM95697c = c13657kb.m95697c();
        return iM95697c == 14 || iM95697c == 514 || iM95697c == 515 || iM95697c == 516 || iM95697c == 1003 || iM95697c == 1005 || iM95697c == 1203 || iM95697c == 1010 || iM95697c == 1301 || iM95697c == 1302;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: e */
    protected String mo95522e(int i3) {
        return (i3 == 15 || (i3 >= 300 && i3 < 400)) ? this.f102895P : "";
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: f */
    protected void mo95523f(C13657kb c13657kb) {
        if (c13657kb.m95697c() == 15 || (c13657kb.m95697c() >= 300 && c13657kb.m95697c() < 400)) {
            this.f102895P = c13657kb.m95696b().optString("placement");
        }
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: j */
    protected boolean mo95524j(C13657kb c13657kb) {
        return false;
    }
}
