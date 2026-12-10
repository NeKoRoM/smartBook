package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import okhttp3.internal.http2.Settings;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class RtpH265Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: c */
    private final RtpPayloadFormat f78558c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f78559d;

    /* JADX INFO: renamed from: e */
    private int f78560e;

    /* JADX INFO: renamed from: h */
    private int f78563h;

    /* JADX INFO: renamed from: i */
    private long f78564i;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f78556a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f78557b = new ParsableByteArray(NalUnitUtil.f80517a);

    /* JADX INFO: renamed from: f */
    private long f78561f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private int f78562g = -1;

    public RtpH265Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78558c = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private static int m72138d(int i3) {
        return (i3 == 19 || i3 == 20) ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    private void m72139e(ParsableByteArray parsableByteArray, int i3) throws ParserException {
        if (parsableByteArray.m73858e().length < 3) {
            throw ParserException.m67976c("Malformed FU header.", null);
        }
        int i4 = parsableByteArray.m73858e()[1] & 7;
        byte b3 = parsableByteArray.m73858e()[2];
        int i5 = b3 & Utf8.REPLACEMENT_BYTE;
        boolean z2 = (b3 & 128) > 0;
        boolean z3 = (b3 & 64) > 0;
        if (z2) {
            this.f78563h += m72141g();
            parsableByteArray.m73858e()[1] = (byte) ((i5 << 1) & 127);
            parsableByteArray.m73858e()[2] = (byte) i4;
            this.f78556a.m73850R(parsableByteArray.m73858e());
            this.f78556a.m73853U(1);
        } else {
            int i6 = (this.f78562g + 1) % Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            if (i3 != i6) {
                Log.m73742i("RtpH265Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i6), Integer.valueOf(i3)));
                return;
            } else {
                this.f78556a.m73850R(parsableByteArray.m73858e());
                this.f78556a.m73853U(3);
            }
        }
        int iM73855a = this.f78556a.m73855a();
        this.f78559d.mo69331c(this.f78556a, iM73855a);
        this.f78563h += iM73855a;
        if (z3) {
            this.f78560e = m72138d(i5);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m72140f(ParsableByteArray parsableByteArray) {
        int iM73855a = parsableByteArray.m73855a();
        this.f78563h += m72141g();
        this.f78559d.mo69331c(parsableByteArray, iM73855a);
        this.f78563h += iM73855a;
        this.f78560e = m72138d((parsableByteArray.m73858e()[0] >> 1) & 63);
    }

    /* JADX INFO: renamed from: g */
    private int m72141g() {
        this.f78557b.m73853U(0);
        int iM73855a = this.f78557b.m73855a();
        ((TrackOutput) Assertions.m73586e(this.f78559d)).mo69331c(this.f78557b, iM73855a);
        return iM73855a;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78559d = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78558c.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) throws ParserException {
        if (parsableByteArray.m73858e().length == 0) {
            throw ParserException.m67976c("Empty RTP data packet.", null);
        }
        int i4 = (parsableByteArray.m73858e()[0] >> 1) & 63;
        Assertions.m73590i(this.f78559d);
        if (i4 >= 0 && i4 < 48) {
            m72140f(parsableByteArray);
        } else {
            if (i4 == 48) {
                throw new UnsupportedOperationException("need to implement processAggregationPacket");
            }
            if (i4 != 49) {
                throw ParserException.m67976c(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i4)), null);
            }
            m72139e(parsableByteArray, i3);
        }
        if (z2) {
            if (this.f78561f == C16907C.TIME_UNSET) {
                this.f78561f = j3;
            }
            this.f78559d.mo69333e(RtpReaderUtils.m72146a(this.f78564i, j3, this.f78561f, 90000), this.f78560e, this.f78563h, 0, null);
            this.f78563h = 0;
        }
        this.f78562g = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78561f = j3;
        this.f78563h = 0;
        this.f78564i = j4;
    }
}
