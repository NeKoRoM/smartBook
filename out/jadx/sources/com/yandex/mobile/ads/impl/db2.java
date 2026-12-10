package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes11.dex */
final class db2 extends vv1 {

    /* JADX INFO: renamed from: n */
    @Nullable
    private C21461a f151399n;

    /* JADX INFO: renamed from: o */
    private int f151400o;

    /* JADX INFO: renamed from: p */
    private boolean f151401p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private eb2.C21535c f151402q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private eb2.C21533a f151403r;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db2$a */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C21461a {

        /* JADX INFO: renamed from: a */
        public final eb2.C21535c f151404a;

        /* JADX INFO: renamed from: b */
        public final eb2.C21533a f151405b;

        /* JADX INFO: renamed from: c */
        public final byte[] f151406c;

        /* JADX INFO: renamed from: d */
        public final eb2.C21534b[] f151407d;

        /* JADX INFO: renamed from: e */
        public final int f151408e;

        public C21461a(eb2.C21535c c21535c, eb2.C21533a c21533a, byte[] bArr, eb2.C21534b[] c21534bArr, int i3) {
            this.f151404a = c21535c;
            this.f151405b = c21533a;
            this.f151406c = bArr;
            this.f151407d = c21534bArr;
            this.f151408e = i3;
        }
    }

    db2() {
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final long mo135341a(ca1 ca1Var) {
        if ((ca1Var.m134762c()[0] & 1) == 1) {
            return -1L;
        }
        byte b3 = ca1Var.m134762c()[0];
        C21461a c21461a = this.f151399n;
        if (c21461a == null) {
            throw new IllegalStateException();
        }
        int i3 = !c21461a.f151407d[(b3 >> 1) & (255 >>> (8 - c21461a.f151408e))].f151884a ? c21461a.f151404a.f151889e : c21461a.f151404a.f151890f;
        long j3 = this.f151401p ? (this.f151400o + i3) / 4 : 0;
        if (ca1Var.m134759b() < ca1Var.m134765e() + 4) {
            ca1Var.m134757a(Arrays.copyOf(ca1Var.m134762c(), ca1Var.m134765e() + 4));
        } else {
            ca1Var.m134764d(ca1Var.m134765e() + 4);
        }
        byte[] bArrM134762c = ca1Var.m134762c();
        bArrM134762c[ca1Var.m134765e() - 4] = (byte) (j3 & 255);
        bArrM134762c[ca1Var.m134765e() - 3] = (byte) ((j3 >>> 8) & 255);
        bArrM134762c[ca1Var.m134765e() - 2] = (byte) ((j3 >>> 16) & 255);
        bArrM134762c[ca1Var.m134765e() - 1] = (byte) ((j3 >>> 24) & 255);
        this.f151401p = true;
        this.f151400o = i3;
        return j3;
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final void mo135342a(boolean z2) {
        super.mo135342a(z2);
        if (z2) {
            this.f151399n = null;
            this.f151402q = null;
            this.f151403r = null;
        }
        this.f151400o = 0;
        this.f151401p = false;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x03a8  */
    @Override // com.yandex.mobile.ads.impl.vv1
    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    protected final boolean mo135343a(ca1 ca1Var, long j3, vv1.C22657a c22657a) throws IOException {
        C21461a c21461a;
        int i3;
        cb2 cb2Var;
        cb2 cb2Var2;
        if (this.f151399n != null) {
            c22657a.f160323a.getClass();
            return false;
        }
        eb2.C21535c c21535c = this.f151402q;
        if (c21535c != null) {
            eb2.C21533a c21533a = this.f151403r;
            if (c21533a == null) {
                this.f151403r = eb2.m135750a(ca1Var, true, true);
            } else {
                byte[] bArr = new byte[ca1Var.m134765e()];
                System.arraycopy(ca1Var.m134762c(), 0, bArr, 0, ca1Var.m134765e());
                int i4 = c21535c.f151885a;
                int i5 = 5;
                eb2.m135752a(5, ca1Var, false);
                int iM134782t = ca1Var.m134782t() + 1;
                cb2 cb2Var3 = new cb2(ca1Var.m134762c());
                cb2Var3.m134863b(ca1Var.m134763d() * 8);
                int i6 = 0;
                while (true) {
                    int i7 = 16;
                    if (i6 >= iM134782t) {
                        eb2.C21533a c21533a2 = c21533a;
                        byte[] bArr2 = bArr;
                        cb2 cb2Var4 = cb2Var3;
                        int i8 = 6;
                        int iM134862a = cb2Var4.m134862a(6) + 1;
                        for (int i9 = 0; i9 < iM134862a; i9++) {
                            if (cb2Var4.m134862a(16) != 0) {
                                throw ga1.m136630a("placeholder of time domain transforms not zeroed out", (Exception) null);
                            }
                        }
                        int i10 = 1;
                        int iM134862a2 = cb2Var4.m134862a(6) + 1;
                        int i11 = 0;
                        while (true) {
                            int i12 = 3;
                            if (i11 >= iM134862a2) {
                                int i13 = 1;
                                int iM134862a3 = cb2Var4.m134862a(i8) + 1;
                                int i14 = 0;
                                while (i14 < iM134862a3) {
                                    if (cb2Var4.m134862a(16) > 2) {
                                        throw ga1.m136630a("residueType greater than 2 is not decodable", (Exception) null);
                                    }
                                    cb2Var4.m134863b(24);
                                    cb2Var4.m134863b(24);
                                    cb2Var4.m134863b(24);
                                    int iM134862a4 = cb2Var4.m134862a(i8) + i13;
                                    int i15 = 8;
                                    cb2Var4.m134863b(8);
                                    int[] iArr = new int[iM134862a4];
                                    for (int i16 = 0; i16 < iM134862a4; i16++) {
                                        iArr[i16] = ((cb2Var4.m134864b() ? cb2Var4.m134862a(5) : 0) * 8) + cb2Var4.m134862a(3);
                                    }
                                    int i17 = 0;
                                    while (i17 < iM134862a4) {
                                        int i18 = 0;
                                        while (i18 < i15) {
                                            if ((iArr[i17] & (1 << i18)) != 0) {
                                                cb2Var4.m134863b(i15);
                                            }
                                            i18++;
                                            i15 = 8;
                                        }
                                        i17++;
                                        i15 = 8;
                                    }
                                    i14++;
                                    i8 = 6;
                                    i13 = 1;
                                }
                                int iM134862a5 = cb2Var4.m134862a(i8) + 1;
                                for (int i19 = 0; i19 < iM134862a5; i19++) {
                                    int iM134862a6 = cb2Var4.m134862a(16);
                                    if (iM134862a6 != 0) {
                                        oo0.m139503b("VorbisUtil", "mapping type other than 0 not supported: " + iM134862a6);
                                    } else {
                                        int iM134862a7 = cb2Var4.m134864b() ? cb2Var4.m134862a(4) + 1 : 1;
                                        if (cb2Var4.m134864b()) {
                                            int iM134862a8 = cb2Var4.m134862a(8) + 1;
                                            for (int i20 = 0; i20 < iM134862a8; i20++) {
                                                int i21 = i4 - 1;
                                                int i22 = 0;
                                                for (int i23 = i21; i23 > 0; i23 >>>= 1) {
                                                    i22++;
                                                }
                                                cb2Var4.m134863b(i22);
                                                int i24 = 0;
                                                while (i21 > 0) {
                                                    i24++;
                                                    i21 >>>= 1;
                                                }
                                                cb2Var4.m134863b(i24);
                                            }
                                        }
                                        if (cb2Var4.m134862a(2) != 0) {
                                            throw ga1.m136630a("to reserved bits must be zero after mapping coupling steps", (Exception) null);
                                        }
                                        if (iM134862a7 > 1) {
                                            for (int i25 = 0; i25 < i4; i25++) {
                                                cb2Var4.m134863b(4);
                                            }
                                        }
                                        for (int i26 = 0; i26 < iM134862a7; i26++) {
                                            cb2Var4.m134863b(8);
                                            cb2Var4.m134863b(8);
                                            cb2Var4.m134863b(8);
                                        }
                                    }
                                }
                                int iM134862a9 = cb2Var4.m134862a(6);
                                int i27 = iM134862a9 + 1;
                                eb2.C21534b[] c21534bArr = new eb2.C21534b[i27];
                                for (int i28 = 0; i28 < i27; i28++) {
                                    boolean zM134864b = cb2Var4.m134864b();
                                    cb2Var4.m134862a(16);
                                    cb2Var4.m134862a(16);
                                    cb2Var4.m134862a(8);
                                    c21534bArr[i28] = new eb2.C21534b(zM134864b);
                                }
                                if (!cb2Var4.m134864b()) {
                                    throw ga1.m136630a("framing bit after modes not set as expected", (Exception) null);
                                }
                                int i29 = 0;
                                while (iM134862a9 > 0) {
                                    i29++;
                                    iM134862a9 >>>= 1;
                                }
                                c21461a = new C21461a(c21535c, c21533a2, bArr2, c21534bArr, i29);
                                break;
                            }
                            int iM134862a10 = cb2Var4.m134862a(i7);
                            if (iM134862a10 == 0) {
                                int i30 = 8;
                                cb2Var4.m134863b(8);
                                cb2Var4.m134863b(16);
                                cb2Var4.m134863b(16);
                                cb2Var4.m134863b(6);
                                cb2Var4.m134863b(8);
                                int iM134862a11 = cb2Var4.m134862a(4) + 1;
                                int i31 = 0;
                                while (i31 < iM134862a11) {
                                    cb2Var4.m134863b(i30);
                                    i31++;
                                    i30 = 8;
                                }
                            } else {
                                if (iM134862a10 != i10) {
                                    throw ga1.m136630a("floor type greater than 1 not decodable: " + iM134862a10, (Exception) null);
                                }
                                int iM134862a12 = cb2Var4.m134862a(5);
                                int[] iArr2 = new int[iM134862a12];
                                int i32 = -1;
                                for (int i33 = 0; i33 < iM134862a12; i33++) {
                                    int iM134862a13 = cb2Var4.m134862a(4);
                                    iArr2[i33] = iM134862a13;
                                    if (iM134862a13 > i32) {
                                        i32 = iM134862a13;
                                    }
                                }
                                int i34 = i32 + 1;
                                int[] iArr3 = new int[i34];
                                int i35 = 0;
                                while (i35 < i34) {
                                    iArr3[i35] = cb2Var4.m134862a(i12) + 1;
                                    int iM134862a14 = cb2Var4.m134862a(2);
                                    int i36 = 8;
                                    if (iM134862a14 > 0) {
                                        cb2Var4.m134863b(8);
                                    }
                                    int i37 = 0;
                                    for (int i38 = 1; i37 < (i38 << iM134862a14); i38 = 1) {
                                        cb2Var4.m134863b(i36);
                                        i37++;
                                        i36 = 8;
                                    }
                                    i35++;
                                    i12 = 3;
                                }
                                cb2Var4.m134863b(2);
                                int iM134862a15 = cb2Var4.m134862a(4);
                                int i39 = 0;
                                int i40 = 0;
                                for (int i41 = 0; i41 < iM134862a12; i41++) {
                                    i39 += iArr3[iArr2[i41]];
                                    while (i40 < i39) {
                                        cb2Var4.m134863b(iM134862a15);
                                        i40++;
                                    }
                                }
                            }
                            i11++;
                            i8 = 6;
                            i10 = 1;
                            i7 = 16;
                        }
                    } else {
                        if (cb2Var3.m134862a(24) != 5653314) {
                            throw ga1.m136630a("expected code book to start with [0x56, 0x43, 0x42] at " + cb2Var3.m134861a(), (Exception) null);
                        }
                        int iM134862a16 = cb2Var3.m134862a(16);
                        int iM134862a17 = cb2Var3.m134862a(24);
                        long[] jArr = new long[iM134862a17];
                        long jFloor = 0;
                        if (cb2Var3.m134864b()) {
                            i3 = iM134782t;
                            cb2Var = cb2Var3;
                            int iM134862a18 = cb2Var.m134862a(5) + 1;
                            int i42 = 0;
                            while (i42 < iM134862a17) {
                                int i43 = 0;
                                for (int i44 = iM134862a17 - i42; i44 > 0; i44 >>>= 1) {
                                    i43++;
                                }
                                int iM134862a19 = cb2Var.m134862a(i43);
                                int i45 = 0;
                                while (i45 < iM134862a19 && i42 < iM134862a17) {
                                    jArr[i42] = iM134862a18;
                                    i42++;
                                    i45++;
                                    c21533a = c21533a;
                                    bArr = bArr;
                                }
                                iM134862a18++;
                                c21533a = c21533a;
                                bArr = bArr;
                            }
                        } else {
                            boolean zM134864b2 = cb2Var3.m134864b();
                            int i46 = 0;
                            while (i46 < iM134862a17) {
                                if (zM134864b2) {
                                    if (cb2Var3.m134864b()) {
                                        jArr[i46] = cb2Var3.m134862a(i5) + 1;
                                    } else {
                                        jArr[i46] = 0;
                                    }
                                    cb2Var2 = cb2Var3;
                                } else {
                                    cb2Var2 = cb2Var3;
                                    jArr[i46] = cb2Var2.m134862a(i5) + 1;
                                }
                                i46++;
                                cb2Var3 = cb2Var2;
                                iM134782t = iM134782t;
                                i5 = 5;
                            }
                            i3 = iM134782t;
                            cb2Var = cb2Var3;
                        }
                        eb2.C21533a c21533a3 = c21533a;
                        byte[] bArr3 = bArr;
                        int iM134862a20 = cb2Var.m134862a(4);
                        if (iM134862a20 > 2) {
                            throw ga1.m136630a("lookup type greater than 2 not decodable: " + iM134862a20, (Exception) null);
                        }
                        if (iM134862a20 == 1 || iM134862a20 == 2) {
                            cb2Var.m134863b(32);
                            cb2Var.m134863b(32);
                            int iM134862a21 = cb2Var.m134862a(4) + 1;
                            cb2Var.m134863b(1);
                            if (iM134862a20 != 1) {
                                jFloor = ((long) iM134862a17) * ((long) iM134862a16);
                            } else if (iM134862a16 != 0) {
                                jFloor = (long) Math.floor(Math.pow(iM134862a17, 1.0d / ((double) iM134862a16)));
                            }
                            cb2Var.m134863b((int) (((long) iM134862a21) * jFloor));
                        }
                        i6++;
                        cb2Var3 = cb2Var;
                        c21533a = c21533a3;
                        iM134782t = i3;
                        bArr = bArr3;
                        i5 = 5;
                    }
                }
            }
            this.f151399n = c21461a;
            if (c21461a == null) {
                return true;
            }
            eb2.C21535c c21535c2 = c21461a.f151404a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(c21535c2.f151891g);
            arrayList.add(c21461a.f151406c);
            c22657a.f160323a = new k80.C21912a().m138037e(MimeTypes.AUDIO_VORBIS).m138030b(c21535c2.f151888d).m138042j(c21535c2.f151887c).m138032c(c21535c2.f151885a).m138044l(c21535c2.f151886b).m138024a(arrayList).m138021a(eb2.m135749a(yf0.m143222b(c21461a.f151405b.f151883a))).m138026a();
            return true;
        }
        this.f151402q = eb2.m135751a(ca1Var);
        c21461a = null;
        this.f151399n = c21461a;
        if (c21461a == null) {
            return true;
        }
        eb2.C21535c c21535c3 = c21461a.f151404a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(c21535c3.f151891g);
        arrayList2.add(c21461a.f151406c);
        c22657a.f160323a = new k80.C21912a().m138037e(MimeTypes.AUDIO_VORBIS).m138030b(c21535c3.f151888d).m138042j(c21535c3.f151887c).m138032c(c21535c3.f151885a).m138044l(c21535c3.f151886b).m138024a(arrayList2).m138021a(eb2.m135749a(yf0.m143222b(c21461a.f151405b.f151883a))).m138026a();
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: c */
    protected final void mo135344c(long j3) {
        super.mo135344c(j3);
        this.f151401p = j3 != 0;
        eb2.C21535c c21535c = this.f151402q;
        this.f151400o = c21535c != null ? c21535c.f151889e : 0;
    }
}
