package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class VideoTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75465b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75466c;

    /* JADX INFO: renamed from: d */
    private int f75467d;

    /* JADX INFO: renamed from: e */
    private boolean f75468e;

    /* JADX INFO: renamed from: f */
    private boolean f75469f;

    /* JADX INFO: renamed from: g */
    private int f75470g;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
        this.f75465b = new ParsableByteArray(NalUnitUtil.f80517a);
        this.f75466c = new ParsableByteArray(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo69473b(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int iM73840H = parsableByteArray.m73840H();
        int i3 = (iM73840H >> 4) & 15;
        int i4 = iM73840H & 15;
        if (i4 == 7) {
            this.f75470g = i3;
            return i3 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo69474c(ParsableByteArray parsableByteArray, long j3) throws ParserException {
        int iM73840H = parsableByteArray.m73840H();
        long jM73869r = j3 + (((long) parsableByteArray.m73869r()) * 1000);
        if (iM73840H == 0 && !this.f75468e) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.m73855a()]);
            parsableByteArray.m73864l(parsableByteArray2.m73858e(), 0, parsableByteArray.m73855a());
            AvcConfig avcConfigM74090b = AvcConfig.m74090b(parsableByteArray2);
            this.f75467d = avcConfigM74090b.f80647b;
            this.f75464a.mo69332d(new Format.Builder().m67634g0("video/avc").m67612K(avcConfigM74090b.f80654i).m67641n0(avcConfigM74090b.f80648c).m67620S(avcConfigM74090b.f80649d).m67630c0(avcConfigM74090b.f80653h).m67623V(avcConfigM74090b.f80646a).m67608G());
            this.f75468e = true;
            return false;
        }
        if (iM73840H != 1 || !this.f75468e) {
            return false;
        }
        int i3 = this.f75470g == 1 ? 1 : 0;
        if (!this.f75469f && i3 == 0) {
            return false;
        }
        byte[] bArrM73858e = this.f75466c.m73858e();
        bArrM73858e[0] = 0;
        bArrM73858e[1] = 0;
        bArrM73858e[2] = 0;
        int i4 = 4 - this.f75467d;
        int i5 = 0;
        while (parsableByteArray.m73855a() > 0) {
            parsableByteArray.m73864l(this.f75466c.m73858e(), i4, this.f75467d);
            this.f75466c.m73853U(0);
            int iM73844L = this.f75466c.m73844L();
            this.f75465b.m73853U(0);
            this.f75464a.mo69331c(this.f75465b, 4);
            this.f75464a.mo69331c(parsableByteArray, iM73844L);
            i5 = i5 + 4 + iM73844L;
        }
        this.f75464a.mo69333e(jM73869r, i3, i5, 0, null);
        this.f75469f = true;
        return true;
    }
}
