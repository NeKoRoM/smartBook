package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class SeiReader {

    /* JADX INFO: renamed from: a */
    private final List f45522a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f45523b;

    public SeiReader(List list) {
        this.f45522a = list;
        this.f45523b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m38399a(long j3, ParsableByteArray parsableByteArray) {
        CeaUtil.m37223a(j3, parsableByteArray, this.f45523b);
    }

    /* JADX INFO: renamed from: b */
    public void m38400b(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f45523b.length; i3++) {
            trackIdGenerator.m38435a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 3);
            Format format = (Format) this.f45522a.get(i3);
            String str = format.f38947n;
            Assertions.m32641b(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            String strM38436b = format.f38936b;
            if (strM38436b == null) {
                strM38436b = trackIdGenerator.m38436b();
            }
            trackOutputTrack.mo35223d(new Format.Builder().m31897W(strM38436b).m31909i0(str).m31911k0(format.f38939f).m31900Z(format.f38938d).m31883I(format.f38930F).m31898X(format.f38949p).m31882H());
            this.f45523b[i3] = trackOutputTrack;
        }
    }
}
