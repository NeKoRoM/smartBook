package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.VorbisUtil;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class VorbisReader extends StreamReader {

    /* JADX INFO: renamed from: n */
    private VorbisSetup f44814n;

    /* JADX INFO: renamed from: o */
    private int f44815o;

    /* JADX INFO: renamed from: p */
    private boolean f44816p;

    /* JADX INFO: renamed from: q */
    private VorbisUtil.VorbisIdHeader f44817q;

    /* JADX INFO: renamed from: r */
    private VorbisUtil.CommentHeader f44818r;

    static final class VorbisSetup {

        /* JADX INFO: renamed from: a */
        public final VorbisUtil.VorbisIdHeader f44819a;

        /* JADX INFO: renamed from: b */
        public final VorbisUtil.CommentHeader f44820b;

        /* JADX INFO: renamed from: c */
        public final byte[] f44821c;

        /* JADX INFO: renamed from: d */
        public final VorbisUtil.Mode[] f44822d;

        /* JADX INFO: renamed from: e */
        public final int f44823e;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i3) {
            this.f44819a = vorbisIdHeader;
            this.f44820b = commentHeader;
            this.f44821c = bArr;
            this.f44822d = modeArr;
            this.f44823e = i3;
        }
    }

    VorbisReader() {
    }

    /* JADX INFO: renamed from: n */
    static void m37883n(ParsableByteArray parsableByteArray, long j3) {
        if (parsableByteArray.m32855b() < parsableByteArray.m32859g() + 4) {
            parsableByteArray.m32849R(Arrays.copyOf(parsableByteArray.m32857e(), parsableByteArray.m32859g() + 4));
        } else {
            parsableByteArray.m32851T(parsableByteArray.m32859g() + 4);
        }
        byte[] bArrM32857e = parsableByteArray.m32857e();
        bArrM32857e[parsableByteArray.m32859g() - 4] = (byte) (j3 & 255);
        bArrM32857e[parsableByteArray.m32859g() - 3] = (byte) ((j3 >>> 8) & 255);
        bArrM32857e[parsableByteArray.m32859g() - 2] = (byte) ((j3 >>> 16) & 255);
        bArrM32857e[parsableByteArray.m32859g() - 1] = (byte) ((j3 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: o */
    private static int m37884o(byte b3, VorbisSetup vorbisSetup) {
        return !vorbisSetup.f44822d[m37885p(b3, vorbisSetup.f44823e, 1)].f44119a ? vorbisSetup.f44819a.f44129g : vorbisSetup.f44819a.f44130h;
    }

    /* JADX INFO: renamed from: p */
    static int m37885p(byte b3, int i3, int i4) {
        return (b3 >> i4) & (255 >>> (8 - i3));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m37886r(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.m37347o(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: e */
    protected void mo37880e(long j3) {
        super.mo37880e(j3);
        this.f44816p = j3 != 0;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f44817q;
        this.f44815o = vorbisIdHeader != null ? vorbisIdHeader.f44129g : 0;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo37853f(ParsableByteArray parsableByteArray) {
        if ((parsableByteArray.m32857e()[0] & 1) == 1) {
            return -1L;
        }
        int iM37884o = m37884o(parsableByteArray.m32857e()[0], (VorbisSetup) Assertions.m32648i(this.f44814n));
        long j3 = this.f44816p ? (this.f44815o + iM37884o) / 4 : 0;
        m37883n(parsableByteArray, j3);
        this.f44816p = true;
        this.f44815o = iM37884o;
        return j3;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: h */
    protected boolean mo37854h(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) throws ParserException {
        if (this.f44814n != null) {
            Assertions.m32644e(setupData.f44812a);
            return false;
        }
        VorbisSetup vorbisSetupM37887q = m37887q(parsableByteArray);
        this.f44814n = vorbisSetupM37887q;
        if (vorbisSetupM37887q == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = vorbisSetupM37887q.f44819a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader.f44132j);
        arrayList.add(vorbisSetupM37887q.f44821c);
        setupData.f44812a = new Format.Builder().m31909i0(MimeTypes.AUDIO_VORBIS).m31884J(vorbisIdHeader.f44127e).m31904d0(vorbisIdHeader.f44126d).m31885K(vorbisIdHeader.f44124b).m31910j0(vorbisIdHeader.f44125c).m31898X(arrayList).m31902b0(VorbisUtil.m37336d(ImmutableList.m80207w(vorbisSetupM37887q.f44820b.f44117b))).m31882H();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo37855l(boolean z2) {
        super.mo37855l(z2);
        if (z2) {
            this.f44814n = null;
            this.f44817q = null;
            this.f44818r = null;
        }
        this.f44815o = 0;
        this.f44816p = false;
    }

    /* JADX INFO: renamed from: q */
    VorbisSetup m37887q(ParsableByteArray parsableByteArray) throws ParserException {
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f44817q;
        if (vorbisIdHeader == null) {
            this.f44817q = VorbisUtil.m37344l(parsableByteArray);
            return null;
        }
        VorbisUtil.CommentHeader commentHeader = this.f44818r;
        if (commentHeader == null) {
            this.f44818r = VorbisUtil.m37342j(parsableByteArray);
            return null;
        }
        byte[] bArr = new byte[parsableByteArray.m32859g()];
        System.arraycopy(parsableByteArray.m32857e(), 0, bArr, 0, parsableByteArray.m32859g());
        VorbisUtil.Mode[] modeArrM37345m = VorbisUtil.m37345m(parsableByteArray, vorbisIdHeader.f44124b);
        return new VorbisSetup(vorbisIdHeader, commentHeader, bArr, modeArrM37345m, VorbisUtil.m37334b(modeArrM37345m.length - 1));
    }
}
