package com.json;

import com.json.mediationsdk.logger.IronLog;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.a7 */
/* JADX INFO: loaded from: classes11.dex */
class C12912a7 extends C13575i2 {
    C12912a7(C13501g2 c13501g2, @NotNull InterfaceC14256xk interfaceC14256xk) {
        super(c13501g2, interfaceC14256xk);
    }

    /* JADX INFO: renamed from: n */
    private boolean m90687n() {
        return m95293b().m94771b() > 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m90688p() {
        return m95293b().m94773d() >= 0;
    }

    /* JADX INFO: renamed from: l */
    void m90689l() {
        if (m90691o()) {
            IronLog.INTERNAL.verbose();
            m95299i();
        }
    }

    /* JADX INFO: renamed from: m */
    void m90690m() {
        if (m90691o()) {
            IronLog.INTERNAL.verbose();
            m95299i();
        }
    }

    /* JADX INFO: renamed from: o */
    boolean m90691o() {
        return m95293b().m94770a() == C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW;
    }

    /* JADX INFO: renamed from: q */
    void m90692q() {
        if (m90691o() && m95294d()) {
            IronLog.INTERNAL.verbose();
            m95292a(m95293b().m94772c());
        }
    }

    /* JADX INFO: renamed from: r */
    void m90693r() {
        if (!m90687n()) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
        } else if (m90691o() && m90688p()) {
            IronLog.INTERNAL.verbose();
            m95292a(m95293b().m94773d());
        }
    }
}
