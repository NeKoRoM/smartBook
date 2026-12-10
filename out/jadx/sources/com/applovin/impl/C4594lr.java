package com.applovin.impl;

import android.net.Uri;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.lr */
/* JADX INFO: loaded from: classes12.dex */
public final class C4594lr implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4750n8 f56145f = new InterfaceC4750n8() { // from class: com.applovin.impl.vz
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4594lr.m49607c();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private InterfaceC4575l8 f56146a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4883qo f56147b;

    /* JADX INFO: renamed from: c */
    private b f56148c;

    /* JADX INFO: renamed from: d */
    private int f56149d = -1;

    /* JADX INFO: renamed from: e */
    private long f56150e = -1;

    /* JADX INFO: renamed from: com.applovin.impl.lr$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a implements b {

        /* JADX INFO: renamed from: m */
        private static final int[] f56151m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        private static final int[] f56152n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        private final InterfaceC4575l8 f56153a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC4883qo f56154b;

        /* JADX INFO: renamed from: c */
        private final C4732mr f56155c;

        /* JADX INFO: renamed from: d */
        private final int f56156d;

        /* JADX INFO: renamed from: e */
        private final byte[] f56157e;

        /* JADX INFO: renamed from: f */
        private final C4177ah f56158f;

        /* JADX INFO: renamed from: g */
        private final int f56159g;

        /* JADX INFO: renamed from: h */
        private final C4318e9 f56160h;

        /* JADX INFO: renamed from: i */
        private int f56161i;

        /* JADX INFO: renamed from: j */
        private long f56162j;

        /* JADX INFO: renamed from: k */
        private int f56163k;

        /* JADX INFO: renamed from: l */
        private long f56164l;

        public a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4883qo interfaceC4883qo, C4732mr c4732mr) throws C4250ch {
            this.f56153a = interfaceC4575l8;
            this.f56154b = interfaceC4883qo;
            this.f56155c = c4732mr;
            int iMax = Math.max(1, c4732mr.f56816c / 10);
            this.f56159g = iMax;
            C4177ah c4177ah = new C4177ah(c4732mr.f56820g);
            c4177ah.m46106r();
            int iM46106r = c4177ah.m46106r();
            this.f56156d = iM46106r;
            int i3 = c4732mr.f56815b;
            int i4 = (((c4732mr.f56818e - (i3 * 4)) * 8) / (c4732mr.f56819f * i3)) + 1;
            if (iM46106r == i4) {
                int iM53912a = AbstractC5288xp.m53912a(iMax, iM46106r);
                this.f56157e = new byte[c4732mr.f56818e * iM53912a];
                this.f56158f = new C4177ah(iM53912a * m49610a(iM46106r, i3));
                int i5 = ((c4732mr.f56816c * c4732mr.f56818e) * 8) / iM46106r;
                this.f56160h = new C4318e9.b().m47560f(MimeTypes.AUDIO_RAW).m47551b(i5).m47565k(i5).m47563i(m49610a(iMax, i3)).m47553c(c4732mr.f56815b).m47568n(c4732mr.f56816c).m47564j(2).m47549a();
                return;
            }
            throw C4250ch.m46849a("Expected frames per block: " + i4 + "; got: " + iM46106r, null);
        }

        /* JADX INFO: renamed from: a */
        private int m49609a(int i3) {
            return i3 / (this.f56155c.f56815b * 2);
        }

        /* JADX INFO: renamed from: a */
        private static int m49610a(int i3, int i4) {
            return i3 * 2 * i4;
        }

        /* JADX INFO: renamed from: a */
        private void m49611a(byte[] bArr, int i3, int i4, byte[] bArr2) {
            C4732mr c4732mr = this.f56155c;
            int i5 = c4732mr.f56818e;
            int i6 = c4732mr.f56815b;
            int i7 = (i3 * i5) + (i4 * 4);
            int i8 = (i6 * 4) + i7;
            int i9 = (i5 / i6) - 4;
            int iM53913a = (short) (((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255));
            int iMin = Math.min(bArr[i7 + 2] & 255, 88);
            int i10 = f56152n[iMin];
            int i11 = ((i3 * this.f56156d * i6) + i4) * 2;
            bArr2[i11] = (byte) (iM53913a & 255);
            bArr2[i11 + 1] = (byte) (iM53913a >> 8);
            for (int i12 = 0; i12 < i9 * 2; i12++) {
                byte b3 = bArr[((i12 / 8) * i6 * 4) + i8 + ((i12 / 2) % 4)];
                int i13 = i12 % 2 == 0 ? b3 & Ascii.f52489SI : (b3 & 255) >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i10) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                iM53913a = AbstractC5288xp.m53913a(iM53913a + i14, -32768, 32767);
                i11 += i6 * 2;
                bArr2[i11] = (byte) (iM53913a & 255);
                bArr2[i11 + 1] = (byte) (iM53913a >> 8);
                int i15 = iMin + f56151m[i13];
                int[] iArr = f56152n;
                iMin = AbstractC5288xp.m53913a(i15, 0, iArr.length - 1);
                i10 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: a */
        private void m49612a(byte[] bArr, int i3, C4177ah c4177ah) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < this.f56155c.f56815b; i5++) {
                    m49611a(bArr, i4, i5, c4177ah.m46087c());
                }
            }
            int iM49613b = m49613b(this.f56156d * i3);
            c4177ah.m46093f(0);
            c4177ah.m46091e(iM49613b);
        }

        /* JADX INFO: renamed from: b */
        private int m49613b(int i3) {
            return m49610a(i3, this.f56155c.f56815b);
        }

        /* JADX INFO: renamed from: c */
        private void m49614c(int i3) {
            long jM53977c = this.f56162j + AbstractC5288xp.m53977c(this.f56164l, 1000000L, this.f56155c.f56816c);
            int iM49613b = m49613b(i3);
            this.f56154b.mo46617a(jM53977c, 1, iM49613b, this.f56163k - iM49613b, null);
            this.f56164l += (long) i3;
            this.f56163k -= iM49613b;
        }

        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        public void mo49615a(int i3, long j3) {
            this.f56153a.mo46156a(new C4806or(this.f56155c, this.f56156d, i3, j3));
            this.f56154b.mo46621a(this.f56160h);
        }

        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        public void mo49616a(long j3) {
            this.f56161i = 0;
            this.f56162j = j3;
            this.f56163k = 0;
            this.f56164l = 0L;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x001d, code lost:
        
            r1 = true;
         */
        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo49617a(InterfaceC4538k8 interfaceC4538k8, long j3) {
            boolean z2;
            int iM49609a;
            int iM53912a = AbstractC5288xp.m53912a(this.f56159g - m49609a(this.f56163k), this.f56156d) * this.f56155c.f56818e;
            if (j3 != 0) {
                z2 = false;
                while (!z2) {
                    int i3 = this.f56161i;
                    if (i3 >= iM53912a) {
                        break;
                    }
                    int iMo45800a = interfaceC4538k8.mo45800a(this.f56157e, this.f56161i, (int) Math.min(iM53912a - i3, j3));
                    if (iMo45800a == -1) {
                        z2 = true;
                    } else {
                        this.f56161i += iMo45800a;
                    }
                }
                int i4 = this.f56161i / this.f56155c.f56818e;
                if (i4 > 0) {
                    m49612a(this.f56157e, i4, this.f56158f);
                    this.f56161i -= i4 * this.f56155c.f56818e;
                    int iM46090e = this.f56158f.m46090e();
                    this.f56154b.mo46618a(this.f56158f, iM46090e);
                    int i5 = this.f56163k + iM46090e;
                    this.f56163k = i5;
                    int iM49609a2 = m49609a(i5);
                    int i6 = this.f56159g;
                    if (iM49609a2 >= i6) {
                        m49614c(i6);
                    }
                }
                if (z2 && (iM49609a = m49609a(this.f56163k)) > 0) {
                    m49614c(iM49609a);
                }
                return z2;
            }
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.lr$b */
    /* JADX INFO: loaded from: classes2.dex */
    private interface b {
        /* JADX INFO: renamed from: a */
        void mo49615a(int i3, long j3);

        /* JADX INFO: renamed from: a */
        void mo49616a(long j3);

        /* JADX INFO: renamed from: a */
        boolean mo49617a(InterfaceC4538k8 interfaceC4538k8, long j3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.lr$c */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class c implements b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4575l8 f56165a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC4883qo f56166b;

        /* JADX INFO: renamed from: c */
        private final C4732mr f56167c;

        /* JADX INFO: renamed from: d */
        private final C4318e9 f56168d;

        /* JADX INFO: renamed from: e */
        private final int f56169e;

        /* JADX INFO: renamed from: f */
        private long f56170f;

        /* JADX INFO: renamed from: g */
        private int f56171g;

        /* JADX INFO: renamed from: h */
        private long f56172h;

        public c(InterfaceC4575l8 interfaceC4575l8, InterfaceC4883qo interfaceC4883qo, C4732mr c4732mr, String str, int i3) throws C4250ch {
            this.f56165a = interfaceC4575l8;
            this.f56166b = interfaceC4883qo;
            this.f56167c = c4732mr;
            int i4 = (c4732mr.f56815b * c4732mr.f56819f) / 8;
            if (c4732mr.f56818e == i4) {
                int i5 = c4732mr.f56816c * i4;
                int i6 = i5 * 8;
                int iMax = Math.max(i4, i5 / 10);
                this.f56169e = iMax;
                this.f56168d = new C4318e9.b().m47560f(str).m47551b(i6).m47565k(i6).m47563i(iMax).m47553c(c4732mr.f56815b).m47568n(c4732mr.f56816c).m47564j(i3).m47549a();
                return;
            }
            throw C4250ch.m46849a("Expected block size: " + i4 + "; got: " + c4732mr.f56818e, null);
        }

        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        public void mo49615a(int i3, long j3) {
            this.f56165a.mo46156a(new C4806or(this.f56167c, 1, i3, j3));
            this.f56166b.mo46621a(this.f56168d);
        }

        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        public void mo49616a(long j3) {
            this.f56170f = j3;
            this.f56171g = 0;
            this.f56172h = 0L;
        }

        @Override // com.applovin.impl.C4594lr.b
        /* JADX INFO: renamed from: a */
        public boolean mo49617a(InterfaceC4538k8 interfaceC4538k8, long j3) {
            int i3;
            int i4;
            long j4 = j3;
            while (j4 > 0 && (i3 = this.f56171g) < (i4 = this.f56169e)) {
                int iMo46614a = this.f56166b.mo46614a((InterfaceC4351f5) interfaceC4538k8, (int) Math.min(i4 - i3, j4), true);
                if (iMo46614a == -1) {
                    j4 = 0;
                } else {
                    this.f56171g += iMo46614a;
                    j4 -= (long) iMo46614a;
                }
            }
            C4732mr c4732mr = this.f56167c;
            int i5 = c4732mr.f56818e;
            int i6 = this.f56171g / i5;
            if (i6 > 0) {
                long jM53977c = this.f56170f + AbstractC5288xp.m53977c(this.f56172h, 1000000L, c4732mr.f56816c);
                int i7 = i6 * i5;
                int i8 = this.f56171g - i7;
                this.f56166b.mo46617a(jM53977c, 1, i7, i8, null);
                this.f56172h += (long) i6;
                this.f56171g = i8;
            }
            return j4 <= 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m49606b() {
        AbstractC4198b1.m46368b(this.f56147b);
        AbstractC5288xp.m53932a(this.f56146a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC4501j8[] m49607c() {
        return new InterfaceC4501j8[]{new C4594lr()};
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        m49606b();
        if (this.f56148c == null) {
            C4732mr c4732mrM50331a = AbstractC4769nr.m50331a(interfaceC4538k8);
            if (c4732mrM50331a == null) {
                throw C4250ch.m46849a("Unsupported or unrecognized wav header.", null);
            }
            int i3 = c4732mrM50331a.f56814a;
            if (i3 == 17) {
                this.f56148c = new a(this.f56146a, this.f56147b, c4732mrM50331a);
            } else if (i3 == 6) {
                this.f56148c = new c(this.f56146a, this.f56147b, c4732mrM50331a, MimeTypes.AUDIO_ALAW, -1);
            } else if (i3 == 7) {
                this.f56148c = new c(this.f56146a, this.f56147b, c4732mrM50331a, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int iM50726a = AbstractC4843pr.m50726a(i3, c4732mrM50331a.f56819f);
                if (iM50726a == 0) {
                    throw C4250ch.m46848a("Unsupported WAV format type: " + c4732mrM50331a.f56814a);
                }
                this.f56148c = new c(this.f56146a, this.f56147b, c4732mrM50331a, MimeTypes.AUDIO_RAW, iM50726a);
            }
        }
        if (this.f56149d == -1) {
            Pair pairM50332b = AbstractC4769nr.m50332b(interfaceC4538k8);
            this.f56149d = ((Long) pairM50332b.first).intValue();
            long jLongValue = ((Long) pairM50332b.second).longValue();
            this.f56150e = jLongValue;
            this.f56148c.mo49615a(this.f56149d, jLongValue);
        } else if (interfaceC4538k8.mo45814f() == 0) {
            interfaceC4538k8.mo45802a(this.f56149d);
        }
        AbstractC4198b1.m46369b(this.f56150e != -1);
        return this.f56148c.mo49617a(interfaceC4538k8, this.f56150e - interfaceC4538k8.mo45814f()) ? -1 : 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        b bVar = this.f56148c;
        if (bVar != null) {
            bVar.mo49616a(j4);
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f56146a = interfaceC4575l8;
        this.f56147b = interfaceC4575l8.mo46151a(0, 1);
        interfaceC4575l8.mo46164c();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return AbstractC4769nr.m50331a(interfaceC4538k8) != null;
    }
}
