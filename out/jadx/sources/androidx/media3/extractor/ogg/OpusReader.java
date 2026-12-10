package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class OpusReader extends StreamReader {

    /* JADX INFO: renamed from: o */
    private static final byte[] f44796o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p */
    private static final byte[] f44797p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n */
    private boolean f44798n;

    OpusReader() {
    }

    /* JADX INFO: renamed from: n */
    private static boolean m37871n(ParsableByteArray parsableByteArray, byte[] bArr) {
        if (parsableByteArray.m32854a() < bArr.length) {
            return false;
        }
        int iM32858f = parsableByteArray.m32858f();
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.m32863l(bArr2, 0, bArr.length);
        parsableByteArray.m32852U(iM32858f);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m37872o(ParsableByteArray parsableByteArray) {
        return m37871n(parsableByteArray, f44796o);
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo37853f(ParsableByteArray parsableByteArray) {
        return m37878c(OpusUtil.m37315e(parsableByteArray.m32857e()));
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: h */
    protected boolean mo37854h(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) {
        if (m37871n(parsableByteArray, f44796o)) {
            byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.m32857e(), parsableByteArray.m32859g());
            int iM37313c = OpusUtil.m37313c(bArrCopyOf);
            List listM37311a = OpusUtil.m37311a(bArrCopyOf);
            if (setupData.f44812a != null) {
                return true;
            }
            setupData.f44812a = new Format.Builder().m31909i0(MimeTypes.AUDIO_OPUS).m31885K(iM37313c).m31910j0(48000).m31898X(listM37311a).m31882H();
            return true;
        }
        byte[] bArr = f44797p;
        if (!m37871n(parsableByteArray, bArr)) {
            Assertions.m32648i(setupData.f44812a);
            return false;
        }
        Assertions.m32648i(setupData.f44812a);
        if (this.f44798n) {
            return true;
        }
        this.f44798n = true;
        parsableByteArray.m32853V(bArr.length);
        Metadata metadataM37336d = VorbisUtil.m37336d(ImmutableList.m80207w(VorbisUtil.m37343k(parsableByteArray, false, false).f44117b));
        if (metadataM37336d == null) {
            return true;
        }
        setupData.f44812a = setupData.f44812a.m31843b().m31902b0(metadataM37336d.m32104b(setupData.f44812a.f38945l)).m31882H();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo37855l(boolean z2) {
        super.mo37855l(z2);
        if (z2) {
            this.f44798n = false;
        }
    }
}
