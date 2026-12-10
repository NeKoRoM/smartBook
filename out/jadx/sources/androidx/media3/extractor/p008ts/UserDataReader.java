package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class UserDataReader {

    /* JADX INFO: renamed from: a */
    private final List f45576a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f45577b;

    public UserDataReader(List list) {
        this.f45576a = list;
        this.f45577b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m38442a(long j3, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m32854a() < 9) {
            return;
        }
        int iM32867q = parsableByteArray.m32867q();
        int iM32867q2 = parsableByteArray.m32867q();
        int iM32839H = parsableByteArray.m32839H();
        if (iM32867q == 434 && iM32867q2 == 1195456820 && iM32839H == 3) {
            CeaUtil.m37224b(j3, parsableByteArray, this.f45577b);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38443b(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f45577b.length; i3++) {
            trackIdGenerator.m38435a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 3);
            Format format = (Format) this.f45576a.get(i3);
            String str = format.f38947n;
            Assertions.m32641b(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            trackOutputTrack.mo35223d(new Format.Builder().m31897W(trackIdGenerator.m38436b()).m31909i0(str).m31911k0(format.f38939f).m31900Z(format.f38938d).m31883I(format.f38930F).m31898X(format.f38949p).m31882H());
            this.f45577b[i3] = trackOutputTrack;
        }
    }
}
