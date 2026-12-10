package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.id3.Id3Frame;
import com.monetization.ads.exo.metadata.mp4.MdtaMetadataEntry;
import com.monetization.ads.exo.metadata.mp4.MotionPhotoMetadata;
import com.monetization.ads.exo.metadata.mp4.SmtaMetadataEntry;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class ax0 implements g40, lq1 {

    /* JADX INFO: renamed from: a */
    private final int f150116a;

    /* JADX INFO: renamed from: b */
    private final ca1 f150117b;

    /* JADX INFO: renamed from: c */
    private final ca1 f150118c;

    /* JADX INFO: renamed from: d */
    private final ca1 f150119d;

    /* JADX INFO: renamed from: e */
    private final ca1 f150120e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque<AbstractC22127nf.a> f150121f;

    /* JADX INFO: renamed from: g */
    private final pq1 f150122g;

    /* JADX INFO: renamed from: h */
    private final ArrayList f150123h;

    /* JADX INFO: renamed from: i */
    private int f150124i;

    /* JADX INFO: renamed from: j */
    private int f150125j;

    /* JADX INFO: renamed from: k */
    private long f150126k;

    /* JADX INFO: renamed from: l */
    private int f150127l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private ca1 f150128m;

    /* JADX INFO: renamed from: n */
    private int f150129n;

    /* JADX INFO: renamed from: o */
    private int f150130o;

    /* JADX INFO: renamed from: p */
    private int f150131p;

    /* JADX INFO: renamed from: q */
    private int f150132q;

    /* JADX INFO: renamed from: r */
    private i40 f150133r;

    /* JADX INFO: renamed from: s */
    private C21299a[] f150134s;

    /* JADX INFO: renamed from: t */
    private long[][] f150135t;

    /* JADX INFO: renamed from: u */
    private int f150136u;

    /* JADX INFO: renamed from: v */
    private long f150137v;

    /* JADX INFO: renamed from: w */
    private int f150138w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private MotionPhotoMetadata f150139x;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ax0$a */
    private static final class C21299a {

        /* JADX INFO: renamed from: a */
        public final oy1 f150140a;

        /* JADX INFO: renamed from: b */
        public final uy1 f150141b;

        /* JADX INFO: renamed from: c */
        public final ty1 f150142c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final zz1 f150143d;

        /* JADX INFO: renamed from: e */
        public int f150144e;

        public C21299a(oy1 oy1Var, uy1 uy1Var, ty1 ty1Var) {
            this.f150140a = oy1Var;
            this.f150141b = uy1Var;
            this.f150142c = ty1Var;
            this.f150143d = MimeTypes.AUDIO_TRUEHD.equals(oy1Var.f156536f.f154455m) ? new zz1() : null;
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.yh2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return ax0.m134113d();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    public ax0() {
        this(0);
    }

    public ax0(int i3) {
        this.f150116a = 0;
        this.f150124i = 0;
        this.f150122g = new pq1();
        this.f150123h = new ArrayList();
        this.f150120e = new ca1(16);
        this.f150121f = new ArrayDeque<>();
        this.f150117b = new ca1(dz0.f151738a);
        this.f150118c = new ca1(4);
        this.f150119d = new ca1();
        this.f150129n = -1;
        this.f150133r = i40.f153457a;
        this.f150134s = new C21299a[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ oy1 m134110a(oy1 oy1Var) {
        return oy1Var;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0338 A[LOOP:8: B:152:0x0335->B:154:0x0338, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0346  */
    /* JADX WARN: Code duplicated, block: B:96:0x0220  */
    /* JADX INFO: renamed from: a */
    private void m134111a(AbstractC22127nf.a aVar) throws ga1 {
        Metadata metadata;
        Metadata metadata2;
        Metadata metadata3;
        long j3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        MdtaMetadataEntry mdtaMetadataEntry;
        int i9 = 4;
        ArrayList arrayList = new ArrayList();
        boolean z2 = this.f150138w == 1;
        ha0 ha0Var = new ha0();
        AbstractC22127nf.b bVarM139120c = aVar.m139120c(1969517665);
        int i10 = 1835365473;
        if (bVarM139120c != null) {
            int i11 = C22184of.f156276b;
            ca1 ca1Var = bVarM139120c.f155897b;
            ca1Var.m134766e(8);
            Metadata metadata4 = null;
            Metadata metadata5 = null;
            for (int i12 = 8; ca1Var.m134753a() >= i12; i12 = 8) {
                int iM134763d = ca1Var.m134763d();
                int iM134770h = ca1Var.m134770h();
                int iM134770h2 = ca1Var.m134770h();
                if (iM134770h2 == i10) {
                    ca1Var.m134766e(iM134763d);
                    int i13 = iM134763d + iM134770h;
                    ca1Var.m134768f(i12);
                    int iM134763d2 = ca1Var.m134763d();
                    ca1Var.m134768f(i9);
                    if (ca1Var.m134770h() != 1751411826) {
                        iM134763d2 += i9;
                    }
                    ca1Var.m134766e(iM134763d2);
                    while (true) {
                        if (ca1Var.m134763d() < i13) {
                            int iM134763d3 = ca1Var.m134763d();
                            int iM134770h3 = ca1Var.m134770h();
                            if (ca1Var.m134770h() == 1768715124) {
                                ca1Var.m134766e(iM134763d3);
                                int i14 = iM134763d3 + iM134770h3;
                                ca1Var.m134768f(i12);
                                ArrayList arrayList2 = new ArrayList();
                                while (ca1Var.m134763d() < i14) {
                                    Id3Frame id3FrameM139551b = ov0.m139551b(ca1Var);
                                    if (id3FrameM139551b != null) {
                                        arrayList2.add(id3FrameM139551b);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    metadata4 = new Metadata(arrayList2);
                                    break;
                                }
                            } else {
                                ca1Var.m134766e(iM134763d3 + iM134770h3);
                            }
                        }
                        metadata4 = null;
                        break;
                    }
                }
                if (iM134770h2 == 1936553057) {
                    ca1Var.m134766e(iM134763d);
                    int i15 = iM134763d + iM134770h;
                    ca1Var.m134768f(12);
                    while (true) {
                        if (ca1Var.m134763d() < i15) {
                            int iM134763d4 = ca1Var.m134763d();
                            int iM134770h4 = ca1Var.m134770h();
                            if (ca1Var.m134770h() != 1935766900) {
                                ca1Var.m134766e(iM134763d4 + iM134770h4);
                            } else if (iM134770h4 >= 14) {
                                ca1Var.m134768f(5);
                                int iM134782t = ca1Var.m134782t();
                                if (iM134782t == 12 || iM134782t == 13) {
                                    float f3 = iM134782t == 12 ? 240.0f : 120.0f;
                                    ca1Var.m134768f(1);
                                    metadata5 = new Metadata(new SmtaMetadataEntry(ca1Var.m134782t(), f3));
                                    break;
                                }
                            }
                        }
                        metadata5 = null;
                        break;
                    }
                }
                ca1Var.m134766e(iM134763d + iM134770h);
                i9 = 4;
                i10 = 1835365473;
            }
            Pair pairCreate = Pair.create(metadata4, metadata5);
            Metadata metadata6 = (Metadata) pairCreate.first;
            Metadata metadata7 = (Metadata) pairCreate.second;
            if (metadata6 != null) {
                ha0Var.m136933a(metadata6);
            }
            metadata = metadata7;
            metadata2 = metadata6;
        } else {
            metadata = null;
            metadata2 = null;
        }
        AbstractC22127nf.a aVarM139119b = aVar.m139119b(1835365473);
        if (aVarM139119b != null) {
            int i16 = C22184of.f156276b;
            AbstractC22127nf.b bVarM139120c2 = aVarM139119b.m139120c(1751411826);
            AbstractC22127nf.b bVarM139120c3 = aVarM139119b.m139120c(1801812339);
            AbstractC22127nf.b bVarM139120c4 = aVarM139119b.m139120c(1768715124);
            if (bVarM139120c2 == null || bVarM139120c3 == null || bVarM139120c4 == null) {
                metadata3 = null;
            } else {
                ca1 ca1Var2 = bVarM139120c2.f155897b;
                ca1Var2.m134766e(16);
                if (ca1Var2.m134770h() != 1835299937) {
                    metadata3 = null;
                } else {
                    ca1 ca1Var3 = bVarM139120c3.f155897b;
                    ca1Var3.m134766e(12);
                    int iM134770h5 = ca1Var3.m134770h();
                    String[] strArr = new String[iM134770h5];
                    for (int i17 = 0; i17 < iM134770h5; i17++) {
                        int iM134770h6 = ca1Var3.m134770h();
                        ca1Var3.m134768f(4);
                        strArr[i17] = ca1Var3.m134754a(iM134770h6 - 8, C21557em.f152019c);
                    }
                    ca1 ca1Var4 = bVarM139120c4.f155897b;
                    ca1Var4.m134766e(8);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i18 = 8; ca1Var4.m134753a() > i18; i18 = 8) {
                        int iM134763d5 = ca1Var4.m134763d();
                        int iM134770h7 = ca1Var4.m134770h();
                        int iM134770h8 = ca1Var4.m134770h() - 1;
                        if (iM134770h8 < 0 || iM134770h8 >= iM134770h5) {
                            i8 = iM134770h5;
                            strArr = strArr;
                            hn0.m137068a("Skipped metadata with unknown key index: ", iM134770h8, "AtomParsers");
                        } else {
                            String str = strArr[iM134770h8];
                            int i19 = iM134763d5 + iM134770h7;
                            while (true) {
                                int iM134763d6 = ca1Var4.m134763d();
                                if (iM134763d6 >= i19) {
                                    i8 = iM134770h5;
                                    mdtaMetadataEntry = null;
                                    break;
                                }
                                int iM134770h9 = ca1Var4.m134770h();
                                i8 = iM134770h5;
                                if (ca1Var4.m134770h() == 1684108385) {
                                    int iM134770h10 = ca1Var4.m134770h();
                                    int iM134770h11 = ca1Var4.m134770h();
                                    int i20 = iM134770h9 - 16;
                                    byte[] bArr = new byte[i20];
                                    ca1Var4.m134758a(bArr, 0, i20);
                                    mdtaMetadataEntry = new MdtaMetadataEntry(iM134770h11, iM134770h10, str, bArr);
                                    break;
                                }
                                ca1Var4.m134766e(iM134763d6 + iM134770h9);
                                iM134770h5 = i8;
                            }
                            if (mdtaMetadataEntry != null) {
                                arrayList3.add(mdtaMetadataEntry);
                            }
                        }
                        ca1Var4.m134766e(iM134763d5 + iM134770h7);
                        iM134770h5 = i8;
                        strArr = strArr;
                    }
                    if (arrayList3.isEmpty()) {
                        metadata3 = null;
                    } else {
                        metadata3 = new Metadata(arrayList3);
                    }
                }
            }
        } else {
            metadata3 = null;
        }
        ArrayList arrayListM139419a = C22184of.m139419a(aVar, ha0Var, C16907C.TIME_UNSET, null, (this.f150116a & 1) != 0, z2, new ea0() { // from class: com.yandex.mobile.ads.impl.xh2
            @Override // com.yandex.mobile.ads.impl.ea0
            public final Object apply(Object obj) {
                return ax0.m134110a((oy1) obj);
            }
        });
        int size = arrayListM139419a.size();
        long j4 = C16907C.TIME_UNSET;
        long j5 = -9223372036854775807L;
        int i21 = 0;
        int size2 = -1;
        while (true) {
            j3 = 0;
            if (i21 >= size) {
                break;
            }
            uy1 uy1Var = (uy1) arrayListM139419a.get(i21);
            if (uy1Var.f159637b == 0) {
                i5 = 1;
            } else {
                oy1 oy1Var = uy1Var.f159636a;
                long j6 = oy1Var.f156535e;
                if (j6 == j4) {
                    j6 = uy1Var.f159643h;
                }
                long jMax = Math.max(j5, j6);
                C21299a c21299a = new C21299a(oy1Var, uy1Var, this.f150133r.mo135627a(i21, oy1Var.f156532b));
                int i22 = MimeTypes.AUDIO_TRUEHD.equals(oy1Var.f156536f.f154455m) ? uy1Var.f159640e * 16 : uy1Var.f159640e + 30;
                k80.C21912a c21912aM137954a = oy1Var.f156536f.m137954a();
                c21912aM137954a.m138040h(i22);
                if (oy1Var.f156532b == 2 && j6 > 0 && (i7 = uy1Var.f159637b) > 1) {
                    c21912aM137954a.m138027a(i7 / (j6 / 1000000.0f));
                }
                if (oy1Var.f156532b == 1 && (i6 = ha0Var.f153124a) != -1 && ha0Var.f153125b != -1) {
                    c21912aM137954a.m138034d(i6).m138036e(ha0Var.f153125b);
                }
                int i23 = oy1Var.f156532b;
                Metadata[] metadataArr = {metadata, this.f150123h.isEmpty() ? null : new Metadata(this.f150123h)};
                Metadata metadata8 = new Metadata(new Metadata.Entry[0]);
                if (i23 != 1) {
                    if (i23 == 2 && metadata3 != null) {
                        int i24 = 0;
                        while (true) {
                            if (i24 < metadata3.m116246c()) {
                                Metadata.Entry entryM116243a = metadata3.m116243a(i24);
                                if (entryM116243a instanceof MdtaMetadataEntry) {
                                    MdtaMetadataEntry mdtaMetadataEntry2 = (MdtaMetadataEntry) entryM116243a;
                                    if ("com.android.capture.fps".equals(mdtaMetadataEntry2.f127560b)) {
                                        i3 = 1;
                                        metadata8 = new Metadata(mdtaMetadataEntry2);
                                        break;
                                    }
                                }
                                i24++;
                            }
                        }
                    }
                    for (i4 = 0; i4 < 2; i4 += i3) {
                        metadata8 = metadata8.m116244a(metadataArr[i4]);
                    }
                    if (metadata8.m116246c() > 0) {
                        c21912aM137954a.m138021a(metadata8);
                    }
                    c21299a.f150142c.mo136066a(c21912aM137954a.m138026a());
                    if (oy1Var.f156532b == 2 && size2 == -1) {
                        size2 = arrayList.size();
                    }
                    arrayList.add(c21299a);
                    j5 = jMax;
                    i5 = 1;
                } else if (metadata2 != null) {
                    metadata8 = metadata2;
                }
                i3 = 1;
                while (i4 < 2) {
                    metadata8 = metadata8.m116244a(metadataArr[i4]);
                }
                if (metadata8.m116246c() > 0) {
                    c21912aM137954a.m138021a(metadata8);
                }
                c21299a.f150142c.mo136066a(c21912aM137954a.m138026a());
                if (oy1Var.f156532b == 2) {
                    size2 = arrayList.size();
                }
                arrayList.add(c21299a);
                j5 = jMax;
                i5 = 1;
            }
            i21 += i5;
            arrayListM139419a = arrayListM139419a;
            size = size;
            metadata = metadata;
            j4 = C16907C.TIME_UNSET;
        }
        this.f150136u = size2;
        this.f150137v = j5;
        C21299a[] c21299aArr = (C21299a[]) arrayList.toArray(new C21299a[0]);
        this.f150134s = c21299aArr;
        long[][] jArr = new long[c21299aArr.length][];
        int[] iArr = new int[c21299aArr.length];
        long[] jArr2 = new long[c21299aArr.length];
        boolean[] zArr = new boolean[c21299aArr.length];
        for (int i25 = 0; i25 < c21299aArr.length; i25++) {
            jArr[i25] = new long[c21299aArr[i25].f150141b.f159637b];
            jArr2[i25] = c21299aArr[i25].f150141b.f159641f[0];
        }
        int i26 = 0;
        while (i26 < c21299aArr.length) {
            long j7 = Long.MAX_VALUE;
            int i27 = -1;
            for (int i28 = 0; i28 < c21299aArr.length; i28++) {
                if (!zArr[i28]) {
                    long j8 = jArr2[i28];
                    if (j8 <= j7) {
                        i27 = i28;
                        j7 = j8;
                    }
                }
            }
            int i29 = iArr[i27];
            long[] jArr3 = jArr[i27];
            jArr3[i29] = j3;
            uy1 uy1Var2 = c21299aArr[i27].f150141b;
            j3 += (long) uy1Var2.f159639d[i29];
            int i30 = i29 + 1;
            iArr[i27] = i30;
            if (i30 < jArr3.length) {
                jArr2[i27] = uy1Var2.f159641f[i30];
            } else {
                zArr[i27] = true;
                i26++;
            }
        }
        this.f150135t = jArr;
        this.f150133r.mo135628a();
        this.f150133r.mo135629a(this);
    }

    /* JADX INFO: renamed from: c */
    private void m134112c(long j3) throws ga1 {
        while (!this.f150121f.isEmpty() && this.f150121f.peek().f155894b == j3) {
            AbstractC22127nf.a aVarPop = this.f150121f.pop();
            if (aVarPop.f155893a == 1836019574) {
                m134111a(aVarPop);
                this.f150121f.clear();
                this.f150124i = 2;
            } else if (!this.f150121f.isEmpty()) {
                this.f150121f.peek().f155896d.add(aVarPop);
            }
        }
        if (this.f150124i != 2) {
            this.f150124i = 0;
            this.f150127l = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ g40[] m134113d() {
        return new g40[]{new ax0()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3;
        boolean z2;
        int i4;
        AbstractC22127nf.a aVarPeek;
        while (true) {
            int i5 = this.f150124i;
            if (i5 == 0) {
                if (this.f150127l == 0) {
                    if (!h40Var.mo135101a(this.f150120e.m134762c(), 0, 8, true)) {
                        if (this.f150138w != 2 || (this.f150116a & 2) == 0) {
                            return -1;
                        }
                        ty1 ty1VarMo135627a = this.f150133r.mo135627a(0, 4);
                        MotionPhotoMetadata motionPhotoMetadata = this.f150139x;
                        ty1VarMo135627a.mo136066a(new k80.C21912a().m138021a(motionPhotoMetadata == null ? null : new Metadata(motionPhotoMetadata)).m138026a());
                        this.f150133r.mo135628a();
                        this.f150133r.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
                        return -1;
                    }
                    this.f150127l = 8;
                    this.f150120e.m134766e(0);
                    this.f150126k = this.f150120e.m134784v();
                    this.f150125j = this.f150120e.m134770h();
                }
                long j3 = this.f150126k;
                if (j3 == 1) {
                    h40Var.mo135104b(this.f150120e.m134762c(), 8, 8);
                    this.f150127l += 8;
                    this.f150126k = this.f150120e.m134787y();
                } else if (j3 == 0) {
                    long jMo135102b = h40Var.mo135102b();
                    if (jMo135102b == -1 && (aVarPeek = this.f150121f.peek()) != null) {
                        jMo135102b = aVarPeek.f155894b;
                    }
                    if (jMo135102b != -1) {
                        this.f150126k = (jMo135102b - h40Var.mo135097a()) + ((long) this.f150127l);
                    }
                }
                long j4 = this.f150126k;
                int i6 = this.f150127l;
                if (j4 < i6) {
                    throw ga1.m136629a("Atom size less than header length (unsupported).");
                }
                int i7 = this.f150125j;
                if (i7 == 1836019574 || i7 == 1953653099 || i7 == 1835297121 || i7 == 1835626086 || i7 == 1937007212 || i7 == 1701082227 || i7 == 1835365473) {
                    long jMo135097a = h40Var.mo135097a();
                    long j5 = this.f150126k;
                    long j6 = this.f150127l;
                    long j7 = (jMo135097a + j5) - j6;
                    if (j5 != j6 && this.f150125j == 1835365473) {
                        this.f150119d.m134761c(8);
                        h40Var.mo135099a(this.f150119d.m134762c(), 0, 8);
                        ca1 ca1Var = this.f150119d;
                        int i8 = C22184of.f156276b;
                        int iM134763d = ca1Var.m134763d();
                        ca1Var.m134768f(4);
                        if (ca1Var.m134770h() != 1751411826) {
                            iM134763d += 4;
                        }
                        ca1Var.m134766e(iM134763d);
                        h40Var.mo135098a(this.f150119d.m134763d());
                        h40Var.mo135108c();
                    }
                    this.f150121f.push(new AbstractC22127nf.a(this.f150125j, j7));
                    if (this.f150126k == this.f150127l) {
                        m134112c(j7);
                    } else {
                        this.f150124i = 0;
                        this.f150127l = 0;
                    }
                } else if (i7 != 1835296868 && i7 != 1836476516 && i7 != 1751411826 && i7 != 1937011556 && i7 != 1937011827 && i7 != 1937011571 && i7 != 1668576371 && i7 != 1701606260 && i7 != 1937011555 && i7 != 1937011578 && i7 != 1937013298 && i7 != 1937007471 && i7 != 1668232756 && i7 != 1953196132 && i7 != 1718909296 && i7 != 1969517665 && i7 != 1801812339 && i7 != 1768715124) {
                    long jMo135097a2 = h40Var.mo135097a();
                    long j8 = this.f150127l;
                    long j9 = jMo135097a2 - j8;
                    if (this.f150125j == 1836086884) {
                        this.f150139x = new MotionPhotoMetadata(0L, j9, C16907C.TIME_UNSET, j9 + j8, this.f150126k - j8);
                    }
                    this.f150128m = null;
                    this.f150124i = 1;
                } else {
                    if (i6 != 8) {
                        throw new IllegalStateException();
                    }
                    if (j4 > 2147483647L) {
                        throw new IllegalStateException();
                    }
                    ca1 ca1Var2 = new ca1((int) j4);
                    System.arraycopy(this.f150120e.m134762c(), 0, ca1Var2.m134762c(), 0, 8);
                    this.f150128m = ca1Var2;
                    this.f150124i = 1;
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            throw new IllegalStateException();
                        }
                        this.f150122g.m139856a(h40Var, od1Var, this.f150123h);
                        if (od1Var.f156251a == 0) {
                            this.f150124i = 0;
                            this.f150127l = 0;
                        }
                        return 1;
                    }
                    long jMo135097a3 = h40Var.mo135097a();
                    if (this.f150129n == -1) {
                        long j10 = Long.MAX_VALUE;
                        long j11 = Long.MAX_VALUE;
                        long j12 = Long.MAX_VALUE;
                        boolean z3 = true;
                        int i9 = 0;
                        boolean z4 = true;
                        int i10 = -1;
                        int i11 = -1;
                        while (true) {
                            C21299a[] c21299aArr = this.f150134s;
                            if (i9 >= c21299aArr.length) {
                                break;
                            }
                            C21299a c21299a = c21299aArr[i9];
                            int i12 = c21299a.f150144e;
                            uy1 uy1Var = c21299a.f150141b;
                            if (i12 != uy1Var.f159637b) {
                                long j13 = uy1Var.f159638c[i12];
                                long[][] jArr = this.f150135t;
                                int i13 = u12.f159069a;
                                long j14 = jArr[i9][i12];
                                long j15 = j13 - jMo135097a3;
                                boolean z5 = j15 < 0 || j15 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                if ((!z5 && z3) || (z5 == z3 && j15 < j12)) {
                                    z3 = z5;
                                    i11 = i9;
                                    j12 = j15;
                                    j11 = j14;
                                }
                                if (j14 < j10) {
                                    z4 = z5;
                                    i10 = i9;
                                    j10 = j14;
                                }
                            }
                            i9++;
                        }
                        int i14 = (j10 == Long.MAX_VALUE || !z4 || j11 < j10 + 10485760) ? i11 : i10;
                        this.f150129n = i14;
                        if (i14 == -1) {
                            return -1;
                        }
                    }
                    C21299a c21299a2 = this.f150134s[this.f150129n];
                    ty1 ty1Var = c21299a2.f150142c;
                    int i15 = c21299a2.f150144e;
                    uy1 uy1Var2 = c21299a2.f150141b;
                    long j16 = uy1Var2.f159638c[i15];
                    int i16 = uy1Var2.f159639d[i15];
                    zz1 zz1Var = c21299a2.f150143d;
                    long j17 = (j16 - jMo135097a3) + ((long) this.f150130o);
                    if (j17 < 0 || j17 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        od1Var.f156251a = j16;
                        return 1;
                    }
                    if (c21299a2.f150140a.f156537g == 1) {
                        j17 += 8;
                        i16 -= 8;
                    }
                    h40Var.mo135098a((int) j17);
                    oy1 oy1Var = c21299a2.f150140a;
                    if (oy1Var.f156540j == 0) {
                        if ("audio/ac4".equals(oy1Var.f156536f.f154455m)) {
                            if (this.f150131p == 0) {
                                C22665w.m142271a(i16, this.f150119d);
                                i3 = 7;
                                ty1Var.mo136064a(7, this.f150119d);
                                this.f150131p += 7;
                            } else {
                                i3 = 7;
                            }
                            i16 += i3;
                        } else if (zz1Var != null) {
                            zz1Var.m143649a(h40Var);
                        }
                        while (true) {
                            int i17 = this.f150131p;
                            if (i17 >= i16) {
                                break;
                            }
                            int iMo136067b = ty1Var.mo136067b(h40Var, i16 - i17, false);
                            this.f150130o += iMo136067b;
                            this.f150131p += iMo136067b;
                            this.f150132q -= iMo136067b;
                        }
                    } else {
                        byte[] bArrM134762c = this.f150118c.m134762c();
                        bArrM134762c[0] = 0;
                        bArrM134762c[1] = 0;
                        bArrM134762c[2] = 0;
                        int i18 = c21299a2.f150140a.f156540j;
                        int i19 = 4 - i18;
                        while (this.f150131p < i16) {
                            int i20 = this.f150132q;
                            if (i20 == 0) {
                                h40Var.mo135104b(bArrM134762c, i19, i18);
                                this.f150130o += i18;
                                this.f150118c.m134766e(0);
                                int iM134770h = this.f150118c.m134770h();
                                if (iM134770h < 0) {
                                    throw ga1.m136630a("Invalid NAL length", (Exception) null);
                                }
                                this.f150132q = iM134770h;
                                this.f150117b.m134766e(0);
                                ty1Var.mo136064a(4, this.f150117b);
                                this.f150131p += 4;
                                i16 += i19;
                            } else {
                                int iMo136067b2 = ty1Var.mo136067b(h40Var, i20, false);
                                this.f150130o += iMo136067b2;
                                this.f150131p += iMo136067b2;
                                this.f150132q -= iMo136067b2;
                            }
                        }
                    }
                    uy1 uy1Var3 = c21299a2.f150141b;
                    long j18 = uy1Var3.f159641f[i15];
                    int i21 = uy1Var3.f159642g[i15];
                    if (zz1Var != null) {
                        zz1Var.m143650a(ty1Var, j18, i21, i16, 0, null);
                        if (i15 + 1 == c21299a2.f150141b.f159637b) {
                            zz1Var.m143651a(ty1Var, null);
                        }
                    } else {
                        ty1Var.mo136065a(j18, i21, i16, 0, null);
                    }
                    c21299a2.f150144e++;
                    this.f150129n = -1;
                    this.f150130o = 0;
                    this.f150131p = 0;
                    this.f150132q = 0;
                    return 0;
                }
                long j19 = this.f150126k - ((long) this.f150127l);
                long jMo135097a4 = h40Var.mo135097a() + j19;
                ca1 ca1Var3 = this.f150128m;
                if (ca1Var3 != null) {
                    h40Var.mo135104b(ca1Var3.m134762c(), this.f150127l, (int) j19);
                    if (this.f150125j == 1718909296) {
                        ca1Var3.m134766e(8);
                        int iM134770h2 = ca1Var3.m134770h();
                        if (iM134770h2 != 1751476579) {
                            i4 = iM134770h2 != 1903435808 ? 0 : 1;
                        } else {
                            i4 = 2;
                        }
                        if (i4 == 0) {
                            ca1Var3.m134768f(4);
                            do {
                                if (ca1Var3.m134753a() <= 0) {
                                    i4 = 0;
                                    break;
                                }
                                int iM134770h3 = ca1Var3.m134770h();
                                if (iM134770h3 != 1751476579) {
                                    i4 = iM134770h3 != 1903435808 ? 0 : 1;
                                } else {
                                    i4 = 2;
                                }
                            } while (i4 == 0);
                        }
                        this.f150138w = i4;
                    } else if (!this.f150121f.isEmpty()) {
                        this.f150121f.peek().f155895c.add(new AbstractC22127nf.b(this.f150125j, ca1Var3));
                    }
                } else {
                    if (j19 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        h40Var.mo135098a((int) j19);
                    } else {
                        od1Var.f156251a = h40Var.mo135097a() + j19;
                        z2 = true;
                    }
                    m134112c(jMo135097a4);
                    if (z2 && this.f150124i != 2) {
                        return 1;
                    }
                }
                z2 = false;
                m134112c(jMo135097a4);
                if (z2) {
                    continue;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f150121f.clear();
        this.f150127l = 0;
        this.f150129n = -1;
        this.f150130o = 0;
        this.f150131p = 0;
        this.f150132q = 0;
        if (j3 == 0) {
            if (this.f150124i != 3) {
                this.f150124i = 0;
                this.f150127l = 0;
                return;
            } else {
                this.f150122g.m139855a();
                this.f150123h.clear();
                return;
            }
        }
        for (C21299a c21299a : this.f150134s) {
            uy1 uy1Var = c21299a.f150141b;
            int iM141308b = u12.m141308b(uy1Var.f159641f, j4, false);
            while (true) {
                if (iM141308b < 0) {
                    iM141308b = -1;
                    break;
                } else if ((uy1Var.f159642g[iM141308b] & 1) != 0) {
                    break;
                } else {
                    iM141308b--;
                }
            }
            if (iM141308b == -1) {
                iM141308b = uy1Var.m141802a(j4);
            }
            c21299a.f150144e = iM141308b;
            zz1 zz1Var = c21299a.f150143d;
            if (zz1Var != null) {
                zz1Var.m143648a();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f150133r = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        return yt1.m143345a(h40Var, (this.f150116a & 2) != 0);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e2 A[PHI: r14
      0x00e2: PHI (r14v3 long) = (r14v2 long), (r14v6 long) binds: [B:33:0x0083, B:47:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        long jMin;
        long jMin2;
        long j4;
        long j5;
        int iM141802a;
        long j6 = j3;
        C21299a[] c21299aArr = this.f150134s;
        if (c21299aArr.length == 0) {
            nq1 nq1Var = nq1.f155986c;
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        int i3 = this.f150136u;
        boolean z2 = false;
        if (i3 != -1) {
            uy1 uy1Var = c21299aArr[i3].f150141b;
            int iM141308b = u12.m141308b(uy1Var.f159641f, j6, false);
            while (true) {
                if (iM141308b < 0) {
                    iM141308b = -1;
                    break;
                }
                if ((uy1Var.f159642g[iM141308b] & 1) != 0) {
                    break;
                }
                iM141308b--;
            }
            if (iM141308b == -1) {
                iM141308b = uy1Var.m141802a(j6);
            }
            if (iM141308b == -1) {
                nq1 nq1Var2 = nq1.f155986c;
                return new lq1.C22016a(nq1Var2, nq1Var2);
            }
            long j7 = uy1Var.f159641f[iM141308b];
            jMin = uy1Var.f159638c[iM141308b];
            if (j7 >= j6 || iM141308b >= uy1Var.f159637b - 1 || (iM141802a = uy1Var.m141802a(j6)) == -1 || iM141802a == iM141308b) {
                j5 = -1;
                j4 = C16907C.TIME_UNSET;
            } else {
                j4 = uy1Var.f159641f[iM141802a];
                j5 = uy1Var.f159638c[iM141802a];
            }
            jMin2 = j5;
            j6 = j7;
        } else {
            jMin = Long.MAX_VALUE;
            jMin2 = -1;
            j4 = C16907C.TIME_UNSET;
        }
        int i4 = 0;
        while (true) {
            C21299a[] c21299aArr2 = this.f150134s;
            if (i4 >= c21299aArr2.length) {
                break;
            }
            if (i4 != this.f150136u) {
                uy1 uy1Var2 = c21299aArr2[i4].f150141b;
                int iM141308b2 = u12.m141308b(uy1Var2.f159641f, j6, z2);
                while (true) {
                    if (iM141308b2 < 0) {
                        iM141308b2 = -1;
                        break;
                    }
                    if ((uy1Var2.f159642g[iM141308b2] & 1) != 0) {
                        break;
                    }
                    iM141308b2--;
                }
                if (iM141308b2 == -1) {
                    iM141308b2 = uy1Var2.m141802a(j6);
                }
                if (iM141308b2 != -1) {
                    jMin = Math.min(uy1Var2.f159638c[iM141308b2], jMin);
                }
                if (j4 != C16907C.TIME_UNSET) {
                    int iM141308b3 = u12.m141308b(uy1Var2.f159641f, j4, false);
                    while (true) {
                        if (iM141308b3 < 0) {
                            iM141308b3 = -1;
                            break;
                        }
                        if ((uy1Var2.f159642g[iM141308b3] & 1) != 0) {
                            break;
                        }
                        iM141308b3--;
                    }
                    if (iM141308b3 == -1) {
                        iM141308b3 = uy1Var2.m141802a(j4);
                    }
                    if (iM141308b3 != -1) {
                        jMin2 = Math.min(uy1Var2.f159638c[iM141308b3], jMin2);
                    }
                }
            }
            i4++;
            z2 = false;
        }
        nq1 nq1Var3 = new nq1(j6, jMin);
        return j4 == C16907C.TIME_UNSET ? new lq1.C22016a(nq1Var3, nq1Var3) : new lq1.C22016a(nq1Var3, new nq1(j4, jMin2));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f150137v;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
