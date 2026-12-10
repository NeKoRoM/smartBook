package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Bytes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class RtpMpeg4Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78573a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78574b;

    /* JADX INFO: renamed from: c */
    private int f78575c;

    /* JADX INFO: renamed from: d */
    private long f78576d = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: e */
    private int f78577e = -1;

    /* JADX INFO: renamed from: f */
    private long f78578f;

    /* JADX INFO: renamed from: g */
    private int f78579g;

    public RtpMpeg4Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78573a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private static int m72144d(ParsableByteArray parsableByteArray) {
        int iM81635e = Bytes.m81635e(parsableByteArray.m73858e(), new byte[]{0, 0, 1, -74});
        if (iM81635e == -1) {
            return 0;
        }
        parsableByteArray.m73853U(iM81635e + 4);
        return (parsableByteArray.m73862j() >> 6) == 0 ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78574b = trackOutputTrack;
        ((TrackOutput) Util.m74036j(trackOutputTrack)).mo69332d(this.f78573a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        int iM71840b;
        Assertions.m73590i(this.f78574b);
        int i4 = this.f78577e;
        if (i4 != -1 && i3 != (iM71840b = RtpPacket.m71840b(i4))) {
            Log.m73742i("RtpMpeg4Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
        }
        int iM73855a = parsableByteArray.m73855a();
        this.f78574b.mo69331c(parsableByteArray, iM73855a);
        if (this.f78579g == 0) {
            this.f78575c = m72144d(parsableByteArray);
        }
        this.f78579g += iM73855a;
        if (z2) {
            if (this.f78576d == C16907C.TIME_UNSET) {
                this.f78576d = j3;
            }
            this.f78574b.mo69333e(RtpReaderUtils.m72146a(this.f78578f, j3, this.f78576d, 90000), this.f78575c, this.f78579g, 0, null);
            this.f78579g = 0;
        }
        this.f78577e = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78576d = j3;
        this.f78578f = j4;
        this.f78579g = 0;
    }
}
