package com.applovin.impl;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Function;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.k1 */
/* JADX INFO: loaded from: classes9.dex */
abstract class AbstractC4531k1 {

    /* JADX INFO: renamed from: a */
    private static final byte[] f55645a = AbstractC5288xp.m53982c("OpusHead");

    /* JADX INFO: renamed from: com.applovin.impl.k1$a */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f55646a;

        /* JADX INFO: renamed from: b */
        public int f55647b;

        /* JADX INFO: renamed from: c */
        public int f55648c;

        /* JADX INFO: renamed from: d */
        public long f55649d;

        /* JADX INFO: renamed from: e */
        private final boolean f55650e;

        /* JADX INFO: renamed from: f */
        private final C4177ah f55651f;

        /* JADX INFO: renamed from: g */
        private final C4177ah f55652g;

        /* JADX INFO: renamed from: h */
        private int f55653h;

        /* JADX INFO: renamed from: i */
        private int f55654i;

        public a(C4177ah c4177ah, C4177ah c4177ah2, boolean z2) throws C4250ch {
            this.f55652g = c4177ah;
            this.f55651f = c4177ah2;
            this.f55650e = z2;
            c4177ah2.m46093f(12);
            this.f55646a = c4177ah2.m46072A();
            c4177ah.m46093f(12);
            this.f55654i = c4177ah.m46072A();
            AbstractC4612m8.m49677a(c4177ah.m46098j() == 1, "first_chunk must be 1");
            this.f55647b = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m49201a() {
            int i3 = this.f55647b + 1;
            this.f55647b = i3;
            if (i3 == this.f55646a) {
                return false;
            }
            this.f55649d = this.f55650e ? this.f55651f.m46073B() : this.f55651f.m46113y();
            if (this.f55647b == this.f55653h) {
                this.f55648c = this.f55652g.m46072A();
                this.f55652g.m46095g(4);
                int i4 = this.f55654i - 1;
                this.f55654i = i4;
                this.f55653h = i4 > 0 ? this.f55652g.m46072A() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.k1$b */
    /* JADX INFO: loaded from: classes4.dex */
    private interface b {
        /* JADX INFO: renamed from: a */
        int mo49202a();

        /* JADX INFO: renamed from: b */
        int mo49203b();

        /* JADX INFO: renamed from: c */
        int mo49204c();
    }

    /* JADX INFO: renamed from: com.applovin.impl.k1$c */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final C4729mo[] f55655a;

        /* JADX INFO: renamed from: b */
        public C4318e9 f55656b;

        /* JADX INFO: renamed from: c */
        public int f55657c;

        /* JADX INFO: renamed from: d */
        public int f55658d = 0;

        public c(int i3) {
            this.f55655a = new C4729mo[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.k1$d */
    /* JADX INFO: loaded from: classes4.dex */
    static final class d implements b {

        /* JADX INFO: renamed from: a */
        private final int f55659a;

        /* JADX INFO: renamed from: b */
        private final int f55660b;

        /* JADX INFO: renamed from: c */
        private final C4177ah f55661c;

        public d(AbstractC4494j1.b bVar, C4318e9 c4318e9) {
            C4177ah c4177ah = bVar.f55345b;
            this.f55661c = c4177ah;
            c4177ah.m46093f(12);
            int iM46072A = c4177ah.m46072A();
            if (MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m)) {
                int iM53958b = AbstractC5288xp.m53958b(c4318e9.f54129B, c4318e9.f54159z);
                if (iM46072A == 0 || iM46072A % iM53958b != 0) {
                    AbstractC4791oc.m50452d("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM53958b + ", stsz sample size: " + iM46072A);
                    iM46072A = iM53958b;
                }
            }
            this.f55659a = iM46072A == 0 ? -1 : iM46072A;
            this.f55660b = c4177ah.m46072A();
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: a */
        public int mo49202a() {
            return this.f55659a;
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: b */
        public int mo49203b() {
            return this.f55660b;
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: c */
        public int mo49204c() {
            int i3 = this.f55659a;
            return i3 == -1 ? this.f55661c.m46072A() : i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.k1$e */
    /* JADX INFO: loaded from: classes5.dex */
    static final class e implements b {

        /* JADX INFO: renamed from: a */
        private final C4177ah f55662a;

        /* JADX INFO: renamed from: b */
        private final int f55663b;

        /* JADX INFO: renamed from: c */
        private final int f55664c;

        /* JADX INFO: renamed from: d */
        private int f55665d;

        /* JADX INFO: renamed from: e */
        private int f55666e;

        public e(AbstractC4494j1.b bVar) {
            C4177ah c4177ah = bVar.f55345b;
            this.f55662a = c4177ah;
            c4177ah.m46093f(12);
            this.f55664c = c4177ah.m46072A() & 255;
            this.f55663b = c4177ah.m46072A();
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: a */
        public int mo49202a() {
            return -1;
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: b */
        public int mo49203b() {
            return this.f55663b;
        }

        @Override // com.applovin.impl.AbstractC4531k1.b
        /* JADX INFO: renamed from: c */
        public int mo49204c() {
            int i3 = this.f55664c;
            if (i3 == 8) {
                return this.f55662a.m46111w();
            }
            if (i3 == 16) {
                return this.f55662a.m46074C();
            }
            int i4 = this.f55665d;
            this.f55665d = i4 + 1;
            if (i4 % 2 != 0) {
                return this.f55666e & 15;
            }
            int iM46111w = this.f55662a.m46111w();
            this.f55666e = iM46111w;
            return (iM46111w & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.k1$f */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class f {

        /* JADX INFO: renamed from: a */
        private final int f55667a;

        /* JADX INFO: renamed from: b */
        private final long f55668b;

        /* JADX INFO: renamed from: c */
        private final int f55669c;

        public f(int i3, long j3, int i4) {
            this.f55667a = i3;
            this.f55668b = j3;
            this.f55669c = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m49172a(int i3) {
        if (i3 == 1936684398) {
            return 1;
        }
        if (i3 == 1986618469) {
            return 2;
        }
        if (i3 == 1952807028 || i3 == 1935832172 || i3 == 1937072756 || i3 == 1668047728) {
            return 3;
        }
        return i3 == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: a */
    private static int m49173a(C4177ah c4177ah, int i3, int i4) throws C4250ch {
        int iM46088d = c4177ah.m46088d();
        while (iM46088d - i3 < i4) {
            c4177ah.m46093f(iM46088d);
            int iM46098j = c4177ah.m46098j();
            AbstractC4612m8.m49677a(iM46098j > 0, "childAtomSize must be positive");
            if (c4177ah.m46098j() == 1702061171) {
                return iM46088d;
            }
            iM46088d += iM46098j;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static Pair m49174a(C4177ah c4177ah, int i3) {
        c4177ah.m46093f(i3 + 12);
        c4177ah.m46095g(1);
        m49188b(c4177ah);
        c4177ah.m46095g(2);
        int iM46111w = c4177ah.m46111w();
        if ((iM46111w & 128) != 0) {
            c4177ah.m46095g(2);
        }
        if ((iM46111w & 64) != 0) {
            c4177ah.m46095g(c4177ah.m46074C());
        }
        if ((iM46111w & 32) != 0) {
            c4177ah.m46095g(2);
        }
        c4177ah.m46095g(1);
        m49188b(c4177ah);
        String strM48532a = AbstractC4435hf.m48532a(c4177ah.m46111w());
        if (MimeTypes.AUDIO_MPEG.equals(strM48532a) || MimeTypes.AUDIO_DTS.equals(strM48532a) || MimeTypes.AUDIO_DTS_HD.equals(strM48532a)) {
            return Pair.create(strM48532a, null);
        }
        c4177ah.m46095g(12);
        c4177ah.m46095g(1);
        int iM49188b = m49188b(c4177ah);
        byte[] bArr = new byte[iM49188b];
        c4177ah.m46083a(bArr, 0, iM49188b);
        return Pair.create(strM48532a, bArr);
    }

    /* JADX INFO: renamed from: a */
    private static Pair m49175a(AbstractC4494j1.a aVar) {
        AbstractC4494j1.b bVarM48896e = aVar.m48896e(1701606260);
        if (bVarM48896e == null) {
            return null;
        }
        C4177ah c4177ah = bVarM48896e.f55345b;
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        int iM46072A = c4177ah.m46072A();
        long[] jArr = new long[iM46072A];
        long[] jArr2 = new long[iM46072A];
        for (int i3 = 0; i3 < iM46072A; i3++) {
            jArr[i3] = iM48892c == 1 ? c4177ah.m46073B() : c4177ah.m46113y();
            jArr2[i3] = iM48892c == 1 ? c4177ah.m46107s() : c4177ah.m46098j();
            if (c4177ah.m46109u() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c4177ah.m46095g(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: a */
    public static Pair m49176a(AbstractC4494j1.b bVar) {
        C4177ah c4177ah = bVar.f55345b;
        c4177ah.m46093f(8);
        C4175af c4175afM49199e = null;
        C4175af c4175afM49197d = null;
        while (c4177ah.m46076a() >= 8) {
            int iM46088d = c4177ah.m46088d();
            int iM46098j = c4177ah.m46098j();
            int iM46098j2 = c4177ah.m46098j();
            if (iM46098j2 == 1835365473) {
                c4177ah.m46093f(iM46088d);
                c4175afM49199e = m49199e(c4177ah, iM46088d + iM46098j);
            } else if (iM46098j2 == 1936553057) {
                c4177ah.m46093f(iM46088d);
                c4175afM49197d = m49197d(c4177ah, iM46088d + iM46098j);
            }
            c4177ah.m46093f(iM46088d + iM46098j);
        }
        return Pair.create(c4175afM49199e, c4175afM49197d);
    }

    /* JADX INFO: renamed from: a */
    private static c m49177a(C4177ah c4177ah, int i3, int i4, String str, C5269x6 c5269x6, boolean z2) throws C4250ch {
        int i5;
        c4177ah.m46093f(12);
        int iM46098j = c4177ah.m46098j();
        c cVar = new c(iM46098j);
        for (int i6 = 0; i6 < iM46098j; i6++) {
            int iM46088d = c4177ah.m46088d();
            int iM46098j2 = c4177ah.m46098j();
            AbstractC4612m8.m49677a(iM46098j2 > 0, "childAtomSize must be positive");
            int iM46098j3 = c4177ah.m46098j();
            if (iM46098j3 == 1635148593 || iM46098j3 == 1635148595 || iM46098j3 == 1701733238 || iM46098j3 == 1831958048 || iM46098j3 == 1836070006 || iM46098j3 == 1752589105 || iM46098j3 == 1751479857 || iM46098j3 == 1932670515 || iM46098j3 == 1211250227 || iM46098j3 == 1987063864 || iM46098j3 == 1987063865 || iM46098j3 == 1635135537 || iM46098j3 == 1685479798 || iM46098j3 == 1685479729 || iM46098j3 == 1685481573 || iM46098j3 == 1685481521) {
                i5 = iM46088d;
                m49183a(c4177ah, iM46098j3, i5, iM46098j2, i3, i4, c5269x6, cVar, i6);
            } else if (iM46098j3 == 1836069985 || iM46098j3 == 1701733217 || iM46098j3 == 1633889587 || iM46098j3 == 1700998451 || iM46098j3 == 1633889588 || iM46098j3 == 1685353315 || iM46098j3 == 1685353317 || iM46098j3 == 1685353320 || iM46098j3 == 1685353324 || iM46098j3 == 1685353336 || iM46098j3 == 1935764850 || iM46098j3 == 1935767394 || iM46098j3 == 1819304813 || iM46098j3 == 1936684916 || iM46098j3 == 1953984371 || iM46098j3 == 778924082 || iM46098j3 == 778924083 || iM46098j3 == 1835557169 || iM46098j3 == 1835560241 || iM46098j3 == 1634492771 || iM46098j3 == 1634492791 || iM46098j3 == 1970037111 || iM46098j3 == 1332770163 || iM46098j3 == 1716281667) {
                i5 = iM46088d;
                m49185a(c4177ah, iM46098j3, iM46088d, iM46098j2, i3, str, z2, c5269x6, cVar, i6);
            } else {
                if (iM46098j3 == 1414810956 || iM46098j3 == 1954034535 || iM46098j3 == 2004251764 || iM46098j3 == 1937010800 || iM46098j3 == 1664495672) {
                    m49184a(c4177ah, iM46098j3, iM46088d, iM46098j2, i3, str, cVar);
                } else if (iM46098j3 == 1835365492) {
                    m49186a(c4177ah, iM46098j3, iM46088d, i3, cVar);
                } else if (iM46098j3 == 1667329389) {
                    cVar.f55656b = new C4318e9.b().m47562h(i3).m47560f(MimeTypes.APPLICATION_CAMERA_MOTION).m47549a();
                }
                i5 = iM46088d;
            }
            c4177ah.m46093f(i5 + iM46098j2);
        }
        return cVar;
    }

    /* JADX INFO: renamed from: a */
    private static C4591lo m49178a(AbstractC4494j1.a aVar, AbstractC4494j1.b bVar, long j3, C5269x6 c5269x6, boolean z2, boolean z3) throws C4250ch {
        long[] jArr;
        long[] jArr2;
        AbstractC4494j1.a aVarM48895d;
        Pair pairM49175a;
        AbstractC4494j1.a aVar2 = (AbstractC4494j1.a) AbstractC4198b1.m46363a(aVar.m48895d(1835297121));
        int iM49172a = m49172a(m49193c(((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar2.m48896e(1751411826))).f55345b));
        if (iM49172a == -1) {
            return null;
        }
        f fVarM49200f = m49200f(((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1953196132))).f55345b);
        long jM53977c = C16907C.TIME_UNSET;
        long j4 = j3 == C16907C.TIME_UNSET ? fVarM49200f.f55668b : j3;
        long jM49198e = m49198e(bVar.f55345b);
        if (j4 != C16907C.TIME_UNSET) {
            jM53977c = AbstractC5288xp.m53977c(j4, 1000000L, jM49198e);
        }
        long j5 = jM53977c;
        AbstractC4494j1.a aVar3 = (AbstractC4494j1.a) AbstractC4198b1.m46363a(((AbstractC4494j1.a) AbstractC4198b1.m46363a(aVar2.m48895d(1835626086))).m48895d(1937007212));
        Pair pairM49195d = m49195d(((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar2.m48896e(1835296868))).f55345b);
        c cVarM49177a = m49177a(((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar3.m48896e(1937011556))).f55345b, fVarM49200f.f55667a, fVarM49200f.f55669c, (String) pairM49195d.second, c5269x6, z3);
        if (z2 || (aVarM48895d = aVar.m48895d(1701082227)) == null || (pairM49175a = m49175a(aVarM48895d)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM49175a.first;
            jArr2 = (long[]) pairM49175a.second;
            jArr = jArr3;
        }
        if (cVarM49177a.f55656b == null) {
            return null;
        }
        return new C4591lo(fVarM49200f.f55667a, iM49172a, ((Long) pairM49195d.first).longValue(), jM49198e, j5, cVarM49177a.f55656b, cVarM49177a.f55658d, cVarM49177a.f55655a, cVarM49177a.f55657c, jArr, jArr2);
    }

    /* JADX INFO: renamed from: a */
    private static C4729mo m49179a(C4177ah c4177ah, int i3, int i4, String str) {
        int i5;
        int i6;
        int i7 = i3 + 8;
        while (true) {
            byte[] bArr = null;
            if (i7 - i3 >= i4) {
                return null;
            }
            c4177ah.m46093f(i7);
            int iM46098j = c4177ah.m46098j();
            if (c4177ah.m46098j() == 1952804451) {
                int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
                c4177ah.m46095g(1);
                if (iM48892c == 0) {
                    c4177ah.m46095g(1);
                    i6 = 0;
                    i5 = 0;
                } else {
                    int iM46111w = c4177ah.m46111w();
                    i5 = iM46111w & 15;
                    i6 = (iM46111w & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z2 = c4177ah.m46111w() == 1;
                int iM46111w2 = c4177ah.m46111w();
                byte[] bArr2 = new byte[16];
                c4177ah.m46083a(bArr2, 0, 16);
                if (z2 && iM46111w2 == 0) {
                    int iM46111w3 = c4177ah.m46111w();
                    bArr = new byte[iM46111w3];
                    c4177ah.m46083a(bArr, 0, iM46111w3);
                }
                return new C4729mo(z2, str, iM46111w2, bArr2, i6, i5, bArr);
            }
            i7 += iM46098j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0247  */
    /* JADX WARN: Code duplicated, block: B:111:0x0288  */
    /* JADX WARN: Code duplicated, block: B:112:0x028b  */
    /* JADX WARN: Code duplicated, block: B:117:0x02af  */
    /* JADX WARN: Code duplicated, block: B:119:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x035f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0368  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:152:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:156:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x0402  */
    /* JADX WARN: Code duplicated, block: B:166:0x0413  */
    /* JADX WARN: Code duplicated, block: B:167:0x0415  */
    /* JADX WARN: Code duplicated, block: B:169:0x0419  */
    /* JADX WARN: Code duplicated, block: B:173:0x0434  */
    /* JADX WARN: Code duplicated, block: B:174:0x0436  */
    /* JADX WARN: Code duplicated, block: B:177:0x043b  */
    /* JADX WARN: Code duplicated, block: B:178:0x043e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0441  */
    /* JADX WARN: Code duplicated, block: B:181:0x0444  */
    /* JADX WARN: Code duplicated, block: B:183:0x0447  */
    /* JADX WARN: Code duplicated, block: B:184:0x0449  */
    /* JADX WARN: Code duplicated, block: B:186:0x044d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0450  */
    /* JADX WARN: Code duplicated, block: B:191:0x045f  */
    /* JADX WARN: Code duplicated, block: B:193:0x046d  */
    /* JADX WARN: Code duplicated, block: B:194:0x047d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0485  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:210:0x042a A[EDGE_INSN: B:210:0x042a->B:171:0x042a BREAK  A[LOOP:2: B:154:0x03c7->B:170:0x0422], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x040c A[ADDED_TO_REGION, EDGE_INSN: B:213:0x040c->B:164:0x040c BREAK  A[LOOP:3: B:159:0x03fc->B:163:0x0407], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x04bc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x017b A[EDGE_INSN: B:223:0x017b->B:63:0x017b BREAK  A[LOOP:7: B:59:0x015e->B:62:0x0166], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c A[LOOP:0: B:51:0x0106->B:53:0x010c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166 A[LOOP:7: B:59:0x015e->B:62:0x0166, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1 A[ADDED_TO_REGION, LOOP:8: B:67:0x01a1->B:69:0x01a5, LOOP_START, PHI: r16 r21 r24
      0x01a1: PHI (r16v7 int) = (r16v3 int), (r16v8 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r21v5 int) = (r21v1 int), (r21v6 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r24v3 int) = (r24v1 int), (r24v5 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224 A[DONT_INVERT, LOOP:9: B:93:0x0224->B:97:0x022e, LOOP_START, PHI: r16
      0x0224: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:92:0x0222, B:97:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x022e A[LOOP:9: B:93:0x0224->B:97:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0234 A[EDGE_INSN: B:98:0x0234->B:99:0x0235 BREAK  A[LOOP:9: B:93:0x0224->B:97:0x022e]] */
    /* JADX INFO: renamed from: a */
    private static C4920ro m49180a(C4591lo c4591lo, AbstractC4494j1.a aVar, C5309y9 c5309y9) throws C4250ch {
        b eVar;
        boolean z2;
        int iM46072A;
        int iM46072A2;
        int iM46072A3;
        int iMo49202a;
        boolean z3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iM46072A4;
        int i3;
        int i4;
        int iM46098j;
        int i5;
        int iM46072A5;
        long j3;
        long j4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        int i14;
        C4591lo c4591lo2;
        String str;
        int i15;
        long[] jArr;
        int[] iArr;
        int i16;
        long j5;
        long[] jArr2;
        int[] iArr2;
        long j6;
        int i17;
        boolean zM49201a;
        int i18;
        int i19;
        int iMo49204c;
        int i20;
        int iM46072A6;
        int iM46098j2;
        int i21;
        long jM53977c;
        long[] jArr3;
        int i22;
        int i23;
        long[] jArr4;
        boolean z5;
        int[] iArr3;
        int[] iArr4;
        long[] jArr5;
        int i24;
        int i25;
        boolean z6;
        int i26;
        long[] jArr6;
        long[] jArr7;
        int[] iArr5;
        int i27;
        boolean z7;
        boolean z8;
        long[] jArr8;
        int[] iArr6;
        int i28;
        int[] iArr7;
        long[] jArr9;
        int i29;
        int[] iArr8;
        long j7;
        int i30;
        long j8;
        int i31;
        int i32;
        int[] iArr9;
        long j9;
        boolean z9;
        boolean z10;
        int i33;
        int i34;
        int i35;
        boolean z11;
        long[] jArr10;
        int[] iArr10;
        AbstractC4494j1.b bVarM48896e = aVar.m48896e(1937011578);
        if (bVarM48896e != null) {
            eVar = new d(bVarM48896e, c4591lo.f56131f);
        } else {
            AbstractC4494j1.b bVarM48896e2 = aVar.m48896e(1937013298);
            if (bVarM48896e2 == null) {
                throw C4250ch.m46849a("Track has no sample table size information", null);
            }
            eVar = new e(bVarM48896e2);
        }
        int iMo49203b = eVar.mo49203b();
        if (iMo49203b == 0) {
            return new C4920ro(c4591lo, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC4494j1.b bVarM48896e3 = aVar.m48896e(1937007471);
        if (bVarM48896e3 == null) {
            bVarM48896e3 = (AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1668232756));
            z2 = true;
        } else {
            z2 = false;
        }
        C4177ah c4177ah = bVarM48896e3.f55345b;
        C4177ah c4177ah2 = ((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1937011555))).f55345b;
        C4177ah c4177ah3 = ((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1937011827))).f55345b;
        AbstractC4494j1.b bVarM48896e4 = aVar.m48896e(1937011571);
        C4177ah c4177ah4 = bVarM48896e4 != null ? bVarM48896e4.f55345b : null;
        AbstractC4494j1.b bVarM48896e5 = aVar.m48896e(1668576371);
        C4177ah c4177ah5 = bVarM48896e5 != null ? bVarM48896e5.f55345b : null;
        a aVar2 = new a(c4177ah2, c4177ah, z2);
        c4177ah3.m46093f(12);
        int iM46072A7 = c4177ah3.m46072A() - 1;
        int iM46072A8 = c4177ah3.m46072A();
        int iM46072A9 = c4177ah3.m46072A();
        if (c4177ah5 != null) {
            c4177ah5.m46093f(12);
            iM46072A = c4177ah5.m46072A();
        } else {
            iM46072A = 0;
        }
        if (c4177ah4 != null) {
            c4177ah4.m46093f(12);
            iM46072A2 = c4177ah4.m46072A();
            if (iM46072A2 > 0) {
                iM46072A3 = c4177ah4.m46072A() - 1;
            } else {
                c4177ah4 = null;
            }
            iMo49202a = eVar.mo49202a();
            String str2 = c4591lo.f56131f.f54146m;
            if (iMo49202a == -1 && ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iM46072A7 == 0 && iM46072A == 0 && iM46072A2 == 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int i36 = aVar2.f55646a;
                jArr10 = new long[i36];
                iArr10 = new int[i36];
                while (aVar2.m49201a()) {
                    int i37 = aVar2.f55647b;
                    jArr10[i37] = aVar2.f55649d;
                    iArr10[i37] = aVar2.f55648c;
                }
                AbstractC4904r8.b bVarM51187a = AbstractC4904r8.m51187a(iMo49202a, jArr10, iArr10, iM46072A9);
                long[] jArr11 = bVarM51187a.f57762a;
                int[] iArr11 = bVarM51187a.f57763b;
                int i38 = bVarM51187a.f57764c;
                long[] jArr12 = bVarM51187a.f57765d;
                int[] iArr12 = bVarM51187a.f57766e;
                long j10 = bVarM51187a.f57767f;
                c4591lo2 = c4591lo;
                i15 = iMo49203b;
                jArr = jArr11;
                iArr = iArr11;
                i16 = i38;
                iArr2 = iArr12;
                j5 = j10;
                jArr2 = jArr12;
            } else {
                jArrCopyOf = new long[iMo49203b];
                iArrCopyOf = new int[iMo49203b];
                jArrCopyOf2 = new long[iMo49203b];
                iArrCopyOf2 = new int[iMo49203b];
                iM46072A4 = iM46072A3;
                i3 = 0;
                i4 = 0;
                iM46098j = 0;
                i5 = 0;
                iM46072A5 = 0;
                j3 = 0;
                j4 = 0;
                i6 = iM46072A;
                i7 = iM46072A9;
                i8 = iM46072A8;
                i9 = iM46072A7;
                i10 = iM46072A2;
                while (true) {
                    i11 = i9;
                    if (i3 < iMo49203b) {
                        i12 = i8;
                        i13 = i5;
                        break;
                    }
                    j6 = j4;
                    i17 = i5;
                    zM49201a = true;
                    while (i17 == 0) {
                        zM49201a = aVar2.m49201a();
                        if (zM49201a) {
                            break;
                        }
                        int i39 = i8;
                        long j11 = aVar2.f55649d;
                        i17 = aVar2.f55648c;
                        j6 = j11;
                        i8 = i39;
                        i7 = i7;
                        iMo49203b = iMo49203b;
                    }
                    i18 = iMo49203b;
                    i12 = i8;
                    i19 = i7;
                    if (!zM49201a) {
                        AbstractC4791oc.m50452d("AtomParsers", "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                        iMo49203b = i3;
                        i13 = i17;
                        break;
                    }
                    if (c4177ah5 != null) {
                        while (iM46072A5 == 0 && i6 > 0) {
                            iM46072A5 = c4177ah5.m46072A();
                            iM46098j = c4177ah5.m46098j();
                            i6--;
                        }
                        iM46072A5--;
                    }
                    int i40 = iM46098j;
                    jArrCopyOf[i3] = j6;
                    iMo49204c = eVar.mo49204c();
                    iArrCopyOf[i3] = iMo49204c;
                    if (iMo49204c > i4) {
                        i4 = iMo49204c;
                    }
                    jArrCopyOf2[i3] = j3 + ((long) i40);
                    if (c4177ah4 == null) {
                        i20 = 1;
                    } else {
                        i20 = 0;
                    }
                    iArrCopyOf2[i3] = i20;
                    if (i3 == iM46072A4) {
                        iArrCopyOf2[i3] = 1;
                        i10--;
                        if (i10 > 0) {
                            iM46072A4 = ((C4177ah) AbstractC4198b1.m46363a(c4177ah4)).m46072A() - 1;
                        }
                    }
                    int i41 = iM46072A4;
                    j3 += (long) i19;
                    iM46072A6 = i12 - 1;
                    if (iM46072A6 == 0 || i11 <= 0) {
                        iM46098j2 = i19;
                        i21 = i11;
                    } else {
                        iM46072A6 = c4177ah3.m46072A();
                        iM46098j2 = c4177ah3.m46098j();
                        i21 = i11 - 1;
                    }
                    int i42 = iM46072A6;
                    long j12 = j6 + ((long) iArrCopyOf[i3]);
                    i5 = i17 - 1;
                    i3++;
                    j4 = j12;
                    iM46072A4 = i41;
                    i7 = iM46098j2;
                    iMo49203b = i18;
                    iM46098j = i40;
                    i9 = i21;
                    i8 = i42;
                }
                long j13 = j3 + ((long) iM46098j);
                if (c4177ah5 != null) {
                    z4 = true;
                    break;
                }
                while (true) {
                    if (i6 > 0) {
                        z4 = true;
                        break;
                    }
                    if (c4177ah5.m46072A() != 0) {
                        z4 = false;
                        break;
                    }
                    c4177ah5.m46098j();
                    i6--;
                }
                if (i10 != 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                    i14 = iM46072A5;
                    if (i14 == 0 && z4) {
                        c4591lo2 = c4591lo;
                    }
                    i15 = iMo49203b;
                    jArr = jArrCopyOf;
                    iArr = iArrCopyOf;
                    i16 = i4;
                    j5 = j13;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                } else {
                    i14 = iM46072A5;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                c4591lo2 = c4591lo;
                sb.append(c4591lo2.f56126a);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i10);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i12);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i13);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i11);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i14);
                if (z4) {
                    str = "";
                } else {
                    str = ", ctts invalid";
                }
                sb.append(str);
                AbstractC4791oc.m50452d("AtomParsers", sb.toString());
                i15 = iMo49203b;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i16 = i4;
                j5 = j13;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            }
            jM53977c = AbstractC5288xp.m53977c(j5, 1000000L, c4591lo2.f56128c);
            jArr3 = c4591lo2.f56133h;
            if (jArr3 == null) {
                AbstractC5288xp.m53944a(jArr2, 1000000L, c4591lo2.f56128c);
                return new C4920ro(c4591lo, jArr, iArr, i16, jArr2, iArr2, jM53977c);
            }
            if (jArr3.length != 1 && c4591lo2.f56127b == 1 && jArr2.length >= 2) {
                long j14 = ((long[]) AbstractC4198b1.m46363a(c4591lo2.f56134i))[0];
                long jM53977c2 = j14 + AbstractC5288xp.m53977c(c4591lo2.f56133h[0], c4591lo2.f56128c, c4591lo2.f56129d);
                i22 = i15;
                if (m49187a(jArr2, j5, j14, jM53977c2)) {
                    long jM53977c3 = AbstractC5288xp.m53977c(j14 - jArr2[0], c4591lo2.f56131f.f54128A, c4591lo2.f56128c);
                    i23 = i16;
                    long jM53977c4 = AbstractC5288xp.m53977c(j5 - jM53977c2, c4591lo2.f56131f.f54128A, c4591lo2.f56128c);
                    if ((jM53977c3 != 0 || jM53977c4 != 0) && jM53977c3 <= 2147483647L && jM53977c4 <= 2147483647L) {
                        c5309y9.f60639a = (int) jM53977c3;
                        c5309y9.f60640b = (int) jM53977c4;
                        AbstractC5288xp.m53944a(jArr2, 1000000L, c4591lo2.f56128c);
                        return new C4920ro(c4591lo, jArr, iArr, i23, jArr2, iArr2, AbstractC5288xp.m53977c(c4591lo2.f56133h[0], 1000000L, c4591lo2.f56129d));
                    }
                }
                jArr4 = c4591lo2.f56133h;
                if (jArr4.length != 1 && jArr4[0] == 0) {
                    long j15 = ((long[]) AbstractC4198b1.m46363a(c4591lo2.f56134i))[0];
                    for (int i43 = 0; i43 < jArr2.length; i43++) {
                        jArr2[i43] = AbstractC5288xp.m53977c(jArr2[i43] - j15, 1000000L, c4591lo2.f56128c);
                    }
                    return new C4920ro(c4591lo, jArr, iArr, i23, jArr2, iArr2, AbstractC5288xp.m53977c(j5 - j15, 1000000L, c4591lo2.f56128c));
                }
                if (c4591lo2.f56127b == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                iArr3 = new int[jArr4.length];
                iArr4 = new int[jArr4.length];
                jArr5 = (long[]) AbstractC4198b1.m46363a(c4591lo2.f56134i);
                i24 = 0;
                i25 = 0;
                z6 = false;
                i26 = 0;
                while (true) {
                    jArr6 = c4591lo2.f56133h;
                    if (i24 >= jArr6.length) {
                        break;
                    }
                    long[] jArr13 = jArr;
                    int[] iArr13 = iArr;
                    j9 = jArr5[i24];
                    if (j9 != -1) {
                        long j16 = jArr6[i24];
                        boolean z12 = z6;
                        i34 = i26;
                        long jM53977c5 = AbstractC5288xp.m53977c(j16, c4591lo2.f56128c, c4591lo2.f56129d);
                        iArr3[i24] = AbstractC5288xp.m53961b(jArr2, j9, true, true);
                        z9 = z5;
                        iArr4[i24] = AbstractC5288xp.m53923a(jArr2, j9 + jM53977c5, z9, false);
                        while (true) {
                            i35 = iArr3[i24];
                            i33 = iArr4[i24];
                            if (i35 < i33 || (iArr2[i35] & 1) != 0) {
                                break;
                            }
                            iArr3[i24] = i35 + 1;
                        }
                        i25 += i33 - i35;
                        if (i34 != i35) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z10 = z12 | z11;
                    } else {
                        int i44 = i26;
                        z9 = z5;
                        z10 = z6;
                        i33 = i44;
                    }
                    i24++;
                    z6 = z10;
                    z5 = z9;
                    jArr = jArr13;
                    i26 = i33;
                    iArr = iArr13;
                }
                jArr7 = jArr;
                iArr5 = iArr;
                boolean z13 = z6;
                i27 = 0;
                if (i25 != i22) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z13 | z7;
                if (z8) {
                    jArr8 = new long[i25];
                } else {
                    jArr8 = jArr7;
                }
                if (z8) {
                    iArr6 = new int[i25];
                } else {
                    iArr6 = iArr5;
                }
                if (z8) {
                    i28 = 0;
                } else {
                    i28 = i23;
                }
                if (z8) {
                    iArr7 = new int[i25];
                } else {
                    iArr7 = iArr2;
                }
                jArr9 = new long[i25];
                i29 = i28;
                iArr8 = iArr5;
                j7 = 0;
                i30 = 0;
                while (i27 < c4591lo2.f56133h.length) {
                    j8 = c4591lo2.f56134i[i27];
                    i31 = iArr3[i27];
                    int[] iArr14 = iArr3;
                    i32 = iArr4[i27];
                    int[] iArr15 = iArr4;
                    if (z8) {
                        int i45 = i32 - i31;
                        System.arraycopy(jArr7, i31, jArr8, i30, i45);
                        iArr9 = iArr8;
                        System.arraycopy(iArr9, i31, iArr6, i30, i45);
                        System.arraycopy(iArr2, i31, iArr7, i30, i45);
                    } else {
                        iArr9 = iArr8;
                    }
                    int i46 = i29;
                    while (i31 < i32) {
                        int i47 = i27;
                        int[] iArr16 = iArr7;
                        long[] jArr14 = jArr2;
                        int[] iArr17 = iArr2;
                        long j17 = j7;
                        jArr9[i30] = AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d) + AbstractC5288xp.m53977c(Math.max(0L, jArr2[i31] - j8), 1000000L, c4591lo2.f56128c);
                        if (!z8 && iArr6[i30] > i46) {
                            i46 = iArr9[i31];
                        }
                        i30++;
                        i31++;
                        iArr2 = iArr17;
                        j7 = j17;
                        jArr2 = jArr14;
                        iArr7 = iArr16;
                        i27 = i47;
                    }
                    int i48 = i27;
                    i29 = i46;
                    j7 += c4591lo2.f56133h[i48];
                    iArr8 = iArr9;
                    iArr4 = iArr15;
                    jArr7 = jArr7;
                    iArr7 = iArr7;
                    i27 = i48 + 1;
                    iArr3 = iArr14;
                }
                return new C4920ro(c4591lo, jArr8, iArr6, i29, jArr9, iArr7, AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d));
            }
            i22 = i15;
            i23 = i16;
            jArr4 = c4591lo2.f56133h;
            if (jArr4.length != 1) {
            }
            if (c4591lo2.f56127b == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            iArr3 = new int[jArr4.length];
            iArr4 = new int[jArr4.length];
            jArr5 = (long[]) AbstractC4198b1.m46363a(c4591lo2.f56134i);
            i24 = 0;
            i25 = 0;
            z6 = false;
            i26 = 0;
            while (true) {
                jArr6 = c4591lo2.f56133h;
                if (i24 >= jArr6.length) {
                    break;
                    break;
                }
                long[] jArr15 = jArr;
                int[] iArr18 = iArr;
                j9 = jArr5[i24];
                if (j9 != -1) {
                    long j18 = jArr6[i24];
                    boolean z14 = z6;
                    i34 = i26;
                    long jM53977c6 = AbstractC5288xp.m53977c(j18, c4591lo2.f56128c, c4591lo2.f56129d);
                    iArr3[i24] = AbstractC5288xp.m53961b(jArr2, j9, true, true);
                    z9 = z5;
                    iArr4[i24] = AbstractC5288xp.m53923a(jArr2, j9 + jM53977c6, z9, false);
                    while (true) {
                        i35 = iArr3[i24];
                        i33 = iArr4[i24];
                        if (i35 < i33) {
                            break;
                        }
                        break;
                        break;
                        iArr3[i24] = i35 + 1;
                    }
                    i25 += i33 - i35;
                    if (i34 != i35) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z10 = z14 | z11;
                } else {
                    int i49 = i26;
                    z9 = z5;
                    z10 = z6;
                    i33 = i49;
                }
                i24++;
                z6 = z10;
                z5 = z9;
                jArr = jArr15;
                i26 = i33;
                iArr = iArr18;
            }
            jArr7 = jArr;
            iArr5 = iArr;
            boolean z15 = z6;
            i27 = 0;
            if (i25 != i22) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z15 | z7;
            if (z8) {
                jArr8 = new long[i25];
            } else {
                jArr8 = jArr7;
            }
            if (z8) {
                iArr6 = new int[i25];
            } else {
                iArr6 = iArr5;
            }
            if (z8) {
                i28 = 0;
            } else {
                i28 = i23;
            }
            if (z8) {
                iArr7 = new int[i25];
            } else {
                iArr7 = iArr2;
            }
            jArr9 = new long[i25];
            i29 = i28;
            iArr8 = iArr5;
            j7 = 0;
            i30 = 0;
            while (i27 < c4591lo2.f56133h.length) {
                j8 = c4591lo2.f56134i[i27];
                i31 = iArr3[i27];
                int[] iArr19 = iArr3;
                i32 = iArr4[i27];
                int[] iArr110 = iArr4;
                if (z8) {
                    int i410 = i32 - i31;
                    System.arraycopy(jArr7, i31, jArr8, i30, i410);
                    iArr9 = iArr8;
                    System.arraycopy(iArr9, i31, iArr6, i30, i410);
                    System.arraycopy(iArr2, i31, iArr7, i30, i410);
                } else {
                    iArr9 = iArr8;
                }
                int i411 = i29;
                while (i31 < i32) {
                    int i412 = i27;
                    int[] iArr111 = iArr7;
                    long[] jArr16 = jArr2;
                    int[] iArr112 = iArr2;
                    long j19 = j7;
                    jArr9[i30] = AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d) + AbstractC5288xp.m53977c(Math.max(0L, jArr2[i31] - j8), 1000000L, c4591lo2.f56128c);
                    if (!z8) {
                    }
                    i30++;
                    i31++;
                    iArr2 = iArr112;
                    j7 = j19;
                    jArr2 = jArr16;
                    iArr7 = iArr111;
                    i27 = i412;
                }
                int i413 = i27;
                i29 = i411;
                j7 += c4591lo2.f56133h[i413];
                iArr8 = iArr9;
                iArr4 = iArr110;
                jArr7 = jArr7;
                iArr7 = iArr7;
                i27 = i413 + 1;
                iArr3 = iArr19;
            }
            return new C4920ro(c4591lo, jArr8, iArr6, i29, jArr9, iArr7, AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d));
        }
        iM46072A2 = 0;
        iM46072A3 = -1;
        iMo49202a = eVar.mo49202a();
        String str3 = c4591lo.f56131f.f54146m;
        if (iMo49202a == -1) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            int i310 = aVar2.f55646a;
            jArr10 = new long[i310];
            iArr10 = new int[i310];
            while (aVar2.m49201a()) {
                int i311 = aVar2.f55647b;
                jArr10[i311] = aVar2.f55649d;
                iArr10[i311] = aVar2.f55648c;
            }
            AbstractC4904r8.b bVarM51187a2 = AbstractC4904r8.m51187a(iMo49202a, jArr10, iArr10, iM46072A9);
            long[] jArr17 = bVarM51187a2.f57762a;
            int[] iArr113 = bVarM51187a2.f57763b;
            int i312 = bVarM51187a2.f57764c;
            long[] jArr18 = bVarM51187a2.f57765d;
            int[] iArr114 = bVarM51187a2.f57766e;
            long j110 = bVarM51187a2.f57767f;
            c4591lo2 = c4591lo;
            i15 = iMo49203b;
            jArr = jArr17;
            iArr = iArr113;
            i16 = i312;
            iArr2 = iArr114;
            j5 = j110;
            jArr2 = jArr18;
        } else {
            jArrCopyOf = new long[iMo49203b];
            iArrCopyOf = new int[iMo49203b];
            jArrCopyOf2 = new long[iMo49203b];
            iArrCopyOf2 = new int[iMo49203b];
            iM46072A4 = iM46072A3;
            i3 = 0;
            i4 = 0;
            iM46098j = 0;
            i5 = 0;
            iM46072A5 = 0;
            j3 = 0;
            j4 = 0;
            i6 = iM46072A;
            i7 = iM46072A9;
            i8 = iM46072A8;
            i9 = iM46072A7;
            i10 = iM46072A2;
            while (true) {
                i11 = i9;
                if (i3 < iMo49203b) {
                    i12 = i8;
                    i13 = i5;
                    break;
                }
                j6 = j4;
                i17 = i5;
                zM49201a = true;
                while (i17 == 0) {
                    zM49201a = aVar2.m49201a();
                    if (zM49201a) {
                        break;
                        break;
                    }
                    int i313 = i8;
                    long j111 = aVar2.f55649d;
                    i17 = aVar2.f55648c;
                    j6 = j111;
                    i8 = i313;
                    i7 = i7;
                    iMo49203b = iMo49203b;
                }
                i18 = iMo49203b;
                i12 = i8;
                i19 = i7;
                if (!zM49201a) {
                    AbstractC4791oc.m50452d("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                    iMo49203b = i3;
                    i13 = i17;
                    break;
                }
                if (c4177ah5 != null) {
                    while (iM46072A5 == 0) {
                        iM46072A5 = c4177ah5.m46072A();
                        iM46098j = c4177ah5.m46098j();
                        i6--;
                    }
                    iM46072A5--;
                }
                int i414 = iM46098j;
                jArrCopyOf[i3] = j6;
                iMo49204c = eVar.mo49204c();
                iArrCopyOf[i3] = iMo49204c;
                if (iMo49204c > i4) {
                    i4 = iMo49204c;
                }
                jArrCopyOf2[i3] = j3 + ((long) i414);
                if (c4177ah4 == null) {
                    i20 = 1;
                } else {
                    i20 = 0;
                }
                iArrCopyOf2[i3] = i20;
                if (i3 == iM46072A4) {
                    iArrCopyOf2[i3] = 1;
                    i10--;
                    if (i10 > 0) {
                        iM46072A4 = ((C4177ah) AbstractC4198b1.m46363a(c4177ah4)).m46072A() - 1;
                    }
                }
                int i415 = iM46072A4;
                j3 += (long) i19;
                iM46072A6 = i12 - 1;
                if (iM46072A6 == 0) {
                    iM46098j2 = i19;
                    i21 = i11;
                } else {
                    iM46098j2 = i19;
                    i21 = i11;
                }
                int i416 = iM46072A6;
                long j112 = j6 + ((long) iArrCopyOf[i3]);
                i5 = i17 - 1;
                i3++;
                j4 = j112;
                iM46072A4 = i415;
                i7 = iM46098j2;
                iMo49203b = i18;
                iM46098j = i414;
                i9 = i21;
                i8 = i416;
            }
            long j113 = j3 + ((long) iM46098j);
            if (c4177ah5 != null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i6 > 0) {
                    z4 = true;
                    break;
                }
                if (c4177ah5.m46072A() != 0) {
                    z4 = false;
                    break;
                }
                c4177ah5.m46098j();
                i6--;
            }
            if (i10 != 0) {
                i14 = iM46072A5;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                c4591lo2 = c4591lo;
                sb2.append(c4591lo2.f56126a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i10);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i12);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i13);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i11);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i14);
                if (z4) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb2.append(str);
                AbstractC4791oc.m50452d("AtomParsers", sb2.toString());
            } else {
                i14 = iM46072A5;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                c4591lo2 = c4591lo;
                sb3.append(c4591lo2.f56126a);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(i10);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i12);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i13);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(i11);
                sb3.append(", remainingSamplesAtTimestampOffset ");
                sb3.append(i14);
                if (z4) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb3.append(str);
                AbstractC4791oc.m50452d("AtomParsers", sb3.toString());
            }
            i15 = iMo49203b;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i16 = i4;
            j5 = j113;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        jM53977c = AbstractC5288xp.m53977c(j5, 1000000L, c4591lo2.f56128c);
        jArr3 = c4591lo2.f56133h;
        if (jArr3 == null) {
            AbstractC5288xp.m53944a(jArr2, 1000000L, c4591lo2.f56128c);
            return new C4920ro(c4591lo, jArr, iArr, i16, jArr2, iArr2, jM53977c);
        }
        if (jArr3.length != 1) {
            i22 = i15;
            i23 = i16;
        } else {
            i22 = i15;
            i23 = i16;
        }
        jArr4 = c4591lo2.f56133h;
        if (jArr4.length != 1) {
        }
        if (c4591lo2.f56127b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        iArr3 = new int[jArr4.length];
        iArr4 = new int[jArr4.length];
        jArr5 = (long[]) AbstractC4198b1.m46363a(c4591lo2.f56134i);
        i24 = 0;
        i25 = 0;
        z6 = false;
        i26 = 0;
        while (true) {
            jArr6 = c4591lo2.f56133h;
            if (i24 >= jArr6.length) {
                break;
                break;
            }
            long[] jArr19 = jArr;
            int[] iArr115 = iArr;
            j9 = jArr5[i24];
            if (j9 != -1) {
                long j114 = jArr6[i24];
                boolean z16 = z6;
                i34 = i26;
                long jM53977c7 = AbstractC5288xp.m53977c(j114, c4591lo2.f56128c, c4591lo2.f56129d);
                iArr3[i24] = AbstractC5288xp.m53961b(jArr2, j9, true, true);
                z9 = z5;
                iArr4[i24] = AbstractC5288xp.m53923a(jArr2, j9 + jM53977c7, z9, false);
                while (true) {
                    i35 = iArr3[i24];
                    i33 = iArr4[i24];
                    if (i35 < i33) {
                        break;
                        break;
                    }
                    break;
                    break;
                    iArr3[i24] = i35 + 1;
                }
                i25 += i33 - i35;
                if (i34 != i35) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z10 = z16 | z11;
            } else {
                int i417 = i26;
                z9 = z5;
                z10 = z6;
                i33 = i417;
            }
            i24++;
            z6 = z10;
            z5 = z9;
            jArr = jArr19;
            i26 = i33;
            iArr = iArr115;
        }
        jArr7 = jArr;
        iArr5 = iArr;
        boolean z17 = z6;
        i27 = 0;
        if (i25 != i22) {
            z7 = true;
        } else {
            z7 = false;
        }
        z8 = z17 | z7;
        if (z8) {
            jArr8 = new long[i25];
        } else {
            jArr8 = jArr7;
        }
        if (z8) {
            iArr6 = new int[i25];
        } else {
            iArr6 = iArr5;
        }
        if (z8) {
            i28 = 0;
        } else {
            i28 = i23;
        }
        if (z8) {
            iArr7 = new int[i25];
        } else {
            iArr7 = iArr2;
        }
        jArr9 = new long[i25];
        i29 = i28;
        iArr8 = iArr5;
        j7 = 0;
        i30 = 0;
        while (i27 < c4591lo2.f56133h.length) {
            j8 = c4591lo2.f56134i[i27];
            i31 = iArr3[i27];
            int[] iArr116 = iArr3;
            i32 = iArr4[i27];
            int[] iArr117 = iArr4;
            if (z8) {
                int i418 = i32 - i31;
                System.arraycopy(jArr7, i31, jArr8, i30, i418);
                iArr9 = iArr8;
                System.arraycopy(iArr9, i31, iArr6, i30, i418);
                System.arraycopy(iArr2, i31, iArr7, i30, i418);
            } else {
                iArr9 = iArr8;
            }
            int i419 = i29;
            while (i31 < i32) {
                int i4110 = i27;
                int[] iArr118 = iArr7;
                long[] jArr110 = jArr2;
                int[] iArr119 = iArr2;
                long j115 = j7;
                jArr9[i30] = AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d) + AbstractC5288xp.m53977c(Math.max(0L, jArr2[i31] - j8), 1000000L, c4591lo2.f56128c);
                if (!z8) {
                }
                i30++;
                i31++;
                iArr2 = iArr119;
                j7 = j115;
                jArr2 = jArr110;
                iArr7 = iArr118;
                i27 = i4110;
            }
            int i4111 = i27;
            i29 = i419;
            j7 += c4591lo2.f56133h[i4111];
            iArr8 = iArr9;
            iArr4 = iArr117;
            jArr7 = jArr7;
            iArr7 = iArr7;
            i27 = i4111 + 1;
            iArr3 = iArr116;
        }
        return new C4920ro(c4591lo, jArr8, iArr6, i29, jArr9, iArr7, AbstractC5288xp.m53977c(j7, 1000000L, c4591lo2.f56129d));
    }

    /* JADX INFO: renamed from: a */
    public static List m49181a(AbstractC4494j1.a aVar, C5309y9 c5309y9, long j3, C5269x6 c5269x6, boolean z2, boolean z3, Function function) {
        C4591lo c4591lo;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < aVar.f55344d.size(); i3++) {
            AbstractC4494j1.a aVar2 = (AbstractC4494j1.a) aVar.f55344d.get(i3);
            if (aVar2.f55341a == 1953653099 && (c4591lo = (C4591lo) function.apply(m49178a(aVar2, (AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1836476516)), j3, c5269x6, z2, z3))) != null) {
                arrayList.add(m49180a(c4591lo, (AbstractC4494j1.a) AbstractC4198b1.m46363a(((AbstractC4494j1.a) AbstractC4198b1.m46363a(((AbstractC4494j1.a) AbstractC4198b1.m46363a(aVar2.m48895d(1835297121))).m48895d(1835626086))).m48895d(1937007212)), c5309y9));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m49182a(C4177ah c4177ah) {
        int iM46088d = c4177ah.m46088d();
        c4177ah.m46095g(4);
        if (c4177ah.m46098j() != 1751411826) {
            iM46088d += 4;
        }
        c4177ah.m46093f(iM46088d);
    }

    /* JADX INFO: renamed from: a */
    private static void m49183a(C4177ah c4177ah, int i3, int i4, int i5, int i6, int i7, C5269x6 c5269x6, c cVar, int i8) throws C4250ch {
        String str;
        C5269x6 c5269x7;
        String str2;
        C4177ah c4177ah2 = c4177ah;
        int i9 = i4;
        int i10 = i5;
        C5269x6 c5269x6M53755a = c5269x6;
        c4177ah2.m46093f(i9 + 16);
        c4177ah2.m46095g(16);
        int iM46074C = c4177ah.m46074C();
        int iM46074C2 = c4177ah.m46074C();
        c4177ah2.m46095g(50);
        int iM46088d = c4177ah.m46088d();
        int iIntValue = i3;
        if (iIntValue == 1701733238) {
            Pair pairM49196d = m49196d(c4177ah2, i9, i10);
            if (pairM49196d != null) {
                iIntValue = ((Integer) pairM49196d.first).intValue();
                c5269x6M53755a = c5269x6M53755a == null ? null : c5269x6M53755a.m53755a(((C4729mo) pairM49196d.second).f56806b);
                cVar.f55655a[i8] = (C4729mo) pairM49196d.second;
            }
            c4177ah2.m46093f(iM46088d);
        }
        String str3 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str = MimeTypes.VIDEO_MPEG;
        } else {
            str = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        float fM49192c = 1.0f;
        int i11 = -1;
        String str4 = null;
        List listM47260a = null;
        byte[] bArrM49194c = null;
        C4899r3 c4899r3 = null;
        boolean z2 = false;
        while (true) {
            if (iM46088d - i9 >= i10) {
                c5269x7 = c5269x6M53755a;
                break;
            }
            c4177ah2.m46093f(iM46088d);
            int iM46088d2 = c4177ah.m46088d();
            String str5 = str3;
            int iM46098j = c4177ah.m46098j();
            if (iM46098j == 0) {
                c5269x7 = c5269x6M53755a;
                if (c4177ah.m46088d() - i9 == i10) {
                    break;
                }
            } else {
                c5269x7 = c5269x6M53755a;
            }
            AbstractC4612m8.m49677a(iM46098j > 0, "childAtomSize must be positive");
            int iM46098j2 = c4177ah.m46098j();
            if (iM46098j2 == 1635148611) {
                AbstractC4612m8.m49677a(str == null, (String) null);
                c4177ah2.m46093f(iM46088d2 + 8);
                C5227w1 c5227w1M53297b = C5227w1.m53297b(c4177ah);
                listM47260a = c5227w1M53297b.f59936a;
                cVar.f55657c = c5227w1M53297b.f59937b;
                if (!z2) {
                    fM49192c = c5227w1M53297b.f59940e;
                }
                str4 = c5227w1M53297b.f59941f;
                str2 = "video/avc";
            } else if (iM46098j2 == 1752589123) {
                AbstractC4612m8.m49677a(str == null, (String) null);
                c4177ah2.m46093f(iM46088d2 + 8);
                C4752na c4752naM50223a = C4752na.m50223a(c4177ah);
                listM47260a = c4752naM50223a.f56883a;
                cVar.f55657c = c4752naM50223a.f56884b;
                str4 = c4752naM50223a.f56885c;
                str2 = "video/hevc";
            } else {
                if (iM46098j2 == 1685480259 || iM46098j2 == 1685485123) {
                    C5232w6 c5232w6M53372a = C5232w6.m53372a(c4177ah);
                    if (c5232w6M53372a != null) {
                        str4 = c5232w6M53372a.f60016c;
                        str = "video/dolby-vision";
                    }
                } else if (iM46098j2 == 1987076931) {
                    AbstractC4612m8.m49677a(str == null, (String) null);
                    str2 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else if (iM46098j2 == 1635135811) {
                    AbstractC4612m8.m49677a(str == null, (String) null);
                    str = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                } else if (iM46098j2 == 1681012275) {
                    AbstractC4612m8.m49677a(str == null, (String) null);
                    str = str5;
                } else if (iM46098j2 == 1702061171) {
                    AbstractC4612m8.m49677a(str == null, (String) null);
                    Pair pairM49174a = m49174a(c4177ah2, iM46088d2);
                    String str6 = (String) pairM49174a.first;
                    byte[] bArr = (byte[]) pairM49174a.second;
                    if (bArr != null) {
                        listM47260a = AbstractC4283db.m47260a(bArr);
                    }
                    str = str6;
                } else if (iM46098j2 == 1885434736) {
                    fM49192c = m49192c(c4177ah2, iM46088d2);
                    z2 = true;
                } else if (iM46098j2 == 1937126244) {
                    bArrM49194c = m49194c(c4177ah2, iM46088d2, iM46098j);
                } else if (iM46098j2 == 1936995172) {
                    int iM46111w = c4177ah.m46111w();
                    c4177ah2.m46095g(3);
                    if (iM46111w == 0) {
                        int iM46111w2 = c4177ah.m46111w();
                        if (iM46111w2 == 0) {
                            i11 = 0;
                        } else if (iM46111w2 == 1) {
                            i11 = 1;
                        } else if (iM46111w2 == 2) {
                            i11 = 2;
                        } else if (iM46111w2 == 3) {
                            i11 = 3;
                        }
                    }
                } else if (iM46098j2 == 1668246642) {
                    int iM46098j3 = c4177ah.m46098j();
                    boolean z3 = iM46098j3 == 1852009592;
                    if (z3 || iM46098j3 == 1852009571) {
                        int iM46074C3 = c4177ah.m46074C();
                        int iM46074C4 = c4177ah.m46074C();
                        c4177ah2.m46095g(2);
                        c4899r3 = new C4899r3(C4899r3.m51099a(iM46074C3), z3 && (c4177ah.m46111w() & 128) != 0 ? 1 : 2, C4899r3.m51101b(iM46074C4), null);
                    } else {
                        AbstractC4791oc.m50452d("AtomParsers", "Unsupported color type: " + AbstractC4494j1.m48890a(iM46098j3));
                    }
                }
                iM46088d += iM46098j;
                c4177ah2 = c4177ah;
                i9 = i4;
                i10 = i5;
                str3 = str5;
                c5269x6M53755a = c5269x7;
            }
            str = str2;
            iM46088d += iM46098j;
            c4177ah2 = c4177ah;
            i9 = i4;
            i10 = i5;
            str3 = str5;
            c5269x6M53755a = c5269x7;
        }
        if (str == null) {
            return;
        }
        cVar.f55656b = new C4318e9.b().m47562h(i6).m47560f(str).m47546a(str4).m47571q(iM46074C).m47561g(iM46074C2).m47550b(fM49192c).m47567m(i7).m47548a(bArrM49194c).m47570p(i11).m47547a(listM47260a).m47545a(c5269x7).m47544a(c4899r3).m47549a();
    }

    /* JADX INFO: renamed from: a */
    private static void m49184a(C4177ah c4177ah, int i3, int i4, int i5, int i6, String str, c cVar) {
        c4177ah.m46093f(i4 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        AbstractC4283db abstractC4283dbM47260a = null;
        long j3 = Long.MAX_VALUE;
        if (i3 != 1414810956) {
            if (i3 == 1954034535) {
                int i7 = i5 - 16;
                byte[] bArr = new byte[i7];
                c4177ah.m46083a(bArr, 0, i7);
                abstractC4283dbM47260a = AbstractC4283db.m47260a(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i3 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i3 == 1937010800) {
                j3 = 0;
            } else {
                if (i3 != 1664495672) {
                    throw new IllegalStateException();
                }
                cVar.f55658d = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        cVar.f55656b = new C4318e9.b().m47562h(i6).m47560f(str2).m47558e(str).m47542a(j3).m47547a(abstractC4283dbM47260a).m47549a();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015b  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0185  */
    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:138:0x028b  */
    /* JADX WARN: Code duplicated, block: B:140:0x028e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0295  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0151  */
    /* JADX INFO: renamed from: a */
    private static void m49185a(C4177ah c4177ah, int i3, int i4, int i5, int i6, String str, boolean z2, C5269x6 c5269x6, c cVar, int i7) throws C4250ch {
        int iM46074C;
        int iM46112x;
        int iM46072A;
        C5269x6 c5269x6M53755a;
        String str2;
        String str3;
        int i8;
        String str4;
        String str5;
        List listM47260a;
        int iM46098j;
        int iM46098j2;
        int iM49173a;
        byte[] bArr;
        List listM52648a;
        int i9 = i4;
        int i10 = i5;
        c4177ah.m46093f(i9 + 16);
        if (z2) {
            iM46074C = c4177ah.m46074C();
            c4177ah.m46095g(6);
        } else {
            c4177ah.m46095g(8);
            iM46074C = 0;
        }
        boolean z3 = true;
        if (iM46074C == 0 || iM46074C == 1) {
            int iM46074C2 = c4177ah.m46074C();
            c4177ah.m46095g(6);
            iM46112x = c4177ah.m46112x();
            if (iM46074C == 1) {
                c4177ah.m46095g(16);
            }
            iM46072A = iM46074C2;
        } else {
            if (iM46074C != 2) {
                return;
            }
            c4177ah.m46095g(16);
            iM46112x = (int) Math.round(c4177ah.m46096h());
            iM46072A = c4177ah.m46072A();
            c4177ah.m46095g(20);
        }
        int iM46088d = c4177ah.m46088d();
        int iIntValue = i3;
        if (iIntValue == 1701733217) {
            Pair pairM49196d = m49196d(c4177ah, i9, i10);
            if (pairM49196d != null) {
                iIntValue = ((Integer) pairM49196d.first).intValue();
                c5269x6M53755a = c5269x6 == null ? null : c5269x6.m53755a(((C4729mo) pairM49196d.second).f56806b);
                cVar.f55655a[i7] = (C4729mo) pairM49196d.second;
            } else {
                c5269x6M53755a = c5269x6;
            }
            c4177ah.m46093f(iM46088d);
        } else {
            c5269x6M53755a = c5269x6;
        }
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                str3 = MimeTypes.AUDIO_RAW;
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i8 = 2;
                } else if (iIntValue == 1953984371) {
                    i8 = DriveFile.MODE_READ_ONLY;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else {
                    i8 = -1;
                    str3 = null;
                }
                str4 = str3;
                str5 = null;
                listM47260a = null;
                while (iM46088d - i9 < i10) {
                    c4177ah.m46093f(iM46088d);
                    iM46098j = c4177ah.m46098j();
                    if (iM46098j <= 0) {
                        z3 = false;
                    }
                    AbstractC4612m8.m49677a(z3, "childAtomSize must be positive");
                    iM46098j2 = c4177ah.m46098j();
                    if (iM46098j2 == 1835557187) {
                        int i11 = iM46098j - 13;
                        byte[] bArr2 = new byte[i11];
                        c4177ah.m46093f(iM46088d + 13);
                        c4177ah.m46083a(bArr2, 0, i11);
                        listM52648a = AbstractC4283db.m47260a(bArr2);
                    } else {
                        if (iM46098j2 != 1702061171 || (z2 && iM46098j2 == 2002876005)) {
                            z3 = true;
                            if (iM46098j2 == 1702061171) {
                                iM49173a = iM46088d;
                            } else {
                                iM49173a = m49173a(c4177ah, iM46088d, iM46098j);
                            }
                            if (iM49173a != -1) {
                                Pair pairM49174a = m49174a(c4177ah, iM49173a);
                                str4 = (String) pairM49174a.first;
                                bArr = (byte[]) pairM49174a.second;
                                if (bArr != null) {
                                    if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                        AbstractC4118a.b bVarM45718a = AbstractC4118a.m45718a(bArr);
                                        iM46112x = bVarM45718a.f52793a;
                                        iM46072A = bVarM45718a.f52794b;
                                        str5 = bVarM45718a.f52795c;
                                    }
                                    listM47260a = AbstractC4283db.m47260a(bArr);
                                }
                            }
                        } else {
                            if (iM46098j2 == 1684103987) {
                                c4177ah.m46093f(iM46088d + 8);
                                cVar.f55656b = AbstractC4529k.m49149a(c4177ah, Integer.toString(i6), str, c5269x6M53755a);
                            } else if (iM46098j2 == 1684366131) {
                                c4177ah.m46093f(iM46088d + 8);
                                cVar.f55656b = AbstractC4529k.m49153b(c4177ah, Integer.toString(i6), str, c5269x6M53755a);
                            } else if (iM46098j2 == 1684103988) {
                                c4177ah.m46093f(iM46088d + 8);
                                cVar.f55656b = AbstractC4741n.m50187a(c4177ah, Integer.toString(i6), str, c5269x6M53755a);
                            } else if (iM46098j2 == 1684305011) {
                                cVar.f55656b = new C4318e9.b().m47562h(i6).m47560f(str4).m47553c(iM46072A).m47568n(iM46112x).m47545a(c5269x6M53755a).m47558e(str).m47549a();
                            } else if (iM46098j2 == 1682927731) {
                                int i12 = iM46098j - 8;
                                byte[] bArr3 = f55645a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i12);
                                c4177ah.m46093f(iM46088d + 8);
                                c4177ah.m46083a(bArrCopyOf, bArr3.length, i12);
                                listM52648a = AbstractC5131tg.m52648a(bArrCopyOf);
                            } else if (iM46098j2 == 1684425825) {
                                byte[] bArr4 = new byte[iM46098j - 8];
                                bArr4[0] = 102;
                                z3 = true;
                                bArr4[1] = 76;
                                bArr4[2] = 97;
                                bArr4[3] = 67;
                                c4177ah.m46093f(iM46088d + 12);
                                c4177ah.m46083a(bArr4, 4, iM46098j - 12);
                                listM47260a = AbstractC4283db.m47260a(bArr4);
                            } else {
                                z3 = true;
                                if (iM46098j2 == 1634492771) {
                                    int i13 = iM46098j - 12;
                                    byte[] bArr5 = new byte[i13];
                                    c4177ah.m46093f(iM46088d + 12);
                                    c4177ah.m46083a(bArr5, 0, i13);
                                    Pair pairM50357a = AbstractC4782o3.m50357a(bArr5);
                                    int iIntValue2 = ((Integer) pairM50357a.first).intValue();
                                    int iIntValue3 = ((Integer) pairM50357a.second).intValue();
                                    listM47260a = AbstractC4283db.m47260a(bArr5);
                                    iM46112x = iIntValue2;
                                    iM46072A = iIntValue3;
                                }
                            }
                            z3 = true;
                        }
                        iM46088d += iM46098j;
                        i9 = i4;
                        i10 = i5;
                    }
                    listM47260a = listM52648a;
                    z3 = true;
                    iM46088d += iM46098j;
                    i9 = i4;
                    i10 = i5;
                }
                if (cVar.f55656b == null || str4 == null) {
                }
                cVar.f55656b = new C4318e9.b().m47562h(i6).m47560f(str4).m47546a(str5).m47553c(iM46072A).m47568n(iM46112x).m47564j(i8).m47547a(listM47260a).m47545a(c5269x6M53755a).m47558e(str).m47549a();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        str3 = str2;
        i8 = -1;
        str4 = str3;
        str5 = null;
        listM47260a = null;
        while (iM46088d - i9 < i10) {
            c4177ah.m46093f(iM46088d);
            iM46098j = c4177ah.m46098j();
            if (iM46098j <= 0) {
                z3 = false;
            }
            AbstractC4612m8.m49677a(z3, "childAtomSize must be positive");
            iM46098j2 = c4177ah.m46098j();
            if (iM46098j2 == 1835557187) {
                int i14 = iM46098j - 13;
                byte[] bArr6 = new byte[i14];
                c4177ah.m46093f(iM46088d + 13);
                c4177ah.m46083a(bArr6, 0, i14);
                listM52648a = AbstractC4283db.m47260a(bArr6);
            } else {
                if (iM46098j2 != 1702061171) {
                    z3 = true;
                    if (iM46098j2 == 1702061171) {
                        iM49173a = iM46088d;
                    } else {
                        iM49173a = m49173a(c4177ah, iM46088d, iM46098j);
                    }
                    if (iM49173a != -1) {
                        Pair pairM49174a2 = m49174a(c4177ah, iM49173a);
                        str4 = (String) pairM49174a2.first;
                        bArr = (byte[]) pairM49174a2.second;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AbstractC4118a.b bVarM45718a2 = AbstractC4118a.m45718a(bArr);
                                iM46112x = bVarM45718a2.f52793a;
                                iM46072A = bVarM45718a2.f52794b;
                                str5 = bVarM45718a2.f52795c;
                            }
                            listM47260a = AbstractC4283db.m47260a(bArr);
                        }
                    }
                } else {
                    z3 = true;
                    if (iM46098j2 == 1702061171) {
                        iM49173a = iM46088d;
                    } else {
                        iM49173a = m49173a(c4177ah, iM46088d, iM46098j);
                    }
                    if (iM49173a != -1) {
                        Pair pairM49174a3 = m49174a(c4177ah, iM49173a);
                        str4 = (String) pairM49174a3.first;
                        bArr = (byte[]) pairM49174a3.second;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AbstractC4118a.b bVarM45718a3 = AbstractC4118a.m45718a(bArr);
                                iM46112x = bVarM45718a3.f52793a;
                                iM46072A = bVarM45718a3.f52794b;
                                str5 = bVarM45718a3.f52795c;
                            }
                            listM47260a = AbstractC4283db.m47260a(bArr);
                        }
                    }
                }
                iM46088d += iM46098j;
                i9 = i4;
                i10 = i5;
            }
            listM47260a = listM52648a;
            z3 = true;
            iM46088d += iM46098j;
            i9 = i4;
            i10 = i5;
        }
        if (cVar.f55656b == null) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m49186a(C4177ah c4177ah, int i3, int i4, int i5, c cVar) {
        c4177ah.m46093f(i4 + 16);
        if (i3 == 1835365492) {
            c4177ah.m46108t();
            String strM46108t = c4177ah.m46108t();
            if (strM46108t != null) {
                cVar.f55656b = new C4318e9.b().m47562h(i5).m47560f(strM46108t).m47549a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49187a(long[] jArr, long j3, long j4, long j5) {
        int length = jArr.length - 1;
        return jArr[0] <= j4 && j4 < jArr[AbstractC5288xp.m53913a(4, 0, length)] && jArr[AbstractC5288xp.m53913a(jArr.length - 4, 0, length)] < j5 && j5 <= j3;
    }

    /* JADX INFO: renamed from: b */
    private static int m49188b(C4177ah c4177ah) {
        int iM46111w = c4177ah.m46111w();
        int i3 = iM46111w & 127;
        while ((iM46111w & 128) == 128) {
            iM46111w = c4177ah.m46111w();
            i3 = (i3 << 7) | (iM46111w & 127);
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    static Pair m49189b(C4177ah c4177ah, int i3, int i4) throws C4250ch {
        int i5 = i3 + 8;
        String strM46086c = null;
        Integer numValueOf = null;
        int i6 = -1;
        int i7 = 0;
        while (i5 - i3 < i4) {
            c4177ah.m46093f(i5);
            int iM46098j = c4177ah.m46098j();
            int iM46098j2 = c4177ah.m46098j();
            if (iM46098j2 == 1718775137) {
                numValueOf = Integer.valueOf(c4177ah.m46098j());
            } else if (iM46098j2 == 1935894637) {
                c4177ah.m46095g(4);
                strM46086c = c4177ah.m46086c(4);
            } else if (iM46098j2 == 1935894633) {
                i6 = i5;
                i7 = iM46098j;
            }
            i5 += iM46098j;
        }
        if (!C16907C.CENC_TYPE_cenc.equals(strM46086c) && !C16907C.CENC_TYPE_cbc1.equals(strM46086c) && !C16907C.CENC_TYPE_cens.equals(strM46086c) && !C16907C.CENC_TYPE_cbcs.equals(strM46086c)) {
            return null;
        }
        AbstractC4612m8.m49677a(numValueOf != null, "frma atom is mandatory");
        AbstractC4612m8.m49677a(i6 != -1, "schi atom is mandatory");
        C4729mo c4729moM49179a = m49179a(c4177ah, i6, i7, strM46086c);
        AbstractC4612m8.m49677a(c4729moM49179a != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (C4729mo) AbstractC5288xp.m53932a(c4729moM49179a));
    }

    /* JADX INFO: renamed from: b */
    private static C4175af m49190b(C4177ah c4177ah, int i3) {
        c4177ah.m46095g(8);
        ArrayList arrayList = new ArrayList();
        while (c4177ah.m46088d() < i3) {
            C4175af.b bVarM48278b = AbstractC4398gf.m48278b(c4177ah);
            if (bVarM48278b != null) {
                arrayList.add(bVarM48278b);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4175af(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static C4175af m49191b(AbstractC4494j1.a aVar) {
        AbstractC4494j1.b bVarM48896e = aVar.m48896e(1751411826);
        AbstractC4494j1.b bVarM48896e2 = aVar.m48896e(1801812339);
        AbstractC4494j1.b bVarM48896e3 = aVar.m48896e(1768715124);
        if (bVarM48896e == null || bVarM48896e2 == null || bVarM48896e3 == null || m49193c(bVarM48896e.f55345b) != 1835299937) {
            return null;
        }
        C4177ah c4177ah = bVarM48896e2.f55345b;
        c4177ah.m46093f(12);
        int iM46098j = c4177ah.m46098j();
        String[] strArr = new String[iM46098j];
        for (int i3 = 0; i3 < iM46098j; i3++) {
            int iM46098j2 = c4177ah.m46098j();
            c4177ah.m46095g(4);
            strArr[i3] = c4177ah.m46086c(iM46098j2 - 8);
        }
        C4177ah c4177ah2 = bVarM48896e3.f55345b;
        c4177ah2.m46093f(8);
        ArrayList arrayList = new ArrayList();
        while (c4177ah2.m46076a() > 8) {
            int iM46088d = c4177ah2.m46088d();
            int iM46098j3 = c4177ah2.m46098j();
            int iM46098j4 = c4177ah2.m46098j() - 1;
            if (iM46098j4 < 0 || iM46098j4 >= iM46098j) {
                AbstractC4791oc.m50452d("AtomParsers", "Skipped metadata with unknown key index: " + iM46098j4);
            } else {
                C4322ed c4322edM48270a = AbstractC4398gf.m48270a(c4177ah2, iM46088d + iM46098j3, strArr[iM46098j4]);
                if (c4322edM48270a != null) {
                    arrayList.add(c4322edM48270a);
                }
            }
            c4177ah2.m46093f(iM46088d + iM46098j3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4175af(arrayList);
    }

    /* JADX INFO: renamed from: c */
    private static float m49192c(C4177ah c4177ah, int i3) {
        c4177ah.m46093f(i3 + 8);
        return c4177ah.m46072A() / c4177ah.m46072A();
    }

    /* JADX INFO: renamed from: c */
    private static int m49193c(C4177ah c4177ah) {
        c4177ah.m46093f(16);
        return c4177ah.m46098j();
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m49194c(C4177ah c4177ah, int i3, int i4) {
        int i5 = i3 + 8;
        while (i5 - i3 < i4) {
            c4177ah.m46093f(i5);
            int iM46098j = c4177ah.m46098j();
            if (c4177ah.m46098j() == 1886547818) {
                return Arrays.copyOfRange(c4177ah.m46087c(), i5, iM46098j + i5);
            }
            i5 += iM46098j;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static Pair m49195d(C4177ah c4177ah) {
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        c4177ah.m46095g(iM48892c == 0 ? 8 : 16);
        long jM46113y = c4177ah.m46113y();
        c4177ah.m46095g(iM48892c == 0 ? 4 : 8);
        int iM46074C = c4177ah.m46074C();
        return Pair.create(Long.valueOf(jM46113y), "" + ((char) (((iM46074C >> 10) & 31) + 96)) + ((char) (((iM46074C >> 5) & 31) + 96)) + ((char) ((iM46074C & 31) + 96)));
    }

    /* JADX INFO: renamed from: d */
    private static Pair m49196d(C4177ah c4177ah, int i3, int i4) throws C4250ch {
        Pair pairM49189b;
        int iM46088d = c4177ah.m46088d();
        while (iM46088d - i3 < i4) {
            c4177ah.m46093f(iM46088d);
            int iM46098j = c4177ah.m46098j();
            AbstractC4612m8.m49677a(iM46098j > 0, "childAtomSize must be positive");
            if (c4177ah.m46098j() == 1936289382 && (pairM49189b = m49189b(c4177ah, iM46088d, iM46098j)) != null) {
                return pairM49189b;
            }
            iM46088d += iM46098j;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static C4175af m49197d(C4177ah c4177ah, int i3) {
        c4177ah.m46095g(12);
        while (c4177ah.m46088d() < i3) {
            int iM46088d = c4177ah.m46088d();
            int iM46098j = c4177ah.m46098j();
            if (c4177ah.m46098j() == 1935766900) {
                if (iM46098j < 14) {
                    return null;
                }
                c4177ah.m46095g(5);
                int iM46111w = c4177ah.m46111w();
                if (iM46111w != 12 && iM46111w != 13) {
                    return null;
                }
                float f3 = iM46111w == 12 ? 240.0f : 120.0f;
                c4177ah.m46095g(1);
                return new C4175af(new C4550kk(f3, c4177ah.m46111w()));
            }
            c4177ah.m46093f(iM46088d + iM46098j);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static long m49198e(C4177ah c4177ah) {
        c4177ah.m46093f(8);
        c4177ah.m46095g(AbstractC4494j1.m48892c(c4177ah.m46098j()) != 0 ? 16 : 8);
        return c4177ah.m46113y();
    }

    /* JADX INFO: renamed from: e */
    private static C4175af m49199e(C4177ah c4177ah, int i3) {
        c4177ah.m46095g(8);
        m49182a(c4177ah);
        while (c4177ah.m46088d() < i3) {
            int iM46088d = c4177ah.m46088d();
            int iM46098j = c4177ah.m46098j();
            if (c4177ah.m46098j() == 1768715124) {
                c4177ah.m46093f(iM46088d);
                return m49190b(c4177ah, iM46088d + iM46098j);
            }
            c4177ah.m46093f(iM46088d + iM46098j);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static f m49200f(C4177ah c4177ah) {
        long j3;
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        c4177ah.m46095g(iM48892c == 0 ? 8 : 16);
        int iM46098j = c4177ah.m46098j();
        c4177ah.m46095g(4);
        int iM46088d = c4177ah.m46088d();
        int i3 = iM48892c == 0 ? 4 : 8;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            j3 = C16907C.TIME_UNSET;
            if (i5 >= i3) {
                c4177ah.m46095g(i3);
                break;
            }
            if (c4177ah.m46087c()[iM46088d + i5] != -1) {
                long jM46113y = iM48892c == 0 ? c4177ah.m46113y() : c4177ah.m46073B();
                if (jM46113y == 0) {
                    break;
                }
                j3 = jM46113y;
                break;
            }
            i5++;
        }
        c4177ah.m46095g(16);
        int iM46098j2 = c4177ah.m46098j();
        int iM46098j3 = c4177ah.m46098j();
        c4177ah.m46095g(4);
        int iM46098j4 = c4177ah.m46098j();
        int iM46098j5 = c4177ah.m46098j();
        if (iM46098j2 == 0 && iM46098j3 == 65536 && iM46098j4 == -65536 && iM46098j5 == 0) {
            i4 = 90;
        } else if (iM46098j2 == 0 && iM46098j3 == -65536 && iM46098j4 == 65536 && iM46098j5 == 0) {
            i4 = 270;
        } else if (iM46098j2 == -65536 && iM46098j3 == 0 && iM46098j4 == 0 && iM46098j5 == -65536) {
            i4 = 180;
        }
        return new f(iM46098j, j3, i4);
    }
}
