package androidx.media3.extractor.mp4;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.emsg.EventMessageEncoder;
import com.applovin.exoplayer2.common.base.Ascii;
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

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public class FragmentedMp4Extractor implements Extractor {

    /* JADX INFO: renamed from: I */
    public static final ExtractorsFactory f44618I = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FragmentedMp4Extractor.m37745m();
        }
    };

    /* JADX INFO: renamed from: J */
    private static final byte[] f44619J = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: K */
    private static final Format f44620K = new Format.Builder().m31909i0(MimeTypes.APPLICATION_EMSG).m31882H();

    /* JADX INFO: renamed from: A */
    private int f44621A;

    /* JADX INFO: renamed from: B */
    private int f44622B;

    /* JADX INFO: renamed from: C */
    private int f44623C;

    /* JADX INFO: renamed from: D */
    private boolean f44624D;

    /* JADX INFO: renamed from: E */
    private ExtractorOutput f44625E;

    /* JADX INFO: renamed from: F */
    private TrackOutput[] f44626F;

    /* JADX INFO: renamed from: G */
    private TrackOutput[] f44627G;

    /* JADX INFO: renamed from: H */
    private boolean f44628H;

    /* JADX INFO: renamed from: a */
    private final int f44629a;

    /* JADX INFO: renamed from: b */
    private final Track f44630b;

    /* JADX INFO: renamed from: c */
    private final List f44631c;

    /* JADX INFO: renamed from: d */
    private final SparseArray f44632d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f44633e;

    /* JADX INFO: renamed from: f */
    private final ParsableByteArray f44634f;

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f44635g;

    /* JADX INFO: renamed from: h */
    private final byte[] f44636h;

    /* JADX INFO: renamed from: i */
    private final ParsableByteArray f44637i;

    /* JADX INFO: renamed from: j */
    private final TimestampAdjuster f44638j;

    /* JADX INFO: renamed from: k */
    private final EventMessageEncoder f44639k;

    /* JADX INFO: renamed from: l */
    private final ParsableByteArray f44640l;

    /* JADX INFO: renamed from: m */
    private final ArrayDeque f44641m;

    /* JADX INFO: renamed from: n */
    private final ArrayDeque f44642n;

    /* JADX INFO: renamed from: o */
    private final TrackOutput f44643o;

    /* JADX INFO: renamed from: p */
    private int f44644p;

    /* JADX INFO: renamed from: q */
    private int f44645q;

    /* JADX INFO: renamed from: r */
    private long f44646r;

    /* JADX INFO: renamed from: s */
    private int f44647s;

    /* JADX INFO: renamed from: t */
    private ParsableByteArray f44648t;

    /* JADX INFO: renamed from: u */
    private long f44649u;

    /* JADX INFO: renamed from: v */
    private int f44650v;

    /* JADX INFO: renamed from: w */
    private long f44651w;

    /* JADX INFO: renamed from: x */
    private long f44652x;

    /* JADX INFO: renamed from: y */
    private long f44653y;

    /* JADX INFO: renamed from: z */
    private TrackBundle f44654z;

    /* JADX INFO: loaded from: classes14.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class MetadataSampleInfo {

        /* JADX INFO: renamed from: a */
        public final long f44655a;

        /* JADX INFO: renamed from: b */
        public final boolean f44656b;

        /* JADX INFO: renamed from: c */
        public final int f44657c;

        public MetadataSampleInfo(long j3, boolean z2, int i3) {
            this.f44655a = j3;
            this.f44656b = z2;
            this.f44657c = i3;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class TrackBundle {

        /* JADX INFO: renamed from: a */
        public final TrackOutput f44658a;

        /* JADX INFO: renamed from: d */
        public TrackSampleTable f44661d;

        /* JADX INFO: renamed from: e */
        public DefaultSampleValues f44662e;

        /* JADX INFO: renamed from: f */
        public int f44663f;

        /* JADX INFO: renamed from: g */
        public int f44664g;

        /* JADX INFO: renamed from: h */
        public int f44665h;

        /* JADX INFO: renamed from: i */
        public int f44666i;

        /* JADX INFO: renamed from: l */
        private boolean f44669l;

        /* JADX INFO: renamed from: b */
        public final TrackFragment f44659b = new TrackFragment();

        /* JADX INFO: renamed from: c */
        public final ParsableByteArray f44660c = new ParsableByteArray();

        /* JADX INFO: renamed from: j */
        private final ParsableByteArray f44667j = new ParsableByteArray(1);

        /* JADX INFO: renamed from: k */
        private final ParsableByteArray f44668k = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f44658a = trackOutput;
            this.f44661d = trackSampleTable;
            this.f44662e = defaultSampleValues;
            m37768j(trackSampleTable, defaultSampleValues);
        }

        /* JADX INFO: renamed from: c */
        public int m37761c() {
            int i3;
            if (this.f44669l) {
                i3 = this.f44659b.f44740k[this.f44663f] ? 1 : 0;
            } else {
                i3 = this.f44661d.f44754g[this.f44663f];
            }
            return m37765g() != null ? i3 | 1073741824 : i3;
        }

        /* JADX INFO: renamed from: d */
        public long m37762d() {
            return !this.f44669l ? this.f44661d.f44750c[this.f44663f] : this.f44659b.f44736g[this.f44665h];
        }

        /* JADX INFO: renamed from: e */
        public long m37763e() {
            return !this.f44669l ? this.f44661d.f44753f[this.f44663f] : this.f44659b.m37834c(this.f44663f);
        }

        /* JADX INFO: renamed from: f */
        public int m37764f() {
            return !this.f44669l ? this.f44661d.f44751d[this.f44663f] : this.f44659b.f44738i[this.f44663f];
        }

        /* JADX INFO: renamed from: g */
        public TrackEncryptionBox m37765g() {
            if (!this.f44669l) {
                return null;
            }
            int i3 = ((DefaultSampleValues) Util.m32999i(this.f44659b.f44730a)).f44608a;
            TrackEncryptionBox trackEncryptionBoxM37830a = this.f44659b.f44743n;
            if (trackEncryptionBoxM37830a == null) {
                trackEncryptionBoxM37830a = this.f44661d.f44748a.m37830a(i3);
            }
            if (trackEncryptionBoxM37830a == null || !trackEncryptionBoxM37830a.f44725a) {
                return null;
            }
            return trackEncryptionBoxM37830a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m37766h() {
            this.f44663f++;
            if (!this.f44669l) {
                return false;
            }
            int i3 = this.f44664g + 1;
            this.f44664g = i3;
            int[] iArr = this.f44659b.f44737h;
            int i4 = this.f44665h;
            if (i3 != iArr[i4]) {
                return true;
            }
            this.f44665h = i4 + 1;
            this.f44664g = 0;
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int m37767i(int i3, int i4) {
            ParsableByteArray parsableByteArray;
            TrackEncryptionBox trackEncryptionBoxM37765g = m37765g();
            if (trackEncryptionBoxM37765g == null) {
                return 0;
            }
            int length = trackEncryptionBoxM37765g.f44728d;
            if (length != 0) {
                parsableByteArray = this.f44659b.f44744o;
            } else {
                byte[] bArr = (byte[]) Util.m32999i(trackEncryptionBoxM37765g.f44729e);
                this.f44668k.m32850S(bArr, bArr.length);
                ParsableByteArray parsableByteArray2 = this.f44668k;
                length = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean zM37838g = this.f44659b.m37838g(this.f44663f);
            boolean z2 = zM37838g || i4 != 0;
            this.f44667j.m32857e()[0] = (byte) ((z2 ? 128 : 0) | length);
            this.f44667j.m32852U(0);
            this.f44658a.mo35220a(this.f44667j, 1, 1);
            this.f44658a.mo35220a(parsableByteArray, length, 1);
            if (!z2) {
                return length + 1;
            }
            if (!zM37838g) {
                this.f44660c.m32848Q(8);
                byte[] bArrM32857e = this.f44660c.m32857e();
                bArrM32857e[0] = 0;
                bArrM32857e[1] = 1;
                bArrM32857e[2] = (byte) ((i4 >> 8) & 255);
                bArrM32857e[3] = (byte) (i4 & 255);
                bArrM32857e[4] = (byte) ((i3 >> 24) & 255);
                bArrM32857e[5] = (byte) ((i3 >> 16) & 255);
                bArrM32857e[6] = (byte) ((i3 >> 8) & 255);
                bArrM32857e[7] = (byte) (i3 & 255);
                this.f44658a.mo35220a(this.f44660c, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray3 = this.f44659b.f44744o;
            int iM32845N = parsableByteArray3.m32845N();
            parsableByteArray3.m32853V(-2);
            int i5 = (iM32845N * 6) + 2;
            if (i4 != 0) {
                this.f44660c.m32848Q(i5);
                byte[] bArrM32857e2 = this.f44660c.m32857e();
                parsableByteArray3.m32863l(bArrM32857e2, 0, i5);
                int i6 = (((bArrM32857e2[2] & 255) << 8) | (bArrM32857e2[3] & 255)) + i4;
                bArrM32857e2[2] = (byte) ((i6 >> 8) & 255);
                bArrM32857e2[3] = (byte) (i6 & 255);
                parsableByteArray3 = this.f44660c;
            }
            this.f44658a.mo35220a(parsableByteArray3, i5, 1);
            return length + 1 + i5;
        }

        /* JADX INFO: renamed from: j */
        public void m37768j(TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f44661d = trackSampleTable;
            this.f44662e = defaultSampleValues;
            this.f44658a.mo35223d(trackSampleTable.f44748a.f44719f);
            m37769k();
        }

        /* JADX INFO: renamed from: k */
        public void m37769k() {
            this.f44659b.m37837f();
            this.f44663f = 0;
            this.f44665h = 0;
            this.f44664g = 0;
            this.f44666i = 0;
            this.f44669l = false;
        }

        /* JADX INFO: renamed from: l */
        public void m37770l(long j3) {
            int i3 = this.f44663f;
            while (true) {
                TrackFragment trackFragment = this.f44659b;
                if (i3 >= trackFragment.f44735f || trackFragment.m37834c(i3) > j3) {
                    return;
                }
                if (this.f44659b.f44740k[i3]) {
                    this.f44666i = i3;
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: m */
        public void m37771m() {
            TrackEncryptionBox trackEncryptionBoxM37765g = m37765g();
            if (trackEncryptionBoxM37765g == null) {
                return;
            }
            ParsableByteArray parsableByteArray = this.f44659b.f44744o;
            int i3 = trackEncryptionBoxM37765g.f44728d;
            if (i3 != 0) {
                parsableByteArray.m32853V(i3);
            }
            if (this.f44659b.m37838g(this.f44663f)) {
                parsableByteArray.m32853V(parsableByteArray.m32845N() * 6);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m37772n(DrmInitData drmInitData) {
            TrackEncryptionBox trackEncryptionBoxM37830a = this.f44661d.f44748a.m37830a(((DefaultSampleValues) Util.m32999i(this.f44659b.f44730a)).f44608a);
            this.f44658a.mo35223d(this.f44661d.f44748a.f44719f.m31843b().m31891Q(drmInitData.m31817c(trackEncryptionBoxM37830a != null ? trackEncryptionBoxM37830a.f44726b : null)).m31882H());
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

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster, Track track, List list) {
        this(i3, timestampAdjuster, track, list, null);
    }

    public FragmentedMp4Extractor(int i3, TimestampAdjuster timestampAdjuster, Track track, List list, TrackOutput trackOutput) {
        this.f44629a = i3;
        this.f44638j = timestampAdjuster;
        this.f44630b = track;
        this.f44631c = Collections.unmodifiableList(list);
        this.f44643o = trackOutput;
        this.f44639k = new EventMessageEncoder();
        this.f44640l = new ParsableByteArray(16);
        this.f44633e = new ParsableByteArray(NalUnitUtil.f39981a);
        this.f44634f = new ParsableByteArray(5);
        this.f44635g = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.f44636h = bArr;
        this.f44637i = new ParsableByteArray(bArr);
        this.f44641m = new ArrayDeque();
        this.f44642n = new ArrayDeque();
        this.f44632d = new SparseArray();
        this.f44652x = C16907C.TIME_UNSET;
        this.f44651w = C16907C.TIME_UNSET;
        this.f44653y = C16907C.TIME_UNSET;
        this.f44625E = ExtractorOutput.f44029i8;
        this.f44626F = new TrackOutput[0];
        this.f44627G = new TrackOutput[0];
    }

    /* JADX INFO: renamed from: A */
    private static void m37721A(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        m37757z(parsableByteArray, 0, trackFragment);
    }

    /* JADX INFO: renamed from: B */
    private static Pair m37722B(ParsableByteArray parsableByteArray, long j3) throws ParserException {
        long jM32844M;
        long jM32844M2;
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        parsableByteArray.m32853V(4);
        long jM32841J = parsableByteArray.m32841J();
        if (iM37674c == 0) {
            jM32844M = parsableByteArray.m32841J();
            jM32844M2 = parsableByteArray.m32841J();
        } else {
            jM32844M = parsableByteArray.m32844M();
            jM32844M2 = parsableByteArray.m32844M();
        }
        long j4 = jM32844M;
        long j5 = j3 + jM32844M2;
        long jM32960S0 = Util.m32960S0(j4, 1000000L, jM32841J);
        parsableByteArray.m32853V(2);
        int iM32845N = parsableByteArray.m32845N();
        int[] iArr = new int[iM32845N];
        long[] jArr = new long[iM32845N];
        long[] jArr2 = new long[iM32845N];
        long[] jArr3 = new long[iM32845N];
        long j6 = j4;
        long j7 = jM32960S0;
        int i3 = 0;
        while (i3 < iM32845N) {
            int iM32867q = parsableByteArray.m32867q();
            if ((iM32867q & Integer.MIN_VALUE) != 0) {
                throw ParserException.m32133a("Unhandled indirect reference", null);
            }
            long jM32841J2 = parsableByteArray.m32841J();
            iArr[i3] = iM32867q & Integer.MAX_VALUE;
            jArr[i3] = j5;
            jArr3[i3] = j7;
            long j8 = j6 + jM32841J2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i4 = iM32845N;
            int[] iArr2 = iArr;
            long jM32960S1 = Util.m32960S0(j8, 1000000L, jM32841J);
            jArr4[i3] = jM32960S1 - jArr5[i3];
            parsableByteArray.m32853V(4);
            j5 += (long) iArr2[i3];
            i3++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iM32845N = i4;
            j6 = j8;
            j7 = jM32960S1;
        }
        return Pair.create(Long.valueOf(jM32960S0), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: C */
    private static long m37723C(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(8);
        return Atom.m37674c(parsableByteArray.m32867q()) == 1 ? parsableByteArray.m32844M() : parsableByteArray.m32841J();
    }

    /* JADX INFO: renamed from: D */
    private static TrackBundle m37724D(ParsableByteArray parsableByteArray, SparseArray sparseArray, boolean z2) {
        parsableByteArray.m32852U(8);
        int iM37673b = Atom.m37673b(parsableByteArray.m32867q());
        TrackBundle trackBundle = (TrackBundle) (z2 ? sparseArray.valueAt(0) : sparseArray.get(parsableByteArray.m32867q()));
        if (trackBundle == null) {
            return null;
        }
        if ((iM37673b & 1) != 0) {
            long jM32844M = parsableByteArray.m32844M();
            TrackFragment trackFragment = trackBundle.f44659b;
            trackFragment.f44732c = jM32844M;
            trackFragment.f44733d = jM32844M;
        }
        DefaultSampleValues defaultSampleValues = trackBundle.f44662e;
        trackBundle.f44659b.f44730a = new DefaultSampleValues((iM37673b & 2) != 0 ? parsableByteArray.m32867q() - 1 : defaultSampleValues.f44608a, (iM37673b & 8) != 0 ? parsableByteArray.m32867q() : defaultSampleValues.f44609b, (iM37673b & 16) != 0 ? parsableByteArray.m32867q() : defaultSampleValues.f44610c, (iM37673b & 32) != 0 ? parsableByteArray.m32867q() : defaultSampleValues.f44611d);
        return trackBundle;
    }

    /* JADX INFO: renamed from: E */
    private static void m37725E(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws ParserException {
        TrackBundle trackBundleM37724D = m37724D(((Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1952868452))).f44578b, sparseArray, z2);
        if (trackBundleM37724D == null) {
            return;
        }
        TrackFragment trackFragment = trackBundleM37724D.f44659b;
        long j3 = trackFragment.f44746q;
        boolean z3 = trackFragment.f44747r;
        trackBundleM37724D.m37769k();
        trackBundleM37724D.f44669l = true;
        Atom.LeafAtom leafAtomM37678g = containerAtom.m37678g(1952867444);
        if (leafAtomM37678g == null || (i3 & 2) != 0) {
            trackFragment.f44746q = j3;
            trackFragment.f44747r = z3;
        } else {
            trackFragment.f44746q = m37723C(leafAtomM37678g.f44578b);
            trackFragment.f44747r = true;
        }
        m37728H(containerAtom, trackBundleM37724D, i3);
        TrackEncryptionBox trackEncryptionBoxM37830a = trackBundleM37724D.f44661d.f44748a.m37830a(((DefaultSampleValues) Assertions.m32644e(trackFragment.f44730a)).f44608a);
        Atom.LeafAtom leafAtomM37678g2 = containerAtom.m37678g(1935763834);
        if (leafAtomM37678g2 != null) {
            m37755x((TrackEncryptionBox) Assertions.m32644e(trackEncryptionBoxM37830a), leafAtomM37678g2.f44578b, trackFragment);
        }
        Atom.LeafAtom leafAtomM37678g3 = containerAtom.m37678g(1935763823);
        if (leafAtomM37678g3 != null) {
            m37754w(leafAtomM37678g3.f44578b, trackFragment);
        }
        Atom.LeafAtom leafAtomM37678g4 = containerAtom.m37678g(1936027235);
        if (leafAtomM37678g4 != null) {
            m37721A(leafAtomM37678g4.f44578b, trackFragment);
        }
        m37756y(containerAtom, trackEncryptionBoxM37830a != null ? trackEncryptionBoxM37830a.f44726b : null, trackFragment);
        int size = containerAtom.f44576c.size();
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f44576c.get(i4);
            if (leafAtom.f44574a == 1970628964) {
                m37729I(leafAtom.f44578b, trackFragment, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private static Pair m37726F(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(12);
        return Pair.create(Integer.valueOf(parsableByteArray.m32867q()), new DefaultSampleValues(parsableByteArray.m32867q() - 1, parsableByteArray.m32867q(), parsableByteArray.m32867q(), parsableByteArray.m32867q()));
    }

    /* JADX INFO: renamed from: G */
    private static int m37727G(TrackBundle trackBundle, int i3, int i4, ParsableByteArray parsableByteArray, int i5) throws ParserException {
        int iM32867q;
        TrackBundle trackBundle2 = trackBundle;
        parsableByteArray.m32852U(8);
        int iM37673b = Atom.m37673b(parsableByteArray.m32867q());
        Track track = trackBundle2.f44661d.f44748a;
        TrackFragment trackFragment = trackBundle2.f44659b;
        DefaultSampleValues defaultSampleValues = (DefaultSampleValues) Util.m32999i(trackFragment.f44730a);
        trackFragment.f44737h[i3] = parsableByteArray.m32843L();
        long[] jArr = trackFragment.f44736g;
        long j3 = trackFragment.f44732c;
        jArr[i3] = j3;
        if ((iM37673b & 1) != 0) {
            jArr[i3] = j3 + ((long) parsableByteArray.m32867q());
        }
        boolean z2 = (iM37673b & 4) != 0;
        int iM32867q2 = defaultSampleValues.f44611d;
        if (z2) {
            iM32867q2 = parsableByteArray.m32867q();
        }
        boolean z3 = (iM37673b & 256) != 0;
        boolean z4 = (iM37673b & 512) != 0;
        boolean z5 = (iM37673b & 1024) != 0;
        boolean z6 = (iM37673b & C13781a.f101803n) != 0;
        long j4 = m37744l(track) ? ((long[]) Util.m32999i(track.f44722i))[0] : 0L;
        int[] iArr = trackFragment.f44738i;
        long[] jArr2 = trackFragment.f44739j;
        boolean[] zArr = trackFragment.f44740k;
        int i6 = iM32867q2;
        boolean z7 = track.f44715b == 2 && (i4 & 1) != 0;
        int i7 = i5 + trackFragment.f44737h[i3];
        boolean z8 = z7;
        long j5 = track.f44716c;
        long j6 = trackFragment.f44746q;
        int i8 = i5;
        while (i8 < i7) {
            int iM37738f = m37738f(z3 ? parsableByteArray.m32867q() : defaultSampleValues.f44609b);
            int iM37738f2 = m37738f(z4 ? parsableByteArray.m32867q() : defaultSampleValues.f44610c);
            if (z5) {
                iM32867q = parsableByteArray.m32867q();
            } else {
                iM32867q = (i8 == 0 && z2) ? i6 : defaultSampleValues.f44611d;
            }
            long jM32960S0 = Util.m32960S0((((long) (z6 ? parsableByteArray.m32867q() : 0)) + j6) - j4, 1000000L, j5);
            jArr2[i8] = jM32960S0;
            if (!trackFragment.f44747r) {
                jArr2[i8] = jM32960S0 + trackBundle2.f44661d.f44755h;
            }
            iArr[i8] = iM37738f2;
            zArr[i8] = ((iM32867q >> 16) & 1) == 0 && (!z8 || i8 == 0);
            j6 += (long) iM37738f;
            i8++;
            trackBundle2 = trackBundle;
            z3 = z3;
            z2 = z2;
            z6 = z6;
            z4 = z4;
            z5 = z5;
        }
        trackFragment.f44746q = j6;
        return i7;
    }

    /* JADX INFO: renamed from: H */
    private static void m37728H(Atom.ContainerAtom containerAtom, TrackBundle trackBundle, int i3) throws ParserException {
        List list = containerAtom.f44576c;
        int size = list.size();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i6);
            if (leafAtom.f44574a == 1953658222) {
                ParsableByteArray parsableByteArray = leafAtom.f44578b;
                parsableByteArray.m32852U(12);
                int iM32843L = parsableByteArray.m32843L();
                if (iM32843L > 0) {
                    i5 += iM32843L;
                    i4++;
                }
            }
        }
        trackBundle.f44665h = 0;
        trackBundle.f44664g = 0;
        trackBundle.f44663f = 0;
        trackBundle.f44659b.m37836e(i4, i5);
        int i7 = 0;
        int iM37727G = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Atom.LeafAtom leafAtom2 = (Atom.LeafAtom) list.get(i8);
            if (leafAtom2.f44574a == 1953658222) {
                iM37727G = m37727G(trackBundle, i7, i3, leafAtom2.f44578b, iM37727G);
                i7++;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private static void m37729I(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] bArr) throws ParserException {
        parsableByteArray.m32852U(8);
        parsableByteArray.m32863l(bArr, 0, 16);
        if (Arrays.equals(bArr, f44619J)) {
            m37757z(parsableByteArray, 16, trackFragment);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m37730J(long j3) throws ParserException {
        while (!this.f44641m.isEmpty() && ((Atom.ContainerAtom) this.f44641m.peek()).f44575b == j3) {
            m37746o((Atom.ContainerAtom) this.f44641m.pop());
        }
        m37739g();
    }

    /* JADX INFO: renamed from: K */
    private boolean m37731K(ExtractorInput extractorInput) throws ParserException {
        if (this.f44647s == 0) {
            if (!extractorInput.readFully(this.f44640l.m32857e(), 0, 8, true)) {
                return false;
            }
            this.f44647s = 8;
            this.f44640l.m32852U(0);
            this.f44646r = this.f44640l.m32841J();
            this.f44645q = this.f44640l.m32867q();
        }
        long j3 = this.f44646r;
        if (j3 == 1) {
            extractorInput.readFully(this.f44640l.m32857e(), 8, 8);
            this.f44647s += 8;
            this.f44646r = this.f44640l.m32844M();
        } else if (j3 == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && !this.f44641m.isEmpty()) {
                length = ((Atom.ContainerAtom) this.f44641m.peek()).f44575b;
            }
            if (length != -1) {
                this.f44646r = (length - extractorInput.getPosition()) + ((long) this.f44647s);
            }
        }
        if (this.f44646r < this.f44647s) {
            throw ParserException.m32136d("Atom size less than header length (unsupported).");
        }
        long position = extractorInput.getPosition() - ((long) this.f44647s);
        int i3 = this.f44645q;
        if ((i3 == 1836019558 || i3 == 1835295092) && !this.f44628H) {
            this.f44625E.mo35208c(new SeekMap.Unseekable(this.f44652x, position));
            this.f44628H = true;
        }
        if (this.f44645q == 1836019558) {
            int size = this.f44632d.size();
            for (int i4 = 0; i4 < size; i4++) {
                TrackFragment trackFragment = ((TrackBundle) this.f44632d.valueAt(i4)).f44659b;
                trackFragment.f44731b = position;
                trackFragment.f44733d = position;
                trackFragment.f44732c = position;
            }
        }
        int i5 = this.f44645q;
        if (i5 == 1835295092) {
            this.f44654z = null;
            this.f44649u = position + this.f44646r;
            this.f44644p = 2;
            return true;
        }
        if (m37735O(i5)) {
            long position2 = (extractorInput.getPosition() + this.f44646r) - 8;
            this.f44641m.push(new Atom.ContainerAtom(this.f44645q, position2));
            if (this.f44646r == this.f44647s) {
                m37730J(position2);
            } else {
                m37739g();
            }
        } else if (m37736P(this.f44645q)) {
            if (this.f44647s != 8) {
                throw ParserException.m32136d("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f44646r > 2147483647L) {
                throw ParserException.m32136d("Leaf atom with length > 2147483647 (unsupported).");
            }
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f44646r);
            System.arraycopy(this.f44640l.m32857e(), 0, parsableByteArray.m32857e(), 0, 8);
            this.f44648t = parsableByteArray;
            this.f44644p = 1;
        } else {
            if (this.f44646r > 2147483647L) {
                throw ParserException.m32136d("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f44648t = null;
            this.f44644p = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    private void m37732L(ExtractorInput extractorInput) throws ParserException {
        int i3 = ((int) this.f44646r) - this.f44647s;
        ParsableByteArray parsableByteArray = this.f44648t;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.m32857e(), 8, i3);
            m37748q(new Atom.LeafAtom(this.f44645q, parsableByteArray), extractorInput.getPosition());
        } else {
            extractorInput.skipFully(i3);
        }
        m37730J(extractorInput.getPosition());
    }

    /* JADX INFO: renamed from: M */
    private void m37733M(ExtractorInput extractorInput) throws ParserException {
        int size = this.f44632d.size();
        long j3 = Long.MAX_VALUE;
        TrackBundle trackBundle = null;
        for (int i3 = 0; i3 < size; i3++) {
            TrackFragment trackFragment = ((TrackBundle) this.f44632d.valueAt(i3)).f44659b;
            if (trackFragment.f44745p) {
                long j4 = trackFragment.f44733d;
                if (j4 < j3) {
                    trackBundle = (TrackBundle) this.f44632d.valueAt(i3);
                    j3 = j4;
                }
            }
        }
        if (trackBundle == null) {
            this.f44644p = 3;
            return;
        }
        int position = (int) (j3 - extractorInput.getPosition());
        if (position < 0) {
            throw ParserException.m32133a("Offset to encryption data was negative.", null);
        }
        extractorInput.skipFully(position);
        trackBundle.f44659b.m37833b(extractorInput);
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
    /* JADX INFO: renamed from: N */
    private boolean m37734N(ExtractorInput extractorInput) throws ParserException {
        int iMo35224e;
        TrackBundle trackBundleM37742j = this.f44654z;
        Throwable th = null;
        if (trackBundleM37742j == null) {
            trackBundleM37742j = m37742j(this.f44632d);
            if (trackBundleM37742j == null) {
                int position = (int) (this.f44649u - extractorInput.getPosition());
                if (position < 0) {
                    throw ParserException.m32133a("Offset to end of mdat was negative.", null);
                }
                extractorInput.skipFully(position);
                m37739g();
                return false;
            }
            int iM37762d = (int) (trackBundleM37742j.m37762d() - extractorInput.getPosition());
            if (iM37762d < 0) {
                Log.m32767i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM37762d = 0;
            }
            extractorInput.skipFully(iM37762d);
            this.f44654z = trackBundleM37742j;
        }
        int i3 = 4;
        int i4 = 1;
        if (this.f44644p == 3) {
            int iM37764f = trackBundleM37742j.m37764f();
            this.f44621A = iM37764f;
            if (trackBundleM37742j.f44663f < trackBundleM37742j.f44666i) {
                extractorInput.skipFully(iM37764f);
                trackBundleM37742j.m37771m();
                if (!trackBundleM37742j.m37766h()) {
                    this.f44654z = null;
                }
                this.f44644p = 3;
                return true;
            }
            if (trackBundleM37742j.f44661d.f44748a.f44720g == 1) {
                this.f44621A = iM37764f - 8;
                extractorInput.skipFully(8);
            }
            if ("audio/ac4".equals(trackBundleM37742j.f44661d.f44748a.f44719f.f38947n)) {
                this.f44622B = trackBundleM37742j.m37767i(this.f44621A, 7);
                Ac4Util.m37175a(this.f44621A, this.f44637i);
                trackBundleM37742j.f44658a.mo35221b(this.f44637i, 7);
                this.f44622B += 7;
            } else {
                this.f44622B = trackBundleM37742j.m37767i(this.f44621A, 0);
            }
            this.f44621A += this.f44622B;
            this.f44644p = 4;
            this.f44623C = 0;
        }
        Track track = trackBundleM37742j.f44661d.f44748a;
        TrackOutput trackOutput = trackBundleM37742j.f44658a;
        long jM37763e = trackBundleM37742j.m37763e();
        TimestampAdjuster timestampAdjuster = this.f44638j;
        if (timestampAdjuster != null) {
            jM37763e = timestampAdjuster.m32905a(jM37763e);
        }
        long j3 = jM37763e;
        if (track.f44723j == 0) {
            while (true) {
                int i5 = this.f44622B;
                int i6 = this.f44621A;
                if (i5 >= i6) {
                    break;
                }
                this.f44622B += trackOutput.mo35224e(extractorInput, i6 - i5, false);
            }
        } else {
            byte[] bArrM32857e = this.f44634f.m32857e();
            bArrM32857e[0] = 0;
            bArrM32857e[1] = 0;
            bArrM32857e[2] = 0;
            int i7 = track.f44723j;
            int i8 = i7 + 1;
            int i9 = 4 - i7;
            while (this.f44622B < this.f44621A) {
                int i10 = this.f44623C;
                if (i10 == 0) {
                    extractorInput.readFully(bArrM32857e, i9, i8);
                    this.f44634f.m32852U(0);
                    int iM32867q = this.f44634f.m32867q();
                    if (iM32867q < i4) {
                        throw ParserException.m32133a("Invalid NAL length", th);
                    }
                    this.f44623C = iM32867q - 1;
                    this.f44633e.m32852U(0);
                    trackOutput.mo35221b(this.f44633e, i3);
                    trackOutput.mo35221b(this.f44634f, i4);
                    this.f44624D = this.f44627G.length > 0 && NalUnitUtil.m33075g(track.f44719f.f38947n, bArrM32857e[i3]);
                    this.f44622B += 5;
                    this.f44621A += i9;
                } else {
                    if (this.f44624D) {
                        this.f44635g.m32848Q(i10);
                        extractorInput.readFully(this.f44635g.m32857e(), 0, this.f44623C);
                        trackOutput.mo35221b(this.f44635g, this.f44623C);
                        iMo35224e = this.f44623C;
                        int iM33085q = NalUnitUtil.m33085q(this.f44635g.m32857e(), this.f44635g.m32859g());
                        this.f44635g.m32852U("video/hevc".equals(track.f44719f.f38947n) ? 1 : 0);
                        this.f44635g.m32851T(iM33085q);
                        CeaUtil.m37223a(j3, this.f44635g, this.f44627G);
                    } else {
                        iMo35224e = trackOutput.mo35224e(extractorInput, i10, false);
                    }
                    this.f44622B += iMo35224e;
                    this.f44623C -= iMo35224e;
                    th = null;
                    i3 = 4;
                    i4 = 1;
                }
            }
        }
        int iM37761c = trackBundleM37742j.m37761c();
        TrackEncryptionBox trackEncryptionBoxM37765g = trackBundleM37742j.m37765g();
        trackOutput.mo35225f(j3, iM37761c, this.f44621A, 0, trackEncryptionBoxM37765g != null ? trackEncryptionBoxM37765g.f44727c : null);
        m37751t(j3);
        if (!trackBundleM37742j.m37766h()) {
            this.f44654z = null;
        }
        this.f44644p = 3;
        return true;
    }

    /* JADX INFO: renamed from: O */
    private static boolean m37735O(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1836019558 || i3 == 1953653094 || i3 == 1836475768 || i3 == 1701082227;
    }

    /* JADX INFO: renamed from: P */
    private static boolean m37736P(int i3) {
        return i3 == 1751411826 || i3 == 1835296868 || i3 == 1836476516 || i3 == 1936286840 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1668576371 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1937011571 || i3 == 1952867444 || i3 == 1952868452 || i3 == 1953196132 || i3 == 1953654136 || i3 == 1953658222 || i3 == 1886614376 || i3 == 1935763834 || i3 == 1935763823 || i3 == 1936027235 || i3 == 1970628964 || i3 == 1935828848 || i3 == 1936158820 || i3 == 1701606260 || i3 == 1835362404 || i3 == 1701671783;
    }

    /* JADX INFO: renamed from: f */
    private static int m37738f(int i3) throws ParserException {
        if (i3 >= 0) {
            return i3;
        }
        throw ParserException.m32133a("Unexpected negative value: " + i3, null);
    }

    /* JADX INFO: renamed from: g */
    private void m37739g() {
        this.f44644p = 0;
        this.f44647s = 0;
    }

    /* JADX INFO: renamed from: h */
    private DefaultSampleValues m37740h(SparseArray sparseArray, int i3) {
        return sparseArray.size() == 1 ? (DefaultSampleValues) sparseArray.valueAt(0) : (DefaultSampleValues) Assertions.m32644e((DefaultSampleValues) sparseArray.get(i3));
    }

    /* JADX INFO: renamed from: i */
    private static DrmInitData m37741i(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i3);
            if (leafAtom.f44574a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM32857e = leafAtom.f44578b.m32857e();
                UUID uuidM37814f = PsshAtomUtil.m37814f(bArrM32857e);
                if (uuidM37814f == null) {
                    Log.m32767i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM37814f, MimeTypes.VIDEO_MP4, bArrM32857e));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* JADX INFO: renamed from: j */
    private static TrackBundle m37742j(SparseArray sparseArray) {
        int size = sparseArray.size();
        TrackBundle trackBundle = null;
        long j3 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            TrackBundle trackBundle2 = (TrackBundle) sparseArray.valueAt(i3);
            if ((trackBundle2.f44669l || trackBundle2.f44663f != trackBundle2.f44661d.f44749b) && (!trackBundle2.f44669l || trackBundle2.f44665h != trackBundle2.f44659b.f44734e)) {
                long jM37762d = trackBundle2.m37762d();
                if (jM37762d < j3) {
                    trackBundle = trackBundle2;
                    j3 = jM37762d;
                }
            }
        }
        return trackBundle;
    }

    /* JADX INFO: renamed from: k */
    private void m37743k() {
        int i3;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.f44626F = trackOutputArr;
        TrackOutput trackOutput = this.f44643o;
        int i4 = 0;
        if (trackOutput != null) {
            trackOutputArr[0] = trackOutput;
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i5 = 100;
        if ((this.f44629a & 4) != 0) {
            trackOutputArr[i3] = this.f44625E.track(100, 5);
            i5 = 101;
            i3++;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.m32946L0(this.f44626F, i3);
        this.f44626F = trackOutputArr2;
        for (TrackOutput trackOutput2 : trackOutputArr2) {
            trackOutput2.mo35223d(f44620K);
        }
        this.f44627G = new TrackOutput[this.f44631c.size()];
        while (i4 < this.f44627G.length) {
            TrackOutput trackOutputTrack = this.f44625E.track(i5, 3);
            trackOutputTrack.mo35223d((Format) this.f44631c.get(i4));
            this.f44627G[i4] = trackOutputTrack;
            i4++;
            i5++;
        }
    }

    /* JADX INFO: renamed from: l */
    private static boolean m37744l(Track track) {
        long[] jArr;
        long[] jArr2 = track.f44721h;
        if (jArr2 == null || jArr2.length != 1 || (jArr = track.f44722i) == null) {
            return false;
        }
        long j3 = jArr2[0];
        return j3 == 0 || Util.m32960S0(j3 + jArr[0], 1000000L, track.f44717d) >= track.f44718e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Extractor[] m37745m() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    /* JADX INFO: renamed from: o */
    private void m37746o(Atom.ContainerAtom containerAtom) throws ParserException {
        int i3 = containerAtom.f44574a;
        if (i3 == 1836019574) {
            m37750s(containerAtom);
        } else if (i3 == 1836019558) {
            m37749r(containerAtom);
        } else {
            if (this.f44641m.isEmpty()) {
                return;
            }
            ((Atom.ContainerAtom) this.f44641m.peek()).m37675d(containerAtom);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m37747p(ParsableByteArray parsableByteArray) {
        long jM32960S0;
        String str;
        long jM32960S1;
        String str2;
        long jM32841J;
        long jM32905a;
        if (this.f44626F.length == 0) {
            return;
        }
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        if (iM37674c == 0) {
            String str3 = (String) Assertions.m32644e(parsableByteArray.m32833B());
            String str4 = (String) Assertions.m32644e(parsableByteArray.m32833B());
            long jM32841J2 = parsableByteArray.m32841J();
            jM32960S0 = Util.m32960S0(parsableByteArray.m32841J(), 1000000L, jM32841J2);
            long j3 = this.f44653y;
            long j4 = j3 != C16907C.TIME_UNSET ? j3 + jM32960S0 : -9223372036854775807L;
            str = str3;
            jM32960S1 = Util.m32960S0(parsableByteArray.m32841J(), 1000L, jM32841J2);
            str2 = str4;
            jM32841J = parsableByteArray.m32841J();
            jM32905a = j4;
        } else {
            if (iM37674c != 1) {
                Log.m32767i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM37674c);
                return;
            }
            long jM32841J3 = parsableByteArray.m32841J();
            jM32905a = Util.m32960S0(parsableByteArray.m32844M(), 1000000L, jM32841J3);
            long jM32960S2 = Util.m32960S0(parsableByteArray.m32841J(), 1000L, jM32841J3);
            long jM32841J4 = parsableByteArray.m32841J();
            str = (String) Assertions.m32644e(parsableByteArray.m32833B());
            jM32960S1 = jM32960S2;
            jM32841J = jM32841J4;
            str2 = (String) Assertions.m32644e(parsableByteArray.m32833B());
            jM32960S0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[parsableByteArray.m32854a()];
        parsableByteArray.m32863l(bArr, 0, parsableByteArray.m32854a());
        ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f44639k.m37475a(new EventMessage(str, str2, jM32960S1, jM32841J, bArr)));
        int iM32854a = parsableByteArray2.m32854a();
        for (TrackOutput trackOutput : this.f44626F) {
            parsableByteArray2.m32852U(0);
            trackOutput.mo35221b(parsableByteArray2, iM32854a);
        }
        if (jM32905a == C16907C.TIME_UNSET) {
            this.f44642n.addLast(new MetadataSampleInfo(jM32960S0, true, iM32854a));
            this.f44650v += iM32854a;
            return;
        }
        if (!this.f44642n.isEmpty()) {
            this.f44642n.addLast(new MetadataSampleInfo(jM32905a, false, iM32854a));
            this.f44650v += iM32854a;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.f44638j;
        if (timestampAdjuster != null && !timestampAdjuster.m32911g()) {
            this.f44642n.addLast(new MetadataSampleInfo(jM32905a, false, iM32854a));
            this.f44650v += iM32854a;
            return;
        }
        TimestampAdjuster timestampAdjuster2 = this.f44638j;
        if (timestampAdjuster2 != null) {
            jM32905a = timestampAdjuster2.m32905a(jM32905a);
        }
        for (TrackOutput trackOutput2 : this.f44626F) {
            trackOutput2.mo35225f(jM32905a, 1, iM32854a, 0, null);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m37748q(Atom.LeafAtom leafAtom, long j3) throws ParserException {
        if (!this.f44641m.isEmpty()) {
            ((Atom.ContainerAtom) this.f44641m.peek()).m37676e(leafAtom);
            return;
        }
        int i3 = leafAtom.f44574a;
        if (i3 != 1936286840) {
            if (i3 == 1701671783) {
                m37747p(leafAtom.f44578b);
            }
        } else {
            Pair pairM37722B = m37722B(leafAtom.f44578b, j3);
            this.f44653y = ((Long) pairM37722B.first).longValue();
            this.f44625E.mo35208c((SeekMap) pairM37722B.second);
            this.f44628H = true;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m37749r(Atom.ContainerAtom containerAtom) throws ParserException {
        m37753v(containerAtom, this.f44632d, this.f44630b != null, this.f44629a, this.f44636h);
        DrmInitData drmInitDataM37741i = m37741i(containerAtom.f44576c);
        if (drmInitDataM37741i != null) {
            int size = this.f44632d.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((TrackBundle) this.f44632d.valueAt(i3)).m37772n(drmInitDataM37741i);
            }
        }
        if (this.f44651w != C16907C.TIME_UNSET) {
            int size2 = this.f44632d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ((TrackBundle) this.f44632d.valueAt(i4)).m37770l(this.f44651w);
            }
            this.f44651w = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m37750s(Atom.ContainerAtom containerAtom) {
        int i3 = 0;
        Assertions.m32647h(this.f44630b == null, "Unexpected moov box.");
        DrmInitData drmInitDataM37741i = m37741i(containerAtom.f44576c);
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m32644e(containerAtom.m37677f(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = containerAtom2.f44576c.size();
        long jM37752u = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom2.f44576c.get(i4);
            int i5 = leafAtom.f44574a;
            if (i5 == 1953654136) {
                Pair pairM37726F = m37726F(leafAtom.f44578b);
                sparseArray.put(((Integer) pairM37726F.first).intValue(), (DefaultSampleValues) pairM37726F.second);
            } else if (i5 == 1835362404) {
                jM37752u = m37752u(leafAtom.f44578b);
            }
        }
        List listM37680B = AtomParsers.m37680B(containerAtom, new GaplessInfoHolder(), jM37752u, drmInitDataM37741i, (this.f44629a & 16) != 0, false, new Function() { // from class: androidx.media3.extractor.mp4.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.f44756b.m37758n((Track) obj);
            }
        });
        int size2 = listM37680B.size();
        if (this.f44632d.size() != 0) {
            Assertions.m32646g(this.f44632d.size() == size2);
            while (i3 < size2) {
                TrackSampleTable trackSampleTable = (TrackSampleTable) listM37680B.get(i3);
                Track track = trackSampleTable.f44748a;
                ((TrackBundle) this.f44632d.get(track.f44714a)).m37768j(trackSampleTable, m37740h(sparseArray, track.f44714a));
                i3++;
            }
            return;
        }
        while (i3 < size2) {
            TrackSampleTable trackSampleTable2 = (TrackSampleTable) listM37680B.get(i3);
            Track track2 = trackSampleTable2.f44748a;
            this.f44632d.put(track2.f44714a, new TrackBundle(this.f44625E.track(i3, track2.f44715b), trackSampleTable2, m37740h(sparseArray, track2.f44714a)));
            this.f44652x = Math.max(this.f44652x, track2.f44718e);
            i3++;
        }
        this.f44625E.endTracks();
    }

    /* JADX INFO: renamed from: t */
    private void m37751t(long j3) {
        while (!this.f44642n.isEmpty()) {
            MetadataSampleInfo metadataSampleInfo = (MetadataSampleInfo) this.f44642n.removeFirst();
            this.f44650v -= metadataSampleInfo.f44657c;
            long jM32905a = metadataSampleInfo.f44655a;
            if (metadataSampleInfo.f44656b) {
                jM32905a += j3;
            }
            TimestampAdjuster timestampAdjuster = this.f44638j;
            if (timestampAdjuster != null) {
                jM32905a = timestampAdjuster.m32905a(jM32905a);
            }
            for (TrackOutput trackOutput : this.f44626F) {
                trackOutput.mo35225f(jM32905a, 1, metadataSampleInfo.f44657c, this.f44650v, null);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private static long m37752u(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(8);
        return Atom.m37674c(parsableByteArray.m32867q()) == 0 ? parsableByteArray.m32841J() : parsableByteArray.m32844M();
    }

    /* JADX INFO: renamed from: v */
    private static void m37753v(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws ParserException {
        int size = containerAtom.f44577d.size();
        for (int i4 = 0; i4 < size; i4++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f44577d.get(i4);
            if (containerAtom2.f44574a == 1953653094) {
                m37725E(containerAtom2, sparseArray, z2, i3, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private static void m37754w(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m32852U(8);
        int iM32867q = parsableByteArray.m32867q();
        if ((Atom.m37673b(iM32867q) & 1) == 1) {
            parsableByteArray.m32853V(8);
        }
        int iM32843L = parsableByteArray.m32843L();
        if (iM32843L == 1) {
            trackFragment.f44733d += Atom.m37674c(iM32867q) == 0 ? parsableByteArray.m32841J() : parsableByteArray.m32844M();
        } else {
            throw ParserException.m32133a("Unexpected saio entry count: " + iM32843L, null);
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m37755x(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        int i3;
        int i4 = trackEncryptionBox.f44728d;
        parsableByteArray.m32852U(8);
        if ((Atom.m37673b(parsableByteArray.m32867q()) & 1) == 1) {
            parsableByteArray.m32853V(8);
        }
        int iM32839H = parsableByteArray.m32839H();
        int iM32843L = parsableByteArray.m32843L();
        if (iM32843L > trackFragment.f44735f) {
            throw ParserException.m32133a("Saiz sample count " + iM32843L + " is greater than fragment sample count" + trackFragment.f44735f, null);
        }
        if (iM32839H == 0) {
            boolean[] zArr = trackFragment.f44742m;
            i3 = 0;
            for (int i5 = 0; i5 < iM32843L; i5++) {
                int iM32839H2 = parsableByteArray.m32839H();
                i3 += iM32839H2;
                zArr[i5] = iM32839H2 > i4;
            }
        } else {
            i3 = iM32839H * iM32843L;
            Arrays.fill(trackFragment.f44742m, 0, iM32843L, iM32839H > i4);
        }
        Arrays.fill(trackFragment.f44742m, iM32843L, trackFragment.f44735f, false);
        if (i3 > 0) {
            trackFragment.m37835d(i3);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m37756y(Atom.ContainerAtom containerAtom, String str, TrackFragment trackFragment) throws ParserException {
        byte[] bArr = null;
        ParsableByteArray parsableByteArray = null;
        ParsableByteArray parsableByteArray2 = null;
        for (int i3 = 0; i3 < containerAtom.f44576c.size(); i3++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f44576c.get(i3);
            ParsableByteArray parsableByteArray3 = leafAtom.f44578b;
            int i4 = leafAtom.f44574a;
            if (i4 == 1935828848) {
                parsableByteArray3.m32852U(12);
                if (parsableByteArray3.m32867q() == 1936025959) {
                    parsableByteArray = parsableByteArray3;
                }
            } else if (i4 == 1936158820) {
                parsableByteArray3.m32852U(12);
                if (parsableByteArray3.m32867q() == 1936025959) {
                    parsableByteArray2 = parsableByteArray3;
                }
            }
        }
        if (parsableByteArray == null || parsableByteArray2 == null) {
            return;
        }
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        parsableByteArray.m32853V(4);
        if (iM37674c == 1) {
            parsableByteArray.m32853V(4);
        }
        if (parsableByteArray.m32867q() != 1) {
            throw ParserException.m32136d("Entry count in sbgp != 1 (unsupported).");
        }
        parsableByteArray2.m32852U(8);
        int iM37674c2 = Atom.m37674c(parsableByteArray2.m32867q());
        parsableByteArray2.m32853V(4);
        if (iM37674c2 == 1) {
            if (parsableByteArray2.m32841J() == 0) {
                throw ParserException.m32136d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM37674c2 >= 2) {
            parsableByteArray2.m32853V(4);
        }
        if (parsableByteArray2.m32841J() != 1) {
            throw ParserException.m32136d("Entry count in sgpd != 1 (unsupported).");
        }
        parsableByteArray2.m32853V(1);
        int iM32839H = parsableByteArray2.m32839H();
        int i5 = (iM32839H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i6 = iM32839H & 15;
        boolean z2 = parsableByteArray2.m32839H() == 1;
        if (z2) {
            int iM32839H2 = parsableByteArray2.m32839H();
            byte[] bArr2 = new byte[16];
            parsableByteArray2.m32863l(bArr2, 0, 16);
            if (iM32839H2 == 0) {
                int iM32839H3 = parsableByteArray2.m32839H();
                bArr = new byte[iM32839H3];
                parsableByteArray2.m32863l(bArr, 0, iM32839H3);
            }
            trackFragment.f44741l = true;
            trackFragment.f44743n = new TrackEncryptionBox(z2, str, iM32839H2, bArr2, i5, i6, bArr);
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m37757z(ParsableByteArray parsableByteArray, int i3, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m32852U(i3 + 8);
        int iM37673b = Atom.m37673b(parsableByteArray.m32867q());
        if ((iM37673b & 1) != 0) {
            throw ParserException.m32136d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iM37673b & 2) != 0;
        int iM32843L = parsableByteArray.m32843L();
        if (iM32843L == 0) {
            Arrays.fill(trackFragment.f44742m, 0, trackFragment.f44735f, false);
            return;
        }
        if (iM32843L == trackFragment.f44735f) {
            Arrays.fill(trackFragment.f44742m, 0, iM32843L, z2);
            trackFragment.m37835d(parsableByteArray.m32854a());
            trackFragment.m37832a(parsableByteArray);
        } else {
            throw ParserException.m32133a("Senc sample count " + iM32843L + " is different from fragment sample count" + trackFragment.f44735f, null);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        while (true) {
            int i3 = this.f44644p;
            if (i3 != 0) {
                if (i3 == 1) {
                    m37732L(extractorInput);
                } else if (i3 == 2) {
                    m37733M(extractorInput);
                } else if (m37734N(extractorInput)) {
                    return 0;
                }
            } else if (!m37731K(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return Sniffer.m37827b(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44625E = extractorOutput;
        m37739g();
        m37743k();
        Track track = this.f44630b;
        if (track != null) {
            this.f44632d.put(0, new TrackBundle(extractorOutput.track(0, track.f44715b), new TrackSampleTable(this.f44630b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this.f44625E.endTracks();
        }
    }

    /* JADX INFO: renamed from: n */
    protected Track m37758n(Track track) {
        return track;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        int size = this.f44632d.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TrackBundle) this.f44632d.valueAt(i3)).m37769k();
        }
        this.f44642n.clear();
        this.f44650v = 0;
        this.f44651w = j4;
        this.f44641m.clear();
        m37739g();
    }
}
