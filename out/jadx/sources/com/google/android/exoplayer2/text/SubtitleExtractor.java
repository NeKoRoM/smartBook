package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.IndexSeekMap;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SubtitleExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final SubtitleDecoder f78818a;

    /* JADX INFO: renamed from: d */
    private final Format f78821d;

    /* JADX INFO: renamed from: g */
    private ExtractorOutput f78824g;

    /* JADX INFO: renamed from: h */
    private TrackOutput f78825h;

    /* JADX INFO: renamed from: i */
    private int f78826i;

    /* JADX INFO: renamed from: b */
    private final CueEncoder f78819b = new CueEncoder();

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f78820c = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private final List f78822e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final List f78823f = new ArrayList();

    /* JADX INFO: renamed from: j */
    private int f78827j = 0;

    /* JADX INFO: renamed from: k */
    private long f78828k = C16907C.TIME_UNSET;

    public SubtitleExtractor(SubtitleDecoder subtitleDecoder, Format format) {
        this.f78818a = subtitleDecoder;
        this.f78821d = format.m67570b().m67634g0("text/x-exoplayer-cues").m67612K(format.f73597n).m67608G();
    }

    /* JADX INFO: renamed from: a */
    private void m72246a() throws ParserException, InterruptedIOException {
        try {
            SubtitleInputBuffer subtitleInputBuffer = (SubtitleInputBuffer) this.f78818a.dequeueInputBuffer();
            while (subtitleInputBuffer == null) {
                Thread.sleep(5L);
                subtitleInputBuffer = (SubtitleInputBuffer) this.f78818a.dequeueInputBuffer();
            }
            subtitleInputBuffer.m69062n(this.f78826i);
            subtitleInputBuffer.f75032f.put(this.f78820c.m73858e(), 0, this.f78826i);
            subtitleInputBuffer.f75032f.limit(this.f78826i);
            this.f78818a.queueInputBuffer(subtitleInputBuffer);
            SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) this.f78818a.dequeueOutputBuffer();
            while (subtitleOutputBuffer == null) {
                Thread.sleep(5L);
                subtitleOutputBuffer = (SubtitleOutputBuffer) this.f78818a.dequeueOutputBuffer();
            }
            for (int i3 = 0; i3 < subtitleOutputBuffer.getEventTimeCount(); i3++) {
                byte[] bArrM72229a = this.f78819b.m72229a(subtitleOutputBuffer.getCues(subtitleOutputBuffer.getEventTime(i3)));
                this.f78822e.add(Long.valueOf(subtitleOutputBuffer.getEventTime(i3)));
                this.f78823f.add(new ParsableByteArray(bArrM72229a));
            }
            subtitleOutputBuffer.mo69066m();
        } catch (SubtitleDecoderException e3) {
            throw ParserException.m67974a("SubtitleDecoder failed.", e3);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m72247b(ExtractorInput extractorInput) {
        int iM73856b = this.f78820c.m73856b();
        int i3 = this.f78826i;
        if (iM73856b == i3) {
            this.f78820c.m73857c(i3 + 1024);
        }
        int i4 = extractorInput.read(this.f78820c.m73858e(), this.f78826i, this.f78820c.m73856b() - this.f78826i);
        if (i4 != -1) {
            this.f78826i += i4;
        }
        long length = extractorInput.getLength();
        return (length != -1 && ((long) this.f78826i) == length) || i4 == -1;
    }

    /* JADX INFO: renamed from: f */
    private boolean m72248f(ExtractorInput extractorInput) {
        return extractorInput.skip((extractorInput.getLength() > (-1L) ? 1 : (extractorInput.getLength() == (-1L) ? 0 : -1)) != 0 ? Ints.m81710d(extractorInput.getLength()) : 1024) == -1;
    }

    /* JADX INFO: renamed from: g */
    private void m72249g() {
        Assertions.m73590i(this.f78825h);
        Assertions.m73588g(this.f78822e.size() == this.f78823f.size());
        long j3 = this.f78828k;
        for (int iM74027g = j3 == C16907C.TIME_UNSET ? 0 : Util.m74027g(this.f78822e, Long.valueOf(j3), true, true); iM74027g < this.f78823f.size(); iM74027g++) {
            ParsableByteArray parsableByteArray = (ParsableByteArray) this.f78823f.get(iM74027g);
            parsableByteArray.m73853U(0);
            int length = parsableByteArray.m73858e().length;
            this.f78825h.mo69331c(parsableByteArray, length);
            this.f78825h.mo69333e(((Long) this.f78822e.get(iM74027g)).longValue(), 1, length, 0, null);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        Assertions.m73588g(this.f78827j == 0);
        this.f78824g = extractorOutput;
        this.f78825h = extractorOutput.track(0, 3);
        this.f78824g.endTracks();
        this.f78824g.mo69328e(new IndexSeekMap(new long[]{0}, new long[]{0}, C16907C.TIME_UNSET));
        this.f78825h.mo69332d(this.f78821d);
        this.f78827j = 1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException, InterruptedIOException {
        int i3 = this.f78827j;
        Assertions.m73588g((i3 == 0 || i3 == 5) ? false : true);
        if (this.f78827j == 1) {
            this.f78820c.m73849Q(extractorInput.getLength() != -1 ? Ints.m81710d(extractorInput.getLength()) : 1024);
            this.f78826i = 0;
            this.f78827j = 2;
        }
        if (this.f78827j == 2 && m72247b(extractorInput)) {
            m72246a();
            m72249g();
            this.f78827j = 4;
        }
        if (this.f78827j == 3 && m72248f(extractorInput)) {
            m72249g();
            this.f78827j = 4;
        }
        return this.f78827j == 4 ? -1 : 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
        if (this.f78827j == 5) {
            return;
        }
        this.f78818a.release();
        this.f78827j = 5;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        int i3 = this.f78827j;
        Assertions.m73588g((i3 == 0 || i3 == 5) ? false : true);
        this.f78828k = j4;
        if (this.f78827j == 2) {
            this.f78827j = 1;
        }
        if (this.f78827j == 4) {
            this.f78827j = 3;
        }
    }
}
