package com.google.android.exoplayer2.source.rtsp.reader;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class RtpH264Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: c */
    private final RtpPayloadFormat f78549c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f78550d;

    /* JADX INFO: renamed from: e */
    private int f78551e;

    /* JADX INFO: renamed from: h */
    private int f78554h;

    /* JADX INFO: renamed from: i */
    private long f78555i;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f78548b = new ParsableByteArray(NalUnitUtil.f80517a);

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f78547a = new ParsableByteArray();

    /* JADX INFO: renamed from: f */
    private long f78552f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private int f78553g = -1;

    public RtpH264Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78549c = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private static int m72133d(int i3) {
        return i3 == 5 ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    private void m72134e(ParsableByteArray parsableByteArray, int i3) {
        byte b3 = parsableByteArray.m73858e()[0];
        byte b4 = parsableByteArray.m73858e()[1];
        int i4 = (b3 & 224) | (b4 & Ascii.f52492US);
        boolean z2 = (b4 & 128) > 0;
        boolean z3 = (b4 & 64) > 0;
        if (z2) {
            this.f78554h += m72137h();
            parsableByteArray.m73858e()[1] = (byte) i4;
            this.f78547a.m73850R(parsableByteArray.m73858e());
            this.f78547a.m73853U(1);
        } else {
            int iM71840b = RtpPacket.m71840b(this.f78553g);
            if (i3 != iM71840b) {
                Log.m73742i("RtpH264Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
                return;
            } else {
                this.f78547a.m73850R(parsableByteArray.m73858e());
                this.f78547a.m73853U(2);
            }
        }
        int iM73855a = this.f78547a.m73855a();
        this.f78550d.mo69331c(this.f78547a, iM73855a);
        this.f78554h += iM73855a;
        if (z3) {
            this.f78551e = m72133d(i4 & 31);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m72135f(ParsableByteArray parsableByteArray) {
        int iM73855a = parsableByteArray.m73855a();
        this.f78554h += m72137h();
        this.f78550d.mo69331c(parsableByteArray, iM73855a);
        this.f78554h += iM73855a;
        this.f78551e = m72133d(parsableByteArray.m73858e()[0] & Ascii.f52492US);
    }

    /* JADX INFO: renamed from: g */
    private void m72136g(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73840H();
        while (parsableByteArray.m73855a() > 4) {
            int iM73846N = parsableByteArray.m73846N();
            this.f78554h += m72137h();
            this.f78550d.mo69331c(parsableByteArray, iM73846N);
            this.f78554h += iM73846N;
        }
        this.f78551e = 0;
    }

    /* JADX INFO: renamed from: h */
    private int m72137h() {
        this.f78548b.m73853U(0);
        int iM73855a = this.f78548b.m73855a();
        ((TrackOutput) Assertions.m73586e(this.f78550d)).mo69331c(this.f78548b, iM73855a);
        return iM73855a;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78550d = trackOutputTrack;
        ((TrackOutput) Util.m74036j(trackOutputTrack)).mo69332d(this.f78549c.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) throws ParserException {
        try {
            int i4 = parsableByteArray.m73858e()[0] & Ascii.f52492US;
            Assertions.m73590i(this.f78550d);
            if (i4 > 0 && i4 < 24) {
                m72135f(parsableByteArray);
            } else if (i4 == 24) {
                m72136g(parsableByteArray);
            } else {
                if (i4 != 28) {
                    throw ParserException.m67976c(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i4)), null);
                }
                m72134e(parsableByteArray, i3);
            }
            if (z2) {
                if (this.f78552f == C16907C.TIME_UNSET) {
                    this.f78552f = j3;
                }
                this.f78550d.mo69333e(RtpReaderUtils.m72146a(this.f78555i, j3, this.f78552f, 90000), this.f78551e, this.f78554h, 0, null);
                this.f78554h = 0;
            }
            this.f78553g = i3;
        } catch (IndexOutOfBoundsException e3) {
            throw ParserException.m67976c(null, e3);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78552f = j3;
        this.f78554h = 0;
        this.f78555i = j4;
    }
}
