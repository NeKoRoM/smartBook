package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class OggPageHeader {

    /* JADX INFO: renamed from: a */
    public int f75877a;

    /* JADX INFO: renamed from: b */
    public int f75878b;

    /* JADX INFO: renamed from: c */
    public long f75879c;

    /* JADX INFO: renamed from: d */
    public long f75880d;

    /* JADX INFO: renamed from: e */
    public long f75881e;

    /* JADX INFO: renamed from: f */
    public long f75882f;

    /* JADX INFO: renamed from: g */
    public int f75883g;

    /* JADX INFO: renamed from: h */
    public int f75884h;

    /* JADX INFO: renamed from: i */
    public int f75885i;

    /* JADX INFO: renamed from: j */
    public final int[] f75886j = new int[255];

    /* JADX INFO: renamed from: k */
    private final ParsableByteArray f75887k = new ParsableByteArray(255);

    OggPageHeader() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m69802a(ExtractorInput extractorInput, boolean z2) throws ParserException {
        m69803b();
        this.f75887k.m73849Q(27);
        if (!ExtractorUtil.m69339b(extractorInput, this.f75887k.m73858e(), 0, 27, z2) || this.f75887k.m73842J() != 1332176723) {
            return false;
        }
        int iM73840H = this.f75887k.m73840H();
        this.f75877a = iM73840H;
        if (iM73840H != 0) {
            if (z2) {
                return false;
            }
            throw ParserException.m67978e("unsupported bit stream revision");
        }
        this.f75878b = this.f75887k.m73840H();
        this.f75879c = this.f75887k.m73873v();
        this.f75880d = this.f75887k.m73875x();
        this.f75881e = this.f75887k.m73875x();
        this.f75882f = this.f75887k.m73875x();
        int iM73840H2 = this.f75887k.m73840H();
        this.f75883g = iM73840H2;
        this.f75884h = iM73840H2 + 27;
        this.f75887k.m73849Q(iM73840H2);
        if (!ExtractorUtil.m69339b(extractorInput, this.f75887k.m73858e(), 0, this.f75883g, z2)) {
            return false;
        }
        for (int i3 = 0; i3 < this.f75883g; i3++) {
            this.f75886j[i3] = this.f75887k.m73840H();
            this.f75885i += this.f75886j[i3];
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m69803b() {
        this.f75877a = 0;
        this.f75878b = 0;
        this.f75879c = 0L;
        this.f75880d = 0L;
        this.f75881e = 0L;
        this.f75882f = 0L;
        this.f75883g = 0;
        this.f75884h = 0;
        this.f75885i = 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m69804c(ExtractorInput extractorInput) {
        return m69805d(extractorInput, -1L);
    }

    /* JADX INFO: renamed from: d */
    public boolean m69805d(ExtractorInput extractorInput, long j3) {
        Assertions.m73582a(extractorInput.getPosition() == extractorInput.getPeekPosition());
        this.f75887k.m73849Q(4);
        while (true) {
            if ((j3 != -1 && extractorInput.getPosition() + 4 >= j3) || !ExtractorUtil.m69339b(extractorInput, this.f75887k.m73858e(), 0, 4, true)) {
                break;
            }
            this.f75887k.m73853U(0);
            if (this.f75887k.m73842J() == 1332176723) {
                extractorInput.resetPeekPosition();
                return true;
            }
            extractorInput.skipFully(1);
        }
        do {
            if (j3 != -1 && extractorInput.getPosition() >= j3) {
                break;
            }
        } while (extractorInput.skip(1) != -1);
        return false;
    }
}
