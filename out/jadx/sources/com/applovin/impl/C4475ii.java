package com.applovin.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ii */
/* JADX INFO: loaded from: classes9.dex */
public final class C4475ii implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC4750n8 f55239l = new InterfaceC4750n8() { // from class: com.applovin.impl.ky
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4475ii.m48824b();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final C4444ho f55240a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f55241b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f55242c;

    /* JADX INFO: renamed from: d */
    private final C4438hi f55243d;

    /* JADX INFO: renamed from: e */
    private boolean f55244e;

    /* JADX INFO: renamed from: f */
    private boolean f55245f;

    /* JADX INFO: renamed from: g */
    private boolean f55246g;

    /* JADX INFO: renamed from: h */
    private long f55247h;

    /* JADX INFO: renamed from: i */
    private C4401gi f55248i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4575l8 f55249j;

    /* JADX INFO: renamed from: k */
    private boolean f55250k;

    /* JADX INFO: renamed from: com.applovin.impl.ii$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4823p7 f55251a;

        /* JADX INFO: renamed from: b */
        private final C4444ho f55252b;

        /* JADX INFO: renamed from: c */
        private final C5353zg f55253c = new C5353zg(new byte[64]);

        /* JADX INFO: renamed from: d */
        private boolean f55254d;

        /* JADX INFO: renamed from: e */
        private boolean f55255e;

        /* JADX INFO: renamed from: f */
        private boolean f55256f;

        /* JADX INFO: renamed from: g */
        private int f55257g;

        /* JADX INFO: renamed from: h */
        private long f55258h;

        public a(InterfaceC4823p7 interfaceC4823p7, C4444ho c4444ho) {
            this.f55251a = interfaceC4823p7;
            this.f55252b = c4444ho;
        }

        /* JADX INFO: renamed from: a */
        private void m48826a() {
            this.f55253c.m54482d(8);
            this.f55254d = this.f55253c.m54485f();
            this.f55255e = this.f55253c.m54485f();
            this.f55253c.m54482d(6);
            this.f55257g = this.f55253c.m54469a(8);
        }

        /* JADX INFO: renamed from: b */
        private void m48827b() {
            this.f55258h = 0L;
            if (this.f55254d) {
                this.f55253c.m54482d(4);
                long jM54469a = ((long) this.f55253c.m54469a(3)) << 30;
                this.f55253c.m54482d(1);
                long jM54469a2 = jM54469a | ((long) (this.f55253c.m54469a(15) << 15));
                this.f55253c.m54482d(1);
                long jM54469a3 = jM54469a2 | ((long) this.f55253c.m54469a(15));
                this.f55253c.m54482d(1);
                if (!this.f55256f && this.f55255e) {
                    this.f55253c.m54482d(4);
                    long jM54469a4 = ((long) this.f55253c.m54469a(3)) << 30;
                    this.f55253c.m54482d(1);
                    long jM54469a5 = jM54469a4 | ((long) (this.f55253c.m54469a(15) << 15));
                    this.f55253c.m54482d(1);
                    long jM54469a6 = jM54469a5 | ((long) this.f55253c.m54469a(15));
                    this.f55253c.m54482d(1);
                    this.f55252b.m48597b(jM54469a6);
                    this.f55256f = true;
                }
                this.f55258h = this.f55252b.m48597b(jM54469a3);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48828a(C4177ah c4177ah) {
            c4177ah.m46083a(this.f55253c.f60903a, 0, 3);
            this.f55253c.m54480c(0);
            m48826a();
            c4177ah.m46083a(this.f55253c.f60903a, 0, this.f55257g);
            this.f55253c.m54480c(0);
            m48827b();
            this.f55251a.mo45851a(this.f55258h, 4);
            this.f55251a.mo45852a(c4177ah);
            this.f55251a.mo45854b();
        }

        /* JADX INFO: renamed from: c */
        public void m48829c() {
            this.f55256f = false;
            this.f55251a.mo45850a();
        }
    }

    public C4475ii() {
        this(new C4444ho(0L));
    }

    public C4475ii(C4444ho c4444ho) {
        this.f55240a = c4444ho;
        this.f55242c = new C4177ah(4096);
        this.f55241b = new SparseArray();
        this.f55243d = new C4438hi();
    }

    /* JADX INFO: renamed from: a */
    private void m48823a(long j3) {
        if (this.f55250k) {
            return;
        }
        this.f55250k = true;
        if (this.f55243d.m48562a() == C16907C.TIME_UNSET) {
            this.f55249j.mo46156a(new InterfaceC4476ij.b(this.f55243d.m48562a()));
            return;
        }
        C4401gi c4401gi = new C4401gi(this.f55243d.m48563b(), this.f55243d.m48562a(), j3);
        this.f55248i = c4401gi;
        this.f55249j.mo46156a(c4401gi.m48645a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4501j8[] m48824b() {
        return new InterfaceC4501j8[]{new C4475ii()};
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        InterfaceC4823p7 c4319ea;
        AbstractC4198b1.m46368b(this.f55249j);
        long jMo45801a = interfaceC4538k8.mo45801a();
        if (jMo45801a != -1 && !this.f55243d.m48564c()) {
            return this.f55243d.m48561a(interfaceC4538k8, c5132th);
        }
        m48823a(jMo45801a);
        C4401gi c4401gi = this.f55248i;
        if (c4401gi != null && c4401gi.m48650b()) {
            return this.f55248i.m48643a(interfaceC4538k8, c5132th);
        }
        interfaceC4538k8.mo45807b();
        long jMo45812d = jMo45801a != -1 ? jMo45801a - interfaceC4538k8.mo45812d() : -1L;
        if ((jMo45812d != -1 && jMo45812d < 4) || !interfaceC4538k8.mo45809b(this.f55242c.m46087c(), 0, 4, true)) {
            return -1;
        }
        this.f55242c.m46093f(0);
        int iM46098j = this.f55242c.m46098j();
        if (iM46098j == 441) {
            return -1;
        }
        if (iM46098j == 442) {
            interfaceC4538k8.mo45811c(this.f55242c.m46087c(), 0, 10);
            this.f55242c.m46093f(9);
            interfaceC4538k8.mo45802a((this.f55242c.m46111w() & 7) + 14);
            return 0;
        }
        if (iM46098j == 443) {
            interfaceC4538k8.mo45811c(this.f55242c.m46087c(), 0, 2);
            this.f55242c.m46093f(0);
            interfaceC4538k8.mo45802a(this.f55242c.m46074C() + 6);
            return 0;
        }
        if (((iM46098j & (-256)) >> 8) != 1) {
            interfaceC4538k8.mo45802a(1);
            return 0;
        }
        int i3 = iM46098j & 255;
        a aVar = (a) this.f55241b.get(i3);
        if (!this.f55244e) {
            if (aVar == null) {
                if (i3 == 189) {
                    c4319ea = new C4492j();
                    this.f55245f = true;
                    this.f55247h = interfaceC4538k8.mo45814f();
                } else if ((iM46098j & 224) == 192) {
                    c4319ea = new C4911rf();
                    this.f55245f = true;
                    this.f55247h = interfaceC4538k8.mo45814f();
                } else if ((iM46098j & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    c4319ea = new C4319ea();
                    this.f55246g = true;
                    this.f55247h = interfaceC4538k8.mo45814f();
                } else {
                    c4319ea = null;
                }
                if (c4319ea != null) {
                    c4319ea.mo45853a(this.f55249j, new InterfaceC4297dp.d(i3, 256));
                    aVar = new a(c4319ea, this.f55240a);
                    this.f55241b.put(i3, aVar);
                }
            }
            if (interfaceC4538k8.mo45814f() > ((this.f55245f && this.f55246g) ? this.f55247h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f55244e = true;
                this.f55249j.mo46164c();
            }
        }
        interfaceC4538k8.mo45811c(this.f55242c.m46087c(), 0, 2);
        this.f55242c.m46093f(0);
        int iM46074C = this.f55242c.m46074C() + 6;
        if (aVar == null) {
            interfaceC4538k8.mo45802a(iM46074C);
        } else {
            this.f55242c.m46089d(iM46074C);
            interfaceC4538k8.mo45813d(this.f55242c.m46087c(), 0, iM46074C);
            this.f55242c.m46093f(6);
            aVar.m48828a(this.f55242c);
            C4177ah c4177ah = this.f55242c;
            c4177ah.m46091e(c4177ah.m46084b());
        }
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        boolean z2 = this.f55240a.m48598c() == C16907C.TIME_UNSET;
        if (!z2) {
            long jM48594a = this.f55240a.m48594a();
            if (jM48594a != C16907C.TIME_UNSET && jM48594a != 0 && jM48594a != j4) {
                this.f55240a.m48599d(j4);
            }
        } else if (z2) {
            this.f55240a.m48599d(j4);
        }
        C4401gi c4401gi = this.f55248i;
        if (c4401gi != null) {
            c4401gi.m48648b(j4);
        }
        for (int i3 = 0; i3 < this.f55241b.size(); i3++) {
            ((a) this.f55241b.valueAt(i3)).m48829c();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f55249j = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArr = new byte[14];
        interfaceC4538k8.mo45811c(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC4538k8.mo45810c(bArr[13] & 7);
        interfaceC4538k8.mo45811c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }
}
