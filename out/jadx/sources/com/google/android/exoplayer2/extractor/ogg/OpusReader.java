package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class OpusReader extends StreamReader {

    /* JADX INFO: renamed from: o */
    private static final byte[] f75888o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p */
    private static final byte[] f75889p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n */
    private boolean f75890n;

    OpusReader() {
    }

    /* JADX INFO: renamed from: n */
    private static boolean m69806n(ParsableByteArray parsableByteArray, byte[] bArr) {
        if (parsableByteArray.m73855a() < bArr.length) {
            return false;
        }
        int iM73859f = parsableByteArray.m73859f();
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.m73864l(bArr2, 0, bArr.length);
        parsableByteArray.m73853U(iM73859f);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m69807o(ParsableByteArray parsableByteArray) {
        return m69806n(parsableByteArray, f75888o);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo69788f(ParsableByteArray parsableByteArray) {
        return m69813c(OpusUtil.m68955e(parsableByteArray.m73858e()));
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: i */
    protected boolean mo69789i(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) {
        if (m69806n(parsableByteArray, f75888o)) {
            byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.m73858e(), parsableByteArray.m73860g());
            int iM68953c = OpusUtil.m68953c(bArrCopyOf);
            List listM68951a = OpusUtil.m68951a(bArrCopyOf);
            if (setupData.f75904a != null) {
                return true;
            }
            setupData.f75904a = new Format.Builder().m67634g0(MimeTypes.AUDIO_OPUS).m67611J(iM68953c).m67635h0(48000).m67623V(listM68951a).m67608G();
            return true;
        }
        byte[] bArr = f75889p;
        if (!m69806n(parsableByteArray, bArr)) {
            Assertions.m73590i(setupData.f75904a);
            return false;
        }
        Assertions.m73590i(setupData.f75904a);
        if (this.f75890n) {
            return true;
        }
        this.f75890n = true;
        parsableByteArray.m73854V(bArr.length);
        Metadata metadataM69390c = VorbisUtil.m69390c(ImmutableList.m80207w(VorbisUtil.m69396i(parsableByteArray, false, false).f75339b));
        if (metadataM69390c == null) {
            return true;
        }
        setupData.f75904a = setupData.f75904a.m67570b().m67627Z(metadataM69390c.m70269b(setupData.f75904a.f73595l)).m67608G();
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo69790l(boolean z2) {
        super.mo69790l(z2);
        if (z2) {
            this.f75890n = false;
        }
    }
}
