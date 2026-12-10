package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class SeiReader {

    /* JADX INFO: renamed from: a */
    private final List f76222a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f76223b;

    public SeiReader(List list) {
        this.f76222a = list;
        this.f76223b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m69961a(long j3, ParsableByteArray parsableByteArray) {
        CeaUtil.m69304a(j3, parsableByteArray, this.f76223b);
    }

    /* JADX INFO: renamed from: b */
    public void m69962b(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f76223b.length; i3++) {
            trackIdGenerator.m69997a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 3);
            Format format = (Format) this.f76222a.get(i3);
            String str = format.f73597n;
            Assertions.m73583b(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            String strM69998b = format.f73586b;
            if (strM69998b == null) {
                strM69998b = trackIdGenerator.m69998b();
            }
            trackOutputTrack.mo69332d(new Format.Builder().m67622U(strM69998b).m67634g0(str).m67636i0(format.f73589f).m67625X(format.f73588d).m67609H(format.f73581F).m67623V(format.f73599p).m67608G());
            this.f76223b[i3] = trackOutputTrack;
        }
    }
}
