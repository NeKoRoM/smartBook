package androidx.media3.extractor.avi;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.DummyExtractorOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.google.common.collect.UnmodifiableIterator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class AviExtractor implements Extractor {

    /* JADX INFO: renamed from: c */
    private int f44156c;

    /* JADX INFO: renamed from: e */
    private AviMainHeaderChunk f44158e;

    /* JADX INFO: renamed from: h */
    private long f44161h;

    /* JADX INFO: renamed from: i */
    private ChunkReader f44162i;

    /* JADX INFO: renamed from: m */
    private int f44166m;

    /* JADX INFO: renamed from: n */
    private boolean f44167n;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44154a = new ParsableByteArray(12);

    /* JADX INFO: renamed from: b */
    private final ChunkHeaderHolder f44155b = new ChunkHeaderHolder();

    /* JADX INFO: renamed from: d */
    private ExtractorOutput f44157d = new DummyExtractorOutput();

    /* JADX INFO: renamed from: g */
    private ChunkReader[] f44160g = new ChunkReader[0];

    /* JADX INFO: renamed from: k */
    private long f44164k = -1;

    /* JADX INFO: renamed from: l */
    private long f44165l = -1;

    /* JADX INFO: renamed from: j */
    private int f44163j = -1;

    /* JADX INFO: renamed from: f */
    private long f44159f = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes11.dex */
    private class AviSeekMap implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final long f44168a;

        public AviSeekMap(long j3) {
            this.f44168a = j3;
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            return this.f44168a;
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            SeekMap.SeekPoints seekPointsM37390i = AviExtractor.this.f44160g[0].m37390i(j3);
            for (int i3 = 1; i3 < AviExtractor.this.f44160g.length; i3++) {
                SeekMap.SeekPoints seekPointsM37390i2 = AviExtractor.this.f44160g[i3].m37390i(j3);
                if (seekPointsM37390i2.f44085a.f44091b < seekPointsM37390i.f44085a.f44091b) {
                    seekPointsM37390i = seekPointsM37390i2;
                }
            }
            return seekPointsM37390i;
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class ChunkHeaderHolder {

        /* JADX INFO: renamed from: a */
        public int f44170a;

        /* JADX INFO: renamed from: b */
        public int f44171b;

        /* JADX INFO: renamed from: c */
        public int f44172c;

        private ChunkHeaderHolder() {
        }

        /* JADX INFO: renamed from: a */
        public void m37375a(ParsableByteArray parsableByteArray) {
            this.f44170a = parsableByteArray.m32871u();
            this.f44171b = parsableByteArray.m32871u();
            this.f44172c = 0;
        }

        /* JADX INFO: renamed from: b */
        public void m37376b(ParsableByteArray parsableByteArray) throws ParserException {
            m37375a(parsableByteArray);
            if (this.f44170a == 1414744396) {
                this.f44172c = parsableByteArray.m32871u();
                return;
            }
            throw ParserException.m32133a("LIST expected, found: " + this.f44170a, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m37367f(ExtractorInput extractorInput) {
        if ((extractorInput.getPosition() & 1) == 1) {
            extractorInput.skipFully(1);
        }
    }

    /* JADX INFO: renamed from: g */
    private ChunkReader m37368g(int i3) {
        for (ChunkReader chunkReader : this.f44160g) {
            if (chunkReader.m37391j(i3)) {
                return chunkReader;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private void m37369h(ParsableByteArray parsableByteArray) throws ParserException {
        ListChunk listChunkM37398c = ListChunk.m37398c(1819436136, parsableByteArray);
        if (listChunkM37398c.getType() != 1819436136) {
            throw ParserException.m32133a("Unexpected header list type " + listChunkM37398c.getType(), null);
        }
        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) listChunkM37398c.m37399b(AviMainHeaderChunk.class);
        if (aviMainHeaderChunk == null) {
            throw ParserException.m32133a("AviHeader not found", null);
        }
        this.f44158e = aviMainHeaderChunk;
        this.f44159f = ((long) aviMainHeaderChunk.f44175c) * ((long) aviMainHeaderChunk.f44173a);
        ArrayList arrayList = new ArrayList();
        UnmodifiableIterator it = listChunkM37398c.f44195a.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getType() == 1819440243) {
                int i4 = i3 + 1;
                ChunkReader chunkReaderM37372k = m37372k((ListChunk) aviChunk, i3);
                if (chunkReaderM37372k != null) {
                    arrayList.add(chunkReaderM37372k);
                }
                i3 = i4;
            }
        }
        this.f44160g = (ChunkReader[]) arrayList.toArray(new ChunkReader[0]);
        this.f44157d.endTracks();
    }

    /* JADX INFO: renamed from: i */
    private void m37370i(ParsableByteArray parsableByteArray) {
        long jM37371j = m37371j(parsableByteArray);
        while (parsableByteArray.m32854a() >= 16) {
            int iM32871u = parsableByteArray.m32871u();
            int iM32871u2 = parsableByteArray.m32871u();
            long jM32871u = ((long) parsableByteArray.m32871u()) + jM37371j;
            parsableByteArray.m32871u();
            ChunkReader chunkReaderM37368g = m37368g(iM32871u);
            if (chunkReaderM37368g != null) {
                if ((iM32871u2 & 16) == 16) {
                    chunkReaderM37368g.m37386b(jM32871u);
                }
                chunkReaderM37368g.m37392k();
            }
        }
        for (ChunkReader chunkReader : this.f44160g) {
            chunkReader.m37387c();
        }
        this.f44167n = true;
        this.f44157d.mo35208c(new AviSeekMap(this.f44159f));
    }

    /* JADX INFO: renamed from: j */
    private long m37371j(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m32854a() < 16) {
            return 0L;
        }
        int iM32858f = parsableByteArray.m32858f();
        parsableByteArray.m32853V(8);
        long jM32871u = parsableByteArray.m32871u();
        long j3 = this.f44164k;
        long j4 = jM32871u <= j3 ? j3 + 8 : 0L;
        parsableByteArray.m32852U(iM32858f);
        return j4;
    }

    /* JADX INFO: renamed from: k */
    private ChunkReader m37372k(ListChunk listChunk, int i3) {
        AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) listChunk.m37399b(AviStreamHeaderChunk.class);
        StreamFormatChunk streamFormatChunk = (StreamFormatChunk) listChunk.m37399b(StreamFormatChunk.class);
        if (aviStreamHeaderChunk == null) {
            Log.m32767i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (streamFormatChunk == null) {
            Log.m32767i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM37380a = aviStreamHeaderChunk.m37380a();
        Format format = streamFormatChunk.f44197a;
        Format.Builder builderM31843b = format.m31843b();
        builderM31843b.m31896V(i3);
        int i4 = aviStreamHeaderChunk.f44182f;
        if (i4 != 0) {
            builderM31843b.m31901a0(i4);
        }
        StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.m37399b(StreamNameChunk.class);
        if (streamNameChunk != null) {
            builderM31843b.m31899Y(streamNameChunk.f44198a);
        }
        int iM32123k = MimeTypes.m32123k(format.f38947n);
        if (iM32123k != 1 && iM32123k != 2) {
            return null;
        }
        TrackOutput trackOutputTrack = this.f44157d.track(i3, iM32123k);
        trackOutputTrack.mo35223d(builderM31843b.m31882H());
        ChunkReader chunkReader = new ChunkReader(i3, iM32123k, jM37380a, aviStreamHeaderChunk.f44181e, trackOutputTrack);
        this.f44159f = jM37380a;
        return chunkReader;
    }

    /* JADX INFO: renamed from: l */
    private int m37373l(ExtractorInput extractorInput) {
        if (extractorInput.getPosition() >= this.f44165l) {
            return -1;
        }
        ChunkReader chunkReader = this.f44162i;
        if (chunkReader == null) {
            m37367f(extractorInput);
            extractorInput.peekFully(this.f44154a.m32857e(), 0, 12);
            this.f44154a.m32852U(0);
            int iM32871u = this.f44154a.m32871u();
            if (iM32871u == 1414744396) {
                this.f44154a.m32852U(8);
                extractorInput.skipFully(this.f44154a.m32871u() != 1769369453 ? 8 : 12);
                extractorInput.resetPeekPosition();
                return 0;
            }
            int iM32871u2 = this.f44154a.m32871u();
            if (iM32871u == 1263424842) {
                this.f44161h = extractorInput.getPosition() + ((long) iM32871u2) + 8;
                return 0;
            }
            extractorInput.skipFully(8);
            extractorInput.resetPeekPosition();
            ChunkReader chunkReaderM37368g = m37368g(iM32871u);
            if (chunkReaderM37368g == null) {
                this.f44161h = extractorInput.getPosition() + ((long) iM32871u2);
                return 0;
            }
            chunkReaderM37368g.m37395n(iM32871u2);
            this.f44162i = chunkReaderM37368g;
        } else if (chunkReader.m37394m(extractorInput)) {
            this.f44162i = null;
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    private boolean m37374m(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        if (this.f44161h != -1) {
            long position = extractorInput.getPosition();
            long j3 = this.f44161h;
            if (j3 < position || j3 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                positionHolder.f44084a = j3;
                z2 = true;
            } else {
                extractorInput.skipFully((int) (j3 - position));
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f44161h = -1L;
        return z2;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        if (m37374m(extractorInput, positionHolder)) {
            return 1;
        }
        switch (this.f44156c) {
            case 0:
                if (!mo35244d(extractorInput)) {
                    throw ParserException.m32133a("AVI Header List not found", null);
                }
                extractorInput.skipFully(12);
                this.f44156c = 1;
                return 0;
            case 1:
                extractorInput.readFully(this.f44154a.m32857e(), 0, 12);
                this.f44154a.m32852U(0);
                this.f44155b.m37376b(this.f44154a);
                ChunkHeaderHolder chunkHeaderHolder = this.f44155b;
                if (chunkHeaderHolder.f44172c == 1819436136) {
                    this.f44163j = chunkHeaderHolder.f44171b;
                    this.f44156c = 2;
                    return 0;
                }
                throw ParserException.m32133a("hdrl expected, found: " + this.f44155b.f44172c, null);
            case 2:
                int i3 = this.f44163j - 4;
                ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
                extractorInput.readFully(parsableByteArray.m32857e(), 0, i3);
                m37369h(parsableByteArray);
                this.f44156c = 3;
                return 0;
            case 3:
                if (this.f44164k != -1) {
                    long position = extractorInput.getPosition();
                    long j3 = this.f44164k;
                    if (position != j3) {
                        this.f44161h = j3;
                        return 0;
                    }
                }
                extractorInput.peekFully(this.f44154a.m32857e(), 0, 12);
                extractorInput.resetPeekPosition();
                this.f44154a.m32852U(0);
                this.f44155b.m37375a(this.f44154a);
                int iM32871u = this.f44154a.m32871u();
                int i4 = this.f44155b.f44170a;
                if (i4 == 1179011410) {
                    extractorInput.skipFully(12);
                    return 0;
                }
                if (i4 != 1414744396 || iM32871u != 1769369453) {
                    this.f44161h = extractorInput.getPosition() + ((long) this.f44155b.f44171b) + 8;
                    return 0;
                }
                long position2 = extractorInput.getPosition();
                this.f44164k = position2;
                this.f44165l = position2 + ((long) this.f44155b.f44171b) + 8;
                if (!this.f44167n) {
                    if (((AviMainHeaderChunk) Assertions.m32644e(this.f44158e)).m37378a()) {
                        this.f44156c = 4;
                        this.f44161h = this.f44165l;
                        return 0;
                    }
                    this.f44157d.mo35208c(new SeekMap.Unseekable(this.f44159f));
                    this.f44167n = true;
                }
                this.f44161h = extractorInput.getPosition() + 12;
                this.f44156c = 6;
                return 0;
            case 4:
                extractorInput.readFully(this.f44154a.m32857e(), 0, 8);
                this.f44154a.m32852U(0);
                int iM32871u2 = this.f44154a.m32871u();
                int iM32871u3 = this.f44154a.m32871u();
                if (iM32871u2 == 829973609) {
                    this.f44156c = 5;
                    this.f44166m = iM32871u3;
                } else {
                    this.f44161h = extractorInput.getPosition() + ((long) iM32871u3);
                }
                return 0;
            case 5:
                ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f44166m);
                extractorInput.readFully(parsableByteArray2.m32857e(), 0, this.f44166m);
                m37370i(parsableByteArray2);
                this.f44156c = 6;
                this.f44161h = this.f44164k;
                return 0;
            case 6:
                return m37373l(extractorInput);
            default:
                throw new AssertionError();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f44154a.m32857e(), 0, 12);
        this.f44154a.m32852U(0);
        if (this.f44154a.m32871u() != 1179011410) {
            return false;
        }
        this.f44154a.m32853V(4);
        return this.f44154a.m32871u() == 541677121;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44156c = 0;
        this.f44157d = extractorOutput;
        this.f44161h = -1L;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44161h = -1L;
        this.f44162i = null;
        for (ChunkReader chunkReader : this.f44160g) {
            chunkReader.m37396o(j3);
        }
        if (j3 != 0) {
            this.f44156c = 6;
        } else if (this.f44160g.length == 0) {
            this.f44156c = 0;
        } else {
            this.f44156c = 3;
        }
    }
}
