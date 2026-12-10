package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class AudioTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: e */
    private static final int[] f75440e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    private boolean f75441b;

    /* JADX INFO: renamed from: c */
    private boolean f75442c;

    /* JADX INFO: renamed from: d */
    private int f75443d;

    public AudioTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo69473b(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f75441b) {
            parsableByteArray.m73854V(1);
        } else {
            int iM73840H = parsableByteArray.m73840H();
            int i3 = (iM73840H >> 4) & 15;
            this.f75443d = i3;
            if (i3 == 2) {
                this.f75464a.mo69332d(new Format.Builder().m67634g0(MimeTypes.AUDIO_MPEG).m67611J(1).m67635h0(f75440e[(iM73840H >> 2) & 3]).m67608G());
                this.f75442c = true;
            } else if (i3 == 7 || i3 == 8) {
                this.f75464a.mo69332d(new Format.Builder().m67634g0(i3 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).m67611J(1).m67635h0(8000).m67608G());
                this.f75442c = true;
            } else if (i3 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f75443d);
            }
            this.f75441b = true;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo69474c(ParsableByteArray parsableByteArray, long j3) {
        if (this.f75443d == 2) {
            int iM73855a = parsableByteArray.m73855a();
            this.f75464a.mo69331c(parsableByteArray, iM73855a);
            this.f75464a.mo69333e(j3, 1, iM73855a, 0, null);
            return true;
        }
        int iM73840H = parsableByteArray.m73840H();
        if (iM73840H != 0 || this.f75442c) {
            if (this.f75443d == 10 && iM73840H != 1) {
                return false;
            }
            int iM73855a2 = parsableByteArray.m73855a();
            this.f75464a.mo69331c(parsableByteArray, iM73855a2);
            this.f75464a.mo69333e(j3, 1, iM73855a2, 0, null);
            return true;
        }
        int iM73855a3 = parsableByteArray.m73855a();
        byte[] bArr = new byte[iM73855a3];
        parsableByteArray.m73864l(bArr, 0, iM73855a3);
        AacUtil.Config configM68647f = AacUtil.m68647f(bArr);
        this.f75464a.mo69332d(new Format.Builder().m67634g0(MimeTypes.AUDIO_AAC).m67612K(configM68647f.f74581c).m67611J(configM68647f.f74580b).m67635h0(configM68647f.f74579a).m67623V(Collections.singletonList(bArr)).m67608G());
        this.f75442c = true;
        return false;
    }
}
