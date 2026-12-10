package androidx.media3.extractor.mp4;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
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

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class Mp4Extractor implements Extractor, SeekMap {

    /* JADX INFO: renamed from: z */
    public static final ExtractorsFactory f44671z = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.d
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp4Extractor.m37796o();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f44672a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f44673b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f44674c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f44675d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f44676e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f44677f;

    /* JADX INFO: renamed from: g */
    private final SefReader f44678g;

    /* JADX INFO: renamed from: h */
    private final List f44679h;

    /* JADX INFO: renamed from: i */
    private int f44680i;

    /* JADX INFO: renamed from: j */
    private int f44681j;

    /* JADX INFO: renamed from: k */
    private long f44682k;

    /* JADX INFO: renamed from: l */
    private int f44683l;

    /* JADX INFO: renamed from: m */
    private ParsableByteArray f44684m;

    /* JADX INFO: renamed from: n */
    private int f44685n;

    /* JADX INFO: renamed from: o */
    private int f44686o;

    /* JADX INFO: renamed from: p */
    private int f44687p;

    /* JADX INFO: renamed from: q */
    private int f44688q;

    /* JADX INFO: renamed from: r */
    private boolean f44689r;

    /* JADX INFO: renamed from: s */
    private ExtractorOutput f44690s;

    /* JADX INFO: renamed from: t */
    private Mp4Track[] f44691t;

    /* JADX INFO: renamed from: u */
    private long[][] f44692u;

    /* JADX INFO: renamed from: v */
    private int f44693v;

    /* JADX INFO: renamed from: w */
    private long f44694w;

    /* JADX INFO: renamed from: x */
    private int f44695x;

    /* JADX INFO: renamed from: y */
    private MotionPhotoMetadata f44696y;

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class Mp4Track {

        /* JADX INFO: renamed from: a */
        public final Track f44697a;

        /* JADX INFO: renamed from: b */
        public final TrackSampleTable f44698b;

        /* JADX INFO: renamed from: c */
        public final TrackOutput f44699c;

        /* JADX INFO: renamed from: d */
        public final TrueHdSampleRechunker f44700d;

        /* JADX INFO: renamed from: e */
        public int f44701e;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.f44697a = track;
            this.f44698b = trackSampleTable;
            this.f44699c = trackOutput;
            this.f44700d = MimeTypes.AUDIO_TRUEHD.equals(track.f44719f.f38947n) ? new TrueHdSampleRechunker() : null;
        }
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int i3) {
        this.f44672a = i3;
        this.f44680i = (i3 & 4) != 0 ? 3 : 0;
        this.f44678g = new SefReader();
        this.f44679h = new ArrayList();
        this.f44676e = new ParsableByteArray(16);
        this.f44677f = new ArrayDeque();
        this.f44673b = new ParsableByteArray(NalUnitUtil.f39981a);
        this.f44674c = new ParsableByteArray(4);
        this.f44675d = new ParsableByteArray();
        this.f44685n = -1;
        this.f44690s = ExtractorOutput.f44029i8;
        this.f44691t = new Mp4Track[0];
    }

    /* JADX INFO: renamed from: A */
    private static boolean m37785A(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1701082227 || i3 == 1835365473;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m37786B(int i3) {
        return i3 == 1835296868 || i3 == 1836476516 || i3 == 1751411826 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1937011571 || i3 == 1668576371 || i3 == 1701606260 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1953196132 || i3 == 1718909296 || i3 == 1969517665 || i3 == 1801812339 || i3 == 1768715124;
    }

    /* JADX INFO: renamed from: C */
    private void m37787C(Mp4Track mp4Track, long j3) {
        TrackSampleTable trackSampleTable = mp4Track.f44698b;
        int iM37839a = trackSampleTable.m37839a(j3);
        if (iM37839a == -1) {
            iM37839a = trackSampleTable.m37840b(j3);
        }
        mp4Track.f44701e = iM37839a;
    }

    /* JADX INFO: renamed from: h */
    private static int m37790h(int i3) {
        if (i3 != 1751476579) {
            return i3 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: i */
    private static long[][] m37791i(Mp4Track[] mp4TrackArr) {
        long[][] jArr = new long[mp4TrackArr.length][];
        int[] iArr = new int[mp4TrackArr.length];
        long[] jArr2 = new long[mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4TrackArr.length];
        for (int i3 = 0; i3 < mp4TrackArr.length; i3++) {
            jArr[i3] = new long[mp4TrackArr[i3].f44698b.f44749b];
            jArr2[i3] = mp4TrackArr[i3].f44698b.f44753f[0];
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
            TrackSampleTable trackSampleTable = mp4TrackArr[i5].f44698b;
            j3 += (long) trackSampleTable.f44751d[i7];
            int i8 = i7 + 1;
            iArr[i5] = i8;
            if (i8 < jArr3.length) {
                jArr2[i5] = trackSampleTable.f44753f[i8];
            } else {
                zArr[i5] = true;
                i4++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: j */
    private void m37792j() {
        this.f44680i = 0;
        this.f44683l = 0;
    }

    /* JADX INFO: renamed from: l */
    private static int m37793l(TrackSampleTable trackSampleTable, long j3) {
        int iM37839a = trackSampleTable.m37839a(j3);
        return iM37839a == -1 ? trackSampleTable.m37840b(j3) : iM37839a;
    }

    /* JADX INFO: renamed from: m */
    private int m37794m(long j3) {
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        boolean z2 = true;
        long j5 = Long.MAX_VALUE;
        boolean z3 = true;
        long j6 = Long.MAX_VALUE;
        while (true) {
            Mp4Track[] mp4TrackArr = this.f44691t;
            if (i5 >= mp4TrackArr.length) {
                break;
            }
            Mp4Track mp4Track = mp4TrackArr[i5];
            int i6 = mp4Track.f44701e;
            TrackSampleTable trackSampleTable = mp4Track.f44698b;
            if (i6 != trackSampleTable.f44749b) {
                long j7 = trackSampleTable.f44750c[i6];
                long j8 = ((long[][]) Util.m32999i(this.f44692u))[i5][i6];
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
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Track m37795n(Track track) {
        return track;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Extractor[] m37796o() {
        return new Extractor[]{new Mp4Extractor()};
    }

    /* JADX INFO: renamed from: p */
    private static long m37797p(TrackSampleTable trackSampleTable, long j3, long j4) {
        int iM37793l = m37793l(trackSampleTable, j3);
        return iM37793l == -1 ? j4 : Math.min(trackSampleTable.f44750c[iM37793l], j4);
    }

    /* JADX INFO: renamed from: q */
    private void m37798q(ExtractorInput extractorInput) {
        this.f44675d.m32848Q(8);
        extractorInput.peekFully(this.f44675d.m32857e(), 0, 8);
        AtomParsers.m37690f(this.f44675d);
        extractorInput.skipFully(this.f44675d.m32858f());
        extractorInput.resetPeekPosition();
    }

    /* JADX INFO: renamed from: r */
    private void m37799r(long j3) {
        while (!this.f44677f.isEmpty() && ((Atom.ContainerAtom) this.f44677f.peek()).f44575b == j3) {
            Atom.ContainerAtom containerAtom = (Atom.ContainerAtom) this.f44677f.pop();
            if (containerAtom.f44574a == 1836019574) {
                m37802u(containerAtom);
                this.f44677f.clear();
                this.f44680i = 2;
            } else if (!this.f44677f.isEmpty()) {
                ((Atom.ContainerAtom) this.f44677f.peek()).m37675d(containerAtom);
            }
        }
        if (this.f44680i != 2) {
            m37792j();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m37800s() {
        if (this.f44695x != 2 || (this.f44672a & 2) == 0) {
            return;
        }
        this.f44690s.track(0, 4).mo35223d(new Format.Builder().m31902b0(this.f44696y == null ? null : new Metadata(this.f44696y)).m31882H());
        this.f44690s.endTracks();
        this.f44690s.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    /* JADX INFO: renamed from: t */
    private static int m37801t(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(8);
        int iM37790h = m37790h(parsableByteArray.m32867q());
        if (iM37790h != 0) {
            return iM37790h;
        }
        parsableByteArray.m32853V(4);
        while (parsableByteArray.m32854a() > 0) {
            int iM37790h2 = m37790h(parsableByteArray.m32867q());
            if (iM37790h2 != 0) {
                return iM37790h2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    private void m37802u(Atom.ContainerAtom containerAtom) {
        Metadata metadata;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = this.f44695x == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        Atom.LeafAtom leafAtomM37678g = containerAtom.m37678g(1969517665);
        if (leafAtomM37678g != null) {
            Metadata metadataM37681C = AtomParsers.m37681C(leafAtomM37678g);
            gaplessInfoHolder.m37293c(metadataM37681C);
            metadata = metadataM37681C;
        } else {
            metadata = null;
        }
        Atom.ContainerAtom containerAtomM37677f = containerAtom.m37677f(1835365473);
        Metadata metadataM37699o = containerAtomM37677f != null ? AtomParsers.m37699o(containerAtomM37677f) : null;
        Metadata metadata2 = new Metadata(AtomParsers.m37701q(((Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1836476516))).f44578b));
        Metadata metadata3 = metadataM37699o;
        List listM37680B = AtomParsers.m37680B(containerAtom, gaplessInfoHolder, C16907C.TIME_UNSET, null, (this.f44672a & 1) != 0, z2, new Function() { // from class: androidx.media3.extractor.mp4.c
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Mp4Extractor.m37795n((Track) obj);
            }
        });
        int size = listM37680B.size();
        long j3 = C16907C.TIME_UNSET;
        long jMax = -9223372036854775807L;
        int i4 = 0;
        int size2 = -1;
        while (i4 < size) {
            TrackSampleTable trackSampleTable = (TrackSampleTable) listM37680B.get(i4);
            if (trackSampleTable.f44749b == 0) {
                arrayList = arrayList2;
            } else {
                Track track = trackSampleTable.f44748a;
                ArrayList arrayList3 = arrayList2;
                long j4 = track.f44718e;
                if (j4 == j3) {
                    j4 = trackSampleTable.f44755h;
                }
                jMax = Math.max(jMax, j4);
                Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, this.f44690s.track(i4, track.f44715b));
                int i5 = MimeTypes.AUDIO_TRUEHD.equals(track.f44719f.f38947n) ? trackSampleTable.f44752e * 16 : trackSampleTable.f44752e + 30;
                Format.Builder builderM31843b = track.f44719f.m31843b();
                builderM31843b.m31901a0(i5);
                if (track.f44715b == 2) {
                    if ((this.f44672a & 8) != 0) {
                        builderM31843b.m31907g0(track.f44719f.f38940g | (size2 == -1 ? 1 : 2));
                    }
                    if (j4 > 0 && (i3 = trackSampleTable.f44749b) > 1) {
                        builderM31843b.m31894T(i3 / (j4 / 1000000.0f));
                    }
                }
                MetadataUtil.m37783k(track.f44715b, gaplessInfoHolder, builderM31843b);
                MetadataUtil.m37784l(track.f44715b, metadata3, builderM31843b, this.f44679h.isEmpty() ? null : new Metadata(this.f44679h), metadata, metadata2);
                mp4Track.f44699c.mo35223d(builderM31843b.m31882H());
                if (track.f44715b == 2 && size2 == -1) {
                    size2 = arrayList3.size();
                }
                arrayList = arrayList3;
                arrayList.add(mp4Track);
            }
            i4++;
            arrayList2 = arrayList;
            listM37680B = listM37680B;
            size = size;
            j3 = C16907C.TIME_UNSET;
        }
        this.f44693v = size2;
        this.f44694w = jMax;
        Mp4Track[] mp4TrackArr = (Mp4Track[]) arrayList2.toArray(new Mp4Track[0]);
        this.f44691t = mp4TrackArr;
        this.f44692u = m37791i(mp4TrackArr);
        this.f44690s.endTracks();
        this.f44690s.mo35208c(this);
    }

    /* JADX INFO: renamed from: v */
    private void m37803v(long j3) {
        if (this.f44681j == 1836086884) {
            int i3 = this.f44683l;
            this.f44696y = new MotionPhotoMetadata(0L, j3, C16907C.TIME_UNSET, j3 + ((long) i3), this.f44682k - ((long) i3));
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m37804w(ExtractorInput extractorInput) throws ParserException {
        Atom.ContainerAtom containerAtom;
        if (this.f44683l == 0) {
            if (!extractorInput.readFully(this.f44676e.m32857e(), 0, 8, true)) {
                m37800s();
                return false;
            }
            this.f44683l = 8;
            this.f44676e.m32852U(0);
            this.f44682k = this.f44676e.m32841J();
            this.f44681j = this.f44676e.m32867q();
        }
        long j3 = this.f44682k;
        if (j3 == 1) {
            extractorInput.readFully(this.f44676e.m32857e(), 8, 8);
            this.f44683l += 8;
            this.f44682k = this.f44676e.m32844M();
        } else if (j3 == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && (containerAtom = (Atom.ContainerAtom) this.f44677f.peek()) != null) {
                length = containerAtom.f44575b;
            }
            if (length != -1) {
                this.f44682k = (length - extractorInput.getPosition()) + ((long) this.f44683l);
            }
        }
        if (this.f44682k < this.f44683l) {
            throw ParserException.m32136d("Atom size less than header length (unsupported).");
        }
        if (m37785A(this.f44681j)) {
            long position = extractorInput.getPosition();
            long j4 = this.f44682k;
            int i3 = this.f44683l;
            long j5 = (position + j4) - ((long) i3);
            if (j4 != i3 && this.f44681j == 1835365473) {
                m37798q(extractorInput);
            }
            this.f44677f.push(new Atom.ContainerAtom(this.f44681j, j5));
            if (this.f44682k == this.f44683l) {
                m37799r(j5);
            } else {
                m37792j();
            }
        } else if (m37786B(this.f44681j)) {
            Assertions.m32646g(this.f44683l == 8);
            Assertions.m32646g(this.f44682k <= 2147483647L);
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f44682k);
            System.arraycopy(this.f44676e.m32857e(), 0, parsableByteArray.m32857e(), 0, 8);
            this.f44684m = parsableByteArray;
            this.f44680i = 1;
        } else {
            m37803v(extractorInput.getPosition() - ((long) this.f44683l));
            this.f44684m = null;
            this.f44680i = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    private boolean m37805x(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        long j3 = this.f44682k - ((long) this.f44683l);
        long position = extractorInput.getPosition() + j3;
        ParsableByteArray parsableByteArray = this.f44684m;
        if (parsableByteArray == null) {
            if (!this.f44689r && this.f44681j == 1835295092) {
                this.f44695x = 1;
            }
            if (j3 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                extractorInput.skipFully((int) j3);
            } else {
                positionHolder.f44084a = extractorInput.getPosition() + j3;
                z2 = true;
            }
            m37799r(position);
            return (z2 || this.f44680i == 2) ? false : true;
        }
        extractorInput.readFully(parsableByteArray.m32857e(), this.f44683l, (int) j3);
        if (this.f44681j == 1718909296) {
            this.f44689r = true;
            this.f44695x = m37801t(parsableByteArray);
        } else if (!this.f44677f.isEmpty()) {
            ((Atom.ContainerAtom) this.f44677f.peek()).m37676e(new Atom.LeafAtom(this.f44681j, parsableByteArray));
        }
        z2 = false;
        m37799r(position);
        if (z2) {
        }
    }

    /* JADX INFO: renamed from: y */
    private int m37806y(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        long position = extractorInput.getPosition();
        if (this.f44685n == -1) {
            int iM37794m = m37794m(position);
            this.f44685n = iM37794m;
            if (iM37794m == -1) {
                return -1;
            }
        }
        Mp4Track mp4Track = this.f44691t[this.f44685n];
        TrackOutput trackOutput = mp4Track.f44699c;
        int i3 = mp4Track.f44701e;
        TrackSampleTable trackSampleTable = mp4Track.f44698b;
        long j3 = trackSampleTable.f44750c[i3];
        int i4 = trackSampleTable.f44751d[i3];
        TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f44700d;
        long j4 = (j3 - position) + ((long) this.f44686o);
        if (j4 < 0 || j4 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            int i5 = 1;
            positionHolder.f44084a = j3;
            return i5;
        }
        if (mp4Track.f44697a.f44720g == 1) {
            j4 += 8;
            i4 -= 8;
        }
        extractorInput.skipFully((int) j4);
        Track track = mp4Track.f44697a;
        if (track.f44723j == 0) {
            if ("audio/ac4".equals(track.f44719f.f38947n)) {
                if (this.f44687p == 0) {
                    Ac4Util.m37175a(i4, this.f44675d);
                    trackOutput.mo35221b(this.f44675d, 7);
                    this.f44687p += 7;
                }
                i4 += 7;
            } else if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m37327d(extractorInput);
            }
            while (true) {
                int i6 = this.f44687p;
                if (i6 >= i4) {
                    break;
                }
                int iMo35224e = trackOutput.mo35224e(extractorInput, i4 - i6, false);
                this.f44686o += iMo35224e;
                this.f44687p += iMo35224e;
                this.f44688q -= iMo35224e;
            }
        } else {
            byte[] bArrM32857e = this.f44674c.m32857e();
            bArrM32857e[0] = 0;
            bArrM32857e[1] = 0;
            bArrM32857e[2] = 0;
            int i7 = mp4Track.f44697a.f44723j;
            int i8 = 4 - i7;
            while (this.f44687p < i4) {
                int i9 = this.f44688q;
                if (i9 == 0) {
                    extractorInput.readFully(bArrM32857e, i8, i7);
                    this.f44686o += i7;
                    this.f44674c.m32852U(0);
                    int iM32867q = this.f44674c.m32867q();
                    if (iM32867q < 0) {
                        throw ParserException.m32133a("Invalid NAL length", null);
                    }
                    this.f44688q = iM32867q;
                    this.f44673b.m32852U(0);
                    trackOutput.mo35221b(this.f44673b, 4);
                    this.f44687p += 4;
                    i4 += i8;
                } else {
                    int iMo35224e2 = trackOutput.mo35224e(extractorInput, i9, false);
                    this.f44686o += iMo35224e2;
                    this.f44687p += iMo35224e2;
                    this.f44688q -= iMo35224e2;
                }
            }
        }
        int i10 = i4;
        TrackSampleTable trackSampleTable2 = mp4Track.f44698b;
        long j5 = trackSampleTable2.f44753f[i3];
        int i11 = trackSampleTable2.f44754g[i3];
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m37326c(trackOutput, j5, i11, i10, 0, null);
            if (i3 + 1 == mp4Track.f44698b.f44749b) {
                trueHdSampleRechunker.m37324a(trackOutput, null);
            }
        } else {
            trackOutput.mo35225f(j5, i11, i10, 0, null);
        }
        mp4Track.f44701e++;
        this.f44685n = -1;
        this.f44686o = 0;
        this.f44687p = 0;
        this.f44688q = 0;
        return 0;
    }

    /* JADX INFO: renamed from: z */
    private int m37807z(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int iM37824c = this.f44678g.m37824c(extractorInput, positionHolder, this.f44679h);
        if (iM37824c == 1 && positionHolder.f44084a == 0) {
            m37792j();
        }
        return iM37824c;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        while (true) {
            int i3 = this.f44680i;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        return m37806y(extractorInput, positionHolder);
                    }
                    if (i3 == 3) {
                        return m37807z(extractorInput, positionHolder);
                    }
                    throw new IllegalStateException();
                }
                if (m37805x(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!m37804w(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return Sniffer.m37829d(extractorInput, (this.f44672a & 2) != 0);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44690s = extractorOutput;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44694w;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        return m37808k(j3, -1);
    }

    @Override // androidx.media3.extractor.SeekMap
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
    /* JADX INFO: renamed from: k */
    public SeekMap.SeekPoints m37808k(long j3, int i3) {
        long j4;
        long j5;
        long jM37797p;
        long j6;
        int i4;
        Mp4Track[] mp4TrackArr;
        TrackSampleTable trackSampleTable;
        int iM37840b;
        Mp4Track[] mp4TrackArr2 = this.f44691t;
        if (mp4TrackArr2.length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.f44089c);
        }
        int i5 = i3 != -1 ? i3 : this.f44693v;
        if (i5 != -1) {
            TrackSampleTable trackSampleTable2 = mp4TrackArr2[i5].f44698b;
            int iM37793l = m37793l(trackSampleTable2, j3);
            if (iM37793l == -1) {
                return new SeekMap.SeekPoints(SeekPoint.f44089c);
            }
            j5 = trackSampleTable2.f44753f[iM37793l];
            j4 = trackSampleTable2.f44750c[iM37793l];
            if (j5 < j3 && iM37793l < trackSampleTable2.f44749b - 1 && (iM37840b = trackSampleTable2.m37840b(j3)) != -1 && iM37840b != iM37793l) {
                j6 = trackSampleTable2.f44753f[iM37840b];
                jM37797p = trackSampleTable2.f44750c[iM37840b];
            }
            if (i3 == -1) {
                i4 = 0;
                while (true) {
                    mp4TrackArr = this.f44691t;
                    if (i4 < mp4TrackArr.length) {
                        break;
                    }
                    if (i4 != this.f44693v) {
                        trackSampleTable = mp4TrackArr[i4].f44698b;
                        long jM37797p2 = m37797p(trackSampleTable, j5, j4);
                        if (j6 != C16907C.TIME_UNSET) {
                            jM37797p = m37797p(trackSampleTable, j6, jM37797p);
                        }
                        j4 = jM37797p2;
                    }
                    i4++;
                }
            }
            SeekPoint seekPoint = new SeekPoint(j5, j4);
            return j6 == C16907C.TIME_UNSET ? new SeekMap.SeekPoints(seekPoint) : new SeekMap.SeekPoints(seekPoint, new SeekPoint(j6, jM37797p));
        }
        j4 = Long.MAX_VALUE;
        j5 = j3;
        jM37797p = -1;
        j6 = -9223372036854775807L;
        if (i3 == -1) {
            i4 = 0;
            while (true) {
                mp4TrackArr = this.f44691t;
                if (i4 < mp4TrackArr.length) {
                    break;
                    break;
                }
                if (i4 != this.f44693v) {
                    trackSampleTable = mp4TrackArr[i4].f44698b;
                    long jM37797p3 = m37797p(trackSampleTable, j5, j4);
                    if (j6 != C16907C.TIME_UNSET) {
                        jM37797p = m37797p(trackSampleTable, j6, jM37797p);
                    }
                    j4 = jM37797p3;
                }
                i4++;
            }
        }
        SeekPoint seekPoint2 = new SeekPoint(j5, j4);
        if (j6 == C16907C.TIME_UNSET) {
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44677f.clear();
        this.f44683l = 0;
        this.f44685n = -1;
        this.f44686o = 0;
        this.f44687p = 0;
        this.f44688q = 0;
        if (j3 == 0) {
            if (this.f44680i != 3) {
                m37792j();
                return;
            } else {
                this.f44678g.m37825g();
                this.f44679h.clear();
                return;
            }
        }
        for (Mp4Track mp4Track : this.f44691t) {
            m37787C(mp4Track, j4);
            TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f44700d;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m37325b();
            }
        }
    }
}
