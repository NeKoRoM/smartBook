package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
public final class RtpAc3Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78519a;

    /* JADX INFO: renamed from: c */
    private TrackOutput f78521c;

    /* JADX INFO: renamed from: d */
    private int f78522d;

    /* JADX INFO: renamed from: f */
    private long f78524f;

    /* JADX INFO: renamed from: g */
    private long f78525g;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f78520b = new ParsableBitArray();

    /* JADX INFO: renamed from: e */
    private long f78523e = C16907C.TIME_UNSET;

    public RtpAc3Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78519a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private void m72125d() {
        if (this.f78522d > 0) {
            m72126e();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m72126e() {
        ((TrackOutput) Util.m74036j(this.f78521c)).mo69333e(this.f78524f, 1, this.f78522d, 0, null);
        this.f78522d = 0;
    }

    /* JADX INFO: renamed from: f */
    private void m72127f(ParsableByteArray parsableByteArray, boolean z2, int i3, long j3) {
        int iM73855a = parsableByteArray.m73855a();
        ((TrackOutput) Assertions.m73586e(this.f78521c)).mo69331c(parsableByteArray, iM73855a);
        this.f78522d += iM73855a;
        this.f78524f = j3;
        if (z2 && i3 == 3) {
            m72126e();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m72128g(ParsableByteArray parsableByteArray, int i3, long j3) {
        this.f78520b.m73823n(parsableByteArray.m73858e());
        this.f78520b.m73828s(2);
        for (int i4 = 0; i4 < i3; i4++) {
            Ac3Util.SyncFrameInfo syncFrameInfoM68654f = Ac3Util.m68654f(this.f78520b);
            ((TrackOutput) Assertions.m73586e(this.f78521c)).mo69331c(parsableByteArray, syncFrameInfoM68654f.f74592e);
            ((TrackOutput) Util.m74036j(this.f78521c)).mo69333e(j3, 1, syncFrameInfoM68654f.f74592e, 0, null);
            j3 += ((long) (syncFrameInfoM68654f.f74593f / syncFrameInfoM68654f.f74590c)) * 1000000;
            this.f78520b.m73828s(syncFrameInfoM68654f.f74592e);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m72129h(ParsableByteArray parsableByteArray, long j3) {
        int iM73855a = parsableByteArray.m73855a();
        ((TrackOutput) Assertions.m73586e(this.f78521c)).mo69331c(parsableByteArray, iM73855a);
        ((TrackOutput) Util.m74036j(this.f78521c)).mo69333e(j3, 1, iM73855a, 0, null);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 1);
        this.f78521c = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78519a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        Assertions.m73588g(this.f78523e == C16907C.TIME_UNSET);
        this.f78523e = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        int iM73840H = parsableByteArray.m73840H() & 3;
        int iM73840H2 = parsableByteArray.m73840H() & 255;
        long jM72146a = RtpReaderUtils.m72146a(this.f78525g, j3, this.f78523e, this.f78519a.f78314b);
        if (iM73840H == 0) {
            m72125d();
            if (iM73840H2 == 1) {
                m72129h(parsableByteArray, jM72146a);
                return;
            } else {
                m72128g(parsableByteArray, iM73840H2, jM72146a);
                return;
            }
        }
        if (iM73840H == 1 || iM73840H == 2) {
            m72125d();
        } else if (iM73840H != 3) {
            throw new IllegalArgumentException(String.valueOf(iM73840H));
        }
        m72127f(parsableByteArray, z2, iM73840H, jM72146a);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78523e = j3;
        this.f78525g = j4;
    }
}
