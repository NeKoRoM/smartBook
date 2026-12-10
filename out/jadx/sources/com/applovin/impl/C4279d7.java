package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.d7 */
/* JADX INFO: loaded from: classes11.dex */
public final class C4279d7 implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: b */
    private final String f53839b;

    /* JADX INFO: renamed from: c */
    private String f53840c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4883qo f53841d;

    /* JADX INFO: renamed from: f */
    private int f53843f;

    /* JADX INFO: renamed from: g */
    private int f53844g;

    /* JADX INFO: renamed from: h */
    private long f53845h;

    /* JADX INFO: renamed from: i */
    private C4318e9 f53846i;

    /* JADX INFO: renamed from: j */
    private int f53847j;

    /* JADX INFO: renamed from: a */
    private final C4177ah f53838a = new C4177ah(new byte[18]);

    /* JADX INFO: renamed from: e */
    private int f53842e = 0;

    /* JADX INFO: renamed from: k */
    private long f53848k = C16907C.TIME_UNSET;

    public C4279d7(String str) {
        this.f53839b = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m47113a(C4177ah c4177ah, byte[] bArr, int i3) {
        int iMin = Math.min(c4177ah.m46076a(), i3 - this.f53843f);
        c4177ah.m46083a(bArr, this.f53843f, iMin);
        int i4 = this.f53843f + iMin;
        this.f53843f = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m47114b(C4177ah c4177ah) {
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f53844g << 8;
            this.f53844g = i3;
            int iM46111w = i3 | c4177ah.m46111w();
            this.f53844g = iM46111w;
            if (AbstractC4316e7.m47495a(iM46111w)) {
                byte[] bArrM46087c = this.f53838a.m46087c();
                int i4 = this.f53844g;
                bArrM46087c[0] = (byte) ((i4 >> 24) & 255);
                bArrM46087c[1] = (byte) ((i4 >> 16) & 255);
                bArrM46087c[2] = (byte) ((i4 >> 8) & 255);
                bArrM46087c[3] = (byte) (i4 & 255);
                this.f53843f = 4;
                this.f53844g = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m47115c() {
        byte[] bArrM46087c = this.f53838a.m46087c();
        if (this.f53846i == null) {
            C4318e9 c4318e9M47494a = AbstractC4316e7.m47494a(bArrM46087c, this.f53840c, this.f53839b, null);
            this.f53846i = c4318e9M47494a;
            this.f53841d.mo46621a(c4318e9M47494a);
        }
        this.f53847j = AbstractC4316e7.m47493a(bArrM46087c);
        this.f53845h = (int) ((((long) AbstractC4316e7.m47498d(bArrM46087c)) * 1000000) / ((long) this.f53846i.f54128A));
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f53842e = 0;
        this.f53843f = 0;
        this.f53844g = 0;
        this.f53848k = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f53848k = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f53841d);
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f53842e;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c4177ah.m46076a(), this.f53847j - this.f53843f);
                    this.f53841d.mo46618a(c4177ah, iMin);
                    int i4 = this.f53843f + iMin;
                    this.f53843f = i4;
                    int i5 = this.f53847j;
                    if (i4 == i5) {
                        long j3 = this.f53848k;
                        if (j3 != C16907C.TIME_UNSET) {
                            this.f53841d.mo46617a(j3, 1, i5, 0, null);
                            this.f53848k += this.f53845h;
                        }
                        this.f53842e = 0;
                    }
                } else if (m47113a(c4177ah, this.f53838a.m46087c(), 18)) {
                    m47115c();
                    this.f53838a.m46093f(0);
                    this.f53841d.mo46618a(this.f53838a, 18);
                    this.f53842e = 2;
                }
            } else if (m47114b(c4177ah)) {
                this.f53842e = 1;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f53840c = dVar.m47384b();
        this.f53841d = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
