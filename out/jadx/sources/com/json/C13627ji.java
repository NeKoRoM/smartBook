package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.ironsource.ji */
/* JADX INFO: loaded from: classes14.dex */
public class C13627ji extends AbstractC13734m7 {

    /* JADX INFO: renamed from: R */
    private static C13627ji f100829R;

    /* JADX INFO: renamed from: P */
    private String f100830P;

    /* JADX INFO: renamed from: Q */
    private final InterfaceC13800mg f100831Q = C13439el.m94407N().mo94427k();

    private C13627ji() {
        this.f101258H = "ironbeast";
        this.f101257G = 2;
        this.f101259I = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.f100830P = "";
    }

    /* JADX INFO: renamed from: i */
    public static synchronized C13627ji m95518i() {
        try {
            if (f100829R == null) {
                C13627ji c13627ji = new C13627ji();
                f100829R = c13627ji;
                c13627ji.m96101e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f100829R;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: c */
    protected int mo95519c(C13657kb c13657kb) {
        InterfaceC13800mg interfaceC13800mg;
        IronSource.AD_UNIT ad_unit;
        int iM96102f = m96102f(c13657kb.m95697c());
        if (iM96102f == AbstractC13734m7.e.BANNER.m96109a()) {
            interfaceC13800mg = this.f100831Q;
            ad_unit = IronSource.AD_UNIT.BANNER;
        } else if (iM96102f == AbstractC13734m7.e.NATIVE_AD.m96109a()) {
            interfaceC13800mg = this.f100831Q;
            ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        } else {
            interfaceC13800mg = this.f100831Q;
            ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        }
        return interfaceC13800mg.mo95405a(ad_unit);
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected void mo95520d() {
        this.f101260J.add(2001);
        this.f101260J.add(2002);
        this.f101260J.add(2003);
        this.f101260J.add(2004);
        this.f101260J.add(2200);
        this.f101260J.add(2213);
        this.f101260J.add(2211);
        this.f101260J.add(2212);
        this.f101260J.add(3001);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_LOAD_ERROR));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_RELOAD));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS));
        this.f101260J.add(3002);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD));
        this.f101260J.add(3005);
        this.f101260J.add(3300);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS));
        this.f101260J.add(3009);
        this.f101260J.add(4001);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.NT_CALLBACK_LOAD_ERROR));
        this.f101260J.add(4002);
        this.f101260J.add(4005);
        this.f101260J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.f101260J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_SHOW));
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: d */
    protected boolean mo95521d(C13657kb c13657kb) {
        int iM95697c = c13657kb.m95697c();
        return iM95697c == 2004 || iM95697c == 2005 || iM95697c == 2204 || iM95697c == 2301 || iM95697c == 2300 || iM95697c == 3009 || iM95697c == 3502 || iM95697c == 3501 || iM95697c == 4005 || iM95697c == 4009 || iM95697c == 4502 || iM95697c == 4501;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: e */
    protected String mo95522e(int i3) {
        return this.f100830P;
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: f */
    protected void mo95523f(C13657kb c13657kb) {
        this.f100830P = c13657kb.m95696b().optString("placement");
    }

    @Override // com.json.AbstractC13734m7
    /* JADX INFO: renamed from: j */
    protected boolean mo95524j(C13657kb c13657kb) {
        return false;
    }
}
