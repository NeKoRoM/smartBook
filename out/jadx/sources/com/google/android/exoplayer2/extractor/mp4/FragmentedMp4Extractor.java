package com.google.android.exoplayer2.extractor.mp4;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Function;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentedMp4Extractor implements Extractor {

    /* JADX INFO: renamed from: I */
    public static final ExtractorsFactory f75711I = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FragmentedMp4Extractor.m69679l();
        }
    };

    /* JADX INFO: renamed from: J */
    private static final byte[] f75712J = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: K */
    private static final Format f75713K = new Format.Builder().m67634g0(MimeTypes.APPLICATION_EMSG).m67608G();

    /* JADX INFO: renamed from: A */
    private int f75714A;

    /* JADX INFO: renamed from: B */
    private int f75715B;

    /* JADX INFO: renamed from: C */
    private int f75716C;

    /* JADX INFO: renamed from: D */
    private boolean f75717D;

    /* JADX INFO: renamed from: E */
    private ExtractorOutput f75718E;

    /* JADX INFO: renamed from: F */
    private TrackOutput[] f75719F;

    /* JADX INFO: renamed from: G */
    private TrackOutput[] f75720G;

    /* JADX INFO: renamed from: H */
    private boolean f75721H;

    /* JADX INFO: renamed from: a */
    private final int f75722a;

    /* JADX INFO: renamed from: b */
    private final Track f75723b;

    /* JADX INFO: renamed from: c */
    private final List f75724c;

    /* JADX INFO: renamed from: d */
    private final SparseArray f75725d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f75726e;

    /* JADX INFO: renamed from: f */
    private final ParsableByteArray f75727f;

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f75728g;

    /* JADX INFO: renamed from: h */
    private final byte[] f75729h;

    /* JADX INFO: renamed from: i */
    private final ParsableByteArray f75730i;

    /* JADX INFO: renamed from: j */
    private final TimestampAdjuster f75731j;

    /* JADX INFO: renamed from: k */
    private final EventMessageEncoder f75732k;

    /* JADX INFO: renamed from: l */
    private final ParsableByteArray f75733l;

    /* JADX INFO: renamed from: m */
    private final ArrayDeque f75734m;

    /* JADX INFO: renamed from: n */
    private final ArrayDeque f75735n;

    /* JADX INFO: renamed from: o */
    private final TrackOutput f75736o;

    /* JADX INFO: renamed from: p */
    private int f75737p;

    /* JADX INFO: renamed from: q */
    private int f75738q;

    /* JADX INFO: renamed from: r */
    private long f75739r;

    /* JADX INFO: renamed from: s */
    private int f75740s;

    /* JADX INFO: renamed from: t */
    private ParsableByteArray f75741t;

    /* JADX INFO: renamed from: u */
    private long f75742u;

    /* JADX INFO: renamed from: v */
    private int f75743v;

    /* JADX INFO: renamed from: w */
    private long f75744w;

    /* JADX INFO: renamed from: x */
    private long f75745x;

    /* JADX INFO: renamed from: y */
    private long f75746y;

    /* JADX INFO: renamed from: z */
    private TrackBundle f75747z;

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class MetadataSampleInfo {

        /* JADX INFO: renamed from: a */
        public final long f75748a;

        /* JADX INFO: renamed from: b */
        public final boolean f75749b;

        /* JADX INFO: renamed from: c */
        public final int f75750c;

        public MetadataSampleInfo(long j3, boolean z2, int i3) {
            this.f75748a = j3;
            this.f75749b = z2;
            this.f75750c = i3;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class TrackBundle {

        /* JADX INFO: renamed from: a */
        public final TrackOutput f75751a;

        /* JADX INFO: renamed from: d */
        public TrackSampleTable f75754d;

        /* JADX INFO: renamed from: e */
        public DefaultSampleValues f75755e;

        /* JADX INFO: renamed from: f */
        public int f75756f;

        /* JADX INFO: renamed from: g */
        public int f75757g;

        /* JADX INFO: renamed from: h */
        public int f75758h;

        /* JADX INFO: renamed from: i */
        public int f75759i;

        /* JADX INFO: renamed from: l */
        private boolean f75762l;

        /* JADX INFO: renamed from: b */
        public final TrackFragment f75752b = new TrackFragment();

        /* JADX INFO: renamed from: c */
        public final ParsableByteArray f75753c = new ParsableByteArray();

        /* JADX INFO: renamed from: j */
        private final ParsableByteArray f75760j = new ParsableByteArray(1);

        /* JADX INFO: renamed from: k */
        private final ParsableByteArray f75761k = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f75751a = trackOutput;
            this.f75754d = trackSampleTable;
            this.f75755e = defaultSampleValues;
            m69703j(trackSampleTable, defaultSampleValues);
        }

        /* JADX INFO: renamed from: c */
        public int m69696c() {
            int i3;
            if (this.f75762l) {
                i3 = this.f75752b.f75832k[this.f75756f] ? 1 : 0;
            } else {
                i3 = this.f75754d.f75846g[this.f75756f];
            }
            return m69700g() != null ? i3 | 1073741824 : i3;
        }

        /* JADX INFO: renamed from: d */
        public long m69697d() {
            return !this.f75762l ? this.f75754d.f75842c[this.f75756f] : this.f75752b.f75828g[this.f75758h];
        }

        /* JADX INFO: renamed from: e */
        public long m69698e() {
            return !this.f75762l ? this.f75754d.f75845f[this.f75756f] : this.f75752b.m69769c(this.f75756f);
        }

        /* JADX INFO: renamed from: f */
        public int m69699f() {
            return !this.f75762l ? this.f75754d.f75843d[this.f75756f] : this.f75752b.f75830i[this.f75756f];
        }

        /* JADX INFO: renamed from: g */
        public TrackEncryptionBox m69700g() {
            if (!this.f75762l) {
                return null;
            }
            int i3 = ((DefaultSampleValues) Util.m74036j(this.f75752b.f75822a)).f75701a;
            TrackEncryptionBox trackEncryptionBoxM69765a = this.f75752b.f75835n;
            if (trackEncryptionBoxM69765a == null) {
                trackEncryptionBoxM69765a = this.f75754d.f75840a.m69765a(i3);
            }
            if (trackEncryptionBoxM69765a == null || !trackEncryptionBoxM69765a.f75817a) {
                return null;
            }
            return trackEncryptionBoxM69765a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m69701h() {
            this.f75756f++;
            if (!this.f75762l) {
                return false;
            }
            int i3 = this.f75757g + 1;
            this.f75757g = i3;
            int[] iArr = this.f75752b.f75829h;
            int i4 = this.f75758h;
            if (i3 != iArr[i4]) {
                return true;
            }
            this.f75758h = i4 + 1;
            this.f75757g = 0;
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int m69702i(int i3, int i4) {
            ParsableByteArray parsableByteArray;
            TrackEncryptionBox trackEncryptionBoxM69700g = m69700g();
            if (trackEncryptionBoxM69700g == null) {
                return 0;
            }
            int length = trackEncryptionBoxM69700g.f75820d;
            if (length != 0) {
                parsableByteArray = this.f75752b.f75836o;
            } else {
                byte[] bArr = (byte[]) Util.m74036j(trackEncryptionBoxM69700g.f75821e);
                this.f75761k.m73851S(bArr, bArr.length);
                ParsableByteArray parsableByteArray2 = this.f75761k;
                length = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean zM69773g = this.f75752b.m69773g(this.f75756f);
            boolean z2 = zM69773g || i4 != 0;
            this.f75760j.m73858e()[0] = (byte) ((z2 ? 128 : 0) | length);
            this.f75760j.m73853U(0);
            this.f75751a.mo69334f(this.f75760j, 1, 1);
            this.f75751a.mo69334f(parsableByteArray, length, 1);
            if (!z2) {
                return length + 1;
            }
            if (!zM69773g) {
                this.f75753c.m73849Q(8);
                byte[] bArrM73858e = this.f75753c.m73858e();
                bArrM73858e[0] = 0;
                bArrM73858e[1] = 1;
                bArrM73858e[2] = (byte) ((i4 >> 8) & 255);
                bArrM73858e[3] = (byte) (i4 & 255);
                bArrM73858e[4] = (byte) ((i3 >> 24) & 255);
                bArrM73858e[5] = (byte) ((i3 >> 16) & 255);
                bArrM73858e[6] = (byte) ((i3 >> 8) & 255);
                bArrM73858e[7] = (byte) (i3 & 255);
                this.f75751a.mo69334f(this.f75753c, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray3 = this.f75752b.f75836o;
            int iM73846N = parsableByteArray3.m73846N();
            parsableByteArray3.m73854V(-2);
            int i5 = (iM73846N * 6) + 2;
            if (i4 != 0) {
                this.f75753c.m73849Q(i5);
                byte[] bArrM73858e2 = this.f75753c.m73858e();
                parsableByteArray3.m73864l(bArrM73858e2, 0, i5);
                int i6 = (((bArrM73858e2[2] & 255) << 8) | (bArrM73858e2[3] & 255)) + i4;
                bArrM73858e2[2] = (byte) ((i6 >> 8) & 255);
                bArrM73858e2[3] = (byte) (i6 & 255);
                parsableByteArray3 = this.f75753c;
            }
            this.f75751a.mo69334f(parsableByteArray3, i5, 1);
            return length + 1 + i5;
        }

        /* JADX INFO: renamed from: j */
        public void m69703j(TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f75754d = trackSampleTable;
            this.f75755e = defaultSampleValues;
            this.f75751a.mo69332d(trackSampleTable.f75840a.f75811f);
            m69704k();
        }

        /* JADX INFO: renamed from: k */
        public void m69704k() {
            this.f75752b.m69772f();
            this.f75756f = 0;
            this.f75758h = 0;
            this.f75757g = 0;
            this.f75759i = 0;
            this.f75762l = false;
        }

        /* JADX INFO: renamed from: l */
        public void m69705l(long j3) {
            int i3 = this.f75756f;
            while (true) {
                TrackFragment trackFragment = this.f75752b;
                if (i3 >= trackFragment.f75827f || trackFragment.m69769c(i3) > j3) {
                    return;
                }
                if (this.f75752b.f75832k[i3]) {
                    this.f75759i = i3;
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: m */
        public void m69706m() {
            TrackEncryptionBox trackEncryptionBoxM69700g = m69700g();
            if (trackEncryptionBoxM69700g == null) {
                return;
            }
            ParsableByteArray parsableByteArray = this.f75752b.f75836o;
            int i3 = trackEncryptionBoxM69700g.f75820d;
            if (i3 != 0) {
                parsableByteArray.m73854V(i3);
            }
            if (this.f75752b.m69773g(this.f75756f)) {
                parsableByteArray.m73854V(parsableByteArray.m73846N() * 6);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m69707n(DrmInitData drmInitData) {
            TrackEncryptionBox trackEncryptionBoxM69765a = this.f75754d.f75840a.m69765a(((DefaultSampleValues) Util.m74036j(this.f75752b.f75822a)).f75701a);
            this.f75751a.mo69332d(this.f75754d.f75840a.f75811f.m67570b().m67616O(drmInitData.m69178c(trackEncryptionBoxM69765a != null ? trackEncryptionBoxM69765a.f75818b : null)).m67608G());
        }
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    public FragmentedMp4Extractor(int i3) {
        this(i3, null);
    }

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster) {
        this(i3, timestampAdjuster, null, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster, Track track) {
        this(i3, timestampAdjuster, track, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster, Track track, List list) {
        this(i3, timestampAdjuster, track, list, null);
    }

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster, Track track, List list, TrackOutput trackOutput) {
        this.f75722a = i3;
        this.f75731j = timestampAdjuster;
        this.f75723b = track;
        this.f75724c = Collections.unmodifiableList(list);
        this.f75736o = trackOutput;
        this.f75732k = new EventMessageEncoder();
        this.f75733l = new ParsableByteArray(16);
        this.f75726e = new ParsableByteArray(NalUnitUtil.f80517a);
        this.f75727f = new ParsableByteArray(5);
        this.f75728g = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.f75729h = bArr;
        this.f75730i = new ParsableByteArray(bArr);
        this.f75734m = new ArrayDeque();
        this.f75735n = new ArrayDeque();
        this.f75725d = new SparseArray();
        this.f75745x = C16907C.TIME_UNSET;
        this.f75744w = C16907C.TIME_UNSET;
        this.f75746y = C16907C.TIME_UNSET;
        this.f75718E = ExtractorOutput.f75286q8;
        this.f75719F = new TrackOutput[0];
        this.f75720G = new TrackOutput[0];
    }

    /* JADX INFO: renamed from: A */
    private static Pair m69656A(ParsableByteArray parsableByteArray, long j3) throws ParserException {
        long jM73845M;
        long jM73845M2;
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        parsableByteArray.m73854V(4);
        long jM73842J = parsableByteArray.m73842J();
        if (iM69609c == 0) {
            jM73845M = parsableByteArray.m73842J();
            jM73845M2 = parsableByteArray.m73842J();
        } else {
            jM73845M = parsableByteArray.m73845M();
            jM73845M2 = parsableByteArray.m73845M();
        }
        long j4 = jM73845M;
        long j5 = j3 + jM73845M2;
        long jM73986O0 = Util.m73986O0(j4, 1000000L, jM73842J);
        parsableByteArray.m73854V(2);
        int iM73846N = parsableByteArray.m73846N();
        int[] iArr = new int[iM73846N];
        long[] jArr = new long[iM73846N];
        long[] jArr2 = new long[iM73846N];
        long[] jArr3 = new long[iM73846N];
        long j6 = j4;
        long j7 = jM73986O0;
        int i3 = 0;
        while (i3 < iM73846N) {
            int iM73868q = parsableByteArray.m73868q();
            if ((iM73868q & Integer.MIN_VALUE) != 0) {
                throw ParserException.m67974a("Unhandled indirect reference", null);
            }
            long jM73842J2 = parsableByteArray.m73842J();
            iArr[i3] = iM73868q & Integer.MAX_VALUE;
            jArr[i3] = j5;
            jArr3[i3] = j7;
            long j8 = j6 + jM73842J2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i4 = iM73846N;
            int[] iArr2 = iArr;
            long jM73986O1 = Util.m73986O0(j8, 1000000L, jM73842J);
            jArr4[i3] = jM73986O1 - jArr5[i3];
            parsableByteArray.m73854V(4);
            j5 += (long) iArr2[i3];
            i3++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iM73846N = i4;
            j6 = j8;
            j7 = jM73986O1;
        }
        return Pair.create(Long.valueOf(jM73986O0), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: B */
    private static long m69657B(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(8);
        return Atom.m69609c(parsableByteArray.m73868q()) == 1 ? parsableByteArray.m73845M() : parsableByteArray.m73842J();
    }

    /* JADX INFO: renamed from: C */
    private static TrackBundle m69658C(ParsableByteArray parsableByteArray, SparseArray sparseArray, boolean z2) {
        parsableByteArray.m73853U(8);
        int iM69608b = Atom.m69608b(parsableByteArray.m73868q());
        TrackBundle trackBundle = (TrackBundle) (z2 ? sparseArray.valueAt(0) : sparseArray.get(parsableByteArray.m73868q()));
        if (trackBundle == null) {
            return null;
        }
        if ((iM69608b & 1) != 0) {
            long jM73845M = parsableByteArray.m73845M();
            TrackFragment trackFragment = trackBundle.f75752b;
            trackFragment.f75824c = jM73845M;
            trackFragment.f75825d = jM73845M;
        }
        DefaultSampleValues defaultSampleValues = trackBundle.f75755e;
        trackBundle.f75752b.f75822a = new DefaultSampleValues((iM69608b & 2) != 0 ? parsableByteArray.m73868q() - 1 : defaultSampleValues.f75701a, (iM69608b & 8) != 0 ? parsableByteArray.m73868q() : defaultSampleValues.f75702b, (iM69608b & 16) != 0 ? parsableByteArray.m73868q() : defaultSampleValues.f75703c, (iM69608b & 32) != 0 ? parsableByteArray.m73868q() : defaultSampleValues.f75704d);
        return trackBundle;
    }

    /* JADX INFO: renamed from: D */
    private static void m69659D(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws ParserException {
        TrackBundle trackBundleM69658C = m69658C(((Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1952868452))).f75666b, sparseArray, z2);
        if (trackBundleM69658C == null) {
            return;
        }
        TrackFragment trackFragment = trackBundleM69658C.f75752b;
        long j3 = trackFragment.f75838q;
        boolean z3 = trackFragment.f75839r;
        trackBundleM69658C.m69704k();
        trackBundleM69658C.f75762l = true;
        Atom.LeafAtom leafAtomM69613g = containerAtom.m69613g(1952867444);
        if (leafAtomM69613g == null || (i3 & 2) != 0) {
            trackFragment.f75838q = j3;
            trackFragment.f75839r = z3;
        } else {
            trackFragment.f75838q = m69657B(leafAtomM69613g.f75666b);
            trackFragment.f75839r = true;
        }
        m69662G(containerAtom, trackBundleM69658C, i3);
        TrackEncryptionBox trackEncryptionBoxM69765a = trackBundleM69658C.f75754d.f75840a.m69765a(((DefaultSampleValues) Assertions.m73586e(trackFragment.f75822a)).f75701a);
        Atom.LeafAtom leafAtomM69613g2 = containerAtom.m69613g(1935763834);
        if (leafAtomM69613g2 != null) {
            m69689w((TrackEncryptionBox) Assertions.m73586e(trackEncryptionBoxM69765a), leafAtomM69613g2.f75666b, trackFragment);
        }
        Atom.LeafAtom leafAtomM69613g3 = containerAtom.m69613g(1935763823);
        if (leafAtomM69613g3 != null) {
            m69688v(leafAtomM69613g3.f75666b, trackFragment);
        }
        Atom.LeafAtom leafAtomM69613g4 = containerAtom.m69613g(1936027235);
        if (leafAtomM69613g4 != null) {
            m69692z(leafAtomM69613g4.f75666b, trackFragment);
        }
        m69690x(containerAtom, trackEncryptionBoxM69765a != null ? trackEncryptionBoxM69765a.f75818b : null, trackFragment);
        int size = containerAtom.f75664c.size();
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f75664c.get(i4);
            if (leafAtom.f75662a == 1970628964) {
                m69663H(leafAtom.f75666b, trackFragment, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private static Pair m69660E(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(12);
        return Pair.create(Integer.valueOf(parsableByteArray.m73868q()), new DefaultSampleValues(parsableByteArray.m73868q() - 1, parsableByteArray.m73868q(), parsableByteArray.m73868q(), parsableByteArray.m73868q()));
    }

    /* JADX INFO: renamed from: F */
    private static int m69661F(TrackBundle trackBundle, int i3, int i4, ParsableByteArray parsableByteArray, int i5) throws ParserException {
        int iM73868q;
        TrackBundle trackBundle2 = trackBundle;
        parsableByteArray.m73853U(8);
        int iM69608b = Atom.m69608b(parsableByteArray.m73868q());
        Track track = trackBundle2.f75754d.f75840a;
        TrackFragment trackFragment = trackBundle2.f75752b;
        DefaultSampleValues defaultSampleValues = (DefaultSampleValues) Util.m74036j(trackFragment.f75822a);
        trackFragment.f75829h[i3] = parsableByteArray.m73844L();
        long[] jArr = trackFragment.f75828g;
        long j3 = trackFragment.f75824c;
        jArr[i3] = j3;
        if ((iM69608b & 1) != 0) {
            jArr[i3] = j3 + ((long) parsableByteArray.m73868q());
        }
        boolean z2 = (iM69608b & 4) != 0;
        int iM73868q2 = defaultSampleValues.f75704d;
        if (z2) {
            iM73868q2 = parsableByteArray.m73868q();
        }
        boolean z3 = (iM69608b & 256) != 0;
        boolean z4 = (iM69608b & 512) != 0;
        boolean z5 = (iM69608b & 1024) != 0;
        boolean z6 = (iM69608b & C13781a.f101803n) != 0;
        long j4 = m69678k(track) ? ((long[]) Util.m74036j(track.f75814i))[0] : 0L;
        int[] iArr = trackFragment.f75830i;
        long[] jArr2 = trackFragment.f75831j;
        boolean[] zArr = trackFragment.f75832k;
        int i6 = iM73868q2;
        boolean z7 = track.f75807b == 2 && (i4 & 1) != 0;
        int i7 = i5 + trackFragment.f75829h[i3];
        boolean z8 = z7;
        long j5 = track.f75808c;
        long j6 = trackFragment.f75838q;
        int i8 = i5;
        while (i8 < i7) {
            int iM69672b = m69672b(z3 ? parsableByteArray.m73868q() : defaultSampleValues.f75702b);
            int iM69672b2 = m69672b(z4 ? parsableByteArray.m73868q() : defaultSampleValues.f75703c);
            if (z5) {
                iM73868q = parsableByteArray.m73868q();
            } else {
                iM73868q = (i8 == 0 && z2) ? i6 : defaultSampleValues.f75704d;
            }
            long jM73986O0 = Util.m73986O0((((long) (z6 ? parsableByteArray.m73868q() : 0)) + j6) - j4, 1000000L, j5);
            jArr2[i8] = jM73986O0;
            if (!trackFragment.f75839r) {
                jArr2[i8] = jM73986O0 + trackBundle2.f75754d.f75847h;
            }
            iArr[i8] = iM69672b2;
            zArr[i8] = ((iM73868q >> 16) & 1) == 0 && (!z8 || i8 == 0);
            j6 += (long) iM69672b;
            i8++;
            trackBundle2 = trackBundle;
            z3 = z3;
            z2 = z2;
            z6 = z6;
            z4 = z4;
            z5 = z5;
        }
        trackFragment.f75838q = j6;
        return i7;
    }

    /* JADX INFO: renamed from: G */
    private static void m69662G(Atom.ContainerAtom containerAtom, TrackBundle trackBundle, int i3) throws ParserException {
        List list = containerAtom.f75664c;
        int size = list.size();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i6);
            if (leafAtom.f75662a == 1953658222) {
                ParsableByteArray parsableByteArray = leafAtom.f75666b;
                parsableByteArray.m73853U(12);
                int iM73844L = parsableByteArray.m73844L();
                if (iM73844L > 0) {
                    i5 += iM73844L;
                    i4++;
                }
            }
        }
        trackBundle.f75758h = 0;
        trackBundle.f75757g = 0;
        trackBundle.f75756f = 0;
        trackBundle.f75752b.m69771e(i4, i5);
        int i7 = 0;
        int iM69661F = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Atom.LeafAtom leafAtom2 = (Atom.LeafAtom) list.get(i8);
            if (leafAtom2.f75662a == 1953658222) {
                iM69661F = m69661F(trackBundle, i7, i3, leafAtom2.f75666b, iM69661F);
                i7++;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private static void m69663H(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] bArr) throws ParserException {
        parsableByteArray.m73853U(8);
        parsableByteArray.m73864l(bArr, 0, 16);
        if (Arrays.equals(bArr, f75712J)) {
            m69691y(parsableByteArray, 16, trackFragment);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m69664I(long j3) throws ParserException {
        while (!this.f75734m.isEmpty() && ((Atom.ContainerAtom) this.f75734m.peek()).f75663b == j3) {
            m69680n((Atom.ContainerAtom) this.f75734m.pop());
        }
        m69673f();
    }

    /* JADX INFO: renamed from: J */
    private boolean m69665J(ExtractorInput extractorInput) throws ParserException {
        if (this.f75740s == 0) {
            if (!extractorInput.readFully(this.f75733l.m73858e(), 0, 8, true)) {
                return false;
            }
            this.f75740s = 8;
            this.f75733l.m73853U(0);
            this.f75739r = this.f75733l.m73842J();
            this.f75738q = this.f75733l.m73868q();
        }
        long j3 = this.f75739r;
        if (j3 == 1) {
            extractorInput.readFully(this.f75733l.m73858e(), 8, 8);
            this.f75740s += 8;
            this.f75739r = this.f75733l.m73845M();
        } else if (j3 == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && !this.f75734m.isEmpty()) {
                length = ((Atom.ContainerAtom) this.f75734m.peek()).f75663b;
            }
            if (length != -1) {
                this.f75739r = (length - extractorInput.getPosition()) + ((long) this.f75740s);
            }
        }
        if (this.f75739r < this.f75740s) {
            throw ParserException.m67978e("Atom size less than header length (unsupported).");
        }
        long position = extractorInput.getPosition() - ((long) this.f75740s);
        int i3 = this.f75738q;
        if ((i3 == 1836019558 || i3 == 1835295092) && !this.f75721H) {
            this.f75718E.mo69328e(new SeekMap.Unseekable(this.f75745x, position));
            this.f75721H = true;
        }
        if (this.f75738q == 1836019558) {
            int size = this.f75725d.size();
            for (int i4 = 0; i4 < size; i4++) {
                TrackFragment trackFragment = ((TrackBundle) this.f75725d.valueAt(i4)).f75752b;
                trackFragment.f75823b = position;
                trackFragment.f75825d = position;
                trackFragment.f75824c = position;
            }
        }
        int i5 = this.f75738q;
        if (i5 == 1835295092) {
            this.f75747z = null;
            this.f75742u = position + this.f75739r;
            this.f75737p = 2;
            return true;
        }
        if (m69669N(i5)) {
            long position2 = (extractorInput.getPosition() + this.f75739r) - 8;
            this.f75734m.push(new Atom.ContainerAtom(this.f75738q, position2));
            if (this.f75739r == this.f75740s) {
                m69664I(position2);
            } else {
                m69673f();
            }
        } else if (m69670O(this.f75738q)) {
            if (this.f75740s != 8) {
                throw ParserException.m67978e("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f75739r > 2147483647L) {
                throw ParserException.m67978e("Leaf atom with length > 2147483647 (unsupported).");
            }
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f75739r);
            System.arraycopy(this.f75733l.m73858e(), 0, parsableByteArray.m73858e(), 0, 8);
            this.f75741t = parsableByteArray;
            this.f75737p = 1;
        } else {
            if (this.f75739r > 2147483647L) {
                throw ParserException.m67978e("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f75741t = null;
            this.f75737p = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    private void m69666K(ExtractorInput extractorInput) throws ParserException {
        int i3 = ((int) this.f75739r) - this.f75740s;
        ParsableByteArray parsableByteArray = this.f75741t;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.m73858e(), 8, i3);
            m69682p(new Atom.LeafAtom(this.f75738q, parsableByteArray), extractorInput.getPosition());
        } else {
            extractorInput.skipFully(i3);
        }
        m69664I(extractorInput.getPosition());
    }

    /* JADX INFO: renamed from: L */
    private void m69667L(ExtractorInput extractorInput) throws ParserException {
        int size = this.f75725d.size();
        long j3 = Long.MAX_VALUE;
        TrackBundle trackBundle = null;
        for (int i3 = 0; i3 < size; i3++) {
            TrackFragment trackFragment = ((TrackBundle) this.f75725d.valueAt(i3)).f75752b;
            if (trackFragment.f75837p) {
                long j4 = trackFragment.f75825d;
                if (j4 < j3) {
                    trackBundle = (TrackBundle) this.f75725d.valueAt(i3);
                    j3 = j4;
                }
            }
        }
        if (trackBundle == null) {
            this.f75737p = 3;
            return;
        }
        int position = (int) (j3 - extractorInput.getPosition());
        if (position < 0) {
            throw ParserException.m67974a("Offset to encryption data was negative.", null);
        }
        extractorInput.skipFully(position);
        trackBundle.f75752b.m69767a(extractorInput);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: M */
    private boolean m69668M(ExtractorInput extractorInput) throws ParserException {
        int iMo69330b;
        TrackBundle trackBundleM69676i = this.f75747z;
        Throwable th = null;
        if (trackBundleM69676i == null) {
            trackBundleM69676i = m69676i(this.f75725d);
            if (trackBundleM69676i == null) {
                int position = (int) (this.f75742u - extractorInput.getPosition());
                if (position < 0) {
                    throw ParserException.m67974a("Offset to end of mdat was negative.", null);
                }
                extractorInput.skipFully(position);
                m69673f();
                return false;
            }
            int iM69697d = (int) (trackBundleM69676i.m69697d() - extractorInput.getPosition());
            if (iM69697d < 0) {
                Log.m73742i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM69697d = 0;
            }
            extractorInput.skipFully(iM69697d);
            this.f75747z = trackBundleM69676i;
        }
        int i3 = 4;
        int i4 = 1;
        if (this.f75737p == 3) {
            int iM69699f = trackBundleM69676i.m69699f();
            this.f75714A = iM69699f;
            if (trackBundleM69676i.f75756f < trackBundleM69676i.f75759i) {
                extractorInput.skipFully(iM69699f);
                trackBundleM69676i.m69706m();
                if (!trackBundleM69676i.m69701h()) {
                    this.f75747z = null;
                }
                this.f75737p = 3;
                return true;
            }
            if (trackBundleM69676i.f75754d.f75840a.f75812g == 1) {
                this.f75714A = iM69699f - 8;
                extractorInput.skipFully(8);
            }
            if ("audio/ac4".equals(trackBundleM69676i.f75754d.f75840a.f75811f.f73597n)) {
                this.f75715B = trackBundleM69676i.m69702i(this.f75714A, 7);
                Ac4Util.m68659a(this.f75714A, this.f75730i);
                trackBundleM69676i.f75751a.mo69331c(this.f75730i, 7);
                this.f75715B += 7;
            } else {
                this.f75715B = trackBundleM69676i.m69702i(this.f75714A, 0);
            }
            this.f75714A += this.f75715B;
            this.f75737p = 4;
            this.f75716C = 0;
        }
        Track track = trackBundleM69676i.f75754d.f75840a;
        TrackOutput trackOutput = trackBundleM69676i.f75751a;
        long jM69698e = trackBundleM69676i.m69698e();
        TimestampAdjuster timestampAdjuster = this.f75731j;
        if (timestampAdjuster != null) {
            jM69698e = timestampAdjuster.m73940a(jM69698e);
        }
        long j3 = jM69698e;
        if (track.f75815j == 0) {
            while (true) {
                int i5 = this.f75715B;
                int i6 = this.f75714A;
                if (i5 >= i6) {
                    break;
                }
                this.f75715B += trackOutput.mo69330b(extractorInput, i6 - i5, false);
            }
        } else {
            byte[] bArrM73858e = this.f75727f.m73858e();
            bArrM73858e[0] = 0;
            bArrM73858e[1] = 0;
            bArrM73858e[2] = 0;
            int i7 = track.f75815j;
            int i8 = i7 + 1;
            int i9 = 4 - i7;
            while (this.f75715B < this.f75714A) {
                int i10 = this.f75716C;
                if (i10 == 0) {
                    extractorInput.readFully(bArrM73858e, i9, i8);
                    this.f75727f.m73853U(0);
                    int iM73868q = this.f75727f.m73868q();
                    if (iM73868q < i4) {
                        throw ParserException.m67974a("Invalid NAL length", th);
                    }
                    this.f75716C = iM73868q - 1;
                    this.f75726e.m73853U(0);
                    trackOutput.mo69331c(this.f75726e, i3);
                    trackOutput.mo69331c(this.f75727f, i4);
                    this.f75717D = this.f75720G.length > 0 && NalUnitUtil.m73791g(track.f75811f.f73597n, bArrM73858e[i3]);
                    this.f75715B += 5;
                    this.f75714A += i9;
                } else {
                    if (this.f75717D) {
                        this.f75728g.m73849Q(i10);
                        extractorInput.readFully(this.f75728g.m73858e(), 0, this.f75716C);
                        trackOutput.mo69331c(this.f75728g, this.f75716C);
                        iMo69330b = this.f75716C;
                        int iM73801q = NalUnitUtil.m73801q(this.f75728g.m73858e(), this.f75728g.m73860g());
                        this.f75728g.m73853U("video/hevc".equals(track.f75811f.f73597n) ? 1 : 0);
                        this.f75728g.m73852T(iM73801q);
                        CeaUtil.m69304a(j3, this.f75728g, this.f75720G);
                    } else {
                        iMo69330b = trackOutput.mo69330b(extractorInput, i10, false);
                    }
                    this.f75715B += iMo69330b;
                    this.f75716C -= iMo69330b;
                    th = null;
                    i3 = 4;
                    i4 = 1;
                }
            }
        }
        int iM69696c = trackBundleM69676i.m69696c();
        TrackEncryptionBox trackEncryptionBoxM69700g = trackBundleM69676i.m69700g();
        trackOutput.mo69333e(j3, iM69696c, this.f75714A, 0, trackEncryptionBoxM69700g != null ? trackEncryptionBoxM69700g.f75819c : null);
        m69685s(j3);
        if (!trackBundleM69676i.m69701h()) {
            this.f75747z = null;
        }
        this.f75737p = 3;
        return true;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m69669N(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1836019558 || i3 == 1953653094 || i3 == 1836475768 || i3 == 1701082227;
    }

    /* JADX INFO: renamed from: O */
    private static boolean m69670O(int i3) {
        return i3 == 1751411826 || i3 == 1835296868 || i3 == 1836476516 || i3 == 1936286840 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1668576371 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1937011571 || i3 == 1952867444 || i3 == 1952868452 || i3 == 1953196132 || i3 == 1953654136 || i3 == 1953658222 || i3 == 1886614376 || i3 == 1935763834 || i3 == 1935763823 || i3 == 1936027235 || i3 == 1970628964 || i3 == 1935828848 || i3 == 1936158820 || i3 == 1701606260 || i3 == 1835362404 || i3 == 1701671783;
    }

    /* JADX INFO: renamed from: b */
    private static int m69672b(int i3) throws ParserException {
        if (i3 >= 0) {
            return i3;
        }
        throw ParserException.m67974a("Unexpected negative value: " + i3, null);
    }

    /* JADX INFO: renamed from: f */
    private void m69673f() {
        this.f75737p = 0;
        this.f75740s = 0;
    }

    /* JADX INFO: renamed from: g */
    private DefaultSampleValues m69674g(SparseArray sparseArray, int i3) {
        return sparseArray.size() == 1 ? (DefaultSampleValues) sparseArray.valueAt(0) : (DefaultSampleValues) Assertions.m73586e((DefaultSampleValues) sparseArray.get(i3));
    }

    /* JADX INFO: renamed from: h */
    private static DrmInitData m69675h(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i3);
            if (leafAtom.f75662a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM73858e = leafAtom.f75666b.m73858e();
                UUID uuidM69749f = PsshAtomUtil.m69749f(bArrM73858e);
                if (uuidM69749f == null) {
                    Log.m73742i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM69749f, MimeTypes.VIDEO_MP4, bArrM73858e));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* JADX INFO: renamed from: i */
    private static TrackBundle m69676i(SparseArray sparseArray) {
        int size = sparseArray.size();
        TrackBundle trackBundle = null;
        long j3 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            TrackBundle trackBundle2 = (TrackBundle) sparseArray.valueAt(i3);
            if ((trackBundle2.f75762l || trackBundle2.f75756f != trackBundle2.f75754d.f75841b) && (!trackBundle2.f75762l || trackBundle2.f75758h != trackBundle2.f75752b.f75826e)) {
                long jM69697d = trackBundle2.m69697d();
                if (jM69697d < j3) {
                    trackBundle = trackBundle2;
                    j3 = jM69697d;
                }
            }
        }
        return trackBundle;
    }

    /* JADX INFO: renamed from: j */
    private void m69677j() {
        int i3;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.f75719F = trackOutputArr;
        TrackOutput trackOutput = this.f75736o;
        int i4 = 0;
        if (trackOutput != null) {
            trackOutputArr[0] = trackOutput;
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i5 = 100;
        if ((this.f75722a & 4) != 0) {
            trackOutputArr[i3] = this.f75718E.track(100, 5);
            i5 = 101;
            i3++;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.m73970G0(this.f75719F, i3);
        this.f75719F = trackOutputArr2;
        for (TrackOutput trackOutput2 : trackOutputArr2) {
            trackOutput2.mo69332d(f75713K);
        }
        this.f75720G = new TrackOutput[this.f75724c.size()];
        while (i4 < this.f75720G.length) {
            TrackOutput trackOutputTrack = this.f75718E.track(i5, 3);
            trackOutputTrack.mo69332d((Format) this.f75724c.get(i4));
            this.f75720G[i4] = trackOutputTrack;
            i4++;
            i5++;
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m69678k(Track track) {
        long[] jArr;
        long[] jArr2 = track.f75813h;
        if (jArr2 == null || jArr2.length != 1 || (jArr = track.f75814i) == null) {
            return false;
        }
        long j3 = jArr2[0];
        return j3 == 0 || Util.m73986O0(j3 + jArr[0], 1000000L, track.f75809d) >= track.f75810e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Extractor[] m69679l() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    /* JADX INFO: renamed from: n */
    private void m69680n(Atom.ContainerAtom containerAtom) throws ParserException {
        int i3 = containerAtom.f75662a;
        if (i3 == 1836019574) {
            m69684r(containerAtom);
        } else if (i3 == 1836019558) {
            m69683q(containerAtom);
        } else {
            if (this.f75734m.isEmpty()) {
                return;
            }
            ((Atom.ContainerAtom) this.f75734m.peek()).m69610d(containerAtom);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m69681o(ParsableByteArray parsableByteArray) {
        long jM73986O0;
        String str;
        long jM73986O1;
        String str2;
        long jM73842J;
        long jM73940a;
        if (this.f75719F.length == 0) {
            return;
        }
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        if (iM69609c == 0) {
            String str3 = (String) Assertions.m73586e(parsableByteArray.m73834B());
            String str4 = (String) Assertions.m73586e(parsableByteArray.m73834B());
            long jM73842J2 = parsableByteArray.m73842J();
            jM73986O0 = Util.m73986O0(parsableByteArray.m73842J(), 1000000L, jM73842J2);
            long j3 = this.f75746y;
            long j4 = j3 != C16907C.TIME_UNSET ? j3 + jM73986O0 : -9223372036854775807L;
            str = str3;
            jM73986O1 = Util.m73986O0(parsableByteArray.m73842J(), 1000L, jM73842J2);
            str2 = str4;
            jM73842J = parsableByteArray.m73842J();
            jM73940a = j4;
        } else {
            if (iM69609c != 1) {
                Log.m73742i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM69609c);
                return;
            }
            long jM73842J3 = parsableByteArray.m73842J();
            jM73940a = Util.m73986O0(parsableByteArray.m73845M(), 1000000L, jM73842J3);
            long jM73986O2 = Util.m73986O0(parsableByteArray.m73842J(), 1000L, jM73842J3);
            long jM73842J4 = parsableByteArray.m73842J();
            str = (String) Assertions.m73586e(parsableByteArray.m73834B());
            jM73986O1 = jM73986O2;
            jM73842J = jM73842J4;
            str2 = (String) Assertions.m73586e(parsableByteArray.m73834B());
            jM73986O0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[parsableByteArray.m73855a()];
        parsableByteArray.m73864l(bArr, 0, parsableByteArray.m73855a());
        ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f75732k.m70295a(new EventMessage(str, str2, jM73986O1, jM73842J, bArr)));
        int iM73855a = parsableByteArray2.m73855a();
        for (TrackOutput trackOutput : this.f75719F) {
            parsableByteArray2.m73853U(0);
            trackOutput.mo69331c(parsableByteArray2, iM73855a);
        }
        if (jM73940a == C16907C.TIME_UNSET) {
            this.f75735n.addLast(new MetadataSampleInfo(jM73986O0, true, iM73855a));
            this.f75743v += iM73855a;
            return;
        }
        if (!this.f75735n.isEmpty()) {
            this.f75735n.addLast(new MetadataSampleInfo(jM73940a, false, iM73855a));
            this.f75743v += iM73855a;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.f75731j;
        if (timestampAdjuster != null && !timestampAdjuster.m73945f()) {
            this.f75735n.addLast(new MetadataSampleInfo(jM73940a, false, iM73855a));
            this.f75743v += iM73855a;
            return;
        }
        TimestampAdjuster timestampAdjuster2 = this.f75731j;
        if (timestampAdjuster2 != null) {
            jM73940a = timestampAdjuster2.m73940a(jM73940a);
        }
        for (TrackOutput trackOutput2 : this.f75719F) {
            trackOutput2.mo69333e(jM73940a, 1, iM73855a, 0, null);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m69682p(Atom.LeafAtom leafAtom, long j3) throws ParserException {
        if (!this.f75734m.isEmpty()) {
            ((Atom.ContainerAtom) this.f75734m.peek()).m69611e(leafAtom);
            return;
        }
        int i3 = leafAtom.f75662a;
        if (i3 != 1936286840) {
            if (i3 == 1701671783) {
                m69681o(leafAtom.f75666b);
            }
        } else {
            Pair pairM69656A = m69656A(leafAtom.f75666b, j3);
            this.f75746y = ((Long) pairM69656A.first).longValue();
            this.f75718E.mo69328e((SeekMap) pairM69656A.second);
            this.f75721H = true;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m69683q(Atom.ContainerAtom containerAtom) throws ParserException {
        m69687u(containerAtom, this.f75725d, this.f75723b != null, this.f75722a, this.f75729h);
        DrmInitData drmInitDataM69675h = m69675h(containerAtom.f75664c);
        if (drmInitDataM69675h != null) {
            int size = this.f75725d.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((TrackBundle) this.f75725d.valueAt(i3)).m69707n(drmInitDataM69675h);
            }
        }
        if (this.f75744w != C16907C.TIME_UNSET) {
            int size2 = this.f75725d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ((TrackBundle) this.f75725d.valueAt(i4)).m69705l(this.f75744w);
            }
            this.f75744w = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m69684r(Atom.ContainerAtom containerAtom) {
        int i3 = 0;
        Assertions.m73589h(this.f75723b == null, "Unexpected moov box.");
        DrmInitData drmInitDataM69675h = m69675h(containerAtom.f75664c);
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m73586e(containerAtom.m69612f(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = containerAtom2.f75664c.size();
        long jM69686t = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom2.f75664c.get(i4);
            int i5 = leafAtom.f75662a;
            if (i5 == 1953654136) {
                Pair pairM69660E = m69660E(leafAtom.f75666b);
                sparseArray.put(((Integer) pairM69660E.first).intValue(), (DefaultSampleValues) pairM69660E.second);
            } else if (i5 == 1835362404) {
                jM69686t = m69686t(leafAtom.f75666b);
            }
        }
        List listM69615B = AtomParsers.m69615B(containerAtom, new GaplessInfoHolder(), jM69686t, drmInitDataM69675h, (this.f75722a & 16) != 0, false, new Function() { // from class: com.google.android.exoplayer2.extractor.mp4.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.f75848b.m69693m((Track) obj);
            }
        });
        int size2 = listM69615B.size();
        if (this.f75725d.size() != 0) {
            Assertions.m73588g(this.f75725d.size() == size2);
            while (i3 < size2) {
                TrackSampleTable trackSampleTable = (TrackSampleTable) listM69615B.get(i3);
                Track track = trackSampleTable.f75840a;
                ((TrackBundle) this.f75725d.get(track.f75806a)).m69703j(trackSampleTable, m69674g(sparseArray, track.f75806a));
                i3++;
            }
            return;
        }
        while (i3 < size2) {
            TrackSampleTable trackSampleTable2 = (TrackSampleTable) listM69615B.get(i3);
            Track track2 = trackSampleTable2.f75840a;
            this.f75725d.put(track2.f75806a, new TrackBundle(this.f75718E.track(i3, track2.f75807b), trackSampleTable2, m69674g(sparseArray, track2.f75806a)));
            this.f75745x = Math.max(this.f75745x, track2.f75810e);
            i3++;
        }
        this.f75718E.endTracks();
    }

    /* JADX INFO: renamed from: s */
    private void m69685s(long j3) {
        while (!this.f75735n.isEmpty()) {
            MetadataSampleInfo metadataSampleInfo = (MetadataSampleInfo) this.f75735n.removeFirst();
            this.f75743v -= metadataSampleInfo.f75750c;
            long jM73940a = metadataSampleInfo.f75748a;
            if (metadataSampleInfo.f75749b) {
                jM73940a += j3;
            }
            TimestampAdjuster timestampAdjuster = this.f75731j;
            if (timestampAdjuster != null) {
                jM73940a = timestampAdjuster.m73940a(jM73940a);
            }
            for (TrackOutput trackOutput : this.f75719F) {
                trackOutput.mo69333e(jM73940a, 1, metadataSampleInfo.f75750c, this.f75743v, null);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static long m69686t(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(8);
        return Atom.m69609c(parsableByteArray.m73868q()) == 0 ? parsableByteArray.m73842J() : parsableByteArray.m73845M();
    }

    /* JADX INFO: renamed from: u */
    private static void m69687u(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws ParserException {
        int size = containerAtom.f75665d.size();
        for (int i4 = 0; i4 < size; i4++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f75665d.get(i4);
            if (containerAtom2.f75662a == 1953653094) {
                m69659D(containerAtom2, sparseArray, z2, i3, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private static void m69688v(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m73853U(8);
        int iM73868q = parsableByteArray.m73868q();
        if ((Atom.m69608b(iM73868q) & 1) == 1) {
            parsableByteArray.m73854V(8);
        }
        int iM73844L = parsableByteArray.m73844L();
        if (iM73844L == 1) {
            trackFragment.f75825d += Atom.m69609c(iM73868q) == 0 ? parsableByteArray.m73842J() : parsableByteArray.m73845M();
        } else {
            throw ParserException.m67974a("Unexpected saio entry count: " + iM73844L, null);
        }
    }

    /* JADX INFO: renamed from: w */
    private static void m69689w(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        int i3;
        int i4 = trackEncryptionBox.f75820d;
        parsableByteArray.m73853U(8);
        if ((Atom.m69608b(parsableByteArray.m73868q()) & 1) == 1) {
            parsableByteArray.m73854V(8);
        }
        int iM73840H = parsableByteArray.m73840H();
        int iM73844L = parsableByteArray.m73844L();
        if (iM73844L > trackFragment.f75827f) {
            throw ParserException.m67974a("Saiz sample count " + iM73844L + " is greater than fragment sample count" + trackFragment.f75827f, null);
        }
        if (iM73840H == 0) {
            boolean[] zArr = trackFragment.f75834m;
            i3 = 0;
            for (int i5 = 0; i5 < iM73844L; i5++) {
                int iM73840H2 = parsableByteArray.m73840H();
                i3 += iM73840H2;
                zArr[i5] = iM73840H2 > i4;
            }
        } else {
            i3 = iM73840H * iM73844L;
            Arrays.fill(trackFragment.f75834m, 0, iM73844L, iM73840H > i4);
        }
        Arrays.fill(trackFragment.f75834m, iM73844L, trackFragment.f75827f, false);
        if (i3 > 0) {
            trackFragment.m69770d(i3);
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m69690x(Atom.ContainerAtom containerAtom, String str, TrackFragment trackFragment) throws ParserException {
        byte[] bArr = null;
        ParsableByteArray parsableByteArray = null;
        ParsableByteArray parsableByteArray2 = null;
        for (int i3 = 0; i3 < containerAtom.f75664c.size(); i3++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f75664c.get(i3);
            ParsableByteArray parsableByteArray3 = leafAtom.f75666b;
            int i4 = leafAtom.f75662a;
            if (i4 == 1935828848) {
                parsableByteArray3.m73853U(12);
                if (parsableByteArray3.m73868q() == 1936025959) {
                    parsableByteArray = parsableByteArray3;
                }
            } else if (i4 == 1936158820) {
                parsableByteArray3.m73853U(12);
                if (parsableByteArray3.m73868q() == 1936025959) {
                    parsableByteArray2 = parsableByteArray3;
                }
            }
        }
        if (parsableByteArray == null || parsableByteArray2 == null) {
            return;
        }
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        parsableByteArray.m73854V(4);
        if (iM69609c == 1) {
            parsableByteArray.m73854V(4);
        }
        if (parsableByteArray.m73868q() != 1) {
            throw ParserException.m67978e("Entry count in sbgp != 1 (unsupported).");
        }
        parsableByteArray2.m73853U(8);
        int iM69609c2 = Atom.m69609c(parsableByteArray2.m73868q());
        parsableByteArray2.m73854V(4);
        if (iM69609c2 == 1) {
            if (parsableByteArray2.m73842J() == 0) {
                throw ParserException.m67978e("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM69609c2 >= 2) {
            parsableByteArray2.m73854V(4);
        }
        if (parsableByteArray2.m73842J() != 1) {
            throw ParserException.m67978e("Entry count in sgpd != 1 (unsupported).");
        }
        parsableByteArray2.m73854V(1);
        int iM73840H = parsableByteArray2.m73840H();
        int i5 = (iM73840H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i6 = iM73840H & 15;
        boolean z2 = parsableByteArray2.m73840H() == 1;
        if (z2) {
            int iM73840H2 = parsableByteArray2.m73840H();
            byte[] bArr2 = new byte[16];
            parsableByteArray2.m73864l(bArr2, 0, 16);
            if (iM73840H2 == 0) {
                int iM73840H3 = parsableByteArray2.m73840H();
                bArr = new byte[iM73840H3];
                parsableByteArray2.m73864l(bArr, 0, iM73840H3);
            }
            trackFragment.f75833l = true;
            trackFragment.f75835n = new TrackEncryptionBox(z2, str, iM73840H2, bArr2, i5, i6, bArr);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m69691y(ParsableByteArray parsableByteArray, int i3, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m73853U(i3 + 8);
        int iM69608b = Atom.m69608b(parsableByteArray.m73868q());
        if ((iM69608b & 1) != 0) {
            throw ParserException.m67978e("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iM69608b & 2) != 0;
        int iM73844L = parsableByteArray.m73844L();
        if (iM73844L == 0) {
            Arrays.fill(trackFragment.f75834m, 0, trackFragment.f75827f, false);
            return;
        }
        if (iM73844L == trackFragment.f75827f) {
            Arrays.fill(trackFragment.f75834m, 0, iM73844L, z2);
            trackFragment.m69770d(parsableByteArray.m73855a());
            trackFragment.m69768b(parsableByteArray);
        } else {
            throw ParserException.m67974a("Senc sample count " + iM73844L + " is different from fragment sample count" + trackFragment.f75827f, null);
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m69692z(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        m69691y(parsableByteArray, 0, trackFragment);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75718E = extractorOutput;
        m69673f();
        m69677j();
        Track track = this.f75723b;
        if (track != null) {
            this.f75725d.put(0, new TrackBundle(extractorOutput.track(0, track.f75807b), new TrackSampleTable(this.f75723b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this.f75718E.endTracks();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return Sniffer.m69762b(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        while (true) {
            int i3 = this.f75737p;
            if (i3 != 0) {
                if (i3 == 1) {
                    m69666K(extractorInput);
                } else if (i3 == 2) {
                    m69667L(extractorInput);
                } else if (m69668M(extractorInput)) {
                    return 0;
                }
            } else if (!m69665J(extractorInput)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    protected Track m69693m(Track track) {
        return track;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        int size = this.f75725d.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TrackBundle) this.f75725d.valueAt(i3)).m69704k();
        }
        this.f75735n.clear();
        this.f75743v = 0;
        this.f75744w = j4;
        this.f75734m.clear();
        m69673f();
    }
}
