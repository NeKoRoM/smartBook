package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class RtpMp4aReader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78565a;

    /* JADX INFO: renamed from: b */
    private final int f78566b;

    /* JADX INFO: renamed from: c */
    private TrackOutput f78567c;

    /* JADX INFO: renamed from: d */
    private long f78568d;

    /* JADX INFO: renamed from: e */
    private int f78569e;

    /* JADX INFO: renamed from: f */
    private int f78570f;

    /* JADX INFO: renamed from: g */
    private long f78571g;

    /* JADX INFO: renamed from: h */
    private long f78572h;

    public RtpMp4aReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78565a = rtpPayloadFormat;
        try {
            this.f78566b = m72142d(rtpPayloadFormat.f78316d);
            this.f78568d = C16907C.TIME_UNSET;
            this.f78569e = -1;
            this.f78570f = 0;
            this.f78571g = 0L;
            this.f78572h = C16907C.TIME_UNSET;
        } catch (ParserException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m72142d(ImmutableMap immutableMap) throws ParserException {
        String str = (String) immutableMap.get("config");
        int i3 = 0;
        i3 = 0;
        if (str != null && str.length() % 2 == 0) {
            ParsableBitArray parsableBitArray = new ParsableBitArray(Util.m73975J(str));
            int iM73817h = parsableBitArray.m73817h(1);
            if (iM73817h != 0) {
                throw ParserException.m67975b("unsupported audio mux version: " + iM73817h, null);
            }
            Assertions.m73583b(parsableBitArray.m73817h(1) == 1, "Only supports allStreamsSameTimeFraming.");
            int iM73817h2 = parsableBitArray.m73817h(6);
            Assertions.m73583b(parsableBitArray.m73817h(4) == 0, "Only suppors one program.");
            Assertions.m73583b(parsableBitArray.m73817h(3) == 0, "Only suppors one layer.");
            i3 = iM73817h2;
        }
        return i3 + 1;
    }

    /* JADX INFO: renamed from: e */
    private void m72143e() {
        ((TrackOutput) Assertions.m73586e(this.f78567c)).mo69333e(this.f78572h, 1, this.f78570f, 0, null);
        this.f78570f = 0;
        this.f78572h = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78567c = trackOutputTrack;
        ((TrackOutput) Util.m74036j(trackOutputTrack)).mo69332d(this.f78565a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        Assertions.m73588g(this.f78568d == C16907C.TIME_UNSET);
        this.f78568d = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        Assertions.m73590i(this.f78567c);
        int iM71840b = RtpPacket.m71840b(this.f78569e);
        if (this.f78570f > 0 && iM71840b < i3) {
            m72143e();
        }
        for (int i4 = 0; i4 < this.f78566b; i4++) {
            int i5 = 0;
            while (parsableByteArray.m73859f() < parsableByteArray.m73860g()) {
                int iM73840H = parsableByteArray.m73840H();
                i5 += iM73840H;
                if (iM73840H != 255) {
                    break;
                }
            }
            this.f78567c.mo69331c(parsableByteArray, i5);
            this.f78570f += i5;
        }
        this.f78572h = RtpReaderUtils.m72146a(this.f78571g, j3, this.f78568d, this.f78565a.f78314b);
        if (z2) {
            m72143e();
        }
        this.f78569e = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78568d = j3;
        this.f78570f = 0;
        this.f78571g = j4;
    }
}
