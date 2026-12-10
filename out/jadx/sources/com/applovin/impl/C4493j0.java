package com.applovin.impl;

import android.net.Uri;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.j0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C4493j0 implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC4750n8 f55326m = new InterfaceC4750n8() { // from class: com.applovin.impl.oy
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4493j0.m48887b();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f55327a;

    /* JADX INFO: renamed from: b */
    private final C4530k0 f55328b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f55329c;

    /* JADX INFO: renamed from: d */
    private final C4177ah f55330d;

    /* JADX INFO: renamed from: e */
    private final C5353zg f55331e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4575l8 f55332f;

    /* JADX INFO: renamed from: g */
    private long f55333g;

    /* JADX INFO: renamed from: h */
    private long f55334h;

    /* JADX INFO: renamed from: i */
    private int f55335i;

    /* JADX INFO: renamed from: j */
    private boolean f55336j;

    /* JADX INFO: renamed from: k */
    private boolean f55337k;

    /* JADX INFO: renamed from: l */
    private boolean f55338l;

    public C4493j0() {
        this(0);
    }

    public C4493j0(int i3) {
        this.f55327a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f55328b = new C4530k0(true);
        this.f55329c = new C4177ah(C13781a.f101803n);
        this.f55335i = -1;
        this.f55334h = -1L;
        C4177ah c4177ah = new C4177ah(10);
        this.f55330d = c4177ah;
        this.f55331e = new C5353zg(c4177ah.m46087c());
    }

    /* JADX INFO: renamed from: a */
    private static int m48883a(int i3, long j3) {
        return (int) ((((long) (i3 * 8)) * 1000000) / j3);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4476ij m48884a(long j3, boolean z2) {
        return new C4783o4(j3, this.f55334h, m48883a(this.f55335i, this.f55328b.m49171d()), this.f55335i, z2);
    }

    /* JADX INFO: renamed from: b */
    private void m48885b(long j3, boolean z2) {
        if (this.f55338l) {
            return;
        }
        boolean z3 = (this.f55327a & 1) != 0 && this.f55335i > 0;
        if (z3 && this.f55328b.m49171d() == C16907C.TIME_UNSET && !z2) {
            return;
        }
        if (!z3 || this.f55328b.m49171d() == C16907C.TIME_UNSET) {
            this.f55332f.mo46156a(new InterfaceC4476ij.b(C16907C.TIME_UNSET));
        } else {
            this.f55332f.mo46156a(m48884a(j3, (this.f55327a & 2) != 0));
        }
        this.f55338l = true;
    }

    /* JADX INFO: renamed from: b */
    private void m48886b(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        if (this.f55336j) {
            return;
        }
        this.f55335i = -1;
        interfaceC4538k8.mo45807b();
        long j3 = 0;
        if (interfaceC4538k8.mo45814f() == 0) {
            m48888c(interfaceC4538k8);
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            try {
                if (interfaceC4538k8.mo45809b(this.f55330d.m46087c(), 0, 2, true)) {
                    this.f55330d.m46093f(0);
                    if (!C4530k0.m49156a(this.f55330d.m46074C())) {
                        break;
                    }
                    if (interfaceC4538k8.mo45809b(this.f55330d.m46087c(), 0, 4, true)) {
                        this.f55331e.m54480c(14);
                        int iM54469a = this.f55331e.m54469a(13);
                        if (iM54469a <= 6) {
                            this.f55336j = true;
                            throw C4250ch.m46849a("Malformed ADTS stream", null);
                        }
                        j3 += (long) iM54469a;
                        i4++;
                        if (i4 != 1000 && interfaceC4538k8.mo45803a(iM54469a - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i3 = i4;
            break;
        }
        interfaceC4538k8.mo45807b();
        if (i3 > 0) {
            this.f55335i = (int) (j3 / ((long) i3));
        } else {
            this.f55335i = -1;
        }
        this.f55336j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4501j8[] m48887b() {
        return new InterfaceC4501j8[]{new C4493j0()};
    }

    /* JADX INFO: renamed from: c */
    private int m48888c(InterfaceC4538k8 interfaceC4538k8) {
        int i3 = 0;
        while (true) {
            interfaceC4538k8.mo45811c(this.f55330d.m46087c(), 0, 10);
            this.f55330d.m46093f(0);
            if (this.f55330d.m46114z() != 4801587) {
                break;
            }
            this.f55330d.m46095g(3);
            int iM46110v = this.f55330d.m46110v();
            i3 += iM46110v + 10;
            interfaceC4538k8.mo45810c(iM46110v);
        }
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c(i3);
        if (this.f55334h == -1) {
            this.f55334h = i3;
        }
        return i3;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        AbstractC4198b1.m46368b(this.f55332f);
        long jMo45801a = interfaceC4538k8.mo45801a();
        int i3 = this.f55327a;
        if ((i3 & 2) != 0 || ((i3 & 1) != 0 && jMo45801a != -1)) {
            m48886b(interfaceC4538k8);
        }
        int iMo45800a = interfaceC4538k8.mo45800a(this.f55329c.m46087c(), 0, C13781a.f101803n);
        boolean z2 = iMo45800a == -1;
        m48885b(jMo45801a, z2);
        if (z2) {
            return -1;
        }
        this.f55329c.m46093f(0);
        this.f55329c.m46091e(iMo45800a);
        if (!this.f55337k) {
            this.f55328b.mo45851a(this.f55333g, 4);
            this.f55337k = true;
        }
        this.f55328b.mo45852a(this.f55329c);
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f55337k = false;
        this.f55328b.mo45850a();
        this.f55333g = j4;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f55332f = interfaceC4575l8;
        this.f55328b.mo45853a(interfaceC4575l8, new InterfaceC4297dp.d(0, 1));
        interfaceC4575l8.mo46164c();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        int iM48888c = m48888c(interfaceC4538k8);
        int i3 = iM48888c;
        int i4 = 0;
        int i5 = 0;
        do {
            interfaceC4538k8.mo45811c(this.f55330d.m46087c(), 0, 2);
            this.f55330d.m46093f(0);
            if (C4530k0.m49156a(this.f55330d.m46074C())) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                interfaceC4538k8.mo45811c(this.f55330d.m46087c(), 0, 4);
                this.f55331e.m54480c(14);
                int iM54469a = this.f55331e.m54469a(13);
                if (iM54469a <= 6) {
                    i3++;
                    interfaceC4538k8.mo45807b();
                    interfaceC4538k8.mo45810c(i3);
                } else {
                    interfaceC4538k8.mo45810c(iM54469a - 6);
                    i5 += iM54469a;
                }
            } else {
                i3++;
                interfaceC4538k8.mo45807b();
                interfaceC4538k8.mo45810c(i3);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - iM48888c < 8192);
        return false;
    }
}
