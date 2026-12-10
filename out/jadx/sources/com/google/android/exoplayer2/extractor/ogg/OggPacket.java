package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class OggPacket {

    /* JADX INFO: renamed from: a */
    private final OggPageHeader f75872a = new OggPageHeader();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75873b = new ParsableByteArray(new byte[com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c */
    private int f75874c = -1;

    /* JADX INFO: renamed from: d */
    private int f75875d;

    /* JADX INFO: renamed from: e */
    private boolean f75876e;

    OggPacket() {
    }

    /* JADX INFO: renamed from: a */
    private int m69796a(int i3) {
        int i4;
        int i5 = 0;
        this.f75875d = 0;
        do {
            int i6 = this.f75875d;
            int i7 = i3 + i6;
            OggPageHeader oggPageHeader = this.f75872a;
            if (i7 >= oggPageHeader.f75883g) {
                break;
            }
            int[] iArr = oggPageHeader.f75886j;
            this.f75875d = i6 + 1;
            i4 = iArr[i6 + i3];
            i5 += i4;
        } while (i4 == 255);
        return i5;
    }

    /* JADX INFO: renamed from: b */
    public OggPageHeader m69797b() {
        return this.f75872a;
    }

    /* JADX INFO: renamed from: c */
    public ParsableByteArray m69798c() {
        return this.f75873b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m69799d(ExtractorInput extractorInput) {
        int i3;
        Assertions.m73588g(extractorInput != null);
        if (this.f75876e) {
            this.f75876e = false;
            this.f75873b.m73849Q(0);
        }
        while (!this.f75876e) {
            if (this.f75874c < 0) {
                if (!this.f75872a.m69804c(extractorInput) || !this.f75872a.m69802a(extractorInput, true)) {
                    return false;
                }
                OggPageHeader oggPageHeader = this.f75872a;
                int iM69796a = oggPageHeader.f75884h;
                if ((oggPageHeader.f75878b & 1) == 1 && this.f75873b.m73860g() == 0) {
                    iM69796a += m69796a(0);
                    i3 = this.f75875d;
                } else {
                    i3 = 0;
                }
                if (!ExtractorUtil.m69342e(extractorInput, iM69796a)) {
                    return false;
                }
                this.f75874c = i3;
            }
            int iM69796a2 = m69796a(this.f75874c);
            int i4 = this.f75874c + this.f75875d;
            if (iM69796a2 > 0) {
                ParsableByteArray parsableByteArray = this.f75873b;
                parsableByteArray.m73857c(parsableByteArray.m73860g() + iM69796a2);
                if (!ExtractorUtil.m69341d(extractorInput, this.f75873b.m73858e(), this.f75873b.m73860g(), iM69796a2)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.f75873b;
                parsableByteArray2.m73852T(parsableByteArray2.m73860g() + iM69796a2);
                this.f75876e = this.f75872a.f75886j[i4 + (-1)] != 255;
            }
            if (i4 == this.f75872a.f75883g) {
                i4 = -1;
            }
            this.f75874c = i4;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m69800e() {
        this.f75872a.m69803b();
        this.f75873b.m73849Q(0);
        this.f75874c = -1;
        this.f75876e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m69801f() {
        if (this.f75873b.m73858e().length == 65025) {
            return;
        }
        ParsableByteArray parsableByteArray = this.f75873b;
        parsableByteArray.m73851S(Arrays.copyOf(parsableByteArray.m73858e(), Math.max(com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader.MAX_PAGE_PAYLOAD, this.f75873b.m73860g())), this.f75873b.m73860g());
    }
}
