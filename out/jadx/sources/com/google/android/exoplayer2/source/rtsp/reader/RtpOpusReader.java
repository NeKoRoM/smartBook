package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
final class RtpOpusReader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78580a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78581b;

    /* JADX INFO: renamed from: d */
    private long f78583d;

    /* JADX INFO: renamed from: f */
    private boolean f78585f;

    /* JADX INFO: renamed from: g */
    private boolean f78586g;

    /* JADX INFO: renamed from: c */
    private long f78582c = -1;

    /* JADX INFO: renamed from: e */
    private int f78584e = -1;

    public RtpOpusReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78580a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private static void m72145d(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        Assertions.m73583b(parsableByteArray.m73860g() > 18, "ID Header has insufficient data");
        Assertions.m73583b(parsableByteArray.m73837E(8).equals("OpusHead"), "ID Header missing");
        Assertions.m73583b(parsableByteArray.m73840H() == 1, "version number must always be 1");
        parsableByteArray.m73853U(iM73859f);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 1);
        this.f78581b = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78580a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        this.f78582c = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        Assertions.m73590i(this.f78581b);
        if (!this.f78585f) {
            m72145d(parsableByteArray);
            List listM68951a = OpusUtil.m68951a(parsableByteArray.m73858e());
            Format.Builder builderM67570b = this.f78580a.f78315c.m67570b();
            builderM67570b.m67623V(listM68951a);
            this.f78581b.mo69332d(builderM67570b.m67608G());
            this.f78585f = true;
        } else if (this.f78586g) {
            int iM71840b = RtpPacket.m71840b(this.f78584e);
            if (i3 != iM71840b) {
                Log.m73742i("RtpOpusReader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
            }
            int iM73855a = parsableByteArray.m73855a();
            this.f78581b.mo69331c(parsableByteArray, iM73855a);
            this.f78581b.mo69333e(RtpReaderUtils.m72146a(this.f78583d, j3, this.f78582c, 48000), 1, iM73855a, 0, null);
        } else {
            Assertions.m73583b(parsableByteArray.m73860g() >= 8, "Comment Header has insufficient data");
            Assertions.m73583b(parsableByteArray.m73837E(8).equals("OpusTags"), "Comment Header should follow ID Header");
            this.f78586g = true;
        }
        this.f78584e = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78582c = j3;
        this.f78583d = j4;
    }
}
