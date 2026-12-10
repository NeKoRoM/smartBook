package com.applovin.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.i */
/* JADX INFO: loaded from: classes9.dex */
public final class C4456i implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4750n8 f55023d = new InterfaceC4750n8() { // from class: com.applovin.impl.dy
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4456i.m48617b();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final C4492j f55024a = new C4492j();

    /* JADX INFO: renamed from: b */
    private final C4177ah f55025b = new C4177ah(2786);

    /* JADX INFO: renamed from: c */
    private boolean f55026c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4501j8[] m48617b() {
        return new InterfaceC4501j8[]{new C4456i()};
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        int iMo45800a = interfaceC4538k8.mo45800a(this.f55025b.m46087c(), 0, 2786);
        if (iMo45800a == -1) {
            return -1;
        }
        this.f55025b.m46093f(0);
        this.f55025b.m46091e(iMo45800a);
        if (!this.f55026c) {
            this.f55024a.mo45851a(0L, 4);
            this.f55026c = true;
        }
        this.f55024a.mo45852a(this.f55025b);
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f55026c = false;
        this.f55024a.mo45850a();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f55024a.mo45853a(interfaceC4575l8, new InterfaceC4297dp.d(0, 1));
        interfaceC4575l8.mo46164c();
        interfaceC4575l8.mo46156a(new InterfaceC4476ij.b(C16907C.TIME_UNSET));
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        C4177ah c4177ah = new C4177ah(10);
        int i3 = 0;
        while (true) {
            interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 10);
            c4177ah.m46093f(0);
            if (c4177ah.m46114z() != 4801587) {
                break;
            }
            c4177ah.m46095g(3);
            int iM46110v = c4177ah.m46110v();
            i3 += iM46110v + 10;
            interfaceC4538k8.mo45810c(iM46110v);
        }
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c(i3);
        int i4 = i3;
        while (true) {
            int i5 = 0;
            while (true) {
                interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 6);
                c4177ah.m46093f(0);
                if (c4177ah.m46074C() != 2935) {
                    break;
                }
                i5++;
                if (i5 >= 4) {
                    return true;
                }
                int iM49148a = AbstractC4529k.m49148a(c4177ah.m46087c());
                if (iM49148a == -1) {
                    return false;
                }
                interfaceC4538k8.mo45810c(iM49148a - 6);
            }
            interfaceC4538k8.mo45807b();
            i4++;
            if (i4 - i3 >= 8192) {
                return false;
            }
            interfaceC4538k8.mo45810c(i4);
        }
    }
}
