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
final class UserDataReader {

    /* JADX INFO: renamed from: a */
    private final List f76276a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f76277b;

    public UserDataReader(List list) {
        this.f76276a = list;
        this.f76277b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m70004a(long j3, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m73855a() < 9) {
            return;
        }
        int iM73868q = parsableByteArray.m73868q();
        int iM73868q2 = parsableByteArray.m73868q();
        int iM73840H = parsableByteArray.m73840H();
        if (iM73868q == 434 && iM73868q2 == 1195456820 && iM73840H == 3) {
            CeaUtil.m69305b(j3, parsableByteArray, this.f76277b);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m70005b(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f76277b.length; i3++) {
            trackIdGenerator.m69997a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 3);
            Format format = (Format) this.f76276a.get(i3);
            String str = format.f73597n;
            Assertions.m73583b(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            trackOutputTrack.mo69332d(new Format.Builder().m67622U(trackIdGenerator.m69998b()).m67634g0(str).m67636i0(format.f73589f).m67625X(format.f73588d).m67609H(format.f73581F).m67623V(format.f73599p).m67608G());
            this.f76277b[i3] = trackOutputTrack;
        }
    }
}
