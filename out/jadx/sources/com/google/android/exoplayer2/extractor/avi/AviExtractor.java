package com.google.android.exoplayer2.extractor.avi;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.DummyExtractorOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.UnmodifiableIterator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AviExtractor implements Extractor {

    /* JADX INFO: renamed from: c */
    private int f75378c;

    /* JADX INFO: renamed from: e */
    private AviMainHeaderChunk f75380e;

    /* JADX INFO: renamed from: h */
    private long f75383h;

    /* JADX INFO: renamed from: i */
    private ChunkReader f75384i;

    /* JADX INFO: renamed from: m */
    private int f75388m;

    /* JADX INFO: renamed from: n */
    private boolean f75389n;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75376a = new ParsableByteArray(12);

    /* JADX INFO: renamed from: b */
    private final ChunkHeaderHolder f75377b = new ChunkHeaderHolder();

    /* JADX INFO: renamed from: d */
    private ExtractorOutput f75379d = new DummyExtractorOutput();

    /* JADX INFO: renamed from: g */
    private ChunkReader[] f75382g = new ChunkReader[0];

    /* JADX INFO: renamed from: k */
    private long f75386k = -1;

    /* JADX INFO: renamed from: l */
    private long f75387l = -1;

    /* JADX INFO: renamed from: j */
    private int f75385j = -1;

    /* JADX INFO: renamed from: f */
    private long f75381f = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes6.dex */
    private class AviSeekMap implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final long f75390a;

        public AviSeekMap(long j3) {
            this.f75390a = j3;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return this.f75390a;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            SeekMap.SeekPoints seekPointsM69441i = AviExtractor.this.f75382g[0].m69441i(j3);
            for (int i3 = 1; i3 < AviExtractor.this.f75382g.length; i3++) {
                SeekMap.SeekPoints seekPointsM69441i2 = AviExtractor.this.f75382g[i3].m69441i(j3);
                if (seekPointsM69441i2.f75316a.f75322b < seekPointsM69441i.f75316a.f75322b) {
                    seekPointsM69441i = seekPointsM69441i2;
                }
            }
            return seekPointsM69441i;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ChunkHeaderHolder {

        /* JADX INFO: renamed from: a */
        public int f75392a;

        /* JADX INFO: renamed from: b */
        public int f75393b;

        /* JADX INFO: renamed from: c */
        public int f75394c;

        private ChunkHeaderHolder() {
        }

        /* JADX INFO: renamed from: a */
        public void m69426a(ParsableByteArray parsableByteArray) {
            this.f75392a = parsableByteArray.m73872u();
            this.f75393b = parsableByteArray.m73872u();
            this.f75394c = 0;
        }

        /* JADX INFO: renamed from: b */
        public void m69427b(ParsableByteArray parsableByteArray) throws ParserException {
            m69426a(parsableByteArray);
            if (this.f75392a == 1414744396) {
                this.f75394c = parsableByteArray.m73872u();
                return;
            }
            throw ParserException.m67974a("LIST expected, found: " + this.f75392a, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m69418b(ExtractorInput extractorInput) {
        if ((extractorInput.getPosition() & 1) == 1) {
            extractorInput.skipFully(1);
        }
    }

    /* JADX INFO: renamed from: f */
    private ChunkReader m69419f(int i3) {
        for (ChunkReader chunkReader : this.f75382g) {
            if (chunkReader.m69442j(i3)) {
                return chunkReader;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private void m69420g(ParsableByteArray parsableByteArray) throws ParserException {
        ListChunk listChunkM69449c = ListChunk.m69449c(1819436136, parsableByteArray);
        if (listChunkM69449c.getType() != 1819436136) {
            throw ParserException.m67974a("Unexpected header list type " + listChunkM69449c.getType(), null);
        }
        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) listChunkM69449c.m69450b(AviMainHeaderChunk.class);
        if (aviMainHeaderChunk == null) {
            throw ParserException.m67974a("AviHeader not found", null);
        }
        this.f75380e = aviMainHeaderChunk;
        this.f75381f = ((long) aviMainHeaderChunk.f75397c) * ((long) aviMainHeaderChunk.f75395a);
        ArrayList arrayList = new ArrayList();
        UnmodifiableIterator it = listChunkM69449c.f75417a.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getType() == 1819440243) {
                int i4 = i3 + 1;
                ChunkReader chunkReaderM69423j = m69423j((ListChunk) aviChunk, i3);
                if (chunkReaderM69423j != null) {
                    arrayList.add(chunkReaderM69423j);
                }
                i3 = i4;
            }
        }
        this.f75382g = (ChunkReader[]) arrayList.toArray(new ChunkReader[0]);
        this.f75379d.endTracks();
    }

    /* JADX INFO: renamed from: h */
    private void m69421h(ParsableByteArray parsableByteArray) {
        long jM69422i = m69422i(parsableByteArray);
        while (parsableByteArray.m73855a() >= 16) {
            int iM73872u = parsableByteArray.m73872u();
            int iM73872u2 = parsableByteArray.m73872u();
            long jM73872u = ((long) parsableByteArray.m73872u()) + jM69422i;
            parsableByteArray.m73872u();
            ChunkReader chunkReaderM69419f = m69419f(iM73872u);
            if (chunkReaderM69419f != null) {
                if ((iM73872u2 & 16) == 16) {
                    chunkReaderM69419f.m69437b(jM73872u);
                }
                chunkReaderM69419f.m69443k();
            }
        }
        for (ChunkReader chunkReader : this.f75382g) {
            chunkReader.m69438c();
        }
        this.f75389n = true;
        this.f75379d.mo69328e(new AviSeekMap(this.f75381f));
    }

    /* JADX INFO: renamed from: i */
    private long m69422i(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m73855a() < 16) {
            return 0L;
        }
        int iM73859f = parsableByteArray.m73859f();
        parsableByteArray.m73854V(8);
        long jM73872u = parsableByteArray.m73872u();
        long j3 = this.f75386k;
        long j4 = jM73872u <= j3 ? j3 + 8 : 0L;
        parsableByteArray.m73853U(iM73859f);
        return j4;
    }

    /* JADX INFO: renamed from: j */
    private ChunkReader m69423j(ListChunk listChunk, int i3) {
        AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) listChunk.m69450b(AviStreamHeaderChunk.class);
        StreamFormatChunk streamFormatChunk = (StreamFormatChunk) listChunk.m69450b(StreamFormatChunk.class);
        if (aviStreamHeaderChunk == null) {
            Log.m73742i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (streamFormatChunk == null) {
            Log.m73742i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM69431a = aviStreamHeaderChunk.m69431a();
        Format format = streamFormatChunk.f75419a;
        Format.Builder builderM67570b = format.m67570b();
        builderM67570b.m67621T(i3);
        int i4 = aviStreamHeaderChunk.f75404f;
        if (i4 != 0) {
            builderM67570b.m67626Y(i4);
        }
        StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.m69450b(StreamNameChunk.class);
        if (streamNameChunk != null) {
            builderM67570b.m67624W(streamNameChunk.f75420a);
        }
        int iM73774k = MimeTypes.m73774k(format.f73597n);
        if (iM73774k != 1 && iM73774k != 2) {
            return null;
        }
        TrackOutput trackOutputTrack = this.f75379d.track(i3, iM73774k);
        trackOutputTrack.mo69332d(builderM67570b.m67608G());
        ChunkReader chunkReader = new ChunkReader(i3, iM73774k, jM69431a, aviStreamHeaderChunk.f75403e, trackOutputTrack);
        this.f75381f = jM69431a;
        return chunkReader;
    }

    /* JADX INFO: renamed from: k */
    private int m69424k(ExtractorInput extractorInput) {
        if (extractorInput.getPosition() >= this.f75387l) {
            return -1;
        }
        ChunkReader chunkReader = this.f75384i;
        if (chunkReader == null) {
            m69418b(extractorInput);
            extractorInput.peekFully(this.f75376a.m73858e(), 0, 12);
            this.f75376a.m73853U(0);
            int iM73872u = this.f75376a.m73872u();
            if (iM73872u == 1414744396) {
                this.f75376a.m73853U(8);
                extractorInput.skipFully(this.f75376a.m73872u() != 1769369453 ? 8 : 12);
                extractorInput.resetPeekPosition();
                return 0;
            }
            int iM73872u2 = this.f75376a.m73872u();
            if (iM73872u == 1263424842) {
                this.f75383h = extractorInput.getPosition() + ((long) iM73872u2) + 8;
                return 0;
            }
            extractorInput.skipFully(8);
            extractorInput.resetPeekPosition();
            ChunkReader chunkReaderM69419f = m69419f(iM73872u);
            if (chunkReaderM69419f == null) {
                this.f75383h = extractorInput.getPosition() + ((long) iM73872u2);
                return 0;
            }
            chunkReaderM69419f.m69446n(iM73872u2);
            this.f75384i = chunkReaderM69419f;
        } else if (chunkReader.m69445m(extractorInput)) {
            this.f75384i = null;
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    private boolean m69425l(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        if (this.f75383h != -1) {
            long position = extractorInput.getPosition();
            long j3 = this.f75383h;
            if (j3 < position || j3 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                positionHolder.f75315a = j3;
                z2 = true;
            } else {
                extractorInput.skipFully((int) (j3 - position));
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f75383h = -1L;
        return z2;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75378c = 0;
        this.f75379d = extractorOutput;
        this.f75383h = -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f75376a.m73858e(), 0, 12);
        this.f75376a.m73853U(0);
        if (this.f75376a.m73872u() != 1179011410) {
            return false;
        }
        this.f75376a.m73854V(4);
        return this.f75376a.m73872u() == 541677121;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        if (m69425l(extractorInput, positionHolder)) {
            return 1;
        }
        switch (this.f75378c) {
            case 0:
                if (!mo69336d(extractorInput)) {
                    throw ParserException.m67974a("AVI Header List not found", null);
                }
                extractorInput.skipFully(12);
                this.f75378c = 1;
                return 0;
            case 1:
                extractorInput.readFully(this.f75376a.m73858e(), 0, 12);
                this.f75376a.m73853U(0);
                this.f75377b.m69427b(this.f75376a);
                ChunkHeaderHolder chunkHeaderHolder = this.f75377b;
                if (chunkHeaderHolder.f75394c == 1819436136) {
                    this.f75385j = chunkHeaderHolder.f75393b;
                    this.f75378c = 2;
                    return 0;
                }
                throw ParserException.m67974a("hdrl expected, found: " + this.f75377b.f75394c, null);
            case 2:
                int i3 = this.f75385j - 4;
                ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
                extractorInput.readFully(parsableByteArray.m73858e(), 0, i3);
                m69420g(parsableByteArray);
                this.f75378c = 3;
                return 0;
            case 3:
                if (this.f75386k != -1) {
                    long position = extractorInput.getPosition();
                    long j3 = this.f75386k;
                    if (position != j3) {
                        this.f75383h = j3;
                        return 0;
                    }
                }
                extractorInput.peekFully(this.f75376a.m73858e(), 0, 12);
                extractorInput.resetPeekPosition();
                this.f75376a.m73853U(0);
                this.f75377b.m69426a(this.f75376a);
                int iM73872u = this.f75376a.m73872u();
                int i4 = this.f75377b.f75392a;
                if (i4 == 1179011410) {
                    extractorInput.skipFully(12);
                    return 0;
                }
                if (i4 != 1414744396 || iM73872u != 1769369453) {
                    this.f75383h = extractorInput.getPosition() + ((long) this.f75377b.f75393b) + 8;
                    return 0;
                }
                long position2 = extractorInput.getPosition();
                this.f75386k = position2;
                this.f75387l = position2 + ((long) this.f75377b.f75393b) + 8;
                if (!this.f75389n) {
                    if (((AviMainHeaderChunk) Assertions.m73586e(this.f75380e)).m69429a()) {
                        this.f75378c = 4;
                        this.f75383h = this.f75387l;
                        return 0;
                    }
                    this.f75379d.mo69328e(new SeekMap.Unseekable(this.f75381f));
                    this.f75389n = true;
                }
                this.f75383h = extractorInput.getPosition() + 12;
                this.f75378c = 6;
                return 0;
            case 4:
                extractorInput.readFully(this.f75376a.m73858e(), 0, 8);
                this.f75376a.m73853U(0);
                int iM73872u2 = this.f75376a.m73872u();
                int iM73872u3 = this.f75376a.m73872u();
                if (iM73872u2 == 829973609) {
                    this.f75378c = 5;
                    this.f75388m = iM73872u3;
                } else {
                    this.f75383h = extractorInput.getPosition() + ((long) iM73872u3);
                }
                return 0;
            case 5:
                ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f75388m);
                extractorInput.readFully(parsableByteArray2.m73858e(), 0, this.f75388m);
                m69421h(parsableByteArray2);
                this.f75378c = 6;
                this.f75383h = this.f75386k;
                return 0;
            case 6:
                return m69424k(extractorInput);
            default:
                throw new AssertionError();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75383h = -1L;
        this.f75384i = null;
        for (ChunkReader chunkReader : this.f75382g) {
            chunkReader.m69447o(j3);
        }
        if (j3 != 0) {
            this.f75378c = 6;
        } else if (this.f75382g.length == 0) {
            this.f75378c = 0;
        } else {
            this.f75378c = 3;
        }
    }
}
