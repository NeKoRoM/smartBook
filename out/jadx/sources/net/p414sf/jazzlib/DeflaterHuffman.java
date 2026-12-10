package net.p414sf.jazzlib;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes12.dex */
class DeflaterHuffman {

    /* JADX INFO: renamed from: i */
    private static final int[] f183827i = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* JADX INFO: renamed from: j */
    private static short[] f183828j = new short[286];

    /* JADX INFO: renamed from: k */
    private static byte[] f183829k = new byte[286];

    /* JADX INFO: renamed from: l */
    private static short[] f183830l;

    /* JADX INFO: renamed from: m */
    private static byte[] f183831m;

    /* JADX INFO: renamed from: a */
    DeflaterPending f183832a;

    /* JADX INFO: renamed from: b */
    private final Tree f183833b;

    /* JADX INFO: renamed from: c */
    private final Tree f183834c;

    /* JADX INFO: renamed from: d */
    private final Tree f183835d;

    /* JADX INFO: renamed from: e */
    private final short[] f183836e;

    /* JADX INFO: renamed from: f */
    private final byte[] f183837f;

    /* JADX INFO: renamed from: g */
    private int f183838g;

    /* JADX INFO: renamed from: h */
    private int f183839h;

    /* JADX INFO: loaded from: classes9.dex */
    class Tree {

        /* JADX INFO: renamed from: a */
        short[] f183840a;

        /* JADX INFO: renamed from: b */
        short[] f183841b;

        /* JADX INFO: renamed from: c */
        byte[] f183842c;

        /* JADX INFO: renamed from: d */
        int[] f183843d;

        /* JADX INFO: renamed from: e */
        int f183844e;

        /* JADX INFO: renamed from: f */
        int f183845f;

        /* JADX INFO: renamed from: g */
        int f183846g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ DeflaterHuffman f183847h;

        /* JADX INFO: renamed from: b */
        private void m161631b(int[] iArr) {
            int[] iArr2;
            int i3;
            this.f183842c = new byte[this.f183840a.length];
            int length = iArr.length / 2;
            int i4 = (length + 1) / 2;
            int i5 = 0;
            for (int i6 = 0; i6 < this.f183846g; i6++) {
                this.f183843d[i6] = 0;
            }
            int[] iArr3 = new int[length];
            int i7 = length - 1;
            iArr3[i7] = 0;
            while (i7 >= 0) {
                int i8 = i7 * 2;
                int i9 = iArr[i8 + 1];
                if (i9 != -1) {
                    int i10 = iArr3[i7] + 1;
                    int i11 = this.f183846g;
                    if (i10 > i11) {
                        i5++;
                        i10 = i11;
                    }
                    int i12 = iArr[i8];
                    iArr3[i9] = i10;
                    iArr3[i12] = i10;
                } else {
                    int i13 = iArr3[i7];
                    int[] iArr4 = this.f183843d;
                    int i14 = i13 - 1;
                    iArr4[i14] = iArr4[i14] + 1;
                    this.f183842c[iArr[i8]] = (byte) iArr3[i7];
                }
                i7--;
            }
            if (i5 == 0) {
                return;
            }
            int i15 = this.f183846g - 1;
            while (true) {
                i15--;
                if (this.f183843d[i15] != 0) {
                    do {
                        iArr2 = this.f183843d;
                        iArr2[i15] = iArr2[i15] - 1;
                        i15++;
                        iArr2[i15] = iArr2[i15] + 1;
                        i3 = this.f183846g;
                        i5 -= 1 << ((i3 - 1) - i15);
                        if (i5 <= 0) {
                            break;
                        }
                    } while (i15 < i3 - 1);
                    if (i5 <= 0) {
                        break;
                    }
                }
            }
            int i16 = i3 - 1;
            iArr2[i16] = iArr2[i16] + i5;
            int i17 = i3 - 2;
            iArr2[i17] = iArr2[i17] - i5;
            int i18 = i4 * 2;
            while (i3 != 0) {
                int i19 = this.f183843d[i3 - 1];
                while (i19 > 0) {
                    int i20 = i18 + 1;
                    int i21 = iArr[i18] * 2;
                    if (iArr[i21 + 1] == -1) {
                        this.f183842c[iArr[i21]] = (byte) i3;
                        i19--;
                    }
                    i18 = i20;
                }
                i3--;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m161632a() {
            int[] iArr = new int[this.f183846g];
            this.f183841b = new short[this.f183840a.length];
            int i3 = 0;
            for (int i4 = 0; i4 < this.f183846g; i4++) {
                iArr[i4] = i3;
                i3 += this.f183843d[i4] << (15 - i4);
            }
            for (int i5 = 0; i5 < this.f183845f; i5++) {
                byte b3 = this.f183842c[i5];
                if (b3 > 0) {
                    int i6 = b3 - 1;
                    this.f183841b[i5] = DeflaterHuffman.m161620a(iArr[i6]);
                    iArr[i6] = iArr[i6] + (1 << (16 - b3));
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m161633c() {
            int i3;
            int i4;
            int i5;
            int length = this.f183840a.length;
            int[] iArr = new int[length];
            char c3 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                short s2 = this.f183840a[i8];
                if (s2 != 0) {
                    int i9 = i6 + 1;
                    while (i6 > 0) {
                        short[] sArr = this.f183840a;
                        int i10 = (i6 - 1) / 2;
                        int i11 = iArr[i10];
                        if (sArr[i11] <= s2) {
                            break;
                        }
                        iArr[i6] = i11;
                        i6 = i10;
                    }
                    iArr[i6] = i8;
                    i6 = i9;
                    i7 = i8;
                }
            }
            while (i6 < 2) {
                if (i7 < 2) {
                    i5 = i7 + 1;
                    i4 = i5;
                } else {
                    i4 = i7;
                    i5 = 0;
                }
                iArr[i6] = i5;
                i7 = i4;
                i6++;
            }
            this.f183845f = Math.max(i7 + 1, this.f183844e);
            int i12 = (i6 * 4) - 2;
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[(i6 * 2) - 1];
            int i13 = 0;
            while (true) {
                i3 = -1;
                if (i13 >= i6) {
                    break;
                }
                int i14 = iArr[i13];
                int i15 = i13 * 2;
                iArr2[i15] = i14;
                iArr2[i15 + 1] = -1;
                iArr3[i13] = this.f183840a[i14] << 8;
                iArr[i13] = i13;
                i13++;
            }
            int i16 = i6;
            while (true) {
                int i17 = iArr[c3];
                i6 += i3;
                int i18 = iArr[i6];
                int i19 = 1;
                int i20 = 0;
                while (i19 < i6) {
                    int i21 = i19 + 1;
                    if (i21 < i6 && iArr3[iArr[i19]] > iArr3[iArr[i21]]) {
                        i19 = i21;
                    }
                    iArr[i20] = iArr[i19];
                    i20 = i19;
                    i19 = (i19 * 2) + 1;
                }
                int i22 = iArr3[i18];
                while (i20 > 0) {
                    int i23 = (i20 - 1) / 2;
                    int i24 = iArr[i23];
                    if (iArr3[i24] <= i22) {
                        break;
                    }
                    iArr[i20] = i24;
                    i20 = i23;
                }
                iArr[i20] = i18;
                int i25 = iArr[0];
                int i26 = i16 + 1;
                int i27 = i16 * 2;
                iArr2[i27] = i17;
                iArr2[i27 + 1] = i25;
                int iMin = ((iArr3[i17] + iArr3[i25]) - Math.min(iArr3[i17] & 255, iArr3[i25] & 255)) + 1;
                iArr3[i16] = iMin;
                int i28 = 0;
                int i29 = 1;
                while (i29 < i6) {
                    int i30 = i29 + 1;
                    if (i30 < i6 && iArr3[iArr[i29]] > iArr3[iArr[i30]]) {
                        i29 = i30;
                    }
                    iArr[i28] = iArr[i29];
                    int i31 = i29;
                    i29 = (i29 * 2) + 1;
                    i28 = i31;
                }
                while (i28 > 0) {
                    int i32 = (i28 - 1) / 2;
                    int i33 = iArr[i32];
                    if (iArr3[i33] <= iMin) {
                        break;
                    }
                    iArr[i28] = i33;
                    i28 = i32;
                }
                iArr[i28] = i16;
                if (i6 <= 1) {
                    break;
                }
                i16 = i26;
                c3 = 0;
                i3 = -1;
            }
            if (iArr[0] != (i12 / 2) - 1) {
                throw new RuntimeException("Weird!");
            }
            m161631b(iArr2);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:15:0x0026
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        /* JADX INFO: renamed from: d */
        void m161634d(net.sf.jazzlib.DeflaterHuffman.Tree r8) {
            /*
                r7 = this;
                r0 = -1
                r1 = 0
                r2 = 0
            L3:
                int r3 = r7.f183845f
                if (r2 >= r3) goto L68
                byte[] r3 = r7.f183842c
                r3 = r3[r2]
                r4 = 1
                if (r3 != 0) goto L12
                r0 = 138(0x8a, float:1.93E-43)
            L10:
                r5 = 1
                goto L22
            L12:
                r5 = 6
                if (r0 == r3) goto L20
                short[] r0 = r8.f183840a
                short r6 = r0[r3]
                int r6 = r6 + r4
                short r6 = (short) r6
                r0[r3] = r6
                r0 = 6
                r5 = 0
                goto L22
            L20:
                r0 = 6
                goto L10
            L22:
                int r2 = r2 + 1
            L24:
                int r6 = r7.f183845f
                if (r2 >= r6) goto L34
                byte[] r6 = r7.f183842c
                r6 = r6[r2]
                if (r3 != r6) goto L34
                int r2 = r2 + 1
                int r5 = r5 + 1
                if (r5 < r0) goto L24
            L34:
                r0 = 3
                if (r5 >= r0) goto L40
                short[] r0 = r8.f183840a
                short r4 = r0[r3]
                int r4 = r4 + r5
                short r4 = (short) r4
                r0[r3] = r4
                goto L66
            L40:
                if (r3 == 0) goto L4d
                short[] r0 = r8.f183840a
                r5 = 16
                short r6 = r0[r5]
                int r6 = r6 + r4
                short r4 = (short) r6
                r0[r5] = r4
                goto L66
            L4d:
                r0 = 10
                if (r5 > r0) goto L5c
                short[] r0 = r8.f183840a
                r5 = 17
                short r6 = r0[r5]
                int r6 = r6 + r4
                short r4 = (short) r6
                r0[r5] = r4
                goto L66
            L5c:
                short[] r0 = r8.f183840a
                r5 = 18
                short r6 = r0[r5]
                int r6 = r6 + r4
                short r4 = (short) r6
                r0[r5] = r4
            L66:
                r0 = r3
                goto L3
            L68:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: net.sf.jazzlib.DeflaterHuffman.Tree.m161634d(net.sf.jazzlib.DeflaterHuffman$Tree):void");
        }

        /* JADX INFO: renamed from: e */
        int m161635e() {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                short[] sArr = this.f183840a;
                if (i3 >= sArr.length) {
                    return i4;
                }
                i4 += sArr[i3] * this.f183842c[i3];
                i3++;
            }
        }

        /* JADX INFO: renamed from: f */
        void m161636f() {
            int i3 = 0;
            while (true) {
                short[] sArr = this.f183840a;
                if (i3 >= sArr.length) {
                    this.f183841b = null;
                    this.f183842c = null;
                    return;
                } else {
                    sArr[i3] = 0;
                    i3++;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        void m161637g(short[] sArr, byte[] bArr) {
            this.f183841b = sArr;
            this.f183842c = bArr;
        }

        /* JADX INFO: renamed from: h */
        final void m161638h(int i3) {
            this.f183847h.f183832a.m161676e(this.f183841b[i3] & 65535, this.f183842c[i3]);
        }

        /* JADX INFO: renamed from: i */
        void m161639i(Tree tree) {
            int i3;
            byte b3 = -1;
            int i4 = 0;
            while (i4 < this.f183845f) {
                byte b4 = this.f183842c[i4];
                int i5 = 1;
                if (b4 == 0) {
                    i3 = TsExtractor.TS_STREAM_TYPE_DTS;
                } else if (b3 != b4) {
                    tree.m161638h(b4);
                    i3 = 6;
                    i5 = 0;
                } else {
                    i3 = 6;
                }
                i4++;
                while (i4 < this.f183845f && b4 == this.f183842c[i4]) {
                    i4++;
                    i5++;
                    if (i5 >= i3) {
                        break;
                    }
                }
                if (i5 < 3) {
                    while (true) {
                        int i6 = i5 - 1;
                        if (i5 > 0) {
                            tree.m161638h(b4);
                            i5 = i6;
                        }
                    }
                } else if (b4 != 0) {
                    tree.m161638h(16);
                    this.f183847h.f183832a.m161676e(i5 - 3, 2);
                } else if (i5 <= 10) {
                    tree.m161638h(17);
                    this.f183847h.f183832a.m161676e(i5 - 3, 3);
                } else {
                    tree.m161638h(18);
                    this.f183847h.f183832a.m161676e(i5 - 11, 7);
                }
                b3 = b4;
            }
        }
    }

    static {
        int i3 = 0;
        while (i3 < 144) {
            f183828j[i3] = m161620a((i3 + 48) << 8);
            f183829k[i3] = 8;
            i3++;
        }
        while (i3 < 256) {
            f183828j[i3] = m161620a((i3 + 256) << 7);
            f183829k[i3] = 9;
            i3++;
        }
        while (i3 < 280) {
            f183828j[i3] = m161620a((i3 - 256) << 9);
            f183829k[i3] = 7;
            i3++;
        }
        while (i3 < 286) {
            f183828j[i3] = m161620a((i3 - 88) << 8);
            f183829k[i3] = 8;
            i3++;
        }
        f183830l = new short[30];
        f183831m = new byte[30];
        for (int i4 = 0; i4 < 30; i4++) {
            f183830l[i4] = m161620a(i4 << 11);
            f183831m[i4] = 5;
        }
    }

    /* JADX INFO: renamed from: a */
    static short m161620a(int i3) {
        return (short) ("\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(i3 >> 12) | ("\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt(i3 & 15) << '\f') | ("\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt((i3 >> 4) & 15) << '\b') | ("\u0000\b\u0004\f\u0002\n\u0006\u000e\u0001\t\u0005\r\u0003\u000b\u0007\u000f".charAt((i3 >> 8) & 15) << 4));
    }

    /* JADX INFO: renamed from: c */
    private final int m161621c(int i3) {
        int i4 = 0;
        while (i3 >= 4) {
            i4 += 2;
            i3 >>= 1;
        }
        return i4 + i3;
    }

    /* JADX INFO: renamed from: g */
    private final int m161622g(int i3) {
        if (i3 == 255) {
            return 285;
        }
        int i4 = 257;
        while (i3 >= 8) {
            i4 += 4;
            i3 >>= 1;
        }
        return i4 + i3;
    }

    /* JADX INFO: renamed from: b */
    public void m161623b() {
        for (int i3 = 0; i3 < this.f183838g; i3++) {
            int i4 = this.f183837f[i3] & 255;
            short s2 = this.f183836e[i3];
            int i5 = s2 - 1;
            if (s2 != 0) {
                int iM161622g = m161622g(i4);
                this.f183833b.m161638h(iM161622g);
                int i6 = (iM161622g - 261) / 4;
                if (i6 > 0 && i6 <= 5) {
                    this.f183832a.m161676e(i4 & ((1 << i6) - 1), i6);
                }
                int iM161621c = m161621c(i5);
                this.f183834c.m161638h(iM161621c);
                int i7 = (iM161621c / 2) - 1;
                if (i7 > 0) {
                    this.f183832a.m161676e(i5 & ((1 << i7) - 1), i7);
                }
            } else {
                this.f183833b.m161638h(i4);
            }
        }
        this.f183833b.m161638h(256);
    }

    /* JADX INFO: renamed from: d */
    public void m161624d(byte[] bArr, int i3, int i4, boolean z2) {
        Tree tree = this.f183833b;
        short[] sArr = tree.f183840a;
        sArr[256] = (short) (sArr[256] + 1);
        tree.m161633c();
        this.f183834c.m161633c();
        this.f183833b.m161634d(this.f183835d);
        this.f183834c.m161634d(this.f183835d);
        this.f183835d.m161633c();
        int i5 = 4;
        for (int i6 = 18; i6 > i5; i6--) {
            if (this.f183835d.f183842c[f183827i[i6]] > 0) {
                i5 = i6 + 1;
            }
        }
        int iM161635e = (i5 * 3) + 14 + this.f183835d.m161635e() + this.f183833b.m161635e() + this.f183834c.m161635e();
        int i7 = this.f183839h;
        int i8 = iM161635e + i7;
        for (int i9 = 0; i9 < 286; i9++) {
            i7 += this.f183833b.f183840a[i9] * f183829k[i9];
        }
        for (int i10 = 0; i10 < 30; i10++) {
            i7 += this.f183834c.f183840a[i10] * f183831m[i10];
        }
        if (i8 >= i7) {
            i8 = i7;
        }
        if (i3 >= 0 && i4 + 4 < (i8 >> 3)) {
            m161625e(bArr, i3, i4, z2);
            return;
        }
        if (i8 != i7) {
            this.f183832a.m161676e((z2 ? 1 : 0) + 4, 3);
            m161628i(i5);
            m161623b();
            m161627h();
            return;
        }
        this.f183832a.m161676e((z2 ? 1 : 0) + 2, 3);
        this.f183833b.m161637g(f183828j, f183829k);
        this.f183834c.m161637g(f183830l, f183831m);
        m161623b();
        m161627h();
    }

    /* JADX INFO: renamed from: e */
    public void m161625e(byte[] bArr, int i3, int i4, boolean z2) {
        this.f183832a.m161676e(z2 ? 1 : 0, 3);
        this.f183832a.m161672a();
        this.f183832a.m161678g(i4);
        this.f183832a.m161678g(~i4);
        this.f183832a.m161677f(bArr, i3, i4);
        m161627h();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m161626f() {
        return this.f183838g == 16384;
    }

    /* JADX INFO: renamed from: h */
    public final void m161627h() {
        this.f183838g = 0;
        this.f183839h = 0;
        this.f183833b.m161636f();
        this.f183834c.m161636f();
        this.f183835d.m161636f();
    }

    /* JADX INFO: renamed from: i */
    public void m161628i(int i3) {
        this.f183835d.m161632a();
        this.f183833b.m161632a();
        this.f183834c.m161632a();
        this.f183832a.m161676e(this.f183833b.f183845f - 257, 5);
        this.f183832a.m161676e(this.f183834c.f183845f - 1, 5);
        this.f183832a.m161676e(i3 - 4, 4);
        for (int i4 = 0; i4 < i3; i4++) {
            this.f183832a.m161676e(this.f183835d.f183842c[f183827i[i4]], 3);
        }
        this.f183833b.m161639i(this.f183835d);
        this.f183834c.m161639i(this.f183835d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m161629j(int i3, int i4) {
        short[] sArr = this.f183836e;
        int i5 = this.f183838g;
        sArr[i5] = (short) i3;
        byte[] bArr = this.f183837f;
        this.f183838g = i5 + 1;
        int i6 = i4 - 3;
        bArr[i5] = (byte) i6;
        int iM161622g = m161622g(i6);
        short[] sArr2 = this.f183833b.f183840a;
        sArr2[iM161622g] = (short) (sArr2[iM161622g] + 1);
        if (iM161622g >= 265 && iM161622g < 285) {
            this.f183839h += (iM161622g - 261) / 4;
        }
        int iM161621c = m161621c(i3 - 1);
        short[] sArr3 = this.f183834c.f183840a;
        sArr3[iM161621c] = (short) (sArr3[iM161621c] + 1);
        if (iM161621c >= 4) {
            this.f183839h += (iM161621c / 2) - 1;
        }
        return this.f183838g == 16384;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m161630k(int i3) {
        short[] sArr = this.f183836e;
        int i4 = this.f183838g;
        sArr[i4] = 0;
        byte[] bArr = this.f183837f;
        int i5 = i4 + 1;
        this.f183838g = i5;
        bArr[i4] = (byte) i3;
        short[] sArr2 = this.f183833b.f183840a;
        sArr2[i3] = (short) (sArr2[i3] + 1);
        return i5 == 16384;
    }
}
