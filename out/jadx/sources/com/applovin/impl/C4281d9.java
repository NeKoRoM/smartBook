package com.applovin.impl;

import android.net.Uri;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.d9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C4281d9 implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: q */
    public static final InterfaceC4750n8 f53918q = new InterfaceC4750n8() { // from class: com.applovin.impl.wu
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4281d9.m47252d();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: f */
    private InterfaceC4575l8 f53924f;

    /* JADX INFO: renamed from: h */
    private boolean f53926h;

    /* JADX INFO: renamed from: i */
    private long f53927i;

    /* JADX INFO: renamed from: j */
    private int f53928j;

    /* JADX INFO: renamed from: k */
    private int f53929k;

    /* JADX INFO: renamed from: l */
    private int f53930l;

    /* JADX INFO: renamed from: m */
    private long f53931m;

    /* JADX INFO: renamed from: n */
    private boolean f53932n;

    /* JADX INFO: renamed from: o */
    private C4934s1 f53933o;

    /* JADX INFO: renamed from: p */
    private C5326yq f53934p;

    /* JADX INFO: renamed from: a */
    private final C4177ah f53919a = new C4177ah(4);

    /* JADX INFO: renamed from: b */
    private final C4177ah f53920b = new C4177ah(9);

    /* JADX INFO: renamed from: c */
    private final C4177ah f53921c = new C4177ah(11);

    /* JADX INFO: renamed from: d */
    private final C4177ah f53922d = new C4177ah();

    /* JADX INFO: renamed from: e */
    private final C4328ej f53923e = new C4328ej();

    /* JADX INFO: renamed from: g */
    private int f53925g = 1;

    /* JADX INFO: renamed from: b */
    private C4177ah m47247b(InterfaceC4538k8 interfaceC4538k8) {
        if (this.f53930l > this.f53922d.m46084b()) {
            C4177ah c4177ah = this.f53922d;
            c4177ah.m46082a(new byte[Math.max(c4177ah.m46084b() * 2, this.f53930l)], 0);
        } else {
            this.f53922d.m46093f(0);
        }
        this.f53922d.m46091e(this.f53930l);
        interfaceC4538k8.mo45813d(this.f53922d.m46087c(), 0, this.f53930l);
        return this.f53922d;
    }

    /* JADX INFO: renamed from: b */
    private void m47248b() {
        if (this.f53932n) {
            return;
        }
        this.f53924f.mo46156a(new InterfaceC4476ij.b(C16907C.TIME_UNSET));
        this.f53932n = true;
    }

    /* JADX INFO: renamed from: c */
    private long m47249c() {
        if (this.f53926h) {
            return this.f53927i + this.f53931m;
        }
        if (this.f53923e.m47651a() == C16907C.TIME_UNSET) {
            return 0L;
        }
        return this.f53931m;
    }

    /* JADX INFO: renamed from: c */
    private boolean m47250c(InterfaceC4538k8 interfaceC4538k8) {
        if (!interfaceC4538k8.mo45804a(this.f53920b.m46087c(), 0, 9, true)) {
            return false;
        }
        this.f53920b.m46093f(0);
        this.f53920b.m46095g(4);
        int iM46111w = this.f53920b.m46111w();
        boolean z2 = (iM46111w & 4) != 0;
        boolean z3 = (iM46111w & 1) != 0;
        if (z2 && this.f53933o == null) {
            this.f53933o = new C4934s1(this.f53924f.mo46151a(8, 1));
        }
        if (z3 && this.f53934p == null) {
            this.f53934p = new C5326yq(this.f53924f.mo46151a(9, 2));
        }
        this.f53924f.mo46164c();
        this.f53928j = this.f53920b.m46098j() - 5;
        this.f53925g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: d */
    private boolean m47251d(InterfaceC4538k8 interfaceC4538k8) {
        boolean zM53877a;
        boolean z2;
        long j3;
        long jM47249c = m47249c();
        int i3 = this.f53929k;
        if (i3 == 8 && this.f53933o != null) {
            m47248b();
            zM53877a = this.f53933o.m53877a(m47247b(interfaceC4538k8), jM47249c);
        } else {
            if (i3 != 9 || this.f53934p == null) {
                if (i3 != 18 || this.f53932n) {
                    interfaceC4538k8.mo45802a(this.f53930l);
                    zM53877a = false;
                    z2 = false;
                } else {
                    zM53877a = this.f53923e.m53877a(m47247b(interfaceC4538k8), jM47249c);
                    long jM47651a = this.f53923e.m47651a();
                    if (jM47651a != C16907C.TIME_UNSET) {
                        this.f53924f.mo46156a(new C4578lb(this.f53923e.m47654b(), this.f53923e.m47655c(), jM47651a));
                        this.f53932n = true;
                    }
                }
                if (!this.f53926h && zM53877a) {
                    this.f53926h = true;
                    if (this.f53923e.m47651a() == C16907C.TIME_UNSET) {
                        j3 = -this.f53931m;
                    } else {
                        j3 = 0;
                    }
                    this.f53927i = j3;
                }
                this.f53928j = 4;
                this.f53925g = 2;
                return z2;
            }
            m47248b();
            zM53877a = this.f53934p.m53877a(m47247b(interfaceC4538k8), jM47249c);
        }
        z2 = true;
        if (!this.f53926h) {
            this.f53926h = true;
            if (this.f53923e.m47651a() == C16907C.TIME_UNSET) {
                j3 = -this.f53931m;
            } else {
                j3 = 0;
            }
            this.f53927i = j3;
        }
        this.f53928j = 4;
        this.f53925g = 2;
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC4501j8[] m47252d() {
        return new InterfaceC4501j8[]{new C4281d9()};
    }

    /* JADX INFO: renamed from: e */
    private boolean m47253e(InterfaceC4538k8 interfaceC4538k8) {
        if (!interfaceC4538k8.mo45804a(this.f53921c.m46087c(), 0, 11, true)) {
            return false;
        }
        this.f53921c.m46093f(0);
        this.f53929k = this.f53921c.m46111w();
        this.f53930l = this.f53921c.m46114z();
        this.f53931m = this.f53921c.m46114z();
        this.f53931m = (((long) (this.f53921c.m46111w() << 24)) | this.f53931m) * 1000;
        this.f53921c.m46095g(3);
        this.f53925g = 4;
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m47255f(InterfaceC4538k8 interfaceC4538k8) {
        interfaceC4538k8.mo45802a(this.f53928j);
        this.f53928j = 0;
        this.f53925g = 3;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        AbstractC4198b1.m46368b(this.f53924f);
        while (true) {
            int i3 = this.f53925g;
            if (i3 != 1) {
                if (i3 == 2) {
                    m47255f(interfaceC4538k8);
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m47251d(interfaceC4538k8)) {
                        return 0;
                    }
                } else if (!m47253e(interfaceC4538k8)) {
                    return -1;
                }
            } else if (!m47250c(interfaceC4538k8)) {
                return -1;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        if (j3 == 0) {
            this.f53925g = 1;
            this.f53926h = false;
        } else {
            this.f53925g = 3;
        }
        this.f53928j = 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f53924f = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        interfaceC4538k8.mo45811c(this.f53919a.m46087c(), 0, 3);
        this.f53919a.m46093f(0);
        if (this.f53919a.m46114z() != 4607062) {
            return false;
        }
        interfaceC4538k8.mo45811c(this.f53919a.m46087c(), 0, 2);
        this.f53919a.m46093f(0);
        if ((this.f53919a.m46074C() & IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) != 0) {
            return false;
        }
        interfaceC4538k8.mo45811c(this.f53919a.m46087c(), 0, 4);
        this.f53919a.m46093f(0);
        int iM46098j = this.f53919a.m46098j();
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c(iM46098j);
        interfaceC4538k8.mo45811c(this.f53919a.m46087c(), 0, 4);
        this.f53919a.m46093f(0);
        return this.f53919a.m46098j() == 0;
    }
}
