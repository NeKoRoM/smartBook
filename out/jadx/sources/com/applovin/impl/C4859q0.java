package com.applovin.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.q0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C4859q0 implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: r */
    private static final int[] f57463r;

    /* JADX INFO: renamed from: u */
    private static final int f57466u;

    /* JADX INFO: renamed from: a */
    private final byte[] f57467a;

    /* JADX INFO: renamed from: b */
    private final int f57468b;

    /* JADX INFO: renamed from: c */
    private boolean f57469c;

    /* JADX INFO: renamed from: d */
    private long f57470d;

    /* JADX INFO: renamed from: e */
    private int f57471e;

    /* JADX INFO: renamed from: f */
    private int f57472f;

    /* JADX INFO: renamed from: g */
    private boolean f57473g;

    /* JADX INFO: renamed from: h */
    private long f57474h;

    /* JADX INFO: renamed from: i */
    private int f57475i;

    /* JADX INFO: renamed from: j */
    private int f57476j;

    /* JADX INFO: renamed from: k */
    private long f57477k;

    /* JADX INFO: renamed from: l */
    private InterfaceC4575l8 f57478l;

    /* JADX INFO: renamed from: m */
    private InterfaceC4883qo f57479m;

    /* JADX INFO: renamed from: n */
    private InterfaceC4476ij f57480n;

    /* JADX INFO: renamed from: o */
    private boolean f57481o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC4750n8 f57461p = new InterfaceC4750n8() { // from class: com.applovin.impl.f10
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4859q0.m50766c();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: q */
    private static final int[] f57462q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s */
    private static final byte[] f57464s = AbstractC5288xp.m53982c("#!AMR\n");

    /* JADX INFO: renamed from: t */
    private static final byte[] f57465t = AbstractC5288xp.m53982c("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f57463r = iArr;
        f57466u = iArr[8];
    }

    public C4859q0() {
        this(0);
    }

    public C4859q0(int i3) {
        this.f57468b = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f57467a = new byte[1];
        this.f57475i = -1;
    }

    /* JADX INFO: renamed from: a */
    private int m50756a(int i3) throws C4250ch {
        if (m50764c(i3)) {
            return this.f57469c ? f57463r[i3] : f57462q[i3];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f57469c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i3);
        throw C4250ch.m46849a(sb.toString(), null);
    }

    /* JADX INFO: renamed from: a */
    private static int m50757a(int i3, long j3) {
        return (int) ((((long) (i3 * 8)) * 1000000) / j3);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4476ij m50758a(long j3, boolean z2) {
        return new C4783o4(j3, this.f57474h, m50757a(this.f57475i, 20000L), this.f57475i, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m50759a(long j3, int i3) {
        int i4;
        if (this.f57473g) {
            return;
        }
        int i5 = this.f57468b;
        if ((i5 & 1) == 0 || j3 == -1 || !((i4 = this.f57475i) == -1 || i4 == this.f57471e)) {
            InterfaceC4476ij.b bVar = new InterfaceC4476ij.b(C16907C.TIME_UNSET);
            this.f57480n = bVar;
            this.f57478l.mo46156a(bVar);
            this.f57473g = true;
            return;
        }
        if (this.f57476j >= 20 || i3 == -1) {
            InterfaceC4476ij interfaceC4476ijM50758a = m50758a(j3, (i5 & 2) != 0);
            this.f57480n = interfaceC4476ijM50758a;
            this.f57478l.mo46156a(interfaceC4476ijM50758a);
            this.f57473g = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m50760a(InterfaceC4538k8 interfaceC4538k8, byte[] bArr) {
        interfaceC4538k8.mo45807b();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC4538k8.mo45811c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: b */
    private int m50761b(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45811c(this.f57467a, 0, 1);
        byte b3 = this.f57467a[0];
        if ((b3 & 131) <= 0) {
            return m50756a((b3 >> 3) & 15);
        }
        throw C4250ch.m46849a("Invalid padding bits for frame header " + ((int) b3), null);
    }

    /* JADX INFO: renamed from: b */
    private void m50762b() {
        AbstractC4198b1.m46368b(this.f57479m);
        AbstractC5288xp.m53932a(this.f57478l);
    }

    /* JADX INFO: renamed from: b */
    private boolean m50763b(int i3) {
        return !this.f57469c && (i3 < 12 || i3 > 14);
    }

    /* JADX INFO: renamed from: c */
    private boolean m50764c(int i3) {
        return i3 >= 0 && i3 <= 15 && (m50769d(i3) || m50763b(i3));
    }

    /* JADX INFO: renamed from: c */
    private boolean m50765c(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArr = f57464s;
        if (m50760a(interfaceC4538k8, bArr)) {
            this.f57469c = false;
            interfaceC4538k8.mo45802a(bArr.length);
            return true;
        }
        byte[] bArr2 = f57465t;
        if (!m50760a(interfaceC4538k8, bArr2)) {
            return false;
        }
        this.f57469c = true;
        interfaceC4538k8.mo45802a(bArr2.length);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC4501j8[] m50766c() {
        return new InterfaceC4501j8[]{new C4859q0()};
    }

    /* JADX INFO: renamed from: d */
    private int m50767d(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        if (this.f57472f == 0) {
            try {
                int iM50761b = m50761b(interfaceC4538k8);
                this.f57471e = iM50761b;
                this.f57472f = iM50761b;
                if (this.f57475i == -1) {
                    this.f57474h = interfaceC4538k8.mo45814f();
                    this.f57475i = this.f57471e;
                }
                if (this.f57475i == this.f57471e) {
                    this.f57476j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo46614a = this.f57479m.mo46614a((InterfaceC4351f5) interfaceC4538k8, this.f57472f, true);
        if (iMo46614a == -1) {
            return -1;
        }
        int i3 = this.f57472f - iMo46614a;
        this.f57472f = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f57479m.mo46617a(this.f57477k + this.f57470d, 1, this.f57471e, 0, null);
        this.f57470d += 20000;
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private void m50768d() {
        if (this.f57481o) {
            return;
        }
        this.f57481o = true;
        boolean z2 = this.f57469c;
        this.f57479m.mo46621a(new C4318e9.b().m47560f(z2 ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).m47563i(f57466u).m47553c(1).m47568n(z2 ? 16000 : 8000).m47549a());
    }

    /* JADX INFO: renamed from: d */
    private boolean m50769d(int i3) {
        return this.f57469c && (i3 < 10 || i3 > 13);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        m50762b();
        if (interfaceC4538k8.mo45814f() == 0 && !m50765c(interfaceC4538k8)) {
            throw C4250ch.m46849a("Could not find AMR header.", null);
        }
        m50768d();
        int iM50767d = m50767d(interfaceC4538k8);
        m50759a(interfaceC4538k8.mo45801a(), iM50767d);
        return iM50767d;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f57470d = 0L;
        this.f57471e = 0;
        this.f57472f = 0;
        if (j3 != 0) {
            InterfaceC4476ij interfaceC4476ij = this.f57480n;
            if (interfaceC4476ij instanceof C4783o4) {
                this.f57477k = ((C4783o4) interfaceC4476ij).m50365d(j3);
                return;
            }
        }
        this.f57477k = 0L;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f57478l = interfaceC4575l8;
        this.f57479m = interfaceC4575l8.mo46151a(0, 1);
        interfaceC4575l8.mo46164c();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return m50765c(interfaceC4538k8);
    }
}
