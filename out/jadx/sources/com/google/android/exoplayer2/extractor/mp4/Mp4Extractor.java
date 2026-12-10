package com.google.android.exoplayer2.extractor.mp4;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrueHdSampleRechunker;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Function;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class Mp4Extractor implements Extractor, SeekMap {

    /* JADX INFO: renamed from: y */
    public static final ExtractorsFactory f75764y = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.d
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp4Extractor.m69730n();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f75765a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75766b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75767c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f75768d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f75769e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f75770f;

    /* JADX INFO: renamed from: g */
    private final SefReader f75771g;

    /* JADX INFO: renamed from: h */
    private final List f75772h;

    /* JADX INFO: renamed from: i */
    private int f75773i;

    /* JADX INFO: renamed from: j */
    private int f75774j;

    /* JADX INFO: renamed from: k */
    private long f75775k;

    /* JADX INFO: renamed from: l */
    private int f75776l;

    /* JADX INFO: renamed from: m */
    private ParsableByteArray f75777m;

    /* JADX INFO: renamed from: n */
    private int f75778n;

    /* JADX INFO: renamed from: o */
    private int f75779o;

    /* JADX INFO: renamed from: p */
    private int f75780p;

    /* JADX INFO: renamed from: q */
    private int f75781q;

    /* JADX INFO: renamed from: r */
    private ExtractorOutput f75782r;

    /* JADX INFO: renamed from: s */
    private Mp4Track[] f75783s;

    /* JADX INFO: renamed from: t */
    private long[][] f75784t;

    /* JADX INFO: renamed from: u */
    private int f75785u;

    /* JADX INFO: renamed from: v */
    private long f75786v;

    /* JADX INFO: renamed from: w */
    private int f75787w;

    /* JADX INFO: renamed from: x */
    private MotionPhotoMetadata f75788x;

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Mp4Track {

        /* JADX INFO: renamed from: a */
        public final Track f75789a;

        /* JADX INFO: renamed from: b */
        public final TrackSampleTable f75790b;

        /* JADX INFO: renamed from: c */
        public final TrackOutput f75791c;

        /* JADX INFO: renamed from: d */
        public final TrueHdSampleRechunker f75792d;

        /* JADX INFO: renamed from: e */
        public int f75793e;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.f75789a = track;
            this.f75790b = trackSampleTable;
            this.f75791c = trackOutput;
            this.f75792d = MimeTypes.AUDIO_TRUEHD.equals(track.f75811f.f73597n) ? new TrueHdSampleRechunker() : null;
        }
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int i3) {
        this.f75765a = i3;
        this.f75773i = (i3 & 4) != 0 ? 3 : 0;
        this.f75771g = new SefReader();
        this.f75772h = new ArrayList();
        this.f75769e = new ParsableByteArray(16);
        this.f75770f = new ArrayDeque();
        this.f75766b = new ParsableByteArray(NalUnitUtil.f80517a);
        this.f75767c = new ParsableByteArray(4);
        this.f75768d = new ParsableByteArray();
        this.f75778n = -1;
        this.f75782r = ExtractorOutput.f75286q8;
        this.f75783s = new Mp4Track[0];
    }

    /* JADX INFO: renamed from: A */
    private static boolean m69720A(int i3) {
        return i3 == 1835296868 || i3 == 1836476516 || i3 == 1751411826 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1937011571 || i3 == 1668576371 || i3 == 1701606260 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1953196132 || i3 == 1718909296 || i3 == 1969517665 || i3 == 1801812339 || i3 == 1768715124;
    }

    /* JADX INFO: renamed from: B */
    private void m69721B(Mp4Track mp4Track, long j3) {
        TrackSampleTable trackSampleTable = mp4Track.f75790b;
        int iM69774a = trackSampleTable.m69774a(j3);
        if (iM69774a == -1) {
            iM69774a = trackSampleTable.m69775b(j3);
        }
        mp4Track.f75793e = iM69774a;
    }

    /* JADX INFO: renamed from: g */
    private static int m69724g(int i3) {
        if (i3 != 1751476579) {
            return i3 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: h */
    private static long[][] m69725h(Mp4Track[] mp4TrackArr) {
        long[][] jArr = new long[mp4TrackArr.length][];
        int[] iArr = new int[mp4TrackArr.length];
        long[] jArr2 = new long[mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4TrackArr.length];
        for (int i3 = 0; i3 < mp4TrackArr.length; i3++) {
            jArr[i3] = new long[mp4TrackArr[i3].f75790b.f75841b];
            jArr2[i3] = mp4TrackArr[i3].f75790b.f75845f[0];
        }
        long j3 = 0;
        int i4 = 0;
        while (i4 < mp4TrackArr.length) {
            long j4 = Long.MAX_VALUE;
            int i5 = -1;
            for (int i6 = 0; i6 < mp4TrackArr.length; i6++) {
                if (!zArr[i6]) {
                    long j5 = jArr2[i6];
                    if (j5 <= j4) {
                        i5 = i6;
                        j4 = j5;
                    }
                }
            }
            int i7 = iArr[i5];
            long[] jArr3 = jArr[i5];
            jArr3[i7] = j3;
            TrackSampleTable trackSampleTable = mp4TrackArr[i5].f75790b;
            j3 += (long) trackSampleTable.f75843d[i7];
            int i8 = i7 + 1;
            iArr[i5] = i8;
            if (i8 < jArr3.length) {
                jArr2[i5] = trackSampleTable.f75845f[i8];
            } else {
                zArr[i5] = true;
                i4++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: i */
    private void m69726i() {
        this.f75773i = 0;
        this.f75776l = 0;
    }

    /* JADX INFO: renamed from: k */
    private static int m69727k(TrackSampleTable trackSampleTable, long j3) {
        int iM69774a = trackSampleTable.m69774a(j3);
        return iM69774a == -1 ? trackSampleTable.m69775b(j3) : iM69774a;
    }

    /* JADX INFO: renamed from: l */
    private int m69728l(long j3) {
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        boolean z2 = true;
        long j5 = Long.MAX_VALUE;
        boolean z3 = true;
        long j6 = Long.MAX_VALUE;
        while (true) {
            Mp4Track[] mp4TrackArr = this.f75783s;
            if (i5 >= mp4TrackArr.length) {
                break;
            }
            Mp4Track mp4Track = mp4TrackArr[i5];
            int i6 = mp4Track.f75793e;
            TrackSampleTable trackSampleTable = mp4Track.f75790b;
            if (i6 != trackSampleTable.f75841b) {
                long j7 = trackSampleTable.f75842c[i6];
                long j8 = ((long[][]) Util.m74036j(this.f75784t))[i5][i6];
                long j9 = j7 - j3;
                boolean z4 = j9 < 0 || j9 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z4 && z3) || (z4 == z3 && j9 < j6)) {
                    z3 = z4;
                    j6 = j9;
                    i4 = i5;
                    j5 = j8;
                }
                if (j8 < j4) {
                    z2 = z4;
                    i3 = i5;
                    j4 = j8;
                }
            }
            i5++;
        }
        return (j4 == Long.MAX_VALUE || !z2 || j5 < j4 + 10485760) ? i4 : i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Track m69729m(Track track) {
        return track;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Extractor[] m69730n() {
        return new Extractor[]{new Mp4Extractor()};
    }

    /* JADX INFO: renamed from: o */
    private static long m69731o(TrackSampleTable trackSampleTable, long j3, long j4) {
        int iM69727k = m69727k(trackSampleTable, j3);
        return iM69727k == -1 ? j4 : Math.min(trackSampleTable.f75842c[iM69727k], j4);
    }

    /* JADX INFO: renamed from: p */
    private void m69732p(ExtractorInput extractorInput) {
        this.f75768d.m73849Q(8);
        extractorInput.peekFully(this.f75768d.m73858e(), 0, 8);
        AtomParsers.m69625f(this.f75768d);
        extractorInput.skipFully(this.f75768d.m73859f());
        extractorInput.resetPeekPosition();
    }

    /* JADX INFO: renamed from: q */
    private void m69733q(long j3) {
        while (!this.f75770f.isEmpty() && ((Atom.ContainerAtom) this.f75770f.peek()).f75663b == j3) {
            Atom.ContainerAtom containerAtom = (Atom.ContainerAtom) this.f75770f.pop();
            if (containerAtom.f75662a == 1836019574) {
                m69736t(containerAtom);
                this.f75770f.clear();
                this.f75773i = 2;
            } else if (!this.f75770f.isEmpty()) {
                ((Atom.ContainerAtom) this.f75770f.peek()).m69610d(containerAtom);
            }
        }
        if (this.f75773i != 2) {
            m69726i();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m69734r() {
        if (this.f75787w != 2 || (this.f75765a & 2) == 0) {
            return;
        }
        this.f75782r.track(0, 4).mo69332d(new Format.Builder().m67627Z(this.f75788x == null ? null : new Metadata(this.f75788x)).m67608G());
        this.f75782r.endTracks();
        this.f75782r.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    /* JADX INFO: renamed from: s */
    private static int m69735s(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(8);
        int iM69724g = m69724g(parsableByteArray.m73868q());
        if (iM69724g != 0) {
            return iM69724g;
        }
        parsableByteArray.m73854V(4);
        while (parsableByteArray.m73855a() > 0) {
            int iM69724g2 = m69724g(parsableByteArray.m73868q());
            if (iM69724g2 != 0) {
                return iM69724g2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    private void m69736t(Atom.ContainerAtom containerAtom) {
        Metadata metadata;
        Metadata metadata2;
        Metadata metadata3;
        Metadata metadata4;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = this.f75787w == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        Atom.LeafAtom leafAtomM69613g = containerAtom.m69613g(1969517665);
        if (leafAtomM69613g != null) {
            AtomParsers.UdtaInfo udtaInfoM69616C = AtomParsers.m69616C(leafAtomM69613g);
            Metadata metadata5 = udtaInfoM69616C.f75698a;
            Metadata metadata6 = udtaInfoM69616C.f75699b;
            Metadata metadata7 = udtaInfoM69616C.f75700c;
            if (metadata5 != null) {
                gaplessInfoHolder.m69376c(metadata5);
            }
            metadata2 = metadata7;
            metadata = metadata5;
            metadata3 = metadata6;
        } else {
            metadata = null;
            metadata2 = null;
            metadata3 = null;
        }
        Atom.ContainerAtom containerAtomM69612f = containerAtom.m69612f(1835365473);
        Metadata metadataM69634o = containerAtomM69612f != null ? AtomParsers.m69634o(containerAtomM69612f) : null;
        Metadata metadata8 = AtomParsers.m69636q(((Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1836476516))).f75666b).f75681a;
        Metadata metadata9 = metadataM69634o;
        Metadata metadata10 = metadata;
        List listM69615B = AtomParsers.m69615B(containerAtom, gaplessInfoHolder, C16907C.TIME_UNSET, null, (this.f75765a & 1) != 0, z2, new Function() { // from class: com.google.android.exoplayer2.extractor.mp4.c
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Mp4Extractor.m69729m((Track) obj);
            }
        });
        int size = listM69615B.size();
        long j3 = C16907C.TIME_UNSET;
        long jMax = -9223372036854775807L;
        int i4 = 0;
        int size2 = -1;
        while (i4 < size) {
            TrackSampleTable trackSampleTable = (TrackSampleTable) listM69615B.get(i4);
            if (trackSampleTable.f75841b == 0) {
                arrayList = arrayList2;
                metadata4 = metadata10;
            } else {
                Track track = trackSampleTable.f75840a;
                ArrayList arrayList3 = arrayList2;
                long j4 = track.f75810e;
                if (j4 == j3) {
                    j4 = trackSampleTable.f75847h;
                }
                jMax = Math.max(jMax, j4);
                Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, this.f75782r.track(i4, track.f75807b));
                int i5 = MimeTypes.AUDIO_TRUEHD.equals(track.f75811f.f73597n) ? trackSampleTable.f75844e * 16 : trackSampleTable.f75844e + 30;
                Format.Builder builderM67570b = track.f75811f.m67570b();
                builderM67570b.m67626Y(i5);
                if (track.f75807b == 2 && j4 > 0 && (i3 = trackSampleTable.f75841b) > 1) {
                    builderM67570b.m67619R(i3 / (j4 / 1000000.0f));
                }
                MetadataUtil.m69718k(track.f75807b, gaplessInfoHolder, builderM67570b);
                metadata4 = metadata10;
                MetadataUtil.m69719l(track.f75807b, metadata4, metadata9, builderM67570b, metadata3, this.f75772h.isEmpty() ? null : new Metadata(this.f75772h), metadata2, metadata8);
                mp4Track.f75791c.mo69332d(builderM67570b.m67608G());
                if (track.f75807b == 2 && size2 == -1) {
                    size2 = arrayList3.size();
                }
                arrayList = arrayList3;
                arrayList.add(mp4Track);
            }
            i4++;
            metadata10 = metadata4;
            listM69615B = listM69615B;
            size = size;
            j3 = C16907C.TIME_UNSET;
            arrayList2 = arrayList;
        }
        this.f75785u = size2;
        this.f75786v = jMax;
        Mp4Track[] mp4TrackArr = (Mp4Track[]) arrayList2.toArray(new Mp4Track[0]);
        this.f75783s = mp4TrackArr;
        this.f75784t = m69725h(mp4TrackArr);
        this.f75782r.endTracks();
        this.f75782r.mo69328e(this);
    }

    /* JADX INFO: renamed from: u */
    private void m69737u(long j3) {
        if (this.f75774j == 1836086884) {
            int i3 = this.f75776l;
            this.f75788x = new MotionPhotoMetadata(0L, j3, C16907C.TIME_UNSET, j3 + ((long) i3), this.f75775k - ((long) i3));
        }
    }

    /* JADX INFO: renamed from: v */
    private boolean m69738v(ExtractorInput extractorInput) throws ParserException {
        Atom.ContainerAtom containerAtom;
        if (this.f75776l == 0) {
            if (!extractorInput.readFully(this.f75769e.m73858e(), 0, 8, true)) {
                m69734r();
                return false;
            }
            this.f75776l = 8;
            this.f75769e.m73853U(0);
            this.f75775k = this.f75769e.m73842J();
            this.f75774j = this.f75769e.m73868q();
        }
        long j3 = this.f75775k;
        if (j3 == 1) {
            extractorInput.readFully(this.f75769e.m73858e(), 8, 8);
            this.f75776l += 8;
            this.f75775k = this.f75769e.m73845M();
        } else if (j3 == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && (containerAtom = (Atom.ContainerAtom) this.f75770f.peek()) != null) {
                length = containerAtom.f75663b;
            }
            if (length != -1) {
                this.f75775k = (length - extractorInput.getPosition()) + ((long) this.f75776l);
            }
        }
        if (this.f75775k < this.f75776l) {
            throw ParserException.m67978e("Atom size less than header length (unsupported).");
        }
        if (m69742z(this.f75774j)) {
            long position = extractorInput.getPosition();
            long j4 = this.f75775k;
            int i3 = this.f75776l;
            long j5 = (position + j4) - ((long) i3);
            if (j4 != i3 && this.f75774j == 1835365473) {
                m69732p(extractorInput);
            }
            this.f75770f.push(new Atom.ContainerAtom(this.f75774j, j5));
            if (this.f75775k == this.f75776l) {
                m69733q(j5);
            } else {
                m69726i();
            }
        } else if (m69720A(this.f75774j)) {
            Assertions.m73588g(this.f75776l == 8);
            Assertions.m73588g(this.f75775k <= 2147483647L);
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f75775k);
            System.arraycopy(this.f75769e.m73858e(), 0, parsableByteArray.m73858e(), 0, 8);
            this.f75777m = parsableByteArray;
            this.f75773i = 1;
        } else {
            m69737u(extractorInput.getPosition() - ((long) this.f75776l));
            this.f75777m = null;
            this.f75773i = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    private boolean m69739w(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        long j3 = this.f75775k - ((long) this.f75776l);
        long position = extractorInput.getPosition() + j3;
        ParsableByteArray parsableByteArray = this.f75777m;
        if (parsableByteArray == null) {
            if (j3 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                extractorInput.skipFully((int) j3);
            } else {
                positionHolder.f75315a = extractorInput.getPosition() + j3;
                z2 = true;
            }
            m69733q(position);
            return (z2 || this.f75773i == 2) ? false : true;
        }
        extractorInput.readFully(parsableByteArray.m73858e(), this.f75776l, (int) j3);
        if (this.f75774j == 1718909296) {
            this.f75787w = m69735s(parsableByteArray);
        } else if (!this.f75770f.isEmpty()) {
            ((Atom.ContainerAtom) this.f75770f.peek()).m69611e(new Atom.LeafAtom(this.f75774j, parsableByteArray));
        }
        z2 = false;
        m69733q(position);
        if (z2) {
        }
    }

    /* JADX INFO: renamed from: x */
    private int m69740x(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        long position = extractorInput.getPosition();
        if (this.f75778n == -1) {
            int iM69728l = m69728l(position);
            this.f75778n = iM69728l;
            if (iM69728l == -1) {
                return -1;
            }
        }
        Mp4Track mp4Track = this.f75783s[this.f75778n];
        TrackOutput trackOutput = mp4Track.f75791c;
        int i3 = mp4Track.f75793e;
        TrackSampleTable trackSampleTable = mp4Track.f75790b;
        long j3 = trackSampleTable.f75842c[i3];
        int i4 = trackSampleTable.f75843d[i3];
        TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f75792d;
        long j4 = (j3 - position) + ((long) this.f75779o);
        if (j4 < 0 || j4 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            int i5 = 1;
            positionHolder.f75315a = j3;
            return i5;
        }
        if (mp4Track.f75789a.f75812g == 1) {
            j4 += 8;
            i4 -= 8;
        }
        extractorInput.skipFully((int) j4);
        Track track = mp4Track.f75789a;
        if (track.f75815j == 0) {
            if ("audio/ac4".equals(track.f75811f.f73597n)) {
                if (this.f75780p == 0) {
                    Ac4Util.m68659a(i4, this.f75768d);
                    trackOutput.mo69331c(this.f75768d, 7);
                    this.f75780p += 7;
                }
                i4 += 7;
            } else if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m69382d(extractorInput);
            }
            while (true) {
                int i6 = this.f75780p;
                if (i6 >= i4) {
                    break;
                }
                int iMo69330b = trackOutput.mo69330b(extractorInput, i4 - i6, false);
                this.f75779o += iMo69330b;
                this.f75780p += iMo69330b;
                this.f75781q -= iMo69330b;
            }
        } else {
            byte[] bArrM73858e = this.f75767c.m73858e();
            bArrM73858e[0] = 0;
            bArrM73858e[1] = 0;
            bArrM73858e[2] = 0;
            int i7 = mp4Track.f75789a.f75815j;
            int i8 = 4 - i7;
            while (this.f75780p < i4) {
                int i9 = this.f75781q;
                if (i9 == 0) {
                    extractorInput.readFully(bArrM73858e, i8, i7);
                    this.f75779o += i7;
                    this.f75767c.m73853U(0);
                    int iM73868q = this.f75767c.m73868q();
                    if (iM73868q < 0) {
                        throw ParserException.m67974a("Invalid NAL length", null);
                    }
                    this.f75781q = iM73868q;
                    this.f75766b.m73853U(0);
                    trackOutput.mo69331c(this.f75766b, 4);
                    this.f75780p += 4;
                    i4 += i8;
                } else {
                    int iMo69330b2 = trackOutput.mo69330b(extractorInput, i9, false);
                    this.f75779o += iMo69330b2;
                    this.f75780p += iMo69330b2;
                    this.f75781q -= iMo69330b2;
                }
            }
        }
        int i10 = i4;
        TrackSampleTable trackSampleTable2 = mp4Track.f75790b;
        long j5 = trackSampleTable2.f75845f[i3];
        int i11 = trackSampleTable2.f75846g[i3];
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m69381c(trackOutput, j5, i11, i10, 0, null);
            if (i3 + 1 == mp4Track.f75790b.f75841b) {
                trueHdSampleRechunker.m69379a(trackOutput, null);
            }
        } else {
            trackOutput.mo69333e(j5, i11, i10, 0, null);
        }
        mp4Track.f75793e++;
        this.f75778n = -1;
        this.f75779o = 0;
        this.f75780p = 0;
        this.f75781q = 0;
        return 0;
    }

    /* JADX INFO: renamed from: y */
    private int m69741y(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int iM69759c = this.f75771g.m69759c(extractorInput, positionHolder, this.f75772h);
        if (iM69759c == 1 && positionHolder.f75315a == 0) {
            m69726i();
        }
        return iM69759c;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m69742z(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1701082227 || i3 == 1835365473;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75782r = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return Sniffer.m69764d(extractorInput, (this.f75765a & 2) != 0);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        while (true) {
            int i3 = this.f75773i;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        return m69740x(extractorInput, positionHolder);
                    }
                    if (i3 == 3) {
                        return m69741y(extractorInput, positionHolder);
                    }
                    throw new IllegalStateException();
                }
                if (m69739w(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!m69738v(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75786v;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        return m69743j(j3, -1);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public SeekMap.SeekPoints m69743j(long j3, int i3) {
        long j4;
        long j5;
        long jM69731o;
        long j6;
        int i4;
        Mp4Track[] mp4TrackArr;
        TrackSampleTable trackSampleTable;
        int iM69775b;
        Mp4Track[] mp4TrackArr2 = this.f75783s;
        if (mp4TrackArr2.length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.f75320c);
        }
        int i5 = i3 != -1 ? i3 : this.f75785u;
        if (i5 != -1) {
            TrackSampleTable trackSampleTable2 = mp4TrackArr2[i5].f75790b;
            int iM69727k = m69727k(trackSampleTable2, j3);
            if (iM69727k == -1) {
                return new SeekMap.SeekPoints(SeekPoint.f75320c);
            }
            j5 = trackSampleTable2.f75845f[iM69727k];
            j4 = trackSampleTable2.f75842c[iM69727k];
            if (j5 < j3 && iM69727k < trackSampleTable2.f75841b - 1 && (iM69775b = trackSampleTable2.m69775b(j3)) != -1 && iM69775b != iM69727k) {
                j6 = trackSampleTable2.f75845f[iM69775b];
                jM69731o = trackSampleTable2.f75842c[iM69775b];
            }
            if (i3 == -1) {
                i4 = 0;
                while (true) {
                    mp4TrackArr = this.f75783s;
                    if (i4 < mp4TrackArr.length) {
                        break;
                    }
                    if (i4 != this.f75785u) {
                        trackSampleTable = mp4TrackArr[i4].f75790b;
                        long jM69731o2 = m69731o(trackSampleTable, j5, j4);
                        if (j6 != C16907C.TIME_UNSET) {
                            jM69731o = m69731o(trackSampleTable, j6, jM69731o);
                        }
                        j4 = jM69731o2;
                    }
                    i4++;
                }
            }
            SeekPoint seekPoint = new SeekPoint(j5, j4);
            return j6 == C16907C.TIME_UNSET ? new SeekMap.SeekPoints(seekPoint) : new SeekMap.SeekPoints(seekPoint, new SeekPoint(j6, jM69731o));
        }
        j4 = Long.MAX_VALUE;
        j5 = j3;
        jM69731o = -1;
        j6 = -9223372036854775807L;
        if (i3 == -1) {
            i4 = 0;
            while (true) {
                mp4TrackArr = this.f75783s;
                if (i4 < mp4TrackArr.length) {
                    break;
                    break;
                }
                if (i4 != this.f75785u) {
                    trackSampleTable = mp4TrackArr[i4].f75790b;
                    long jM69731o3 = m69731o(trackSampleTable, j5, j4);
                    if (j6 != C16907C.TIME_UNSET) {
                        jM69731o = m69731o(trackSampleTable, j6, jM69731o);
                    }
                    j4 = jM69731o3;
                }
                i4++;
            }
        }
        SeekPoint seekPoint2 = new SeekPoint(j5, j4);
        if (j6 == C16907C.TIME_UNSET) {
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75770f.clear();
        this.f75776l = 0;
        this.f75778n = -1;
        this.f75779o = 0;
        this.f75780p = 0;
        this.f75781q = 0;
        if (j3 == 0) {
            if (this.f75773i != 3) {
                m69726i();
                return;
            } else {
                this.f75771g.m69760g();
                this.f75772h.clear();
                return;
            }
        }
        for (Mp4Track mp4Track : this.f75783s) {
            m69721B(mp4Track, j4);
            TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f75792d;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m69380b();
            }
        }
    }
}
