package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class VorbisReader extends StreamReader {

    /* JADX INFO: renamed from: n */
    private VorbisSetup f75906n;

    /* JADX INFO: renamed from: o */
    private int f75907o;

    /* JADX INFO: renamed from: p */
    private boolean f75908p;

    /* JADX INFO: renamed from: q */
    private VorbisUtil.VorbisIdHeader f75909q;

    /* JADX INFO: renamed from: r */
    private VorbisUtil.CommentHeader f75910r;

    /* JADX INFO: loaded from: classes9.dex */
    static final class VorbisSetup {

        /* JADX INFO: renamed from: a */
        public final VorbisUtil.VorbisIdHeader f75911a;

        /* JADX INFO: renamed from: b */
        public final VorbisUtil.CommentHeader f75912b;

        /* JADX INFO: renamed from: c */
        public final byte[] f75913c;

        /* JADX INFO: renamed from: d */
        public final VorbisUtil.Mode[] f75914d;

        /* JADX INFO: renamed from: e */
        public final int f75915e;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i3) {
            this.f75911a = vorbisIdHeader;
            this.f75912b = commentHeader;
            this.f75913c = bArr;
            this.f75914d = modeArr;
            this.f75915e = i3;
        }
    }

    VorbisReader() {
    }

    /* JADX INFO: renamed from: n */
    static void m69818n(ParsableByteArray parsableByteArray, long j3) {
        if (parsableByteArray.m73856b() < parsableByteArray.m73860g() + 4) {
            parsableByteArray.m73850R(Arrays.copyOf(parsableByteArray.m73858e(), parsableByteArray.m73860g() + 4));
        } else {
            parsableByteArray.m73852T(parsableByteArray.m73860g() + 4);
        }
        byte[] bArrM73858e = parsableByteArray.m73858e();
        bArrM73858e[parsableByteArray.m73860g() - 4] = (byte) (j3 & 255);
        bArrM73858e[parsableByteArray.m73860g() - 3] = (byte) ((j3 >>> 8) & 255);
        bArrM73858e[parsableByteArray.m73860g() - 2] = (byte) ((j3 >>> 16) & 255);
        bArrM73858e[parsableByteArray.m73860g() - 1] = (byte) ((j3 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: o */
    private static int m69819o(byte b3, VorbisSetup vorbisSetup) {
        return !vorbisSetup.f75914d[m69820p(b3, vorbisSetup.f75915e, 1)].f75341a ? vorbisSetup.f75911a.f75351g : vorbisSetup.f75911a.f75352h;
    }

    /* JADX INFO: renamed from: p */
    static int m69820p(byte b3, int i3, int i4) {
        return (b3 >> i4) & (255 >>> (8 - i3));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m69821r(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.m69400m(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: e */
    protected void mo69815e(long j3) {
        super.mo69815e(j3);
        this.f75908p = j3 != 0;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f75909q;
        this.f75907o = vorbisIdHeader != null ? vorbisIdHeader.f75351g : 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo69788f(ParsableByteArray parsableByteArray) {
        if ((parsableByteArray.m73858e()[0] & 1) == 1) {
            return -1L;
        }
        int iM69819o = m69819o(parsableByteArray.m73858e()[0], (VorbisSetup) Assertions.m73590i(this.f75906n));
        long j3 = this.f75908p ? (this.f75907o + iM69819o) / 4 : 0;
        m69818n(parsableByteArray, j3);
        this.f75908p = true;
        this.f75907o = iM69819o;
        return j3;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: i */
    protected boolean mo69789i(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) throws ParserException {
        if (this.f75906n != null) {
            Assertions.m73586e(setupData.f75904a);
            return false;
        }
        VorbisSetup vorbisSetupM69822q = m69822q(parsableByteArray);
        this.f75906n = vorbisSetupM69822q;
        if (vorbisSetupM69822q == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = vorbisSetupM69822q.f75911a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader.f75354j);
        arrayList.add(vorbisSetupM69822q.f75913c);
        setupData.f75904a = new Format.Builder().m67634g0(MimeTypes.AUDIO_VORBIS).m67610I(vorbisIdHeader.f75349e).m67629b0(vorbisIdHeader.f75348d).m67611J(vorbisIdHeader.f75346b).m67635h0(vorbisIdHeader.f75347c).m67623V(arrayList).m67627Z(VorbisUtil.m69390c(ImmutableList.m80207w(vorbisSetupM69822q.f75912b.f75339b))).m67608G();
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo69790l(boolean z2) {
        super.mo69790l(z2);
        if (z2) {
            this.f75906n = null;
            this.f75909q = null;
            this.f75910r = null;
        }
        this.f75907o = 0;
        this.f75908p = false;
    }

    /* JADX INFO: renamed from: q */
    VorbisSetup m69822q(ParsableByteArray parsableByteArray) throws ParserException {
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f75909q;
        if (vorbisIdHeader == null) {
            this.f75909q = VorbisUtil.m69397j(parsableByteArray);
            return null;
        }
        VorbisUtil.CommentHeader commentHeader = this.f75910r;
        if (commentHeader == null) {
            this.f75910r = VorbisUtil.m69395h(parsableByteArray);
            return null;
        }
        byte[] bArr = new byte[parsableByteArray.m73860g()];
        System.arraycopy(parsableByteArray.m73858e(), 0, bArr, 0, parsableByteArray.m73860g());
        VorbisUtil.Mode[] modeArrM69398k = VorbisUtil.m69398k(parsableByteArray, vorbisIdHeader.f75346b);
        return new VorbisSetup(vorbisIdHeader, commentHeader, bArr, modeArrM69398k, VorbisUtil.m69388a(modeArrM69398k.length - 1));
    }
}
