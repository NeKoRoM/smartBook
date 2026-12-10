package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of */
/* JADX INFO: loaded from: classes14.dex */
final class C22184of {

    /* JADX INFO: renamed from: a */
    private static final byte[] f156275a = u12.m141318c("OpusHead");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f156276b = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f156277a;

        /* JADX INFO: renamed from: b */
        public int f156278b;

        /* JADX INFO: renamed from: c */
        public int f156279c;

        /* JADX INFO: renamed from: d */
        public long f156280d;

        /* JADX INFO: renamed from: e */
        private final boolean f156281e;

        /* JADX INFO: renamed from: f */
        private final ca1 f156282f;

        /* JADX INFO: renamed from: g */
        private final ca1 f156283g;

        /* JADX INFO: renamed from: h */
        private int f156284h;

        /* JADX INFO: renamed from: i */
        private int f156285i;

        public a(ca1 ca1Var, ca1 ca1Var2, boolean z2) throws ga1 {
            this.f156283g = ca1Var;
            this.f156282f = ca1Var2;
            this.f156281e = z2;
            ca1Var2.m134766e(12);
            this.f156277a = ca1Var2.m134786x();
            ca1Var.m134766e(12);
            this.f156285i = ca1Var.m134786x();
            j40.m137681a(ca1Var.m134770h() == 1);
            this.f156278b = -1;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m139420a() {
            int i3 = this.f156278b + 1;
            this.f156278b = i3;
            if (i3 == this.f156277a) {
                return false;
            }
            this.f156280d = this.f156281e ? this.f156282f.m134787y() : this.f156282f.m134784v();
            if (this.f156278b == this.f156284h) {
                this.f156279c = this.f156283g.m134786x();
                this.f156283g.m134768f(4);
                int i4 = this.f156285i - 1;
                this.f156285i = i4;
                this.f156284h = i4 > 0 ? this.f156283g.m134786x() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final String f156286a;

        /* JADX INFO: renamed from: b */
        private final byte[] f156287b;

        /* JADX INFO: renamed from: c */
        private final long f156288c;

        /* JADX INFO: renamed from: d */
        private final long f156289d;

        public b(String str, byte[] bArr, long j3, long j4) {
            this.f156286a = str;
            this.f156287b = bArr;
            this.f156288c = j3;
            this.f156289d = j4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of$c */
    /* JADX INFO: loaded from: classes2.dex */
    private interface c {
        /* JADX INFO: renamed from: a */
        int mo139425a();

        /* JADX INFO: renamed from: b */
        int mo139426b();

        /* JADX INFO: renamed from: c */
        int mo139427c();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of$d */
    /* JADX INFO: loaded from: classes11.dex */
    static final class d implements c {

        /* JADX INFO: renamed from: a */
        private final int f156290a;

        /* JADX INFO: renamed from: b */
        private final int f156291b;

        /* JADX INFO: renamed from: c */
        private final ca1 f156292c;

        public d(AbstractC22127nf.b bVar, k80 k80Var) {
            ca1 ca1Var = bVar.f155897b;
            this.f156292c = ca1Var;
            ca1Var.m134766e(12);
            int iM134786x = ca1Var.m134786x();
            if (MimeTypes.AUDIO_RAW.equals(k80Var.f154455m)) {
                int iM141307b = u12.m141307b(k80Var.f154438B, k80Var.f154468z);
                if (iM134786x == 0 || iM134786x % iM141307b != 0) {
                    oo0.m139506d("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM141307b + ", stsz sample size: " + iM134786x);
                    iM134786x = iM141307b;
                }
            }
            this.f156290a = iM134786x == 0 ? -1 : iM134786x;
            this.f156291b = ca1Var.m134786x();
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: a */
        public final int mo139425a() {
            return this.f156290a;
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: b */
        public final int mo139426b() {
            return this.f156291b;
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: c */
        public final int mo139427c() {
            int i3 = this.f156290a;
            return i3 == -1 ? this.f156292c.m134786x() : i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.of$e */
    /* JADX INFO: loaded from: classes5.dex */
    static final class e implements c {

        /* JADX INFO: renamed from: a */
        private final ca1 f156293a;

        /* JADX INFO: renamed from: b */
        private final int f156294b;

        /* JADX INFO: renamed from: c */
        private final int f156295c;

        /* JADX INFO: renamed from: d */
        private int f156296d;

        /* JADX INFO: renamed from: e */
        private int f156297e;

        public e(AbstractC22127nf.b bVar) {
            ca1 ca1Var = bVar.f155897b;
            this.f156293a = ca1Var;
            ca1Var.m134766e(12);
            this.f156295c = ca1Var.m134786x() & 255;
            this.f156294b = ca1Var.m134786x();
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: a */
        public final int mo139425a() {
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: b */
        public final int mo139426b() {
            return this.f156294b;
        }

        @Override // com.yandex.mobile.ads.impl.C22184of.c
        /* JADX INFO: renamed from: c */
        public final int mo139427c() {
            int i3 = this.f156295c;
            if (i3 == 8) {
                return this.f156293a.m134782t();
            }
            if (i3 == 16) {
                return this.f156293a.m134788z();
            }
            int i4 = this.f156296d;
            this.f156296d = i4 + 1;
            if (i4 % 2 != 0) {
                return this.f156297e & 15;
            }
            int iM134782t = this.f156293a.m134782t();
            this.f156297e = iM134782t;
            return (iM134782t & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m139415a(ca1 ca1Var) {
        int iM134782t = ca1Var.m134782t();
        int i3 = iM134782t & 127;
        while ((iM134782t & 128) == 128) {
            iM134782t = ca1Var.m134782t();
            i3 = (i3 << 7) | (iM134782t & 127);
        }
        return i3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Pair m139416a(int i3, int i4, ca1 ca1Var) throws ga1 {
        py1 py1Var;
        Pair pairCreate;
        int i5;
        int i6;
        byte[] bArr;
        int iM134763d = ca1Var.m134763d();
        while (iM134763d - i3 < i4) {
            ca1Var.m134766e(iM134763d);
            int iM134770h = ca1Var.m134770h();
            if (!(iM134770h > 0)) {
                throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
            }
            if (ca1Var.m134770h() == 1936289382) {
                int i7 = iM134763d + 8;
                int i8 = -1;
                int i9 = 0;
                String strM134754a = null;
                Integer numValueOf = null;
                while (i7 - iM134763d < iM134770h) {
                    ca1Var.m134766e(i7);
                    int iM134770h2 = ca1Var.m134770h();
                    int iM134770h3 = ca1Var.m134770h();
                    if (iM134770h3 == 1718775137) {
                        numValueOf = Integer.valueOf(ca1Var.m134770h());
                    } else if (iM134770h3 == 1935894637) {
                        ca1Var.m134768f(4);
                        strM134754a = ca1Var.m134754a(4, C21557em.f152019c);
                    } else if (iM134770h3 == 1935894633) {
                        i8 = i7;
                        i9 = iM134770h2;
                    }
                    i7 += iM134770h2;
                }
                if (C16907C.CENC_TYPE_cenc.equals(strM134754a) || C16907C.CENC_TYPE_cbc1.equals(strM134754a) || C16907C.CENC_TYPE_cens.equals(strM134754a) || C16907C.CENC_TYPE_cbcs.equals(strM134754a)) {
                    if (!(numValueOf != null)) {
                        throw ga1.m136630a("frma atom is mandatory", (Exception) null);
                    }
                    if (!(i8 != -1)) {
                        throw ga1.m136630a("schi atom is mandatory", (Exception) null);
                    }
                    int i10 = i8 + 8;
                    while (true) {
                        if (i10 - i8 >= i9) {
                            py1Var = null;
                            break;
                        }
                        ca1Var.m134766e(i10);
                        int iM134770h4 = ca1Var.m134770h();
                        if (ca1Var.m134770h() == 1952804451) {
                            int iM134770h5 = (ca1Var.m134770h() >> 24) & 255;
                            ca1Var.m134768f(1);
                            if (iM134770h5 == 0) {
                                ca1Var.m134768f(1);
                                i5 = 0;
                                i6 = 0;
                            } else {
                                int iM134782t = ca1Var.m134782t();
                                int i11 = (iM134782t & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                i5 = iM134782t & 15;
                                i6 = i11;
                            }
                            boolean z2 = ca1Var.m134782t() == 1;
                            int iM134782t2 = ca1Var.m134782t();
                            byte[] bArr2 = new byte[16];
                            ca1Var.m134758a(bArr2, 0, 16);
                            if (z2 && iM134782t2 == 0) {
                                int iM134782t3 = ca1Var.m134782t();
                                byte[] bArr3 = new byte[iM134782t3];
                                ca1Var.m134758a(bArr3, 0, iM134782t3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            py1Var = new py1(z2, strM134754a, iM134782t2, bArr2, i6, i5, bArr);
                            break;
                        }
                        i10 += iM134770h4;
                    }
                    if (!(py1Var != null)) {
                        throw ga1.m136630a("tenc atom is mandatory", (Exception) null);
                    }
                    int i12 = u12.f159069a;
                    pairCreate = Pair.create(numValueOf, py1Var);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iM134763d += iM134770h;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static b m139417a(int i3, ca1 ca1Var) {
        ca1Var.m134766e(i3 + 12);
        ca1Var.m134768f(1);
        m139415a(ca1Var);
        ca1Var.m134768f(2);
        int iM134782t = ca1Var.m134782t();
        if ((iM134782t & 128) != 0) {
            ca1Var.m134768f(2);
        }
        if ((iM134782t & 64) != 0) {
            ca1Var.m134768f(ca1Var.m134782t());
        }
        if ((iM134782t & 32) != 0) {
            ca1Var.m134768f(2);
        }
        ca1Var.m134768f(1);
        m139415a(ca1Var);
        String strM142839a = xv0.m142839a(ca1Var.m134782t());
        if (MimeTypes.AUDIO_MPEG.equals(strM142839a) || MimeTypes.AUDIO_DTS.equals(strM142839a) || MimeTypes.AUDIO_DTS_HD.equals(strM142839a)) {
            return new b(strM142839a, null, -1L, -1L);
        }
        ca1Var.m134768f(4);
        long jM134784v = ca1Var.m134784v();
        long jM134784v2 = ca1Var.m134784v();
        ca1Var.m134768f(1);
        int iM139415a = m139415a(ca1Var);
        byte[] bArr = new byte[iM139415a];
        ca1Var.m134758a(bArr, 0, iM139415a);
        return new b(strM142839a, bArr, jM134784v2 > 0 ? jM134784v2 : -1L, jM134784v > 0 ? jM134784v : -1L);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x023b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0279  */
    /* JADX WARN: Code duplicated, block: B:112:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x029d  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:170:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:171:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:173:0x0404  */
    /* JADX WARN: Code duplicated, block: B:178:0x0420  */
    /* JADX WARN: Code duplicated, block: B:181:0x0425  */
    /* JADX WARN: Code duplicated, block: B:182:0x0428  */
    /* JADX WARN: Code duplicated, block: B:184:0x042b  */
    /* JADX WARN: Code duplicated, block: B:185:0x042e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0432  */
    /* JADX WARN: Code duplicated, block: B:188:0x0434  */
    /* JADX WARN: Code duplicated, block: B:190:0x0438  */
    /* JADX WARN: Code duplicated, block: B:191:0x043b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0447  */
    /* JADX WARN: Code duplicated, block: B:197:0x0453  */
    /* JADX WARN: Code duplicated, block: B:198:0x0463  */
    /* JADX WARN: Code duplicated, block: B:200:0x0469  */
    /* JADX WARN: Code duplicated, block: B:213:0x0417 A[EDGE_INSN: B:213:0x0417->B:175:0x0417 BREAK  A[LOOP:2: B:158:0x03b3->B:174:0x040d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0172 A[EDGE_INSN: B:227:0x0172->B:63:0x0172 BREAK  A[LOOP:7: B:59:0x0155->B:62:0x015d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103 A[LOOP:0: B:51:0x00fd->B:53:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d A[LOOP:7: B:59:0x0155->B:62:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0198 A[ADDED_TO_REGION, LOOP:8: B:67:0x0198->B:69:0x019c, LOOP_START, PHI: r16 r21 r24
      0x0198: PHI (r16v7 int) = (r16v3 int), (r16v8 int) binds: [B:66:0x0196, B:69:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r21v5 int) = (r21v1 int), (r21v6 int) binds: [B:66:0x0196, B:69:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r24v3 int) = (r24v1 int), (r24v5 int) binds: [B:66:0x0196, B:69:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x0218 A[DONT_INVERT, LOOP:9: B:93:0x0218->B:97:0x0222, LOOP_START, PHI: r16
      0x0218: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:92:0x0216, B:97:0x0222] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x021a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0222 A[LOOP:9: B:93:0x0218->B:97:0x0222, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0228 A[EDGE_INSN: B:98:0x0228->B:99:0x0229 BREAK  A[LOOP:9: B:93:0x0218->B:97:0x0222]] */
    /* JADX INFO: renamed from: a */
    private static uy1 m139418a(oy1 oy1Var, AbstractC22127nf.a aVar, ha0 ha0Var) throws ga1 {
        c eVar;
        boolean z2;
        int iM134786x;
        int iM134786x2;
        int iM134786x3;
        int iMo139425a;
        boolean z3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iM134786x4;
        int i3;
        int i4;
        int iM134770h;
        int i5;
        int iM134786x5;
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
        oy1 oy1Var2;
        String str;
        int i15;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i16;
        long j5;
        long j6;
        int i17;
        boolean zM139420a;
        int i18;
        int i19;
        int iMo139427c;
        int i20;
        int iM134786x6;
        int iM134770h2;
        int i21;
        long jM141287a;
        long[] jArr3;
        long[] jArr4;
        boolean z5;
        int[] iArr3;
        int[] iArr4;
        long[] jArr5;
        int i22;
        int i23;
        boolean z6;
        int i24;
        long[] jArr6;
        int i25;
        int[] iArr5;
        int i26;
        boolean z7;
        long[] jArr7;
        int[] iArr6;
        int i27;
        int[] iArr7;
        long[] jArr8;
        int i28;
        int i29;
        long j7;
        long j8;
        int i30;
        int i31;
        int[] iArr8;
        long j9;
        int i32;
        int i33;
        int i34;
        boolean z8;
        long j10;
        long jM141287a2;
        long j11;
        long jM141287a3;
        long jM141287a4;
        long[] jArr9;
        int[] iArr9;
        AbstractC22127nf.b bVarM139120c = aVar.m139120c(1937011578);
        if (bVarM139120c != null) {
            eVar = new d(bVarM139120c, oy1Var.f156536f);
        } else {
            AbstractC22127nf.b bVarM139120c2 = aVar.m139120c(1937013298);
            if (bVarM139120c2 == null) {
                throw ga1.m136630a("Track has no sample table size information", (Exception) null);
            }
            eVar = new e(bVarM139120c2);
        }
        int iMo139426b = eVar.mo139426b();
        if (iMo139426b == 0) {
            return new uy1(oy1Var, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC22127nf.b bVarM139120c3 = aVar.m139120c(1937007471);
        if (bVarM139120c3 == null) {
            bVarM139120c3 = aVar.m139120c(1668232756);
            bVarM139120c3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        ca1 ca1Var = bVarM139120c3.f155897b;
        AbstractC22127nf.b bVarM139120c4 = aVar.m139120c(1937011555);
        bVarM139120c4.getClass();
        ca1 ca1Var2 = bVarM139120c4.f155897b;
        AbstractC22127nf.b bVarM139120c5 = aVar.m139120c(1937011827);
        bVarM139120c5.getClass();
        ca1 ca1Var3 = bVarM139120c5.f155897b;
        AbstractC22127nf.b bVarM139120c6 = aVar.m139120c(1937011571);
        ca1 ca1Var4 = bVarM139120c6 != null ? bVarM139120c6.f155897b : null;
        AbstractC22127nf.b bVarM139120c7 = aVar.m139120c(1668576371);
        ca1 ca1Var5 = bVarM139120c7 != null ? bVarM139120c7.f155897b : null;
        a aVar2 = new a(ca1Var2, ca1Var, z2);
        ca1Var3.m134766e(12);
        int iM134786x7 = ca1Var3.m134786x() - 1;
        int iM134786x8 = ca1Var3.m134786x();
        int iM134786x9 = ca1Var3.m134786x();
        if (ca1Var5 != null) {
            ca1Var5.m134766e(12);
            iM134786x = ca1Var5.m134786x();
        } else {
            iM134786x = 0;
        }
        if (ca1Var4 != null) {
            ca1Var4.m134766e(12);
            iM134786x2 = ca1Var4.m134786x();
            if (iM134786x2 > 0) {
                iM134786x3 = ca1Var4.m134786x() - 1;
            } else {
                ca1Var4 = null;
            }
            iMo139425a = eVar.mo139425a();
            String str2 = oy1Var.f156536f.f154455m;
            if (iMo139425a == -1 && ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iM134786x7 == 0 && iM134786x == 0 && iM134786x2 == 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int i35 = aVar2.f156277a;
                jArr9 = new long[i35];
                iArr9 = new int[i35];
                while (aVar2.m139420a()) {
                    int i36 = aVar2.f156278b;
                    jArr9[i36] = aVar2.f156280d;
                    iArr9[i36] = aVar2.f156279c;
                }
                r70.C22359a c22359aM140266a = r70.m140266a(iMo139425a, jArr9, iArr9, iM134786x9);
                long[] jArr10 = c22359aM140266a.f157582a;
                int[] iArr10 = c22359aM140266a.f157583b;
                int i37 = c22359aM140266a.f157584c;
                long[] jArr11 = c22359aM140266a.f157585d;
                int[] iArr11 = c22359aM140266a.f157586e;
                long j12 = c22359aM140266a.f157587f;
                oy1Var2 = oy1Var;
                i15 = iMo139426b;
                jArr = jArr10;
                iArr = iArr10;
                i16 = i37;
                jArr2 = jArr11;
                iArr2 = iArr11;
                j5 = j12;
            } else {
                jArrCopyOf = new long[iMo139426b];
                iArrCopyOf = new int[iMo139426b];
                jArrCopyOf2 = new long[iMo139426b];
                iArrCopyOf2 = new int[iMo139426b];
                iM134786x4 = iM134786x3;
                i3 = 0;
                i4 = 0;
                iM134770h = 0;
                i5 = 0;
                iM134786x5 = 0;
                j3 = 0;
                j4 = 0;
                i6 = iM134786x;
                i7 = iM134786x9;
                i8 = iM134786x8;
                i9 = iM134786x7;
                i10 = iM134786x2;
                while (true) {
                    i11 = i9;
                    if (i3 < iMo139426b) {
                        i12 = i8;
                        i13 = i5;
                        break;
                    }
                    j6 = j4;
                    i17 = i5;
                    zM139420a = true;
                    while (i17 == 0) {
                        zM139420a = aVar2.m139420a();
                        if (zM139420a) {
                            break;
                        }
                        int i38 = i8;
                        long j13 = aVar2.f156280d;
                        i17 = aVar2.f156279c;
                        j6 = j13;
                        i8 = i38;
                        i7 = i7;
                        iMo139426b = iMo139426b;
                    }
                    i18 = iMo139426b;
                    i12 = i8;
                    i19 = i7;
                    if (!zM139420a) {
                        oo0.m139506d("AtomParsers", "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                        iMo139426b = i3;
                        i13 = i17;
                        break;
                    }
                    if (ca1Var5 != null) {
                        while (iM134786x5 == 0 && i6 > 0) {
                            iM134786x5 = ca1Var5.m134786x();
                            iM134770h = ca1Var5.m134770h();
                            i6--;
                        }
                        iM134786x5--;
                    }
                    int i39 = iM134770h;
                    jArrCopyOf[i3] = j6;
                    iMo139427c = eVar.mo139427c();
                    iArrCopyOf[i3] = iMo139427c;
                    if (iMo139427c > i4) {
                        i4 = iMo139427c;
                    }
                    jArrCopyOf2[i3] = j3 + ((long) i39);
                    if (ca1Var4 == null) {
                        i20 = 1;
                    } else {
                        i20 = 0;
                    }
                    iArrCopyOf2[i3] = i20;
                    if (i3 == iM134786x4) {
                        iArrCopyOf2[i3] = 1;
                        i10--;
                        if (i10 > 0) {
                            ca1Var4.getClass();
                            iM134786x4 = ca1Var4.m134786x() - 1;
                        }
                    }
                    int i40 = iM134786x4;
                    j3 += (long) i19;
                    iM134786x6 = i12 - 1;
                    if (iM134786x6 == 0 || i11 <= 0) {
                        iM134770h2 = i19;
                        i21 = i11;
                    } else {
                        iM134786x6 = ca1Var3.m134786x();
                        iM134770h2 = ca1Var3.m134770h();
                        i21 = i11 - 1;
                    }
                    int i41 = iM134786x6;
                    long j14 = j6 + ((long) iArrCopyOf[i3]);
                    i5 = i17 - 1;
                    i3++;
                    j4 = j14;
                    iM134786x4 = i40;
                    i7 = iM134770h2;
                    iMo139426b = i18;
                    iM134770h = i39;
                    i9 = i21;
                    i8 = i41;
                }
                long j15 = j3 + ((long) iM134770h);
                if (ca1Var5 != null) {
                    z4 = true;
                    break;
                }
                while (true) {
                    if (i6 > 0) {
                        z4 = true;
                        break;
                    }
                    if (ca1Var5.m134786x() != 0) {
                        z4 = false;
                        break;
                    }
                    ca1Var5.m134770h();
                    i6--;
                }
                if (i10 != 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                    i14 = iM134786x5;
                    if (i14 == 0 && z4) {
                        oy1Var2 = oy1Var;
                    }
                    i15 = iMo139426b;
                    jArr = jArrCopyOf;
                    iArr = iArrCopyOf;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                    i16 = i4;
                    j5 = j15;
                } else {
                    i14 = iM134786x5;
                }
                StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                oy1Var2 = oy1Var;
                sb.append(oy1Var2.f156531a);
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
                oo0.m139506d("AtomParsers", sb.toString());
                i15 = iMo139426b;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i16 = i4;
                j5 = j15;
            }
            jM141287a = u12.m141287a(j5, 1000000L, oy1Var2.f156533c);
            jArr3 = oy1Var2.f156538h;
            if (jArr3 == null) {
                u12.m141298a(jArr2, oy1Var2.f156533c);
                return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, jM141287a);
            }
            if (jArr3.length == 1 && oy1Var2.f156532b == 1 && jArr2.length >= 2) {
                long[] jArr12 = oy1Var2.f156539i;
                jArr12.getClass();
                j10 = jArr12[0];
                jM141287a2 = u12.m141287a(oy1Var2.f156538h[0], oy1Var2.f156533c, oy1Var2.f156534d) + j10;
                int length = jArr2.length - 1;
                int iMax = Math.max(0, Math.min(4, length));
                int iMax2 = Math.max(0, Math.min(jArr2.length - 4, length));
                j11 = jArr2[0];
                if (j11 <= j10 && j10 < jArr2[iMax] && jArr2[iMax2] < jM141287a2 && jM141287a2 <= j5) {
                    jM141287a3 = u12.m141287a(j10 - j11, oy1Var2.f156536f.f154437A, oy1Var2.f156533c);
                    jM141287a4 = u12.m141287a(j5 - jM141287a2, oy1Var2.f156536f.f154437A, oy1Var2.f156533c);
                    if ((jM141287a3 == 0 || jM141287a4 != 0) && jM141287a3 <= 2147483647L && jM141287a4 <= 2147483647L) {
                        ha0Var.f153124a = (int) jM141287a3;
                        ha0Var.f153125b = (int) jM141287a4;
                        u12.m141298a(jArr2, oy1Var2.f156533c);
                        return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, u12.m141287a(oy1Var2.f156538h[0], 1000000L, oy1Var2.f156534d));
                    }
                }
            }
            jArr4 = oy1Var2.f156538h;
            if (jArr4.length != 1 && jArr4[0] == 0) {
                long[] jArr13 = oy1Var2.f156539i;
                jArr13.getClass();
                long j16 = jArr13[0];
                for (int i42 = 0; i42 < jArr2.length; i42++) {
                    jArr2[i42] = u12.m141287a(jArr2[i42] - j16, 1000000L, oy1Var2.f156533c);
                }
                return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, u12.m141287a(j5 - j16, 1000000L, oy1Var2.f156533c));
            }
            if (oy1Var2.f156532b == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            iArr3 = new int[jArr4.length];
            iArr4 = new int[jArr4.length];
            jArr5 = oy1Var2.f156539i;
            jArr5.getClass();
            i22 = 0;
            i23 = 0;
            z6 = false;
            i24 = 0;
            while (true) {
                jArr6 = oy1Var2.f156538h;
                i25 = i16;
                if (i22 < jArr6.length) {
                    break;
                }
                int[] iArr12 = iArr;
                j9 = jArr5[i22];
                if (j9 != -1) {
                    int i43 = i23;
                    boolean z9 = z6;
                    long jM141287a5 = u12.m141287a(jArr6[i22], oy1Var2.f156533c, oy1Var2.f156534d);
                    iArr3[i22] = u12.m141308b(jArr2, j9, true);
                    iArr4[i22] = u12.m141285a(jArr2, j9 + jM141287a5, z5);
                    while (true) {
                        i33 = iArr3[i22];
                        i34 = iArr4[i22];
                        if (i33 >= i34 || (iArr2[i33] & 1) != 0) {
                            break;
                        }
                        iArr3[i22] = i33 + 1;
                    }
                    i32 = (i34 - i33) + i43;
                    if (i24 != i33) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z6 = z9 | z8;
                    i24 = i34;
                } else {
                    i32 = i23;
                }
                i22++;
                i16 = i25;
                i23 = i32;
                iArr = iArr12;
                jArr5 = jArr5;
            }
            iArr5 = iArr;
            i26 = i23;
            z7 = z6 | (i26 != i15);
            if (z7) {
                jArr7 = new long[i26];
            } else {
                jArr7 = jArr;
            }
            if (z7) {
                iArr6 = new int[i26];
            } else {
                iArr6 = iArr5;
            }
            if (z7) {
                i27 = 0;
            } else {
                i27 = i25;
            }
            if (z7) {
                iArr7 = new int[i26];
            } else {
                iArr7 = iArr2;
            }
            jArr8 = new long[i26];
            i28 = 0;
            i29 = 0;
            j7 = 0;
            while (i28 < oy1Var2.f156538h.length) {
                j8 = oy1Var2.f156539i[i28];
                i30 = iArr3[i28];
                i31 = iArr4[i28];
                int[] iArr13 = iArr4;
                if (z7) {
                    int i44 = i31 - i30;
                    System.arraycopy(jArr, i30, jArr7, i29, i44);
                    iArr8 = iArr5;
                    System.arraycopy(iArr8, i30, iArr6, i29, i44);
                    System.arraycopy(iArr2, i30, iArr7, i29, i44);
                } else {
                    iArr8 = iArr5;
                }
                while (i30 < i31) {
                    int[] iArr14 = iArr7;
                    int i45 = i28;
                    long[] jArr14 = jArr2;
                    int[] iArr15 = iArr2;
                    int[] iArr16 = iArr8;
                    jArr8[i29] = u12.m141287a(j7, 1000000L, oy1Var2.f156534d) + u12.m141287a(Math.max(0L, jArr2[i30] - j8), 1000000L, oy1Var2.f156533c);
                    if (!z7 && iArr6[i29] > i27) {
                        i27 = iArr16[i30];
                    }
                    i29++;
                    i30++;
                    i28 = i45;
                    iArr7 = iArr14;
                    iArr8 = iArr16;
                    jArr2 = jArr14;
                    iArr2 = iArr15;
                }
                int[] iArr17 = iArr8;
                int i46 = i28;
                j7 += oy1Var2.f156538h[i46];
                i28 = i46 + 1;
                jArr = jArr;
                iArr7 = iArr7;
                iArr5 = iArr17;
                jArr2 = jArr2;
                iArr4 = iArr13;
            }
            return new uy1(oy1Var, jArr7, iArr6, i27, jArr8, iArr7, u12.m141287a(j7, 1000000L, oy1Var2.f156534d));
        }
        iM134786x2 = 0;
        iM134786x3 = -1;
        iMo139425a = eVar.mo139425a();
        String str3 = oy1Var.f156536f.f154455m;
        if (iMo139425a == -1) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            int i310 = aVar2.f156277a;
            jArr9 = new long[i310];
            iArr9 = new int[i310];
            while (aVar2.m139420a()) {
                int i311 = aVar2.f156278b;
                jArr9[i311] = aVar2.f156280d;
                iArr9[i311] = aVar2.f156279c;
            }
            r70.C22359a c22359aM140266a2 = r70.m140266a(iMo139425a, jArr9, iArr9, iM134786x9);
            long[] jArr15 = c22359aM140266a2.f157582a;
            int[] iArr18 = c22359aM140266a2.f157583b;
            int i312 = c22359aM140266a2.f157584c;
            long[] jArr16 = c22359aM140266a2.f157585d;
            int[] iArr19 = c22359aM140266a2.f157586e;
            long j17 = c22359aM140266a2.f157587f;
            oy1Var2 = oy1Var;
            i15 = iMo139426b;
            jArr = jArr15;
            iArr = iArr18;
            i16 = i312;
            jArr2 = jArr16;
            iArr2 = iArr19;
            j5 = j17;
        } else {
            jArrCopyOf = new long[iMo139426b];
            iArrCopyOf = new int[iMo139426b];
            jArrCopyOf2 = new long[iMo139426b];
            iArrCopyOf2 = new int[iMo139426b];
            iM134786x4 = iM134786x3;
            i3 = 0;
            i4 = 0;
            iM134770h = 0;
            i5 = 0;
            iM134786x5 = 0;
            j3 = 0;
            j4 = 0;
            i6 = iM134786x;
            i7 = iM134786x9;
            i8 = iM134786x8;
            i9 = iM134786x7;
            i10 = iM134786x2;
            while (true) {
                i11 = i9;
                if (i3 < iMo139426b) {
                    i12 = i8;
                    i13 = i5;
                    break;
                }
                j6 = j4;
                i17 = i5;
                zM139420a = true;
                while (i17 == 0) {
                    zM139420a = aVar2.m139420a();
                    if (zM139420a) {
                        break;
                        break;
                    }
                    int i313 = i8;
                    long j18 = aVar2.f156280d;
                    i17 = aVar2.f156279c;
                    j6 = j18;
                    i8 = i313;
                    i7 = i7;
                    iMo139426b = iMo139426b;
                }
                i18 = iMo139426b;
                i12 = i8;
                i19 = i7;
                if (!zM139420a) {
                    oo0.m139506d("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                    iMo139426b = i3;
                    i13 = i17;
                    break;
                }
                if (ca1Var5 != null) {
                    while (iM134786x5 == 0) {
                        iM134786x5 = ca1Var5.m134786x();
                        iM134770h = ca1Var5.m134770h();
                        i6--;
                    }
                    iM134786x5--;
                }
                int i314 = iM134770h;
                jArrCopyOf[i3] = j6;
                iMo139427c = eVar.mo139427c();
                iArrCopyOf[i3] = iMo139427c;
                if (iMo139427c > i4) {
                    i4 = iMo139427c;
                }
                jArrCopyOf2[i3] = j3 + ((long) i314);
                if (ca1Var4 == null) {
                    i20 = 1;
                } else {
                    i20 = 0;
                }
                iArrCopyOf2[i3] = i20;
                if (i3 == iM134786x4) {
                    iArrCopyOf2[i3] = 1;
                    i10--;
                    if (i10 > 0) {
                        ca1Var4.getClass();
                        iM134786x4 = ca1Var4.m134786x() - 1;
                    }
                }
                int i47 = iM134786x4;
                j3 += (long) i19;
                iM134786x6 = i12 - 1;
                if (iM134786x6 == 0) {
                    iM134770h2 = i19;
                    i21 = i11;
                } else {
                    iM134770h2 = i19;
                    i21 = i11;
                }
                int i48 = iM134786x6;
                long j19 = j6 + ((long) iArrCopyOf[i3]);
                i5 = i17 - 1;
                i3++;
                j4 = j19;
                iM134786x4 = i47;
                i7 = iM134770h2;
                iMo139426b = i18;
                iM134770h = i314;
                i9 = i21;
                i8 = i48;
            }
            long j110 = j3 + ((long) iM134770h);
            if (ca1Var5 != null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i6 > 0) {
                    z4 = true;
                    break;
                }
                if (ca1Var5.m134786x() != 0) {
                    z4 = false;
                    break;
                }
                ca1Var5.m134770h();
                i6--;
            }
            if (i10 != 0) {
                i14 = iM134786x5;
                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                oy1Var2 = oy1Var;
                sb2.append(oy1Var2.f156531a);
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
                oo0.m139506d("AtomParsers", sb2.toString());
            } else {
                i14 = iM134786x5;
                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                oy1Var2 = oy1Var;
                sb3.append(oy1Var2.f156531a);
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
                oo0.m139506d("AtomParsers", sb3.toString());
            }
            i15 = iMo139426b;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i16 = i4;
            j5 = j110;
        }
        jM141287a = u12.m141287a(j5, 1000000L, oy1Var2.f156533c);
        jArr3 = oy1Var2.f156538h;
        if (jArr3 == null) {
            u12.m141298a(jArr2, oy1Var2.f156533c);
            return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, jM141287a);
        }
        if (jArr3.length == 1) {
            long[] jArr17 = oy1Var2.f156539i;
            jArr17.getClass();
            j10 = jArr17[0];
            jM141287a2 = u12.m141287a(oy1Var2.f156538h[0], oy1Var2.f156533c, oy1Var2.f156534d) + j10;
            int length2 = jArr2.length - 1;
            int iMax3 = Math.max(0, Math.min(4, length2));
            int iMax4 = Math.max(0, Math.min(jArr2.length - 4, length2));
            j11 = jArr2[0];
            if (j11 <= j10) {
                jM141287a3 = u12.m141287a(j10 - j11, oy1Var2.f156536f.f154437A, oy1Var2.f156533c);
                jM141287a4 = u12.m141287a(j5 - jM141287a2, oy1Var2.f156536f.f154437A, oy1Var2.f156533c);
                if (jM141287a3 == 0) {
                    ha0Var.f153124a = (int) jM141287a3;
                    ha0Var.f153125b = (int) jM141287a4;
                    u12.m141298a(jArr2, oy1Var2.f156533c);
                    return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, u12.m141287a(oy1Var2.f156538h[0], 1000000L, oy1Var2.f156534d));
                }
                ha0Var.f153124a = (int) jM141287a3;
                ha0Var.f153125b = (int) jM141287a4;
                u12.m141298a(jArr2, oy1Var2.f156533c);
                return new uy1(oy1Var, jArr, iArr, i16, jArr2, iArr2, u12.m141287a(oy1Var2.f156538h[0], 1000000L, oy1Var2.f156534d));
            }
        }
        jArr4 = oy1Var2.f156538h;
        if (jArr4.length != 1) {
        }
        if (oy1Var2.f156532b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        iArr3 = new int[jArr4.length];
        iArr4 = new int[jArr4.length];
        jArr5 = oy1Var2.f156539i;
        jArr5.getClass();
        i22 = 0;
        i23 = 0;
        z6 = false;
        i24 = 0;
        while (true) {
            jArr6 = oy1Var2.f156538h;
            i25 = i16;
            if (i22 < jArr6.length) {
                break;
                break;
            }
            int[] iArr110 = iArr;
            j9 = jArr5[i22];
            if (j9 != -1) {
                int i49 = i23;
                boolean z10 = z6;
                long jM141287a6 = u12.m141287a(jArr6[i22], oy1Var2.f156533c, oy1Var2.f156534d);
                iArr3[i22] = u12.m141308b(jArr2, j9, true);
                iArr4[i22] = u12.m141285a(jArr2, j9 + jM141287a6, z5);
                while (true) {
                    i33 = iArr3[i22];
                    i34 = iArr4[i22];
                    if (i33 >= i34) {
                        break;
                    }
                    break;
                    break;
                    iArr3[i22] = i33 + 1;
                }
                i32 = (i34 - i33) + i49;
                if (i24 != i33) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z6 = z10 | z8;
                i24 = i34;
            } else {
                i32 = i23;
            }
            i22++;
            i16 = i25;
            i23 = i32;
            iArr = iArr110;
            jArr5 = jArr5;
        }
        iArr5 = iArr;
        i26 = i23;
        z7 = z6 | (i26 != i15);
        if (z7) {
            jArr7 = new long[i26];
        } else {
            jArr7 = jArr;
        }
        if (z7) {
            iArr6 = new int[i26];
        } else {
            iArr6 = iArr5;
        }
        if (z7) {
            i27 = 0;
        } else {
            i27 = i25;
        }
        if (z7) {
            iArr7 = new int[i26];
        } else {
            iArr7 = iArr2;
        }
        jArr8 = new long[i26];
        i28 = 0;
        i29 = 0;
        j7 = 0;
        while (i28 < oy1Var2.f156538h.length) {
            j8 = oy1Var2.f156539i[i28];
            i30 = iArr3[i28];
            i31 = iArr4[i28];
            int[] iArr111 = iArr4;
            if (z7) {
                int i410 = i31 - i30;
                System.arraycopy(jArr, i30, jArr7, i29, i410);
                iArr8 = iArr5;
                System.arraycopy(iArr8, i30, iArr6, i29, i410);
                System.arraycopy(iArr2, i30, iArr7, i29, i410);
            } else {
                iArr8 = iArr5;
            }
            while (i30 < i31) {
                int[] iArr112 = iArr7;
                int i411 = i28;
                long[] jArr18 = jArr2;
                int[] iArr113 = iArr2;
                int[] iArr114 = iArr8;
                jArr8[i29] = u12.m141287a(j7, 1000000L, oy1Var2.f156534d) + u12.m141287a(Math.max(0L, jArr2[i30] - j8), 1000000L, oy1Var2.f156533c);
                if (!z7) {
                }
                i29++;
                i30++;
                i28 = i411;
                iArr7 = iArr112;
                iArr8 = iArr114;
                jArr2 = jArr18;
                iArr2 = iArr113;
            }
            int[] iArr115 = iArr8;
            int i412 = i28;
            j7 += oy1Var2.f156538h[i412];
            i28 = i412 + 1;
            jArr = jArr;
            iArr7 = iArr7;
            iArr5 = iArr115;
            jArr2 = jArr2;
            iArr4 = iArr111;
        }
        return new uy1(oy1Var, jArr7, iArr6, i27, jArr8, iArr7, u12.m141287a(j7, 1000000L, oy1Var2.f156534d));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022c  */
    /* JADX WARN: Code duplicated, block: B:333:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:335:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:336:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:338:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:340:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:342:0x05de  */
    /* JADX WARN: Code duplicated, block: B:344:0x05e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:347:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:381:0x0773 A[PHI: r47 r48
      0x0773: PHI (r47v8 java.util.List<byte[]>) = (r47v6 java.util.List<byte[]>), (r47v9 java.util.List<byte[]>) binds: [B:404:0x07b3, B:379:0x0729] A[DONT_GENERATE, DONT_INLINE]
      0x0773: PHI (r48v10 int) = (r48v8 int), (r48v11 int) binds: [B:404:0x07b3, B:379:0x0729] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:383:0x0778  */
    /* JADX WARN: Code duplicated, block: B:385:0x077b  */
    /* JADX WARN: Code duplicated, block: B:387:0x0781  */
    /* JADX WARN: Code duplicated, block: B:388:0x0783  */
    /* JADX WARN: Code duplicated, block: B:390:0x0786 A[LOOP:6: B:390:0x0786->B:400:0x07a4, LOOP_START, PHI: r12
      0x0786: PHI (r12v23 int) = (r12v22 int), (r12v25 int) binds: [B:389:0x0784, B:400:0x07a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:392:0x078a  */
    /* JADX WARN: Code duplicated, block: B:394:0x0793  */
    /* JADX WARN: Code duplicated, block: B:395:0x0796  */
    /* JADX WARN: Code duplicated, block: B:397:0x079a  */
    /* JADX WARN: Code duplicated, block: B:400:0x07a4 A[LOOP:6: B:390:0x0786->B:400:0x07a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:405:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:407:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:409:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:410:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:412:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:421:0x0810 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:427:0x0864  */
    /* JADX WARN: Code duplicated, block: B:431:0x089a  */
    /* JADX WARN: Code duplicated, block: B:433:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:435:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:436:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:438:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:441:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:443:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:444:0x08df  */
    /* JADX WARN: Code duplicated, block: B:446:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:447:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:451:0x090a  */
    /* JADX WARN: Code duplicated, block: B:453:0x0919  */
    /* JADX WARN: Code duplicated, block: B:457:0x0938  */
    /* JADX WARN: Code duplicated, block: B:459:0x093c  */
    /* JADX WARN: Code duplicated, block: B:460:0x093e  */
    /* JADX WARN: Code duplicated, block: B:462:0x0941  */
    /* JADX WARN: Code duplicated, block: B:464:0x094c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:465:0x094e  */
    /* JADX WARN: Code duplicated, block: B:466:0x0950  */
    /* JADX WARN: Code duplicated, block: B:468:0x0953  */
    /* JADX WARN: Code duplicated, block: B:470:0x0963  */
    /* JADX WARN: Code duplicated, block: B:479:0x098d  */
    /* JADX WARN: Code duplicated, block: B:481:0x0992 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:482:0x0994  */
    /* JADX WARN: Code duplicated, block: B:483:0x0996  */
    /* JADX WARN: Code duplicated, block: B:485:0x0999  */
    /* JADX WARN: Code duplicated, block: B:487:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:491:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:493:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:495:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:631:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:637:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:638:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:640:0x0cd0  */
    /* JADX WARN: Code duplicated, block: B:642:0x0cd6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:645:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:648:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:649:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:652:0x0cf1  */
    /* JADX WARN: Code duplicated, block: B:659:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:661:0x0d53  */
    /* JADX WARN: Code duplicated, block: B:663:0x0d5c  */
    /* JADX WARN: Code duplicated, block: B:664:0x0d5e  */
    /* JADX WARN: Code duplicated, block: B:666:0x0d78  */
    /* JADX WARN: Code duplicated, block: B:668:0x0d7b  */
    /* JADX WARN: Code duplicated, block: B:669:0x0d80  */
    /* JADX WARN: Code duplicated, block: B:672:0x0d88  */
    /* JADX WARN: Code duplicated, block: B:673:0x0d8e  */
    /* JADX WARN: Code duplicated, block: B:676:0x0d9e A[LOOP:7: B:665:0x0d76->B:676:0x0d9e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:681:0x0db5  */
    /* JADX WARN: Code duplicated, block: B:682:0x0dc0  */
    /* JADX WARN: Code duplicated, block: B:687:0x0dcb  */
    /* JADX WARN: Code duplicated, block: B:690:0x0ded  */
    /* JADX WARN: Code duplicated, block: B:691:0x0dfc  */
    /* JADX WARN: Code duplicated, block: B:696:0x0d2e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0801 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0c67 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0987 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x09b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x0da7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x0c6d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:720:0x0923 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x07b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0779 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:79:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0215  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226  */
    /* JADX INFO: renamed from: a */
    public static ArrayList m139419a(AbstractC22127nf.a aVar, ha0 ha0Var, long j3, @Nullable DrmInitData drmInitData, boolean z2, boolean z3, ea0 ea0Var) throws ga1 {
        int i3;
        long jM134784v;
        int i4;
        int i5;
        long j4;
        ca1 ca1Var;
        int i6;
        long jM134784v2;
        long jM141287a;
        int iM134770h;
        int i7;
        int i8;
        Pair pairCreate;
        ca1 ca1Var2;
        String str;
        int iM134770h2;
        py1[] py1VarArr;
        int i9;
        k80 k80VarM138026a;
        int i10;
        int i11;
        long j5;
        int i12;
        Pair pair;
        ArrayList arrayList;
        int i13;
        AbstractC22127nf.a aVar2;
        py1[] py1VarArr2;
        oy1 oy1Var;
        long[] jArr;
        long[] jArr2;
        oy1 oy1Var2;
        AbstractC22127nf.a aVarM139119b;
        AbstractC22127nf.b bVarM139120c;
        ca1 ca1Var3;
        int iM134770h3;
        int iM134786x;
        long[] jArr3;
        long[] jArr4;
        int i14;
        Pair pairCreate2;
        long jM134784v3;
        long jM134770h;
        int iM134763d;
        int i15;
        int iM134770h4;
        int i16;
        boolean z4;
        int iM134770h5;
        int i17;
        int i18;
        int iM134788z;
        int iM134788z2;
        int iM134763d2;
        DrmInitData drmInitDataM116089a;
        String str2;
        int i19;
        DrmInitData drmInitData2;
        String str3;
        int i20;
        int i21;
        float fM134786x;
        byte[] bArrCopyOfRange;
        List<byte[]> list;
        String str4;
        ByteBuffer byteBufferOrder;
        b bVar;
        int i22;
        int i23;
        int i24;
        boolean z5;
        List<byte[]> listM143217a;
        String str5;
        k80.C21912a c21912aM138020a;
        int i25;
        int i26;
        int i27;
        byte[] bArrArray;
        int iM134763d3;
        int iM134770h6;
        boolean z6;
        int iM134770h7;
        float f3;
        String str6;
        t00 t00VarM140916a;
        int i28;
        String str7;
        boolean z7;
        qb0 qb0VarM140018a;
        List<byte[]> list2;
        int i29;
        String str8;
        String str9;
        boolean z8;
        C22244pg c22244pgM139790a;
        Pair pairM139416a;
        int iM134788z3;
        int iM134786x2;
        int i30;
        int i31;
        DrmInitData drmInitData3;
        String str10;
        String str11;
        int i32;
        String str12;
        int i33;
        String str13;
        List<byte[]> listM143217a2;
        String str14;
        int i34;
        k80 k80VarM140913b;
        b bVar2;
        int iIntValue;
        int iM134770h8;
        boolean z9;
        int iM134770h9;
        List<byte[]> list3;
        int iM134763d4;
        boolean z10;
        int i35;
        int iM134770h10;
        boolean z11;
        b bVarM139417a;
        String str15;
        byte[] bArr;
        k80 k80VarM138026a2;
        String str16;
        yf0 yf0VarM143217a;
        oy1 oy1Var3;
        ArrayList arrayList2;
        int i36 = 1835297121;
        int i37 = 1;
        int i38 = 16;
        int i39 = 8;
        ArrayList arrayList3 = new ArrayList();
        int i40 = 0;
        while (i40 < aVar.f155896d.size()) {
            AbstractC22127nf.a aVar3 = (AbstractC22127nf.a) aVar.f155896d.get(i40);
            if (aVar3.f155893a != 1953653099) {
                arrayList2 = arrayList3;
                i13 = i40;
            } else {
                AbstractC22127nf.b bVarM139120c2 = aVar.m139120c(1836476516);
                bVarM139120c2.getClass();
                AbstractC22127nf.a aVarM139119b2 = aVar3.m139119b(i36);
                aVarM139119b2.getClass();
                AbstractC22127nf.b bVarM139120c3 = aVarM139119b2.m139120c(1751411826);
                bVarM139120c3.getClass();
                ca1 ca1Var4 = bVarM139120c3.f155897b;
                ca1Var4.m134766e(i38);
                int iM134770h11 = ca1Var4.m134770h();
                if (iM134770h11 == 1936684398) {
                    i3 = 1;
                } else if (iM134770h11 == 1986618469) {
                    i3 = 2;
                } else if (iM134770h11 == 1952807028 || iM134770h11 == 1935832172 || iM134770h11 == 1937072756 || iM134770h11 == 1668047728) {
                    i3 = 3;
                } else {
                    i3 = iM134770h11 == 1835365473 ? 5 : -1;
                }
                if (i3 == -1) {
                    arrayList = arrayList3;
                    i13 = i40;
                    oy1Var = null;
                } else {
                    AbstractC22127nf.b bVarM139120c4 = aVar3.m139120c(1953196132);
                    bVarM139120c4.getClass();
                    ca1 ca1Var5 = bVarM139120c4.f155897b;
                    ca1Var5.m134766e(i39);
                    int iM134770h12 = (ca1Var5.m134770h() >> 24) & 255;
                    ca1Var5.m134768f(iM134770h12 == 0 ? 8 : 16);
                    int iM134770h13 = ca1Var5.m134770h();
                    ca1Var5.m134768f(4);
                    int iM134763d5 = ca1Var5.m134763d();
                    if (iM134770h12 == 0) {
                        i39 = 4;
                    }
                    int i41 = 0;
                    while (true) {
                        if (i41 >= i39) {
                            ca1Var5.m134768f(i39);
                        } else {
                            if (ca1Var5.m134762c()[iM134763d5 + i41] != -1) {
                                jM134784v = iM134770h12 == 0 ? ca1Var5.m134784v() : ca1Var5.m134787y();
                                if (jM134784v != 0) {
                                    break;
                                }
                                break;
                            }
                            i41 += i37;
                        }
                        jM134784v = -9223372036854775807L;
                        break;
                    }
                    ca1Var5.m134768f(16);
                    int iM134770h14 = ca1Var5.m134770h();
                    int iM134770h15 = ca1Var5.m134770h();
                    ca1Var5.m134768f(4);
                    int iM134770h16 = ca1Var5.m134770h();
                    int iM134770h17 = ca1Var5.m134770h();
                    if (iM134770h14 == 0 && iM134770h15 == 65536) {
                        i4 = -65536;
                        if (iM134770h16 == -65536 && iM134770h17 == 0) {
                            i5 = 90;
                        }
                        if (j3 == C16907C.TIME_UNSET) {
                            j4 = jM134784v;
                        } else {
                            j4 = j3;
                        }
                        ca1Var = bVarM139120c2.f155897b;
                        ca1Var.m134766e(8);
                        if (((ca1Var.m134770h() >> 24) & 255) == 0) {
                            i6 = 8;
                        } else {
                            i6 = 16;
                        }
                        ca1Var.m134768f(i6);
                        jM134784v2 = ca1Var.m134784v();
                        if (j4 == C16907C.TIME_UNSET) {
                            jM141287a = -9223372036854775807L;
                        } else {
                            jM141287a = u12.m141287a(j4, 1000000L, jM134784v2);
                        }
                        AbstractC22127nf.a aVarM139119b3 = aVarM139119b2.m139119b(1835626086);
                        aVarM139119b3.getClass();
                        AbstractC22127nf.a aVarM139119b4 = aVarM139119b3.m139119b(1937007212);
                        aVarM139119b4.getClass();
                        AbstractC22127nf.b bVarM139120c5 = aVarM139119b2.m139120c(1835296868);
                        bVarM139120c5.getClass();
                        ca1 ca1Var6 = bVarM139120c5.f155897b;
                        ca1Var6.m134766e(8);
                        iM134770h = (ca1Var6.m134770h() >> 24) & 255;
                        if (iM134770h == 0) {
                            i7 = 8;
                        } else {
                            i7 = 16;
                        }
                        ca1Var6.m134768f(i7);
                        long jM134784v4 = ca1Var6.m134784v();
                        if (iM134770h == 0) {
                            i8 = 4;
                        } else {
                            i8 = 8;
                        }
                        ca1Var6.m134768f(i8);
                        int iM134788z4 = ca1Var6.m134788z();
                        pairCreate = Pair.create(Long.valueOf(jM134784v4), "" + ((char) (((iM134788z4 >> 10) & 31) + 96)) + ((char) (((iM134788z4 >> 5) & 31) + 96)) + ((char) ((iM134788z4 & 31) + 96)));
                        AbstractC22127nf.b bVarM139120c6 = aVarM139119b4.m139120c(1937011556);
                        bVarM139120c6.getClass();
                        ca1Var2 = bVarM139120c6.f155897b;
                        str = (String) pairCreate.second;
                        ca1Var2.m134766e(12);
                        iM134770h2 = ca1Var2.m134770h();
                        py1VarArr = new py1[iM134770h2];
                        i9 = 0;
                        k80VarM138026a = null;
                        i10 = 0;
                        i11 = 0;
                        while (i9 < iM134770h2) {
                            iM134763d = ca1Var2.m134763d();
                            i15 = iM134770h2;
                            iM134770h4 = ca1Var2.m134770h();
                            i16 = i40;
                            if (iM134770h4 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                            }
                            ArrayList arrayList4 = arrayList3;
                            iM134770h5 = ca1Var2.m134770h();
                            long j6 = jM134784v2;
                            if (iM134770h5 != 1635148593 || iM134770h5 == 1635148595 || iM134770h5 == 1701733238 || iM134770h5 == 1831958048 || iM134770h5 == 1836070006 || iM134770h5 == 1752589105 || iM134770h5 == 1751479857 || iM134770h5 == 1932670515 || iM134770h5 == 1211250227 || iM134770h5 == 1987063864 || iM134770h5 == 1987063865 || iM134770h5 == 1635135537 || iM134770h5 == 1685479798 || iM134770h5 == 1685479729 || iM134770h5 == 1685481573 || iM134770h5 == 1685481521) {
                                i17 = 16;
                                ca1Var2.m134766e(iM134763d + 16);
                                ca1Var2.m134768f(i17);
                                iM134788z = ca1Var2.m134788z();
                                iM134788z2 = ca1Var2.m134788z();
                                ca1Var2.m134768f(50);
                                iM134763d2 = ca1Var2.m134763d();
                                if (iM134770h5 == 1701733238) {
                                    i18 = iM134770h4;
                                    iM134763d = iM134763d;
                                    pairM139416a = m139416a(iM134763d, i18, ca1Var2);
                                    if (pairM139416a != null) {
                                        iM134770h5 = ((Integer) pairM139416a.first).intValue();
                                        if (drmInitData == null) {
                                            drmInitDataM116089a = null;
                                        } else {
                                            drmInitDataM116089a = drmInitData.m116089a(((py1) pairM139416a.second).f157015b);
                                        }
                                        py1VarArr[i9] = (py1) pairM139416a.second;
                                    } else {
                                        drmInitDataM116089a = drmInitData;
                                    }
                                    ca1Var2.m134766e(iM134763d2);
                                } else {
                                    i18 = iM134770h4;
                                    iM134763d = iM134763d;
                                    drmInitDataM116089a = drmInitData;
                                }
                                if (iM134770h5 == 1831958048) {
                                    str2 = MimeTypes.VIDEO_MPEG;
                                } else if (iM134770h5 == 1211250227) {
                                    str2 = MimeTypes.VIDEO_H263;
                                } else {
                                    str2 = null;
                                }
                                i19 = iM134763d2;
                                str = str;
                                drmInitData2 = drmInitDataM116089a;
                                str3 = str2;
                                i20 = i11;
                                i21 = -1;
                                fM134786x = 1.0f;
                                bArrCopyOfRange = null;
                                list = null;
                                str4 = null;
                                byteBufferOrder = null;
                                bVar = null;
                                i22 = -1;
                                i23 = -1;
                                i24 = -1;
                                z5 = false;
                                while (true) {
                                    if (i19 - iM134763d >= i18) {
                                        i21 = i21;
                                        listM143217a = list;
                                        break;
                                    }
                                    ca1Var2.m134766e(i19);
                                    iM134763d3 = ca1Var2.m134763d();
                                    listM143217a = list;
                                    iM134770h6 = ca1Var2.m134770h();
                                    if (iM134770h6 == 0) {
                                        i21 = i21;
                                        if (ca1Var2.m134763d() - iM134763d == i18) {
                                            break;
                                        }
                                    } else {
                                        i21 = i21;
                                    }
                                    if (iM134770h6 > 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (!z6) {
                                        throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                    }
                                    iM134770h7 = ca1Var2.m134770h();
                                    int i42 = iM134763d;
                                    if (iM134770h7 == 1635148611) {
                                        if (str3 == null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (!z8) {
                                            throw ga1.m136630a((String) null, (Exception) null);
                                        }
                                        ca1Var2.m134766e(iM134763d3 + 8);
                                        c22244pgM139790a = C22244pg.m139790a(ca1Var2);
                                        list2 = c22244pgM139790a.f156708a;
                                        i29 = c22244pgM139790a.f156709b;
                                        if (!z5) {
                                            fM134786x = c22244pgM139790a.f156712e;
                                        }
                                        str8 = c22244pgM139790a.f156713f;
                                        str9 = "video/avc";
                                    } else {
                                        if (iM134770h7 == 1752589123) {
                                            if (str3 == null) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (!z7) {
                                                throw ga1.m136630a((String) null, (Exception) null);
                                            }
                                            ca1Var2.m134766e(iM134763d3 + 8);
                                            qb0VarM140018a = qb0.m140018a(ca1Var2);
                                            list2 = qb0VarM140018a.f157233a;
                                            i29 = qb0VarM140018a.f157234b;
                                            if (!z5) {
                                                fM134786x = qb0VarM140018a.f157235c;
                                            }
                                            str8 = qb0VarM140018a.f157236d;
                                            str9 = "video/hevc";
                                        } else {
                                            if (iM134770h7 != 1685480259 || iM134770h7 == 1685485123) {
                                                iM134788z = iM134788z;
                                                iM134788z2 = iM134788z2;
                                                f3 = fM134786x;
                                                i18 = i18;
                                                bArrCopyOfRange = bArrCopyOfRange;
                                                iM134770h5 = iM134770h5;
                                                str6 = str4;
                                                t00VarM140916a = t00.m140916a(ca1Var2);
                                                if (t00VarM140916a != null) {
                                                    str6 = t00VarM140916a.f158548a;
                                                    str3 = "video/dolby-vision";
                                                }
                                            } else {
                                                if (iM134770h7 == 1987076931) {
                                                    if (!(str3 == null)) {
                                                        throw ga1.m136630a((String) null, (Exception) null);
                                                    }
                                                    str7 = iM134770h5 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                                } else if (iM134770h7 == 1635135811) {
                                                    if (!(str3 == null)) {
                                                        throw ga1.m136630a((String) null, (Exception) null);
                                                    }
                                                    str7 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                } else if (iM134770h7 == 1668050025) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferOrder;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(ca1Var2.m134780r());
                                                    byteBuffer.putShort(ca1Var2.m134780r());
                                                    byteBufferOrder = byteBuffer;
                                                    str6 = str4;
                                                } else {
                                                    if (iM134770h7 == 1835295606) {
                                                        if (byteBufferOrder == null) {
                                                            byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                        }
                                                        ByteBuffer byteBuffer2 = byteBufferOrder;
                                                        short sM134780r = ca1Var2.m134780r();
                                                        short sM134780r2 = ca1Var2.m134780r();
                                                        iM134770h5 = iM134770h5;
                                                        short sM134780r3 = ca1Var2.m134780r();
                                                        i18 = i18;
                                                        short sM134780r4 = ca1Var2.m134780r();
                                                        bArrCopyOfRange = bArrCopyOfRange;
                                                        short sM134780r5 = ca1Var2.m134780r();
                                                        f3 = fM134786x;
                                                        short sM134780r6 = ca1Var2.m134780r();
                                                        iM134788z2 = iM134788z2;
                                                        short sM134780r7 = ca1Var2.m134780r();
                                                        iM134788z = iM134788z;
                                                        short sM134780r8 = ca1Var2.m134780r();
                                                        long jM134784v5 = ca1Var2.m134784v();
                                                        long jM134784v6 = ca1Var2.m134784v();
                                                        str6 = str4;
                                                        byteBuffer2.position(1);
                                                        byteBuffer2.putShort(sM134780r5);
                                                        byteBuffer2.putShort(sM134780r6);
                                                        byteBuffer2.putShort(sM134780r);
                                                        byteBuffer2.putShort(sM134780r2);
                                                        byteBuffer2.putShort(sM134780r3);
                                                        byteBuffer2.putShort(sM134780r4);
                                                        byteBuffer2.putShort(sM134780r7);
                                                        byteBuffer2.putShort(sM134780r8);
                                                        byteBuffer2.putShort((short) (jM134784v5 / 10000));
                                                        byteBuffer2.putShort((short) (jM134784v6 / 10000));
                                                        byteBufferOrder = byteBuffer2;
                                                    } else {
                                                        iM134788z = iM134788z;
                                                        iM134788z2 = iM134788z2;
                                                        f3 = fM134786x;
                                                        i18 = i18;
                                                        bArrCopyOfRange = bArrCopyOfRange;
                                                        iM134770h5 = iM134770h5;
                                                        str6 = str4;
                                                        if (iM134770h7 == 1681012275) {
                                                            if (!(str3 == null)) {
                                                                throw ga1.m136630a((String) null, (Exception) null);
                                                            }
                                                            str3 = MimeTypes.VIDEO_H263;
                                                        } else {
                                                            if (iM134770h7 == 1702061171) {
                                                                if (!(str3 == null)) {
                                                                    throw ga1.m136630a((String) null, (Exception) null);
                                                                }
                                                                b bVarM139417a2 = m139417a(iM134763d3, ca1Var2);
                                                                String str17 = bVarM139417a2.f156286a;
                                                                byte[] bArr2 = bVarM139417a2.f156287b;
                                                                bVar = bVarM139417a2;
                                                                str3 = str17;
                                                                listM143217a = bArr2 != null ? yf0.m143217a(bArr2) : listM143217a;
                                                            } else if (iM134770h7 == 1885434736) {
                                                                ca1Var2.m134766e(iM134763d3 + 8);
                                                                fM134786x = ca1Var2.m134786x() / ca1Var2.m134786x();
                                                                i21 = i21;
                                                                z5 = true;
                                                            } else if (iM134770h7 == 1937126244) {
                                                                int i43 = iM134763d3 + 8;
                                                                while (true) {
                                                                    if (i43 - iM134763d3 < iM134770h6) {
                                                                        ca1Var2.m134766e(i43);
                                                                        int iM134770h18 = ca1Var2.m134770h();
                                                                        if (ca1Var2.m134770h() == 1886547818) {
                                                                            bArrCopyOfRange = Arrays.copyOfRange(ca1Var2.m134762c(), i43, iM134770h18 + i43);
                                                                        } else {
                                                                            i43 += iM134770h18;
                                                                        }
                                                                    } else {
                                                                        i21 = i21;
                                                                        fM134786x = f3;
                                                                        bArrCopyOfRange = null;
                                                                    }
                                                                }
                                                            } else if (iM134770h7 == 1936995172) {
                                                                int iM134782t = ca1Var2.m134782t();
                                                                ca1Var2.m134768f(3);
                                                                if (iM134782t == 0) {
                                                                    int iM134782t2 = ca1Var2.m134782t();
                                                                    if (iM134782t2 == 0) {
                                                                        fM134786x = f3;
                                                                        i21 = 0;
                                                                    } else if (iM134782t2 == 1) {
                                                                        fM134786x = f3;
                                                                        i21 = 1;
                                                                    } else if (iM134782t2 == 2) {
                                                                        fM134786x = f3;
                                                                        i21 = 2;
                                                                    } else if (iM134782t2 == 3) {
                                                                        fM134786x = f3;
                                                                        i21 = 3;
                                                                    }
                                                                }
                                                            } else if (iM134770h7 == 1668246642) {
                                                                int iM134770h19 = ca1Var2.m134770h();
                                                                if (iM134770h19 == 1852009592 || iM134770h19 == 1852009571) {
                                                                    int iM134788z5 = ca1Var2.m134788z();
                                                                    int iM134788z6 = ca1Var2.m134788z();
                                                                    ca1Var2.m134768f(2);
                                                                    boolean z12 = iM134770h6 == 19 && (ca1Var2.m134782t() & 128) != 0;
                                                                    InterfaceC21614fk.a<C21744ho> aVar4 = C21744ho.f153268g;
                                                                    int i44 = 7;
                                                                    if (iM134788z5 == 1) {
                                                                        i28 = 1;
                                                                    } else if (iM134788z5 != 9) {
                                                                        i28 = (iM134788z5 == 4 || iM134788z5 == 5 || iM134788z5 == 6 || iM134788z5 == 7) ? 2 : -1;
                                                                    } else {
                                                                        i28 = 6;
                                                                    }
                                                                    int i45 = z12 ? 1 : 2;
                                                                    if (iM134788z6 != 1) {
                                                                        if (iM134788z6 == 16) {
                                                                            i44 = 6;
                                                                        } else if (iM134788z6 != 18) {
                                                                            if (iM134788z6 != 6 && iM134788z6 != 7) {
                                                                                i44 = -1;
                                                                            }
                                                                        }
                                                                        i24 = i28;
                                                                        i23 = i45;
                                                                        i22 = i44;
                                                                    }
                                                                    i44 = 3;
                                                                    i24 = i28;
                                                                    i23 = i45;
                                                                    i22 = i44;
                                                                } else {
                                                                    oo0.m139506d("AtomParsers", "Unsupported color type: " + AbstractC22127nf.m139118a(iM134770h19));
                                                                }
                                                            }
                                                            i21 = i21;
                                                            fM134786x = f3;
                                                        }
                                                    }
                                                    fM134786x = f3;
                                                }
                                                str3 = str7;
                                                str6 = str4;
                                            }
                                            i21 = i21;
                                            fM134786x = f3;
                                        }
                                        i19 += iM134770h6;
                                        list = listM143217a;
                                        iM134763d = i42;
                                        iM134770h5 = iM134770h5;
                                        i18 = i18;
                                        bArrCopyOfRange = bArrCopyOfRange;
                                        iM134788z2 = iM134788z2;
                                        iM134788z = iM134788z;
                                        str4 = str6;
                                    }
                                    iM134788z = iM134788z;
                                    iM134788z2 = iM134788z2;
                                    str6 = str8;
                                    listM143217a = list2;
                                    i20 = i29;
                                    str3 = str9;
                                    i19 += iM134770h6;
                                    list = listM143217a;
                                    iM134763d = i42;
                                    iM134770h5 = iM134770h5;
                                    i18 = i18;
                                    bArrCopyOfRange = bArrCopyOfRange;
                                    iM134788z2 = iM134788z2;
                                    iM134788z = iM134788z;
                                    str4 = str6;
                                }
                                str5 = str4;
                                if (str3 == null) {
                                    i5 = i5;
                                    i11 = i20;
                                } else {
                                    i5 = i5;
                                    c21912aM138020a = new k80.C21912a().m138039g(iM134770h13).m138037e(str3).m138023a(str5).m138047o(iM134788z).m138038f(iM134788z2).m138029b(fM134786x).m138043k(i5).m138025a(bArrCopyOfRange).m138046n(i21).m138024a(listM143217a).m138020a(drmInitData2);
                                    i25 = i24;
                                    if (i25 == -1) {
                                        i27 = i23;
                                        i26 = i22;
                                        if (i27 == -1 || i26 != -1 || byteBufferOrder != null) {
                                        }
                                        if (bVar != null) {
                                            c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                        }
                                        k80VarM138026a = c21912aM138020a.m138026a();
                                        i11 = i20;
                                    } else {
                                        i26 = i22;
                                        i27 = i23;
                                    }
                                    if (byteBufferOrder != null) {
                                        bArrArray = byteBufferOrder.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    c21912aM138020a.m138022a(new C21744ho(i25, i27, i26, bArrArray));
                                    if (bVar != null) {
                                        c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                    }
                                    k80VarM138026a = c21912aM138020a.m138026a();
                                    i11 = i20;
                                }
                            } else {
                                if (iM134770h5 == 1836069985 || iM134770h5 == 1701733217 || iM134770h5 == 1633889587 || iM134770h5 == 1700998451 || iM134770h5 == 1633889588 || iM134770h5 == 1835823201 || iM134770h5 == 1685353315 || iM134770h5 == 1685353317 || iM134770h5 == 1685353320 || iM134770h5 == 1685353324 || iM134770h5 == 1685353336 || iM134770h5 == 1935764850 || iM134770h5 == 1935767394 || iM134770h5 == 1819304813 || iM134770h5 == 1936684916 || iM134770h5 == 1953984371 || iM134770h5 == 778924082 || iM134770h5 == 778924083 || iM134770h5 == 1835557169 || iM134770h5 == 1835560241 || iM134770h5 == 1634492771 || iM134770h5 == 1634492791 || iM134770h5 == 1970037111 || iM134770h5 == 1332770163 || iM134770h5 == 1716281667) {
                                    i3 = i3;
                                    ca1Var2.m134766e(iM134763d + 16);
                                    if (z3) {
                                        iM134788z3 = ca1Var2.m134788z();
                                        ca1Var2.m134768f(6);
                                    } else {
                                        ca1Var2.m134768f(8);
                                        iM134788z3 = 0;
                                    }
                                    if (iM134788z3 == 0 || iM134788z3 == 1) {
                                        int iM134788z7 = ca1Var2.m134788z();
                                        ca1Var2.m134768f(6);
                                        int iM134783u = ca1Var2.m134783u();
                                        ca1Var2.m134766e(ca1Var2.m134763d() - 4);
                                        int iM134770h20 = ca1Var2.m134770h();
                                        if (iM134788z3 == 1) {
                                            ca1Var2.m134768f(16);
                                        }
                                        iM134786x2 = iM134788z7;
                                        i30 = iM134783u;
                                        i31 = iM134770h20;
                                    } else if (iM134788z3 == 2) {
                                        ca1Var2.m134768f(16);
                                        int iRound = (int) Math.round(Double.longBitsToDouble(ca1Var2.m134778p()));
                                        iM134786x2 = ca1Var2.m134786x();
                                        ca1Var2.m134768f(20);
                                        i30 = iRound;
                                        i31 = 0;
                                    }
                                    int iM134763d6 = ca1Var2.m134763d();
                                    int i46 = iM134786x2;
                                    if (iM134770h5 == 1701733217) {
                                        Pair pairM139416a2 = m139416a(iM134763d, iM134770h4, ca1Var2);
                                        if (pairM139416a2 != null) {
                                            int iIntValue2 = ((Integer) pairM139416a2.first).intValue();
                                            DrmInitData drmInitDataM116089a2 = drmInitData == null ? null : drmInitData.m116089a(((py1) pairM139416a2.second).f157015b);
                                            py1VarArr[i9] = (py1) pairM139416a2.second;
                                            drmInitData3 = drmInitDataM116089a2;
                                            iM134770h5 = iIntValue2;
                                        } else {
                                            drmInitData3 = drmInitData;
                                        }
                                        ca1Var2.m134766e(iM134763d6);
                                    } else {
                                        drmInitData3 = drmInitData;
                                    }
                                    if (iM134770h5 == 1633889587) {
                                        str10 = MimeTypes.AUDIO_AC3;
                                    } else if (iM134770h5 == 1700998451) {
                                        str10 = MimeTypes.AUDIO_E_AC3;
                                    } else if (iM134770h5 == 1633889588) {
                                        str10 = "audio/ac4";
                                    } else if (iM134770h5 == 1685353315) {
                                        str10 = MimeTypes.AUDIO_DTS;
                                    } else {
                                        if (iM134770h5 == 1685353320 || iM134770h5 == 1685353324) {
                                            str10 = MimeTypes.AUDIO_DTS_HD;
                                        } else if (iM134770h5 == 1685353317) {
                                            str10 = MimeTypes.AUDIO_DTS_EXPRESS;
                                        } else {
                                            if (iM134770h5 == 1685353336) {
                                                str12 = "audio/vnd.dts.uhd;profile=p2";
                                            } else if (iM134770h5 == 1935764850) {
                                                str12 = MimeTypes.AUDIO_AMR_NB;
                                            } else if (iM134770h5 == 1935767394) {
                                                str12 = MimeTypes.AUDIO_AMR_WB;
                                            } else {
                                                if (iM134770h5 == 1819304813 || iM134770h5 == 1936684916) {
                                                    str11 = MimeTypes.AUDIO_RAW;
                                                    i32 = 2;
                                                } else if (iM134770h5 == 1953984371) {
                                                    i32 = DriveFile.MODE_READ_ONLY;
                                                    str11 = MimeTypes.AUDIO_RAW;
                                                } else if (iM134770h5 == 778924082 || iM134770h5 == 778924083) {
                                                    str10 = MimeTypes.AUDIO_MPEG;
                                                } else if (iM134770h5 == 1835557169) {
                                                    str12 = "audio/mha1";
                                                } else if (iM134770h5 == 1835560241) {
                                                    str12 = "audio/mhm1";
                                                } else if (iM134770h5 == 1634492771) {
                                                    str12 = MimeTypes.AUDIO_ALAC;
                                                } else if (iM134770h5 == 1634492791) {
                                                    str12 = MimeTypes.AUDIO_ALAW;
                                                } else if (iM134770h5 == 1970037111) {
                                                    str12 = MimeTypes.AUDIO_MLAW;
                                                } else if (iM134770h5 == 1332770163) {
                                                    str12 = MimeTypes.AUDIO_OPUS;
                                                } else if (iM134770h5 == 1716281667) {
                                                    str12 = MimeTypes.AUDIO_FLAC;
                                                } else if (iM134770h5 == 1835823201) {
                                                    str10 = MimeTypes.AUDIO_TRUEHD;
                                                } else {
                                                    i32 = -1;
                                                    str11 = null;
                                                }
                                                i33 = iM134763d6;
                                                str13 = null;
                                                listM143217a2 = null;
                                                str14 = str11;
                                                i34 = i30;
                                                k80VarM140913b = k80VarM138026a;
                                                bVar2 = null;
                                                int i47 = i5;
                                                iIntValue = i46;
                                                while (i33 - iM134763d < iM134770h4) {
                                                    ca1Var2.m134766e(i33);
                                                    iM134770h8 = ca1Var2.m134770h();
                                                    if (iM134770h8 > 0) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    if (!z9) {
                                                        throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                    }
                                                    int i48 = iM134770h4;
                                                    iM134770h9 = ca1Var2.m134770h();
                                                    int i49 = iM134763d;
                                                    if (iM134770h9 == 1835557187) {
                                                        int i50 = iM134770h8 - 13;
                                                        byte[] bArr3 = new byte[i50];
                                                        ca1Var2.m134766e(i33 + 13);
                                                        ca1Var2.m134758a(bArr3, 0, i50);
                                                        listM143217a2 = yf0.m143217a(bArr3);
                                                        i31 = i31;
                                                    } else {
                                                        if (iM134770h9 != 1702061171 || (z3 && iM134770h9 == 2002876005)) {
                                                            i31 = i31;
                                                            list3 = listM143217a2;
                                                            if (iM134770h9 == 1702061171) {
                                                                iM134763d4 = i33;
                                                            } else {
                                                                iM134763d4 = ca1Var2.m134763d();
                                                                if (iM134763d4 >= i33) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                if (!z10) {
                                                                    throw ga1.m136630a((String) null, (Exception) null);
                                                                }
                                                                while (true) {
                                                                    if (iM134763d4 - i33 >= iM134770h8) {
                                                                        i35 = -1;
                                                                        iM134763d4 = -1;
                                                                        break;
                                                                    }
                                                                    ca1Var2.m134766e(iM134763d4);
                                                                    iM134770h10 = ca1Var2.m134770h();
                                                                    if (iM134770h10 > 0) {
                                                                        z11 = true;
                                                                    } else {
                                                                        z11 = false;
                                                                    }
                                                                    if (!z11) {
                                                                        throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                                    }
                                                                    if (ca1Var2.m134770h() != 1702061171) {
                                                                        iM134763d4 += iM134770h10;
                                                                    }
                                                                }
                                                                if (iM134763d4 != i35) {
                                                                    bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                                    str15 = bVarM139417a.f156286a;
                                                                    bArr = bVarM139417a.f156287b;
                                                                    if (bArr != null) {
                                                                        if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                            C21512e.a aVarM135620a = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                            i34 = aVarM135620a.f151769a;
                                                                            int i51 = aVarM135620a.f151770b;
                                                                            str13 = aVarM135620a.f151771c;
                                                                            iIntValue = i51;
                                                                        }
                                                                        bVar2 = bVarM139417a;
                                                                        listM143217a2 = yf0.m143217a(bArr);
                                                                        str14 = str15;
                                                                    } else {
                                                                        bVar2 = bVarM139417a;
                                                                        str14 = str15;
                                                                    }
                                                                    i33 += iM134770h8;
                                                                    iM134770h4 = i48;
                                                                    iM134763d = i49;
                                                                    i31 = i31;
                                                                }
                                                                listM143217a2 = list3;
                                                                i33 += iM134770h8;
                                                                iM134770h4 = i48;
                                                                iM134763d = i49;
                                                                i31 = i31;
                                                            }
                                                            i35 = -1;
                                                            if (iM134763d4 != i35) {
                                                                bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                                str15 = bVarM139417a.f156286a;
                                                                bArr = bVarM139417a.f156287b;
                                                                if (bArr != null) {
                                                                    if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                        C21512e.a aVarM135620a2 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                        i34 = aVarM135620a2.f151769a;
                                                                        int i52 = aVarM135620a2.f151770b;
                                                                        str13 = aVarM135620a2.f151771c;
                                                                        iIntValue = i52;
                                                                    }
                                                                    bVar2 = bVarM139417a;
                                                                    listM143217a2 = yf0.m143217a(bArr);
                                                                    str14 = str15;
                                                                } else {
                                                                    bVar2 = bVarM139417a;
                                                                    str14 = str15;
                                                                }
                                                                i33 += iM134770h8;
                                                                iM134770h4 = i48;
                                                                iM134763d = i49;
                                                                i31 = i31;
                                                            }
                                                            listM143217a2 = list3;
                                                            i33 += iM134770h8;
                                                            iM134770h4 = i48;
                                                            iM134763d = i49;
                                                            i31 = i31;
                                                        } else if (iM134770h9 == 1684103987) {
                                                            ca1Var2.m134766e(i33 + 8);
                                                            i31 = i31;
                                                            k80VarM140913b = C22473t.m140911a(ca1Var2, Integer.toString(iM134770h13), str, drmInitData3);
                                                        } else {
                                                            list3 = listM143217a2;
                                                            if (iM134770h9 == 1684366131) {
                                                                ca1Var2.m134766e(i33 + 8);
                                                                k80VarM140913b = C22473t.m140913b(ca1Var2, Integer.toString(iM134770h13), str, drmInitData3);
                                                            } else {
                                                                if (iM134770h9 == 1684103988) {
                                                                    ca1Var2.m134766e(i33 + 8);
                                                                    String string = Integer.toString(iM134770h13);
                                                                    ca1Var2.m134768f(1);
                                                                    k80VarM138026a2 = new k80.C21912a().m138031b(string).m138037e("audio/ac4").m138032c(2).m138044l(((ca1Var2.m134782t() & 32) >> 5) == 1 ? 48000 : 44100).m138020a(drmInitData3).m138035d(str).m138026a();
                                                                } else if (iM134770h9 == 1684892784) {
                                                                    if (i31 <= 0) {
                                                                        throw ga1.m136630a("Invalid sample rate for Dolby TrueHD MLP stream: " + i31, (Exception) null);
                                                                    }
                                                                    i34 = i31;
                                                                    i31 = i34;
                                                                    listM143217a2 = list3;
                                                                    iIntValue = 2;
                                                                } else if (iM134770h9 == 1684305011) {
                                                                    k80VarM138026a2 = new k80.C21912a().m138039g(iM134770h13).m138037e(str14).m138032c(iIntValue).m138044l(i34).m138020a(drmInitData3).m138035d(str).m138026a();
                                                                } else if (iM134770h9 == 1682927731) {
                                                                    int i53 = iM134770h8 - 8;
                                                                    byte[] bArr4 = f156275a;
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i53);
                                                                    i31 = i31;
                                                                    ca1Var2.m134766e(i33 + 8);
                                                                    ca1Var2.m134758a(bArrCopyOf, bArr4.length, i53);
                                                                    listM143217a2 = l91.m138502a(bArrCopyOf);
                                                                } else {
                                                                    i31 = i31;
                                                                    if (iM134770h9 == 1684425825) {
                                                                        byte[] bArr5 = new byte[iM134770h8 - 8];
                                                                        bArr5[0] = 102;
                                                                        bArr5[1] = 76;
                                                                        bArr5[2] = 97;
                                                                        bArr5[3] = 67;
                                                                        ca1Var2.m134766e(i33 + 12);
                                                                        ca1Var2.m134758a(bArr5, 4, iM134770h8 - 12);
                                                                        listM143217a2 = yf0.m143217a(bArr5);
                                                                    } else if (iM134770h9 == 1634492771) {
                                                                        int i54 = iM134770h8 - 12;
                                                                        byte[] bArr6 = new byte[i54];
                                                                        ca1Var2.m134766e(i33 + 12);
                                                                        ca1Var2.m134758a(bArr6, 0, i54);
                                                                        ca1 ca1Var7 = new ca1(bArr6);
                                                                        ca1Var7.m134766e(9);
                                                                        int iM134782t3 = ca1Var7.m134782t();
                                                                        ca1Var7.m134766e(20);
                                                                        Pair pairCreate3 = Pair.create(Integer.valueOf(ca1Var7.m134786x()), Integer.valueOf(iM134782t3));
                                                                        int iIntValue3 = ((Integer) pairCreate3.first).intValue();
                                                                        iIntValue = ((Integer) pairCreate3.second).intValue();
                                                                        listM143217a2 = yf0.m143217a(bArr6);
                                                                        i34 = iIntValue3;
                                                                    }
                                                                }
                                                                k80VarM140913b = k80VarM138026a2;
                                                            }
                                                            listM143217a2 = list3;
                                                        }
                                                        listM143217a2 = list3;
                                                        i33 += iM134770h8;
                                                        iM134770h4 = i48;
                                                        iM134763d = i49;
                                                        i31 = i31;
                                                    }
                                                    i33 += iM134770h8;
                                                    iM134770h4 = i48;
                                                    iM134763d = i49;
                                                    i31 = i31;
                                                }
                                                int i55 = iM134763d;
                                                int i56 = iM134770h4;
                                                List<byte[]> list4 = listM143217a2;
                                                if (k80VarM140913b == null || str14 == null) {
                                                    k80VarM138026a = k80VarM140913b;
                                                } else {
                                                    k80.C21912a c21912aM138035d = new k80.C21912a().m138039g(iM134770h13).m138037e(str14).m138023a(str13).m138032c(iIntValue).m138044l(i34).m138041i(i32).m138024a(list4).m138020a(drmInitData3).m138035d(str);
                                                    if (bVar2 != null) {
                                                        c21912aM138035d.m138030b(sl0.m140783b(bVar2.f156288c)).m138042j(sl0.m140783b(bVar2.f156289d));
                                                    }
                                                    k80VarM138026a = c21912aM138035d.m138026a();
                                                }
                                                i5 = i47;
                                                i18 = i56;
                                                iM134763d = i55;
                                            }
                                            str10 = str12;
                                        }
                                        str11 = str10;
                                        i32 = -1;
                                        i33 = iM134763d6;
                                        str13 = null;
                                        listM143217a2 = null;
                                        str14 = str11;
                                        i34 = i30;
                                        k80VarM140913b = k80VarM138026a;
                                        bVar2 = null;
                                        int i410 = i5;
                                        iIntValue = i46;
                                        while (i33 - iM134763d < iM134770h4) {
                                            ca1Var2.m134766e(i33);
                                            iM134770h8 = ca1Var2.m134770h();
                                            if (iM134770h8 > 0) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (!z9) {
                                                throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                            }
                                            int i411 = iM134770h4;
                                            iM134770h9 = ca1Var2.m134770h();
                                            int i412 = iM134763d;
                                            if (iM134770h9 == 1835557187) {
                                                int i57 = iM134770h8 - 13;
                                                byte[] bArr7 = new byte[i57];
                                                ca1Var2.m134766e(i33 + 13);
                                                ca1Var2.m134758a(bArr7, 0, i57);
                                                listM143217a2 = yf0.m143217a(bArr7);
                                                i31 = i31;
                                            } else {
                                                if (iM134770h9 != 1702061171) {
                                                    i31 = i31;
                                                    list3 = listM143217a2;
                                                    if (iM134770h9 == 1702061171) {
                                                        iM134763d4 = i33;
                                                    } else {
                                                        iM134763d4 = ca1Var2.m134763d();
                                                        if (iM134763d4 >= i33) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (!z10) {
                                                            throw ga1.m136630a((String) null, (Exception) null);
                                                        }
                                                        while (true) {
                                                            if (iM134763d4 - i33 >= iM134770h8) {
                                                                i35 = -1;
                                                                iM134763d4 = -1;
                                                                break;
                                                            }
                                                            ca1Var2.m134766e(iM134763d4);
                                                            iM134770h10 = ca1Var2.m134770h();
                                                            if (iM134770h10 > 0) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (!z11) {
                                                                throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                            }
                                                            if (ca1Var2.m134770h() != 1702061171) {
                                                                iM134763d4 += iM134770h10;
                                                            }
                                                        }
                                                        if (iM134763d4 != i35) {
                                                            bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                            str15 = bVarM139417a.f156286a;
                                                            bArr = bVarM139417a.f156287b;
                                                            if (bArr != null) {
                                                                if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                    C21512e.a aVarM135620a3 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                    i34 = aVarM135620a3.f151769a;
                                                                    int i58 = aVarM135620a3.f151770b;
                                                                    str13 = aVarM135620a3.f151771c;
                                                                    iIntValue = i58;
                                                                }
                                                                bVar2 = bVarM139417a;
                                                                listM143217a2 = yf0.m143217a(bArr);
                                                                str14 = str15;
                                                            } else {
                                                                bVar2 = bVarM139417a;
                                                                str14 = str15;
                                                            }
                                                        }
                                                        listM143217a2 = list3;
                                                    }
                                                    i35 = -1;
                                                    if (iM134763d4 != i35) {
                                                        bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                        str15 = bVarM139417a.f156286a;
                                                        bArr = bVarM139417a.f156287b;
                                                        if (bArr != null) {
                                                            if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                C21512e.a aVarM135620a4 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                i34 = aVarM135620a4.f151769a;
                                                                int i59 = aVarM135620a4.f151770b;
                                                                str13 = aVarM135620a4.f151771c;
                                                                iIntValue = i59;
                                                            }
                                                            bVar2 = bVarM139417a;
                                                            listM143217a2 = yf0.m143217a(bArr);
                                                            str14 = str15;
                                                        } else {
                                                            bVar2 = bVarM139417a;
                                                            str14 = str15;
                                                        }
                                                    }
                                                    listM143217a2 = list3;
                                                } else {
                                                    i31 = i31;
                                                    list3 = listM143217a2;
                                                    if (iM134770h9 == 1702061171) {
                                                        iM134763d4 = i33;
                                                    } else {
                                                        iM134763d4 = ca1Var2.m134763d();
                                                        if (iM134763d4 >= i33) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (!z10) {
                                                            throw ga1.m136630a((String) null, (Exception) null);
                                                        }
                                                        while (true) {
                                                            if (iM134763d4 - i33 >= iM134770h8) {
                                                                i35 = -1;
                                                                iM134763d4 = -1;
                                                                break;
                                                            }
                                                            ca1Var2.m134766e(iM134763d4);
                                                            iM134770h10 = ca1Var2.m134770h();
                                                            if (iM134770h10 > 0) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (!z11) {
                                                                throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                            }
                                                            if (ca1Var2.m134770h() != 1702061171) {
                                                                iM134763d4 += iM134770h10;
                                                            }
                                                        }
                                                        if (iM134763d4 != i35) {
                                                            bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                            str15 = bVarM139417a.f156286a;
                                                            bArr = bVarM139417a.f156287b;
                                                            if (bArr != null) {
                                                                if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                    C21512e.a aVarM135620a5 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                    i34 = aVarM135620a5.f151769a;
                                                                    int i510 = aVarM135620a5.f151770b;
                                                                    str13 = aVarM135620a5.f151771c;
                                                                    iIntValue = i510;
                                                                }
                                                                bVar2 = bVarM139417a;
                                                                listM143217a2 = yf0.m143217a(bArr);
                                                                str14 = str15;
                                                            } else {
                                                                bVar2 = bVarM139417a;
                                                                str14 = str15;
                                                            }
                                                        }
                                                        listM143217a2 = list3;
                                                    }
                                                    i35 = -1;
                                                    if (iM134763d4 != i35) {
                                                        bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                        str15 = bVarM139417a.f156286a;
                                                        bArr = bVarM139417a.f156287b;
                                                        if (bArr != null) {
                                                            if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                C21512e.a aVarM135620a6 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                i34 = aVarM135620a6.f151769a;
                                                                int i511 = aVarM135620a6.f151770b;
                                                                str13 = aVarM135620a6.f151771c;
                                                                iIntValue = i511;
                                                            }
                                                            bVar2 = bVarM139417a;
                                                            listM143217a2 = yf0.m143217a(bArr);
                                                            str14 = str15;
                                                        } else {
                                                            bVar2 = bVarM139417a;
                                                            str14 = str15;
                                                        }
                                                    }
                                                    listM143217a2 = list3;
                                                }
                                                i33 += iM134770h8;
                                                iM134770h4 = i411;
                                                iM134763d = i412;
                                                i31 = i31;
                                            }
                                            i33 += iM134770h8;
                                            iM134770h4 = i411;
                                            iM134763d = i412;
                                            i31 = i31;
                                        }
                                        int i512 = iM134763d;
                                        int i513 = iM134770h4;
                                        List<byte[]> list5 = listM143217a2;
                                        if (k80VarM140913b == null) {
                                            k80VarM138026a = k80VarM140913b;
                                        } else {
                                            k80VarM138026a = k80VarM140913b;
                                        }
                                        i5 = i410;
                                        i18 = i513;
                                        iM134763d = i512;
                                    }
                                    str11 = str10;
                                    i32 = -1;
                                    i33 = iM134763d6;
                                    str13 = null;
                                    listM143217a2 = null;
                                    str14 = str11;
                                    i34 = i30;
                                    k80VarM140913b = k80VarM138026a;
                                    bVar2 = null;
                                    int i413 = i5;
                                    iIntValue = i46;
                                    while (i33 - iM134763d < iM134770h4) {
                                        ca1Var2.m134766e(i33);
                                        iM134770h8 = ca1Var2.m134770h();
                                        if (iM134770h8 > 0) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (!z9) {
                                            throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                        }
                                        int i414 = iM134770h4;
                                        iM134770h9 = ca1Var2.m134770h();
                                        int i415 = iM134763d;
                                        if (iM134770h9 == 1835557187) {
                                            int i514 = iM134770h8 - 13;
                                            byte[] bArr8 = new byte[i514];
                                            ca1Var2.m134766e(i33 + 13);
                                            ca1Var2.m134758a(bArr8, 0, i514);
                                            listM143217a2 = yf0.m143217a(bArr8);
                                            i31 = i31;
                                        } else {
                                            if (iM134770h9 != 1702061171) {
                                                i31 = i31;
                                                list3 = listM143217a2;
                                                if (iM134770h9 == 1702061171) {
                                                    iM134763d4 = i33;
                                                } else {
                                                    iM134763d4 = ca1Var2.m134763d();
                                                    if (iM134763d4 >= i33) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (!z10) {
                                                        throw ga1.m136630a((String) null, (Exception) null);
                                                    }
                                                    while (true) {
                                                        if (iM134763d4 - i33 >= iM134770h8) {
                                                            i35 = -1;
                                                            iM134763d4 = -1;
                                                            break;
                                                        }
                                                        ca1Var2.m134766e(iM134763d4);
                                                        iM134770h10 = ca1Var2.m134770h();
                                                        if (iM134770h10 > 0) {
                                                            z11 = true;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        if (!z11) {
                                                            throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                        }
                                                        if (ca1Var2.m134770h() != 1702061171) {
                                                            iM134763d4 += iM134770h10;
                                                        }
                                                    }
                                                    if (iM134763d4 != i35) {
                                                        bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                        str15 = bVarM139417a.f156286a;
                                                        bArr = bVarM139417a.f156287b;
                                                        if (bArr != null) {
                                                            if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                C21512e.a aVarM135620a7 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                i34 = aVarM135620a7.f151769a;
                                                                int i515 = aVarM135620a7.f151770b;
                                                                str13 = aVarM135620a7.f151771c;
                                                                iIntValue = i515;
                                                            }
                                                            bVar2 = bVarM139417a;
                                                            listM143217a2 = yf0.m143217a(bArr);
                                                            str14 = str15;
                                                        } else {
                                                            bVar2 = bVarM139417a;
                                                            str14 = str15;
                                                        }
                                                    }
                                                    listM143217a2 = list3;
                                                }
                                                i35 = -1;
                                                if (iM134763d4 != i35) {
                                                    bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                    str15 = bVarM139417a.f156286a;
                                                    bArr = bVarM139417a.f156287b;
                                                    if (bArr != null) {
                                                        if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                            C21512e.a aVarM135620a8 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                            i34 = aVarM135620a8.f151769a;
                                                            int i516 = aVarM135620a8.f151770b;
                                                            str13 = aVarM135620a8.f151771c;
                                                            iIntValue = i516;
                                                        }
                                                        bVar2 = bVarM139417a;
                                                        listM143217a2 = yf0.m143217a(bArr);
                                                        str14 = str15;
                                                    } else {
                                                        bVar2 = bVarM139417a;
                                                        str14 = str15;
                                                    }
                                                }
                                                listM143217a2 = list3;
                                            } else {
                                                i31 = i31;
                                                list3 = listM143217a2;
                                                if (iM134770h9 == 1702061171) {
                                                    iM134763d4 = i33;
                                                } else {
                                                    iM134763d4 = ca1Var2.m134763d();
                                                    if (iM134763d4 >= i33) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (!z10) {
                                                        throw ga1.m136630a((String) null, (Exception) null);
                                                    }
                                                    while (true) {
                                                        if (iM134763d4 - i33 >= iM134770h8) {
                                                            i35 = -1;
                                                            iM134763d4 = -1;
                                                            break;
                                                        }
                                                        ca1Var2.m134766e(iM134763d4);
                                                        iM134770h10 = ca1Var2.m134770h();
                                                        if (iM134770h10 > 0) {
                                                            z11 = true;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        if (!z11) {
                                                            throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                                        }
                                                        if (ca1Var2.m134770h() != 1702061171) {
                                                            iM134763d4 += iM134770h10;
                                                        }
                                                    }
                                                    if (iM134763d4 != i35) {
                                                        bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                        str15 = bVarM139417a.f156286a;
                                                        bArr = bVarM139417a.f156287b;
                                                        if (bArr != null) {
                                                            if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                                C21512e.a aVarM135620a9 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                                i34 = aVarM135620a9.f151769a;
                                                                int i517 = aVarM135620a9.f151770b;
                                                                str13 = aVarM135620a9.f151771c;
                                                                iIntValue = i517;
                                                            }
                                                            bVar2 = bVarM139417a;
                                                            listM143217a2 = yf0.m143217a(bArr);
                                                            str14 = str15;
                                                        } else {
                                                            bVar2 = bVarM139417a;
                                                            str14 = str15;
                                                        }
                                                    }
                                                    listM143217a2 = list3;
                                                }
                                                i35 = -1;
                                                if (iM134763d4 != i35) {
                                                    bVarM139417a = m139417a(iM134763d4, ca1Var2);
                                                    str15 = bVarM139417a.f156286a;
                                                    bArr = bVarM139417a.f156287b;
                                                    if (bArr != null) {
                                                        if (MimeTypes.AUDIO_AAC.equals(str15)) {
                                                            C21512e.a aVarM135620a10 = C21512e.m135620a(new ba1(bArr.length, bArr), false);
                                                            i34 = aVarM135620a10.f151769a;
                                                            int i518 = aVarM135620a10.f151770b;
                                                            str13 = aVarM135620a10.f151771c;
                                                            iIntValue = i518;
                                                        }
                                                        bVar2 = bVarM139417a;
                                                        listM143217a2 = yf0.m143217a(bArr);
                                                        str14 = str15;
                                                    } else {
                                                        bVar2 = bVarM139417a;
                                                        str14 = str15;
                                                    }
                                                }
                                                listM143217a2 = list3;
                                            }
                                            i33 += iM134770h8;
                                            iM134770h4 = i414;
                                            iM134763d = i415;
                                            i31 = i31;
                                        }
                                        i33 += iM134770h8;
                                        iM134770h4 = i414;
                                        iM134763d = i415;
                                        i31 = i31;
                                    }
                                    int i519 = iM134763d;
                                    int i5110 = iM134770h4;
                                    List<byte[]> list6 = listM143217a2;
                                    if (k80VarM140913b == null) {
                                        k80VarM138026a = k80VarM140913b;
                                    } else {
                                        k80VarM138026a = k80VarM140913b;
                                    }
                                    i5 = i413;
                                    i18 = i5110;
                                    iM134763d = i519;
                                } else if (iM134770h5 == 1414810956 || iM134770h5 == 1954034535 || iM134770h5 == 2004251764 || iM134770h5 == 1937010800 || iM134770h5 == 1664495672) {
                                    ca1Var2.m134766e(iM134763d + 16);
                                    long j7 = Long.MAX_VALUE;
                                    if (iM134770h5 == 1414810956) {
                                        str16 = MimeTypes.APPLICATION_TTML;
                                    } else {
                                        if (iM134770h5 == 1954034535) {
                                            int i60 = iM134770h4 - 16;
                                            byte[] bArr9 = new byte[i60];
                                            ca1Var2.m134758a(bArr9, 0, i60);
                                            yf0VarM143217a = yf0.m143217a(bArr9);
                                            str16 = MimeTypes.APPLICATION_TX3G;
                                        } else {
                                            if (iM134770h5 == 2004251764) {
                                                str16 = MimeTypes.APPLICATION_MP4VTT;
                                            } else if (iM134770h5 == 1937010800) {
                                                str16 = MimeTypes.APPLICATION_TTML;
                                                j7 = 0;
                                                yf0VarM143217a = null;
                                            } else {
                                                if (iM134770h5 != 1664495672) {
                                                    throw new IllegalStateException();
                                                }
                                                str16 = MimeTypes.APPLICATION_MP4CEA608;
                                                yf0VarM143217a = null;
                                                i10 = 1;
                                            }
                                            k80VarM138026a = new k80.C21912a().m138039g(iM134770h13).m138037e(str16).m138035d(str).m138019a(j7).m138024a(yf0VarM143217a).m138026a();
                                        }
                                        k80VarM138026a = new k80.C21912a().m138039g(iM134770h13).m138037e(str16).m138035d(str).m138019a(j7).m138024a(yf0VarM143217a).m138026a();
                                    }
                                    yf0VarM143217a = null;
                                    k80VarM138026a = new k80.C21912a().m138039g(iM134770h13).m138037e(str16).m138035d(str).m138019a(j7).m138024a(yf0VarM143217a).m138026a();
                                } else if (iM134770h5 == 1835365492) {
                                    ca1Var2.m134766e(iM134763d + 16);
                                    if (iM134770h5 == 1835365492) {
                                        ca1Var2.m134779q();
                                        String strM134779q = ca1Var2.m134779q();
                                        if (strM134779q != null) {
                                            k80VarM138026a = new k80.C21912a().m138039g(iM134770h13).m138037e(strM134779q).m138026a();
                                            i3 = i3;
                                            str = str;
                                            i18 = iM134770h4;
                                        }
                                    }
                                    i3 = i3;
                                } else {
                                    if (iM134770h5 == 1667329389) {
                                        k80VarM138026a = new k80.C21912a().m138039g(iM134770h13).m138037e(MimeTypes.APPLICATION_CAMERA_MOTION).m138026a();
                                        i3 = i3;
                                        str = str;
                                        i18 = iM134770h4;
                                    }
                                    i3 = i3;
                                }
                                str = str;
                                i18 = iM134770h4;
                            }
                            ca1Var2.m134766e(iM134763d + i18);
                            i9++;
                            drmInitData = drmInitData;
                            pairCreate = pairCreate;
                            aVar3 = aVar3;
                            iM134770h2 = i15;
                            jM134784v2 = j6;
                            i3 = i3;
                            str = str;
                            i40 = i16;
                            arrayList3 = arrayList4;
                            py1VarArr = py1VarArr;
                        }
                        j5 = jM134784v2;
                        i12 = i3;
                        pair = pairCreate;
                        arrayList = arrayList3;
                        i13 = i40;
                        aVar2 = aVar3;
                        py1VarArr2 = py1VarArr;
                        oy1Var = null;
                        if (z2) {
                            aVar3 = aVar2;
                        } else {
                            aVar3 = aVar2;
                            aVarM139119b = aVar3.m139119b(1701082227);
                            if (aVarM139119b == null) {
                                bVarM139120c = aVarM139119b.m139120c(1701606260);
                                if (bVarM139120c == null) {
                                    pairCreate2 = null;
                                } else {
                                    ca1Var3 = bVarM139120c.f155897b;
                                    ca1Var3.m134766e(8);
                                    iM134770h3 = (ca1Var3.m134770h() >> 24) & 255;
                                    iM134786x = ca1Var3.m134786x();
                                    jArr3 = new long[iM134786x];
                                    jArr4 = new long[iM134786x];
                                    i14 = 0;
                                    while (i14 < iM134786x) {
                                        if (iM134770h3 == 1) {
                                            jM134784v3 = ca1Var3.m134787y();
                                        } else {
                                            jM134784v3 = ca1Var3.m134784v();
                                        }
                                        jArr3[i14] = jM134784v3;
                                        if (iM134770h3 == 1) {
                                            jM134770h = ca1Var3.m134778p();
                                        } else {
                                            jM134770h = ca1Var3.m134770h();
                                        }
                                        jArr4[i14] = jM134770h;
                                        if (ca1Var3.m134780r() == 1) {
                                            throw new IllegalArgumentException("Unsupported media rate.");
                                        }
                                        ca1Var3.m134768f(2);
                                        i14++;
                                        iM134770h3 = iM134770h3;
                                    }
                                    pairCreate2 = Pair.create(jArr3, jArr4);
                                }
                                if (pairCreate2 != null) {
                                    jArr = (long[]) pairCreate2.first;
                                    jArr2 = (long[]) pairCreate2.second;
                                }
                            }
                            if (k80VarM138026a == null) {
                                oy1Var2 = new oy1(iM134770h13, i12, ((Long) pair.first).longValue(), j5, jM141287a, k80VarM138026a, i10, py1VarArr2, i11, jArr, jArr2);
                            }
                            oy1Var3 = (oy1) ea0Var.apply(oy1Var2);
                            if (oy1Var3 == null) {
                                arrayList2 = arrayList;
                            } else {
                                AbstractC22127nf.a aVarM139119b5 = aVar3.m139119b(1835297121);
                                aVarM139119b5.getClass();
                                AbstractC22127nf.a aVarM139119b6 = aVarM139119b5.m139119b(1835626086);
                                aVarM139119b6.getClass();
                                AbstractC22127nf.a aVarM139119b7 = aVarM139119b6.m139119b(1937007212);
                                aVarM139119b7.getClass();
                                uy1 uy1VarM139418a = m139418a(oy1Var3, aVarM139119b7, ha0Var);
                                arrayList2 = arrayList;
                                arrayList2.add(uy1VarM139418a);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        if (k80VarM138026a == null) {
                            oy1Var2 = new oy1(iM134770h13, i12, ((Long) pair.first).longValue(), j5, jM141287a, k80VarM138026a, i10, py1VarArr2, i11, jArr, jArr2);
                        }
                        oy1Var3 = (oy1) ea0Var.apply(oy1Var2);
                        if (oy1Var3 == null) {
                            arrayList2 = arrayList;
                        } else {
                            AbstractC22127nf.a aVarM139119b8 = aVar3.m139119b(1835297121);
                            aVarM139119b8.getClass();
                            AbstractC22127nf.a aVarM139119b9 = aVarM139119b8.m139119b(1835626086);
                            aVarM139119b9.getClass();
                            AbstractC22127nf.a aVarM139119b10 = aVarM139119b9.m139119b(1937007212);
                            aVarM139119b10.getClass();
                            uy1 uy1VarM139418a2 = m139418a(oy1Var3, aVarM139119b10, ha0Var);
                            arrayList2 = arrayList;
                            arrayList2.add(uy1VarM139418a2);
                        }
                    } else {
                        i4 = -65536;
                    }
                    if (iM134770h14 == 0 && iM134770h15 == i4) {
                        if (iM134770h16 == 65536 && iM134770h17 == 0) {
                            i5 = 270;
                        } else {
                            i4 = -65536;
                            if (iM134770h14 != i4) {
                                i5 = 0;
                            } else {
                                i5 = 0;
                            }
                        }
                    } else if (iM134770h14 != i4 && iM134770h15 == 0 && iM134770h16 == 0 && iM134770h17 == i4) {
                        i5 = 180;
                    } else {
                        i5 = 0;
                    }
                    if (j3 == C16907C.TIME_UNSET) {
                        j4 = jM134784v;
                    } else {
                        j4 = j3;
                    }
                    ca1Var = bVarM139120c2.f155897b;
                    ca1Var.m134766e(8);
                    if (((ca1Var.m134770h() >> 24) & 255) == 0) {
                        i6 = 8;
                    } else {
                        i6 = 16;
                    }
                    ca1Var.m134768f(i6);
                    jM134784v2 = ca1Var.m134784v();
                    if (j4 == C16907C.TIME_UNSET) {
                        jM141287a = -9223372036854775807L;
                    } else {
                        jM141287a = u12.m141287a(j4, 1000000L, jM134784v2);
                    }
                    AbstractC22127nf.a aVarM139119b11 = aVarM139119b2.m139119b(1835626086);
                    aVarM139119b11.getClass();
                    AbstractC22127nf.a aVarM139119b12 = aVarM139119b11.m139119b(1937007212);
                    aVarM139119b12.getClass();
                    AbstractC22127nf.b bVarM139120c7 = aVarM139119b2.m139120c(1835296868);
                    bVarM139120c7.getClass();
                    ca1 ca1Var8 = bVarM139120c7.f155897b;
                    ca1Var8.m134766e(8);
                    iM134770h = (ca1Var8.m134770h() >> 24) & 255;
                    if (iM134770h == 0) {
                        i7 = 8;
                    } else {
                        i7 = 16;
                    }
                    ca1Var8.m134768f(i7);
                    long jM134784v7 = ca1Var8.m134784v();
                    if (iM134770h == 0) {
                        i8 = 4;
                    } else {
                        i8 = 8;
                    }
                    ca1Var8.m134768f(i8);
                    int iM134788z8 = ca1Var8.m134788z();
                    pairCreate = Pair.create(Long.valueOf(jM134784v7), "" + ((char) (((iM134788z8 >> 10) & 31) + 96)) + ((char) (((iM134788z8 >> 5) & 31) + 96)) + ((char) ((iM134788z8 & 31) + 96)));
                    AbstractC22127nf.b bVarM139120c8 = aVarM139119b12.m139120c(1937011556);
                    bVarM139120c8.getClass();
                    ca1Var2 = bVarM139120c8.f155897b;
                    str = (String) pairCreate.second;
                    ca1Var2.m134766e(12);
                    iM134770h2 = ca1Var2.m134770h();
                    py1VarArr = new py1[iM134770h2];
                    i9 = 0;
                    k80VarM138026a = null;
                    i10 = 0;
                    i11 = 0;
                    while (i9 < iM134770h2) {
                        iM134763d = ca1Var2.m134763d();
                        i15 = iM134770h2;
                        iM134770h4 = ca1Var2.m134770h();
                        i16 = i40;
                        if (iM134770h4 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                        }
                        ArrayList arrayList5 = arrayList3;
                        iM134770h5 = ca1Var2.m134770h();
                        long j8 = jM134784v2;
                        if (iM134770h5 != 1635148593) {
                            i17 = 16;
                            ca1Var2.m134766e(iM134763d + 16);
                            ca1Var2.m134768f(i17);
                            iM134788z = ca1Var2.m134788z();
                            iM134788z2 = ca1Var2.m134788z();
                            ca1Var2.m134768f(50);
                            iM134763d2 = ca1Var2.m134763d();
                            if (iM134770h5 == 1701733238) {
                                i18 = iM134770h4;
                                iM134763d = iM134763d;
                                pairM139416a = m139416a(iM134763d, i18, ca1Var2);
                                if (pairM139416a != null) {
                                    iM134770h5 = ((Integer) pairM139416a.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataM116089a = null;
                                    } else {
                                        drmInitDataM116089a = drmInitData.m116089a(((py1) pairM139416a.second).f157015b);
                                    }
                                    py1VarArr[i9] = (py1) pairM139416a.second;
                                } else {
                                    drmInitDataM116089a = drmInitData;
                                }
                                ca1Var2.m134766e(iM134763d2);
                            } else {
                                i18 = iM134770h4;
                                iM134763d = iM134763d;
                                drmInitDataM116089a = drmInitData;
                            }
                            if (iM134770h5 == 1831958048) {
                                str2 = MimeTypes.VIDEO_MPEG;
                            } else if (iM134770h5 == 1211250227) {
                                str2 = MimeTypes.VIDEO_H263;
                            } else {
                                str2 = null;
                            }
                            i19 = iM134763d2;
                            str = str;
                            drmInitData2 = drmInitDataM116089a;
                            str3 = str2;
                            i20 = i11;
                            i21 = -1;
                            fM134786x = 1.0f;
                            bArrCopyOfRange = null;
                            list = null;
                            str4 = null;
                            byteBufferOrder = null;
                            bVar = null;
                            i22 = -1;
                            i23 = -1;
                            i24 = -1;
                            z5 = false;
                            while (true) {
                                if (i19 - iM134763d >= i18) {
                                    i21 = i21;
                                    listM143217a = list;
                                    break;
                                }
                                ca1Var2.m134766e(i19);
                                iM134763d3 = ca1Var2.m134763d();
                                listM143217a = list;
                                iM134770h6 = ca1Var2.m134770h();
                                if (iM134770h6 == 0) {
                                    i21 = i21;
                                    if (ca1Var2.m134763d() - iM134763d == i18) {
                                        break;
                                        break;
                                    }
                                } else {
                                    i21 = i21;
                                }
                                if (iM134770h6 > 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                }
                                iM134770h7 = ca1Var2.m134770h();
                                int i416 = iM134763d;
                                if (iM134770h7 == 1635148611) {
                                    if (str3 == null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        throw ga1.m136630a((String) null, (Exception) null);
                                    }
                                    ca1Var2.m134766e(iM134763d3 + 8);
                                    c22244pgM139790a = C22244pg.m139790a(ca1Var2);
                                    list2 = c22244pgM139790a.f156708a;
                                    i29 = c22244pgM139790a.f156709b;
                                    if (!z5) {
                                        fM134786x = c22244pgM139790a.f156712e;
                                    }
                                    str8 = c22244pgM139790a.f156713f;
                                    str9 = "video/avc";
                                } else {
                                    if (iM134770h7 == 1752589123) {
                                        if (str3 == null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (!z7) {
                                            throw ga1.m136630a((String) null, (Exception) null);
                                        }
                                        ca1Var2.m134766e(iM134763d3 + 8);
                                        qb0VarM140018a = qb0.m140018a(ca1Var2);
                                        list2 = qb0VarM140018a.f157233a;
                                        i29 = qb0VarM140018a.f157234b;
                                        if (!z5) {
                                            fM134786x = qb0VarM140018a.f157235c;
                                        }
                                        str8 = qb0VarM140018a.f157236d;
                                        str9 = "video/hevc";
                                    } else if (iM134770h7 != 1685480259) {
                                        iM134788z = iM134788z;
                                        iM134788z2 = iM134788z2;
                                        f3 = fM134786x;
                                        i18 = i18;
                                        bArrCopyOfRange = bArrCopyOfRange;
                                        iM134770h5 = iM134770h5;
                                        str6 = str4;
                                        t00VarM140916a = t00.m140916a(ca1Var2);
                                        if (t00VarM140916a != null) {
                                            str6 = t00VarM140916a.f158548a;
                                            str3 = "video/dolby-vision";
                                        }
                                        i21 = i21;
                                        fM134786x = f3;
                                    } else {
                                        iM134788z = iM134788z;
                                        iM134788z2 = iM134788z2;
                                        f3 = fM134786x;
                                        i18 = i18;
                                        bArrCopyOfRange = bArrCopyOfRange;
                                        iM134770h5 = iM134770h5;
                                        str6 = str4;
                                        t00VarM140916a = t00.m140916a(ca1Var2);
                                        if (t00VarM140916a != null) {
                                            str6 = t00VarM140916a.f158548a;
                                            str3 = "video/dolby-vision";
                                        }
                                        i21 = i21;
                                        fM134786x = f3;
                                    }
                                    i19 += iM134770h6;
                                    list = listM143217a;
                                    iM134763d = i416;
                                    iM134770h5 = iM134770h5;
                                    i18 = i18;
                                    bArrCopyOfRange = bArrCopyOfRange;
                                    iM134788z2 = iM134788z2;
                                    iM134788z = iM134788z;
                                    str4 = str6;
                                }
                                iM134788z = iM134788z;
                                iM134788z2 = iM134788z2;
                                str6 = str8;
                                listM143217a = list2;
                                i20 = i29;
                                str3 = str9;
                                i19 += iM134770h6;
                                list = listM143217a;
                                iM134763d = i416;
                                iM134770h5 = iM134770h5;
                                i18 = i18;
                                bArrCopyOfRange = bArrCopyOfRange;
                                iM134788z2 = iM134788z2;
                                iM134788z = iM134788z;
                                str4 = str6;
                            }
                            str5 = str4;
                            if (str3 == null) {
                                i5 = i5;
                                i11 = i20;
                            } else {
                                i5 = i5;
                                c21912aM138020a = new k80.C21912a().m138039g(iM134770h13).m138037e(str3).m138023a(str5).m138047o(iM134788z).m138038f(iM134788z2).m138029b(fM134786x).m138043k(i5).m138025a(bArrCopyOfRange).m138046n(i21).m138024a(listM143217a).m138020a(drmInitData2);
                                i25 = i24;
                                if (i25 == -1) {
                                    i27 = i23;
                                    i26 = i22;
                                    if (i27 == -1) {
                                    }
                                    if (bVar != null) {
                                        c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                    }
                                    k80VarM138026a = c21912aM138020a.m138026a();
                                    i11 = i20;
                                } else {
                                    i26 = i22;
                                    i27 = i23;
                                }
                                if (byteBufferOrder != null) {
                                    bArrArray = byteBufferOrder.array();
                                } else {
                                    bArrArray = null;
                                }
                                c21912aM138020a.m138022a(new C21744ho(i25, i27, i26, bArrArray));
                                if (bVar != null) {
                                    c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                }
                                k80VarM138026a = c21912aM138020a.m138026a();
                                i11 = i20;
                            }
                        } else {
                            i17 = 16;
                            ca1Var2.m134766e(iM134763d + 16);
                            ca1Var2.m134768f(i17);
                            iM134788z = ca1Var2.m134788z();
                            iM134788z2 = ca1Var2.m134788z();
                            ca1Var2.m134768f(50);
                            iM134763d2 = ca1Var2.m134763d();
                            if (iM134770h5 == 1701733238) {
                                i18 = iM134770h4;
                                iM134763d = iM134763d;
                                pairM139416a = m139416a(iM134763d, i18, ca1Var2);
                                if (pairM139416a != null) {
                                    iM134770h5 = ((Integer) pairM139416a.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataM116089a = null;
                                    } else {
                                        drmInitDataM116089a = drmInitData.m116089a(((py1) pairM139416a.second).f157015b);
                                    }
                                    py1VarArr[i9] = (py1) pairM139416a.second;
                                } else {
                                    drmInitDataM116089a = drmInitData;
                                }
                                ca1Var2.m134766e(iM134763d2);
                            } else {
                                i18 = iM134770h4;
                                iM134763d = iM134763d;
                                drmInitDataM116089a = drmInitData;
                            }
                            if (iM134770h5 == 1831958048) {
                                str2 = MimeTypes.VIDEO_MPEG;
                            } else if (iM134770h5 == 1211250227) {
                                str2 = MimeTypes.VIDEO_H263;
                            } else {
                                str2 = null;
                            }
                            i19 = iM134763d2;
                            str = str;
                            drmInitData2 = drmInitDataM116089a;
                            str3 = str2;
                            i20 = i11;
                            i21 = -1;
                            fM134786x = 1.0f;
                            bArrCopyOfRange = null;
                            list = null;
                            str4 = null;
                            byteBufferOrder = null;
                            bVar = null;
                            i22 = -1;
                            i23 = -1;
                            i24 = -1;
                            z5 = false;
                            while (true) {
                                if (i19 - iM134763d >= i18) {
                                    i21 = i21;
                                    listM143217a = list;
                                    break;
                                }
                                ca1Var2.m134766e(i19);
                                iM134763d3 = ca1Var2.m134763d();
                                listM143217a = list;
                                iM134770h6 = ca1Var2.m134770h();
                                if (iM134770h6 == 0) {
                                    i21 = i21;
                                    if (ca1Var2.m134763d() - iM134763d == i18) {
                                        break;
                                        break;
                                    }
                                } else {
                                    i21 = i21;
                                }
                                if (iM134770h6 > 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    throw ga1.m136630a("childAtomSize must be positive", (Exception) null);
                                }
                                iM134770h7 = ca1Var2.m134770h();
                                int i417 = iM134763d;
                                if (iM134770h7 == 1635148611) {
                                    if (str3 == null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        throw ga1.m136630a((String) null, (Exception) null);
                                    }
                                    ca1Var2.m134766e(iM134763d3 + 8);
                                    c22244pgM139790a = C22244pg.m139790a(ca1Var2);
                                    list2 = c22244pgM139790a.f156708a;
                                    i29 = c22244pgM139790a.f156709b;
                                    if (!z5) {
                                        fM134786x = c22244pgM139790a.f156712e;
                                    }
                                    str8 = c22244pgM139790a.f156713f;
                                    str9 = "video/avc";
                                } else {
                                    if (iM134770h7 == 1752589123) {
                                        if (str3 == null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (!z7) {
                                            throw ga1.m136630a((String) null, (Exception) null);
                                        }
                                        ca1Var2.m134766e(iM134763d3 + 8);
                                        qb0VarM140018a = qb0.m140018a(ca1Var2);
                                        list2 = qb0VarM140018a.f157233a;
                                        i29 = qb0VarM140018a.f157234b;
                                        if (!z5) {
                                            fM134786x = qb0VarM140018a.f157235c;
                                        }
                                        str8 = qb0VarM140018a.f157236d;
                                        str9 = "video/hevc";
                                    } else if (iM134770h7 != 1685480259) {
                                        iM134788z = iM134788z;
                                        iM134788z2 = iM134788z2;
                                        f3 = fM134786x;
                                        i18 = i18;
                                        bArrCopyOfRange = bArrCopyOfRange;
                                        iM134770h5 = iM134770h5;
                                        str6 = str4;
                                        t00VarM140916a = t00.m140916a(ca1Var2);
                                        if (t00VarM140916a != null) {
                                            str6 = t00VarM140916a.f158548a;
                                            str3 = "video/dolby-vision";
                                        }
                                        i21 = i21;
                                        fM134786x = f3;
                                    } else {
                                        iM134788z = iM134788z;
                                        iM134788z2 = iM134788z2;
                                        f3 = fM134786x;
                                        i18 = i18;
                                        bArrCopyOfRange = bArrCopyOfRange;
                                        iM134770h5 = iM134770h5;
                                        str6 = str4;
                                        t00VarM140916a = t00.m140916a(ca1Var2);
                                        if (t00VarM140916a != null) {
                                            str6 = t00VarM140916a.f158548a;
                                            str3 = "video/dolby-vision";
                                        }
                                        i21 = i21;
                                        fM134786x = f3;
                                    }
                                    i19 += iM134770h6;
                                    list = listM143217a;
                                    iM134763d = i417;
                                    iM134770h5 = iM134770h5;
                                    i18 = i18;
                                    bArrCopyOfRange = bArrCopyOfRange;
                                    iM134788z2 = iM134788z2;
                                    iM134788z = iM134788z;
                                    str4 = str6;
                                }
                                iM134788z = iM134788z;
                                iM134788z2 = iM134788z2;
                                str6 = str8;
                                listM143217a = list2;
                                i20 = i29;
                                str3 = str9;
                                i19 += iM134770h6;
                                list = listM143217a;
                                iM134763d = i417;
                                iM134770h5 = iM134770h5;
                                i18 = i18;
                                bArrCopyOfRange = bArrCopyOfRange;
                                iM134788z2 = iM134788z2;
                                iM134788z = iM134788z;
                                str4 = str6;
                            }
                            str5 = str4;
                            if (str3 == null) {
                                i5 = i5;
                                i11 = i20;
                            } else {
                                i5 = i5;
                                c21912aM138020a = new k80.C21912a().m138039g(iM134770h13).m138037e(str3).m138023a(str5).m138047o(iM134788z).m138038f(iM134788z2).m138029b(fM134786x).m138043k(i5).m138025a(bArrCopyOfRange).m138046n(i21).m138024a(listM143217a).m138020a(drmInitData2);
                                i25 = i24;
                                if (i25 == -1) {
                                    i27 = i23;
                                    i26 = i22;
                                    if (i27 == -1) {
                                    }
                                    if (bVar != null) {
                                        c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                    }
                                    k80VarM138026a = c21912aM138020a.m138026a();
                                    i11 = i20;
                                } else {
                                    i26 = i22;
                                    i27 = i23;
                                }
                                if (byteBufferOrder != null) {
                                    bArrArray = byteBufferOrder.array();
                                } else {
                                    bArrArray = null;
                                }
                                c21912aM138020a.m138022a(new C21744ho(i25, i27, i26, bArrArray));
                                if (bVar != null) {
                                    c21912aM138020a.m138030b(sl0.m140783b(bVar.f156288c)).m138042j(sl0.m140783b(bVar.f156289d));
                                }
                                k80VarM138026a = c21912aM138020a.m138026a();
                                i11 = i20;
                            }
                        }
                        ca1Var2.m134766e(iM134763d + i18);
                        i9++;
                        drmInitData = drmInitData;
                        pairCreate = pairCreate;
                        aVar3 = aVar3;
                        iM134770h2 = i15;
                        jM134784v2 = j8;
                        i3 = i3;
                        str = str;
                        i40 = i16;
                        arrayList3 = arrayList5;
                        py1VarArr = py1VarArr;
                    }
                    j5 = jM134784v2;
                    i12 = i3;
                    pair = pairCreate;
                    arrayList = arrayList3;
                    i13 = i40;
                    aVar2 = aVar3;
                    py1VarArr2 = py1VarArr;
                    oy1Var = null;
                    if (z2) {
                        aVar3 = aVar2;
                        aVarM139119b = aVar3.m139119b(1701082227);
                        if (aVarM139119b == null) {
                            bVarM139120c = aVarM139119b.m139120c(1701606260);
                            if (bVarM139120c == null) {
                                pairCreate2 = null;
                            } else {
                                ca1Var3 = bVarM139120c.f155897b;
                                ca1Var3.m134766e(8);
                                iM134770h3 = (ca1Var3.m134770h() >> 24) & 255;
                                iM134786x = ca1Var3.m134786x();
                                jArr3 = new long[iM134786x];
                                jArr4 = new long[iM134786x];
                                i14 = 0;
                                while (i14 < iM134786x) {
                                    if (iM134770h3 == 1) {
                                        jM134784v3 = ca1Var3.m134787y();
                                    } else {
                                        jM134784v3 = ca1Var3.m134784v();
                                    }
                                    jArr3[i14] = jM134784v3;
                                    if (iM134770h3 == 1) {
                                        jM134770h = ca1Var3.m134778p();
                                    } else {
                                        jM134770h = ca1Var3.m134770h();
                                    }
                                    jArr4[i14] = jM134770h;
                                    if (ca1Var3.m134780r() == 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    ca1Var3.m134768f(2);
                                    i14++;
                                    iM134770h3 = iM134770h3;
                                }
                                pairCreate2 = Pair.create(jArr3, jArr4);
                            }
                            if (pairCreate2 != null) {
                                jArr = (long[]) pairCreate2.first;
                                jArr2 = (long[]) pairCreate2.second;
                            }
                        }
                        if (k80VarM138026a == null) {
                            oy1Var2 = new oy1(iM134770h13, i12, ((Long) pair.first).longValue(), j5, jM141287a, k80VarM138026a, i10, py1VarArr2, i11, jArr, jArr2);
                        }
                        oy1Var3 = (oy1) ea0Var.apply(oy1Var2);
                        if (oy1Var3 == null) {
                            arrayList2 = arrayList;
                        } else {
                            AbstractC22127nf.a aVarM139119b13 = aVar3.m139119b(1835297121);
                            aVarM139119b13.getClass();
                            AbstractC22127nf.a aVarM139119b14 = aVarM139119b13.m139119b(1835626086);
                            aVarM139119b14.getClass();
                            AbstractC22127nf.a aVarM139119b15 = aVarM139119b14.m139119b(1937007212);
                            aVarM139119b15.getClass();
                            uy1 uy1VarM139418a3 = m139418a(oy1Var3, aVarM139119b15, ha0Var);
                            arrayList2 = arrayList;
                            arrayList2.add(uy1VarM139418a3);
                        }
                    } else {
                        aVar3 = aVar2;
                    }
                    jArr = null;
                    jArr2 = null;
                    if (k80VarM138026a == null) {
                        oy1Var2 = new oy1(iM134770h13, i12, ((Long) pair.first).longValue(), j5, jM141287a, k80VarM138026a, i10, py1VarArr2, i11, jArr, jArr2);
                    }
                    oy1Var3 = (oy1) ea0Var.apply(oy1Var2);
                    if (oy1Var3 == null) {
                        arrayList2 = arrayList;
                    } else {
                        AbstractC22127nf.a aVarM139119b16 = aVar3.m139119b(1835297121);
                        aVarM139119b16.getClass();
                        AbstractC22127nf.a aVarM139119b17 = aVarM139119b16.m139119b(1835626086);
                        aVarM139119b17.getClass();
                        AbstractC22127nf.a aVarM139119b18 = aVarM139119b17.m139119b(1937007212);
                        aVarM139119b18.getClass();
                        uy1 uy1VarM139418a4 = m139418a(oy1Var3, aVarM139119b18, ha0Var);
                        arrayList2 = arrayList;
                        arrayList2.add(uy1VarM139418a4);
                    }
                }
                oy1Var2 = oy1Var;
                oy1Var3 = (oy1) ea0Var.apply(oy1Var2);
                if (oy1Var3 == null) {
                    arrayList2 = arrayList;
                } else {
                    AbstractC22127nf.a aVarM139119b19 = aVar3.m139119b(1835297121);
                    aVarM139119b19.getClass();
                    AbstractC22127nf.a aVarM139119b110 = aVarM139119b19.m139119b(1835626086);
                    aVarM139119b110.getClass();
                    AbstractC22127nf.a aVarM139119b111 = aVarM139119b110.m139119b(1937007212);
                    aVarM139119b111.getClass();
                    uy1 uy1VarM139418a5 = m139418a(oy1Var3, aVarM139119b111, ha0Var);
                    arrayList2 = arrayList;
                    arrayList2.add(uy1VarM139418a5);
                }
            }
            i40 = i13 + 1;
            arrayList3 = arrayList2;
            i36 = 1835297121;
            i37 = 1;
            i38 = 16;
            i39 = 8;
        }
        return arrayList3;
    }
}
