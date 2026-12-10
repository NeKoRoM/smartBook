package com.google.android.exoplayer2.extractor.mp3;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.Id3Peeker;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class Mp3Extractor implements Extractor {

    /* JADX INFO: renamed from: u */
    public static final ExtractorsFactory f75630u = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp3.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp3Extractor.m69595n();
        }
    };

    /* JADX INFO: renamed from: v */
    private static final Id3Decoder.FramePredicate f75631v = new Id3Decoder.FramePredicate() { // from class: com.google.android.exoplayer2.extractor.mp3.b
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
        public final boolean evaluate(int i3, int i4, int i5, int i6, int i7) {
            return Mp3Extractor.m69596o(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f75632a;

    /* JADX INFO: renamed from: b */
    private final long f75633b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75634c;

    /* JADX INFO: renamed from: d */
    private final MpegAudioUtil.Header f75635d;

    /* JADX INFO: renamed from: e */
    private final GaplessInfoHolder f75636e;

    /* JADX INFO: renamed from: f */
    private final Id3Peeker f75637f;

    /* JADX INFO: renamed from: g */
    private final TrackOutput f75638g;

    /* JADX INFO: renamed from: h */
    private ExtractorOutput f75639h;

    /* JADX INFO: renamed from: i */
    private TrackOutput f75640i;

    /* JADX INFO: renamed from: j */
    private TrackOutput f75641j;

    /* JADX INFO: renamed from: k */
    private int f75642k;

    /* JADX INFO: renamed from: l */
    private Metadata f75643l;

    /* JADX INFO: renamed from: m */
    private long f75644m;

    /* JADX INFO: renamed from: n */
    private long f75645n;

    /* JADX INFO: renamed from: o */
    private long f75646o;

    /* JADX INFO: renamed from: p */
    private int f75647p;

    /* JADX INFO: renamed from: q */
    private Seeker f75648q;

    /* JADX INFO: renamed from: r */
    private boolean f75649r;

    /* JADX INFO: renamed from: s */
    private boolean f75650s;

    /* JADX INFO: renamed from: t */
    private long f75651t;

    /* JADX INFO: loaded from: classes9.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int i3) {
        this(i3, C16907C.TIME_UNSET);
    }

    public Mp3Extractor(int i3, long j3) {
        this.f75632a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f75633b = j3;
        this.f75634c = new ParsableByteArray(10);
        this.f75635d = new MpegAudioUtil.Header();
        this.f75636e = new GaplessInfoHolder();
        this.f75644m = C16907C.TIME_UNSET;
        this.f75637f = new Id3Peeker();
        DummyTrackOutput dummyTrackOutput = new DummyTrackOutput();
        this.f75638g = dummyTrackOutput;
        this.f75641j = dummyTrackOutput;
    }

    /* JADX INFO: renamed from: f */
    private void m69588f() {
        Assertions.m73590i(this.f75640i);
        Util.m74036j(this.f75639h);
    }

    /* JADX INFO: renamed from: g */
    private Seeker m69589g(ExtractorInput extractorInput) {
        long jM69592k;
        long jMo69580a;
        Seeker seekerM69598q = m69598q(extractorInput);
        MlltSeeker mlltSeekerM69597p = m69597p(this.f75643l, extractorInput.getPosition());
        if (this.f75649r) {
            return new Seeker.UnseekableSeeker();
        }
        if ((this.f75632a & 4) != 0) {
            if (mlltSeekerM69597p != null) {
                jM69592k = mlltSeekerM69597p.getDurationUs();
                jMo69580a = mlltSeekerM69597p.mo69580a();
            } else if (seekerM69598q != null) {
                jM69592k = seekerM69598q.getDurationUs();
                jMo69580a = seekerM69598q.mo69580a();
            } else {
                jM69592k = m69592k(this.f75643l);
                jMo69580a = -1;
            }
            seekerM69598q = new IndexSeeker(jM69592k, extractorInput.getPosition(), jMo69580a);
        } else if (mlltSeekerM69597p != null) {
            seekerM69598q = mlltSeekerM69597p;
        } else if (seekerM69598q == null) {
            seekerM69598q = null;
        }
        if (seekerM69598q == null || !(seekerM69598q.isSeekable() || (this.f75632a & 1) == 0)) {
            return m69591j(extractorInput, (this.f75632a & 2) != 0);
        }
        return seekerM69598q;
    }

    /* JADX INFO: renamed from: h */
    private long m69590h(long j3) {
        return this.f75644m + ((j3 * 1000000) / ((long) this.f75635d.f74871d));
    }

    /* JADX INFO: renamed from: j */
    private Seeker m69591j(ExtractorInput extractorInput, boolean z2) {
        extractorInput.peekFully(this.f75634c.m73858e(), 0, 4);
        this.f75634c.m73853U(0);
        this.f75635d.m68944a(this.f75634c.m73868q());
        return new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.f75635d, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    private static long m69592k(Metadata metadata) {
        if (metadata == null) {
            return C16907C.TIME_UNSET;
        }
        int iM70272e = metadata.m70272e();
        for (int i3 = 0; i3 < iM70272e; i3++) {
            Metadata.Entry entryM70271d = metadata.m70271d(i3);
            if (entryM70271d instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryM70271d;
                if (textInformationFrame.f76620b.equals("TLEN")) {
                    return Util.m73960B0(Long.parseLong((String) textInformationFrame.f76633f.get(0)));
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: l */
    private static int m69593l(ParsableByteArray parsableByteArray, int i3) {
        if (parsableByteArray.m73860g() >= i3 + 4) {
            parsableByteArray.m73853U(i3);
            int iM73868q = parsableByteArray.m73868q();
            if (iM73868q == 1483304551 || iM73868q == 1231971951) {
                return iM73868q;
            }
        }
        if (parsableByteArray.m73860g() < 40) {
            return 0;
        }
        parsableByteArray.m73853U(36);
        return parsableByteArray.m73868q() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m69594m(int i3, long j3) {
        return ((long) (i3 & (-128000))) == (j3 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Extractor[] m69595n() {
        return new Extractor[]{new Mp3Extractor()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ boolean m69596o(int i3, int i4, int i5, int i6, int i7) {
        return (i4 == 67 && i5 == 79 && i6 == 77 && (i7 == 77 || i3 == 2)) || (i4 == 77 && i5 == 76 && i6 == 76 && (i7 == 84 || i3 == 2));
    }

    /* JADX INFO: renamed from: p */
    private static MlltSeeker m69597p(Metadata metadata, long j3) {
        if (metadata == null) {
            return null;
        }
        int iM70272e = metadata.m70272e();
        for (int i3 = 0; i3 < iM70272e; i3++) {
            Metadata.Entry entryM70271d = metadata.m70271d(i3);
            if (entryM70271d instanceof MlltFrame) {
                return MlltSeeker.m69584b(j3, (MlltFrame) entryM70271d, m69592k(metadata));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: q */
    private Seeker m69598q(ExtractorInput extractorInput) {
        int i3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f75635d.f74870c);
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, this.f75635d.f74870c);
        MpegAudioUtil.Header header = this.f75635d;
        if ((header.f74868a & 1) != 0) {
            if (header.f74872e != 1) {
                i3 = 36;
            } else {
                i3 = 21;
            }
        } else if (header.f74872e != 1) {
            i3 = 21;
        } else {
            i3 = 13;
        }
        int iM69593l = m69593l(parsableByteArray, i3);
        if (iM69593l != 1483304551 && iM69593l != 1231971951) {
            if (iM69593l != 1447187017) {
                extractorInput.resetPeekPosition();
                return null;
            }
            VbriSeeker vbriSeekerM69604b = VbriSeeker.m69604b(extractorInput.getLength(), extractorInput.getPosition(), this.f75635d, parsableByteArray);
            extractorInput.skipFully(this.f75635d.f74870c);
            return vbriSeekerM69604b;
        }
        XingSeeker xingSeekerM69605b = XingSeeker.m69605b(extractorInput.getLength(), extractorInput.getPosition(), this.f75635d, parsableByteArray);
        if (xingSeekerM69605b != null && !this.f75636e.m69375a()) {
            extractorInput.resetPeekPosition();
            extractorInput.advancePeekPosition(i3 + 141);
            extractorInput.peekFully(this.f75634c.m73858e(), 0, 3);
            this.f75634c.m73853U(0);
            this.f75636e.m69377d(this.f75634c.m73843K());
        }
        extractorInput.skipFully(this.f75635d.f74870c);
        return (xingSeekerM69605b == null || xingSeekerM69605b.isSeekable() || iM69593l != 1231971951) ? xingSeekerM69605b : m69591j(extractorInput, false);
    }

    /* JADX INFO: renamed from: r */
    private boolean m69599r(ExtractorInput extractorInput) {
        Seeker seeker = this.f75648q;
        if (seeker != null) {
            long jMo69580a = seeker.mo69580a();
            if (jMo69580a != -1 && extractorInput.getPeekPosition() > jMo69580a - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.peekFully(this.f75634c.m73858e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: s */
    private int m69600s(ExtractorInput extractorInput) throws ParserException {
        if (this.f75642k == 0) {
            try {
                m69602u(extractorInput, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f75648q == null) {
            Seeker seekerM69589g = m69589g(extractorInput);
            this.f75648q = seekerM69589g;
            this.f75639h.mo69328e(seekerM69589g);
            this.f75641j.mo69332d(new Format.Builder().m67634g0(this.f75635d.f74869b).m67626Y(4096).m67611J(this.f75635d.f74872e).m67635h0(this.f75635d.f74871d).m67617P(this.f75636e.f75308a).m67618Q(this.f75636e.f75309b).m67627Z((this.f75632a & 8) != 0 ? null : this.f75643l).m67608G());
            this.f75646o = extractorInput.getPosition();
        } else if (this.f75646o != 0) {
            long position = extractorInput.getPosition();
            long j3 = this.f75646o;
            if (position < j3) {
                extractorInput.skipFully((int) (j3 - position));
            }
        }
        return m69601t(extractorInput);
    }

    /* JADX INFO: renamed from: t */
    private int m69601t(ExtractorInput extractorInput) {
        if (this.f75647p == 0) {
            extractorInput.resetPeekPosition();
            if (m69599r(extractorInput)) {
                return -1;
            }
            this.f75634c.m73853U(0);
            int iM73868q = this.f75634c.m73868q();
            if (!m69594m(iM73868q, this.f75642k) || MpegAudioUtil.m68940j(iM73868q) == -1) {
                extractorInput.skipFully(1);
                this.f75642k = 0;
                return 0;
            }
            this.f75635d.m68944a(iM73868q);
            if (this.f75644m == C16907C.TIME_UNSET) {
                this.f75644m = this.f75648q.getTimeUs(extractorInput.getPosition());
                if (this.f75633b != C16907C.TIME_UNSET) {
                    this.f75644m += this.f75633b - this.f75648q.getTimeUs(0L);
                }
            }
            MpegAudioUtil.Header header = this.f75635d;
            this.f75647p = header.f74870c;
            Seeker seeker = this.f75648q;
            if (seeker instanceof IndexSeeker) {
                IndexSeeker indexSeeker = (IndexSeeker) seeker;
                indexSeeker.m69582c(m69590h(this.f75645n + ((long) header.f74874g)), extractorInput.getPosition() + ((long) this.f75635d.f74870c));
                if (this.f75650s && indexSeeker.m69581b(this.f75651t)) {
                    this.f75650s = false;
                    this.f75641j = this.f75640i;
                }
            }
        }
        int iMo69330b = this.f75641j.mo69330b(extractorInput, this.f75647p, true);
        if (iMo69330b == -1) {
            return -1;
        }
        int i3 = this.f75647p - iMo69330b;
        this.f75647p = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f75641j.mo69333e(m69590h(this.f75645n), 1, this.f75635d.f74870c, 0, null);
        this.f75645n += (long) this.f75635d.f74874g;
        this.f75647p = 0;
        return 0;
    }

    /* JADX INFO: renamed from: u */
    private boolean m69602u(ExtractorInput extractorInput, boolean z2) throws ParserException, EOFException {
        int i3;
        int peekPosition;
        int iM68940j;
        int i4 = z2 ? 32768 : 131072;
        extractorInput.resetPeekPosition();
        if (extractorInput.getPosition() == 0) {
            Metadata metadataM69378a = this.f75637f.m69378a(extractorInput, (this.f75632a & 8) == 0 ? null : f75631v);
            this.f75643l = metadataM69378a;
            if (metadataM69378a != null) {
                this.f75636e.m69376c(metadataM69378a);
            }
            peekPosition = (int) extractorInput.getPeekPosition();
            if (!z2) {
                extractorInput.skipFully(peekPosition);
            }
            i3 = 0;
        } else {
            i3 = 0;
            peekPosition = 0;
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (m69599r(extractorInput)) {
                if (i5 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f75634c.m73853U(0);
            int iM73868q = this.f75634c.m73868q();
            if ((i3 == 0 || m69594m(iM73868q, i3)) && (iM68940j = MpegAudioUtil.m68940j(iM73868q)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.f75635d.m68944a(iM73868q);
                    i3 = iM73868q;
                }
                extractorInput.advancePeekPosition(iM68940j - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == i4) {
                    if (z2) {
                        return false;
                    }
                    throw ParserException.m67974a("Searched too many bytes.", null);
                }
                if (z2) {
                    extractorInput.resetPeekPosition();
                    extractorInput.advancePeekPosition(peekPosition + i7);
                } else {
                    extractorInput.skipFully(1);
                }
                i6 = i7;
                i3 = 0;
                i5 = 0;
            }
        }
        if (z2) {
            extractorInput.skipFully(peekPosition + i6);
        } else {
            extractorInput.resetPeekPosition();
        }
        this.f75642k = i3;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75639h = extractorOutput;
        TrackOutput trackOutputTrack = extractorOutput.track(0, 1);
        this.f75640i = trackOutputTrack;
        this.f75641j = trackOutputTrack;
        this.f75639h.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return m69602u(extractorInput, true);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m69588f();
        int iM69600s = m69600s(extractorInput);
        if (iM69600s == -1 && (this.f75648q instanceof IndexSeeker)) {
            long jM69590h = m69590h(this.f75645n);
            if (this.f75648q.getDurationUs() != jM69590h) {
                ((IndexSeeker) this.f75648q).m69583d(jM69590h);
                this.f75639h.mo69328e(this.f75648q);
            }
        }
        return iM69600s;
    }

    /* JADX INFO: renamed from: i */
    public void m69603i() {
        this.f75649r = true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75642k = 0;
        this.f75644m = C16907C.TIME_UNSET;
        this.f75645n = 0L;
        this.f75647p = 0;
        this.f75651t = j4;
        Seeker seeker = this.f75648q;
        if (!(seeker instanceof IndexSeeker) || ((IndexSeeker) seeker).m69581b(j4)) {
            return;
        }
        this.f75650s = true;
        this.f75641j = this.f75638g;
    }
}
