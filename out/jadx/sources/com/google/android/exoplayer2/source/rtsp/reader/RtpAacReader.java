package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class RtpAacReader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78510a;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f78511b = new ParsableBitArray();

    /* JADX INFO: renamed from: c */
    private final int f78512c;

    /* JADX INFO: renamed from: d */
    private final int f78513d;

    /* JADX INFO: renamed from: e */
    private final int f78514e;

    /* JADX INFO: renamed from: f */
    private final int f78515f;

    /* JADX INFO: renamed from: g */
    private long f78516g;

    /* JADX INFO: renamed from: h */
    private TrackOutput f78517h;

    /* JADX INFO: renamed from: i */
    private long f78518i;

    public RtpAacReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78510a = rtpPayloadFormat;
        this.f78512c = rtpPayloadFormat.f78314b;
        String str = (String) Assertions.m73586e((String) rtpPayloadFormat.f78316d.get(C14170v8.a.f104004s));
        if (Ascii.m79165a(str, "AAC-hbr")) {
            this.f78513d = 13;
            this.f78514e = 3;
        } else {
            if (!Ascii.m79165a(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.f78513d = 6;
            this.f78514e = 2;
        }
        this.f78515f = this.f78514e + this.f78513d;
    }

    /* JADX INFO: renamed from: d */
    private static void m72121d(TrackOutput trackOutput, long j3, int i3) {
        trackOutput.mo69333e(j3, 1, i3, 0, null);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 1);
        this.f78517h = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78510a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        this.f78516g = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        Assertions.m73586e(this.f78517h);
        short sM73836D = parsableByteArray.m73836D();
        int i4 = sM73836D / this.f78515f;
        long jM72146a = RtpReaderUtils.m72146a(this.f78518i, j3, this.f78516g, this.f78512c);
        this.f78511b.m73822m(parsableByteArray);
        if (i4 == 1) {
            int iM73817h = this.f78511b.m73817h(this.f78513d);
            this.f78511b.m73827r(this.f78514e);
            this.f78517h.mo69331c(parsableByteArray, parsableByteArray.m73855a());
            if (z2) {
                m72121d(this.f78517h, jM72146a, iM73817h);
                return;
            }
            return;
        }
        parsableByteArray.m73854V((sM73836D + 7) / 8);
        for (int i5 = 0; i5 < i4; i5++) {
            int iM73817h2 = this.f78511b.m73817h(this.f78513d);
            this.f78511b.m73827r(this.f78514e);
            this.f78517h.mo69331c(parsableByteArray, iM73817h2);
            m72121d(this.f78517h, jM72146a, iM73817h2);
            jM72146a += Util.m73986O0(i4, 1000000L, this.f78512c);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78516g = j3;
        this.f78518i = j4;
    }
}
