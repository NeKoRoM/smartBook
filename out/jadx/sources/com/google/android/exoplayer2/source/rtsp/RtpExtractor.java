package com.google.android.exoplayer2.source.rtsp;

import android.os.SystemClock;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.source.rtsp.reader.DefaultRtpPayloadReaderFactory;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class RtpExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadReader f78274a;

    /* JADX INFO: renamed from: d */
    private final int f78277d;

    /* JADX INFO: renamed from: g */
    private ExtractorOutput f78280g;

    /* JADX INFO: renamed from: h */
    private boolean f78281h;

    /* JADX INFO: renamed from: k */
    private boolean f78284k;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f78275b = new ParsableByteArray(65507);

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f78276c = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private final Object f78278e = new Object();

    /* JADX INFO: renamed from: f */
    private final RtpPacketReorderingQueue f78279f = new RtpPacketReorderingQueue();

    /* JADX INFO: renamed from: i */
    private volatile long f78282i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    private volatile int f78283j = -1;

    /* JADX INFO: renamed from: l */
    private long f78285l = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: m */
    private long f78286m = C16907C.TIME_UNSET;

    public RtpExtractor(RtpPayloadFormat rtpPayloadFormat, int i3) {
        this.f78277d = i3;
        this.f78274a = (RtpPayloadReader) Assertions.m73586e(new DefaultRtpPayloadReaderFactory().m72120a(rtpPayloadFormat));
    }

    /* JADX INFO: renamed from: a */
    private static long m71834a(long j3) {
        return j3 - 30;
    }

    /* JADX INFO: renamed from: b */
    public boolean m71835b() {
        return this.f78281h;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f78274a.mo72122a(extractorOutput, this.f78277d);
        extractorOutput.endTracks();
        extractorOutput.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        this.f78280g = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        Assertions.m73586e(this.f78280g);
        int i3 = extractorInput.read(this.f78275b.m73858e(), 0, 65507);
        if (i3 == -1) {
            return -1;
        }
        if (i3 == 0) {
            return 0;
        }
        this.f78275b.m73853U(0);
        this.f78275b.m73852T(i3);
        RtpPacket rtpPacketM71842d = RtpPacket.m71842d(this.f78275b);
        if (rtpPacketM71842d == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jM71834a = m71834a(jElapsedRealtime);
        this.f78279f.m71864e(rtpPacketM71842d, jElapsedRealtime);
        RtpPacket rtpPacketM71865f = this.f78279f.m71865f(jM71834a);
        if (rtpPacketM71865f == null) {
            return 0;
        }
        if (!this.f78281h) {
            if (this.f78282i == C16907C.TIME_UNSET) {
                this.f78282i = rtpPacketM71865f.f78295h;
            }
            if (this.f78283j == -1) {
                this.f78283j = rtpPacketM71865f.f78294g;
            }
            this.f78274a.mo72123b(this.f78282i, this.f78283j);
            this.f78281h = true;
        }
        synchronized (this.f78278e) {
            try {
                if (!this.f78284k) {
                    do {
                        this.f78276c.m73850R(rtpPacketM71865f.f78298k);
                        this.f78274a.mo72124c(this.f78276c, rtpPacketM71865f.f78295h, rtpPacketM71865f.f78294g, rtpPacketM71865f.f78292e);
                        rtpPacketM71865f = this.f78279f.m71865f(jM71834a);
                    } while (rtpPacketM71865f != null);
                } else if (this.f78285l != C16907C.TIME_UNSET && this.f78286m != C16907C.TIME_UNSET) {
                    this.f78279f.m71866g();
                    this.f78274a.seek(this.f78285l, this.f78286m);
                    this.f78284k = false;
                    this.f78285l = C16907C.TIME_UNSET;
                    this.f78286m = C16907C.TIME_UNSET;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public void m71836f() {
        synchronized (this.f78278e) {
            this.f78284k = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m71837g(int i3) {
        this.f78283j = i3;
    }

    /* JADX INFO: renamed from: h */
    public void m71838h(long j3) {
        this.f78282i = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        synchronized (this.f78278e) {
            try {
                if (!this.f78284k) {
                    this.f78284k = true;
                }
                this.f78285l = j3;
                this.f78286m = j4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
