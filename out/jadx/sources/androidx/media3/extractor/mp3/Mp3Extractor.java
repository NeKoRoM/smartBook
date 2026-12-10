package androidx.media3.extractor.mp3;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.Id3Peeker;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class Mp3Extractor implements Extractor {

    /* JADX INFO: renamed from: u */
    public static final ExtractorsFactory f44542u = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp3.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp3Extractor.m37660o();
        }
    };

    /* JADX INFO: renamed from: v */
    private static final Id3Decoder.FramePredicate f44543v = new Id3Decoder.FramePredicate() { // from class: androidx.media3.extractor.mp3.b
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        public final boolean evaluate(int i3, int i4, int i5, int i6, int i7) {
            return Mp3Extractor.m37661p(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f44544a;

    /* JADX INFO: renamed from: b */
    private final long f44545b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f44546c;

    /* JADX INFO: renamed from: d */
    private final MpegAudioUtil.Header f44547d;

    /* JADX INFO: renamed from: e */
    private final GaplessInfoHolder f44548e;

    /* JADX INFO: renamed from: f */
    private final Id3Peeker f44549f;

    /* JADX INFO: renamed from: g */
    private final TrackOutput f44550g;

    /* JADX INFO: renamed from: h */
    private ExtractorOutput f44551h;

    /* JADX INFO: renamed from: i */
    private TrackOutput f44552i;

    /* JADX INFO: renamed from: j */
    private TrackOutput f44553j;

    /* JADX INFO: renamed from: k */
    private int f44554k;

    /* JADX INFO: renamed from: l */
    private Metadata f44555l;

    /* JADX INFO: renamed from: m */
    private long f44556m;

    /* JADX INFO: renamed from: n */
    private long f44557n;

    /* JADX INFO: renamed from: o */
    private long f44558o;

    /* JADX INFO: renamed from: p */
    private int f44559p;

    /* JADX INFO: renamed from: q */
    private Seeker f44560q;

    /* JADX INFO: renamed from: r */
    private boolean f44561r;

    /* JADX INFO: renamed from: s */
    private boolean f44562s;

    /* JADX INFO: renamed from: t */
    private long f44563t;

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
        this.f44544a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f44545b = j3;
        this.f44546c = new ParsableByteArray(10);
        this.f44547d = new MpegAudioUtil.Header();
        this.f44548e = new GaplessInfoHolder();
        this.f44556m = C16907C.TIME_UNSET;
        this.f44549f = new Id3Peeker();
        DummyTrackOutput dummyTrackOutput = new DummyTrackOutput();
        this.f44550g = dummyTrackOutput;
        this.f44553j = dummyTrackOutput;
    }

    /* JADX INFO: renamed from: g */
    private void m37653g() {
        Assertions.m32648i(this.f44552i);
        Util.m32999i(this.f44551h);
    }

    /* JADX INFO: renamed from: h */
    private Seeker m37654h(ExtractorInput extractorInput) {
        long jM37657l;
        long jMo37645a;
        Seeker seekerM37663r = m37663r(extractorInput);
        MlltSeeker mlltSeekerM37662q = m37662q(this.f44555l, extractorInput.getPosition());
        if (this.f44561r) {
            return new Seeker.UnseekableSeeker();
        }
        if ((this.f44544a & 4) != 0) {
            if (mlltSeekerM37662q != null) {
                jM37657l = mlltSeekerM37662q.getDurationUs();
                jMo37645a = mlltSeekerM37662q.mo37645a();
            } else if (seekerM37663r != null) {
                jM37657l = seekerM37663r.getDurationUs();
                jMo37645a = seekerM37663r.mo37645a();
            } else {
                jM37657l = m37657l(this.f44555l);
                jMo37645a = -1;
            }
            seekerM37663r = new IndexSeeker(jM37657l, extractorInput.getPosition(), jMo37645a);
        } else if (mlltSeekerM37662q != null) {
            seekerM37663r = mlltSeekerM37662q;
        } else if (seekerM37663r == null) {
            seekerM37663r = null;
        }
        if (seekerM37663r == null || !(seekerM37663r.isSeekable() || (this.f44544a & 1) == 0)) {
            return m37656k(extractorInput, (this.f44544a & 2) != 0);
        }
        return seekerM37663r;
    }

    /* JADX INFO: renamed from: i */
    private long m37655i(long j3) {
        return this.f44556m + ((j3 * 1000000) / ((long) this.f44547d.f44080d));
    }

    /* JADX INFO: renamed from: k */
    private Seeker m37656k(ExtractorInput extractorInput, boolean z2) {
        extractorInput.peekFully(this.f44546c.m32857e(), 0, 4);
        this.f44546c.m32852U(0);
        this.f44547d.m37310a(this.f44546c.m32867q());
        return new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.f44547d, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    private static long m37657l(Metadata metadata) {
        if (metadata == null) {
            return C16907C.TIME_UNSET;
        }
        int iM32107e = metadata.m32107e();
        for (int i3 = 0; i3 < iM32107e; i3++) {
            Metadata.Entry entryM32106d = metadata.m32106d(i3);
            if (entryM32106d instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryM32106d;
                if (textInformationFrame.f44340b.equals("TLEN")) {
                    return Util.m32936G0(Long.parseLong((String) textInformationFrame.f44353f.get(0)));
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: m */
    private static int m37658m(ParsableByteArray parsableByteArray, int i3) {
        if (parsableByteArray.m32859g() >= i3 + 4) {
            parsableByteArray.m32852U(i3);
            int iM32867q = parsableByteArray.m32867q();
            if (iM32867q == 1483304551 || iM32867q == 1231971951) {
                return iM32867q;
            }
        }
        if (parsableByteArray.m32859g() < 40) {
            return 0;
        }
        parsableByteArray.m32852U(36);
        return parsableByteArray.m32867q() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m37659n(int i3, long j3) {
        return ((long) (i3 & (-128000))) == (j3 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Extractor[] m37660o() {
        return new Extractor[]{new Mp3Extractor()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ boolean m37661p(int i3, int i4, int i5, int i6, int i7) {
        return (i4 == 67 && i5 == 79 && i6 == 77 && (i7 == 77 || i3 == 2)) || (i4 == 77 && i5 == 76 && i6 == 76 && (i7 == 84 || i3 == 2));
    }

    /* JADX INFO: renamed from: q */
    private static MlltSeeker m37662q(Metadata metadata, long j3) {
        if (metadata == null) {
            return null;
        }
        int iM32107e = metadata.m32107e();
        for (int i3 = 0; i3 < iM32107e; i3++) {
            Metadata.Entry entryM32106d = metadata.m32106d(i3);
            if (entryM32106d instanceof MlltFrame) {
                return MlltSeeker.m37649b(j3, (MlltFrame) entryM32106d, m37657l(metadata));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: r */
    private Seeker m37663r(ExtractorInput extractorInput) {
        int i3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f44547d.f44079c);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, this.f44547d.f44079c);
        MpegAudioUtil.Header header = this.f44547d;
        if ((header.f44077a & 1) != 0) {
            if (header.f44081e != 1) {
                i3 = 36;
            } else {
                i3 = 21;
            }
        } else if (header.f44081e != 1) {
            i3 = 21;
        } else {
            i3 = 13;
        }
        int iM37658m = m37658m(parsableByteArray, i3);
        if (iM37658m != 1483304551 && iM37658m != 1231971951) {
            if (iM37658m != 1447187017) {
                extractorInput.resetPeekPosition();
                return null;
            }
            VbriSeeker vbriSeekerM37669b = VbriSeeker.m37669b(extractorInput.getLength(), extractorInput.getPosition(), this.f44547d, parsableByteArray);
            extractorInput.skipFully(this.f44547d.f44079c);
            return vbriSeekerM37669b;
        }
        XingSeeker xingSeekerM37670b = XingSeeker.m37670b(extractorInput.getLength(), extractorInput.getPosition(), this.f44547d, parsableByteArray);
        if (xingSeekerM37670b != null && !this.f44548e.m37292a()) {
            extractorInput.resetPeekPosition();
            extractorInput.advancePeekPosition(i3 + 141);
            extractorInput.peekFully(this.f44546c.m32857e(), 0, 3);
            this.f44546c.m32852U(0);
            this.f44548e.m37294d(this.f44546c.m32842K());
        }
        extractorInput.skipFully(this.f44547d.f44079c);
        return (xingSeekerM37670b == null || xingSeekerM37670b.isSeekable() || iM37658m != 1231971951) ? xingSeekerM37670b : m37656k(extractorInput, false);
    }

    /* JADX INFO: renamed from: s */
    private boolean m37664s(ExtractorInput extractorInput) {
        Seeker seeker = this.f44560q;
        if (seeker != null) {
            long jMo37645a = seeker.mo37645a();
            if (jMo37645a != -1 && extractorInput.getPeekPosition() > jMo37645a - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.peekFully(this.f44546c.m32857e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: t */
    private int m37665t(ExtractorInput extractorInput) throws ParserException {
        if (this.f44554k == 0) {
            try {
                m37667v(extractorInput, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f44560q == null) {
            Seeker seekerM37654h = m37654h(extractorInput);
            this.f44560q = seekerM37654h;
            this.f44551h.mo35208c(seekerM37654h);
            this.f44553j.mo35223d(new Format.Builder().m31909i0(this.f44547d.f44078b).m31901a0(4096).m31885K(this.f44547d.f44081e).m31910j0(this.f44547d.f44080d).m31892R(this.f44548e.f44052a).m31893S(this.f44548e.f44053b).m31902b0((this.f44544a & 8) != 0 ? null : this.f44555l).m31882H());
            this.f44558o = extractorInput.getPosition();
        } else if (this.f44558o != 0) {
            long position = extractorInput.getPosition();
            long j3 = this.f44558o;
            if (position < j3) {
                extractorInput.skipFully((int) (j3 - position));
            }
        }
        return m37666u(extractorInput);
    }

    /* JADX INFO: renamed from: u */
    private int m37666u(ExtractorInput extractorInput) {
        if (this.f44559p == 0) {
            extractorInput.resetPeekPosition();
            if (m37664s(extractorInput)) {
                return -1;
            }
            this.f44546c.m32852U(0);
            int iM32867q = this.f44546c.m32867q();
            if (!m37659n(iM32867q, this.f44554k) || MpegAudioUtil.m37306j(iM32867q) == -1) {
                extractorInput.skipFully(1);
                this.f44554k = 0;
                return 0;
            }
            this.f44547d.m37310a(iM32867q);
            if (this.f44556m == C16907C.TIME_UNSET) {
                this.f44556m = this.f44560q.getTimeUs(extractorInput.getPosition());
                if (this.f44545b != C16907C.TIME_UNSET) {
                    this.f44556m += this.f44545b - this.f44560q.getTimeUs(0L);
                }
            }
            MpegAudioUtil.Header header = this.f44547d;
            this.f44559p = header.f44079c;
            Seeker seeker = this.f44560q;
            if (seeker instanceof IndexSeeker) {
                IndexSeeker indexSeeker = (IndexSeeker) seeker;
                indexSeeker.m37647c(m37655i(this.f44557n + ((long) header.f44083g)), extractorInput.getPosition() + ((long) this.f44547d.f44079c));
                if (this.f44562s && indexSeeker.m37646b(this.f44563t)) {
                    this.f44562s = false;
                    this.f44553j = this.f44552i;
                }
            }
        }
        int iMo35224e = this.f44553j.mo35224e(extractorInput, this.f44559p, true);
        if (iMo35224e == -1) {
            return -1;
        }
        int i3 = this.f44559p - iMo35224e;
        this.f44559p = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f44553j.mo35225f(m37655i(this.f44557n), 1, this.f44547d.f44079c, 0, null);
        this.f44557n += (long) this.f44547d.f44083g;
        this.f44559p = 0;
        return 0;
    }

    /* JADX INFO: renamed from: v */
    private boolean m37667v(ExtractorInput extractorInput, boolean z2) throws ParserException, EOFException {
        int i3;
        int peekPosition;
        int iM37306j;
        int i4 = z2 ? 32768 : 131072;
        extractorInput.resetPeekPosition();
        if (extractorInput.getPosition() == 0) {
            Metadata metadataM37296a = this.f44549f.m37296a(extractorInput, (this.f44544a & 8) == 0 ? null : f44543v);
            this.f44555l = metadataM37296a;
            if (metadataM37296a != null) {
                this.f44548e.m37293c(metadataM37296a);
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
            if (m37664s(extractorInput)) {
                if (i5 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f44546c.m32852U(0);
            int iM32867q = this.f44546c.m32867q();
            if ((i3 == 0 || m37659n(iM32867q, i3)) && (iM37306j = MpegAudioUtil.m37306j(iM32867q)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.f44547d.m37310a(iM32867q);
                    i3 = iM32867q;
                }
                extractorInput.advancePeekPosition(iM37306j - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == i4) {
                    if (z2) {
                        return false;
                    }
                    throw ParserException.m32133a("Searched too many bytes.", null);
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
        this.f44554k = i3;
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m37653g();
        int iM37665t = m37665t(extractorInput);
        if (iM37665t == -1 && (this.f44560q instanceof IndexSeeker)) {
            long jM37655i = m37655i(this.f44557n);
            if (this.f44560q.getDurationUs() != jM37655i) {
                ((IndexSeeker) this.f44560q).m37648d(jM37655i);
                this.f44551h.mo35208c(this.f44560q);
            }
        }
        return iM37665t;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return m37667v(extractorInput, true);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44551h = extractorOutput;
        TrackOutput trackOutputTrack = extractorOutput.track(0, 1);
        this.f44552i = trackOutputTrack;
        this.f44553j = trackOutputTrack;
        this.f44551h.endTracks();
    }

    /* JADX INFO: renamed from: j */
    public void m37668j() {
        this.f44561r = true;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44554k = 0;
        this.f44556m = C16907C.TIME_UNSET;
        this.f44557n = 0L;
        this.f44559p = 0;
        this.f44563t = j4;
        Seeker seeker = this.f44560q;
        if (!(seeker instanceof IndexSeeker) || ((IndexSeeker) seeker).m37646b(j4)) {
            return;
        }
        this.f44562s = true;
        this.f44553j = this.f44550g;
    }
}
