package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.gg */
/* JADX INFO: loaded from: classes8.dex */
public class C4399gg implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4750n8 f54723d = new InterfaceC4750n8() { // from class: com.applovin.impl.rx
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4399gg.m48284b();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private InterfaceC4575l8 f54724a;

    /* JADX INFO: renamed from: b */
    private AbstractC4404gl f54725b;

    /* JADX INFO: renamed from: c */
    private boolean f54726c;

    /* JADX INFO: renamed from: a */
    private static C4177ah m48282a(C4177ah c4177ah) {
        c4177ah.m46093f(0);
        return c4177ah;
    }

    /* JADX INFO: renamed from: b */
    private boolean m48283b(InterfaceC4538k8 interfaceC4538k8) {
        C4473ig c4473ig = new C4473ig();
        if (c4473ig.m48818a(interfaceC4538k8, true) && (c4473ig.f55217b & 2) == 2) {
            int iMin = Math.min(c4473ig.f55224i, 8);
            C4177ah c4177ah = new C4177ah(iMin);
            interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, iMin);
            if (C5271x8.m53766c(m48282a(c4177ah))) {
                this.f54725b = new C5271x8();
            } else if (C4336er.m47697c(m48282a(c4177ah))) {
                this.f54725b = new C4336er();
            } else if (C5094sg.m52513b(m48282a(c4177ah))) {
                this.f54725b = new C5094sg();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4501j8[] m48284b() {
        return new InterfaceC4501j8[]{new C4399gg()};
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        AbstractC4198b1.m46368b(this.f54724a);
        if (this.f54725b == null) {
            if (!m48283b(interfaceC4538k8)) {
                throw C4250ch.m46849a("Failed to determine bitstream type", null);
            }
            interfaceC4538k8.mo45807b();
        }
        if (!this.f54726c) {
            InterfaceC4883qo interfaceC4883qoMo46151a = this.f54724a.mo46151a(0, 1);
            this.f54724a.mo46164c();
            this.f54725b.m48300a(this.f54724a, interfaceC4883qoMo46151a);
            this.f54726c = true;
        }
        return this.f54725b.m48297a(interfaceC4538k8, c5132th);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        AbstractC4404gl abstractC4404gl = this.f54725b;
        if (abstractC4404gl != null) {
            abstractC4404gl.m48299a(j3, j4);
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f54724a = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        try {
            return m48283b(interfaceC4538k8);
        } catch (C4250ch unused) {
            return false;
        }
    }
}
