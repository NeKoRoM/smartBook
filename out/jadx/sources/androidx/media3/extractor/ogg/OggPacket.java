package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class OggPacket {

    /* JADX INFO: renamed from: a */
    private final OggPageHeader f44780a = new OggPageHeader();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f44781b = new ParsableByteArray(new byte[com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c */
    private int f44782c = -1;

    /* JADX INFO: renamed from: d */
    private int f44783d;

    /* JADX INFO: renamed from: e */
    private boolean f44784e;

    OggPacket() {
    }

    /* JADX INFO: renamed from: a */
    private int m37861a(int i3) {
        int i4;
        int i5 = 0;
        this.f44783d = 0;
        do {
            int i6 = this.f44783d;
            int i7 = i3 + i6;
            OggPageHeader oggPageHeader = this.f44780a;
            if (i7 >= oggPageHeader.f44791g) {
                break;
            }
            int[] iArr = oggPageHeader.f44794j;
            this.f44783d = i6 + 1;
            i4 = iArr[i6 + i3];
            i5 += i4;
        } while (i4 == 255);
        return i5;
    }

    /* JADX INFO: renamed from: b */
    public OggPageHeader m37862b() {
        return this.f44780a;
    }

    /* JADX INFO: renamed from: c */
    public ParsableByteArray m37863c() {
        return this.f44781b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37864d(ExtractorInput extractorInput) {
        int i3;
        Assertions.m32646g(extractorInput != null);
        if (this.f44784e) {
            this.f44784e = false;
            this.f44781b.m32848Q(0);
        }
        while (!this.f44784e) {
            if (this.f44782c < 0) {
                if (!this.f44780a.m37869c(extractorInput) || !this.f44780a.m37867a(extractorInput, true)) {
                    return false;
                }
                OggPageHeader oggPageHeader = this.f44780a;
                int iM37861a = oggPageHeader.f44792h;
                if ((oggPageHeader.f44786b & 1) == 1 && this.f44781b.m32859g() == 0) {
                    iM37861a += m37861a(0);
                    i3 = this.f44783d;
                } else {
                    i3 = 0;
                }
                if (!ExtractorUtil.m37259e(extractorInput, iM37861a)) {
                    return false;
                }
                this.f44782c = i3;
            }
            int iM37861a2 = m37861a(this.f44782c);
            int i4 = this.f44782c + this.f44783d;
            if (iM37861a2 > 0) {
                ParsableByteArray parsableByteArray = this.f44781b;
                parsableByteArray.m32856c(parsableByteArray.m32859g() + iM37861a2);
                if (!ExtractorUtil.m37258d(extractorInput, this.f44781b.m32857e(), this.f44781b.m32859g(), iM37861a2)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.f44781b;
                parsableByteArray2.m32851T(parsableByteArray2.m32859g() + iM37861a2);
                this.f44784e = this.f44780a.f44794j[i4 + (-1)] != 255;
            }
            if (i4 == this.f44780a.f44791g) {
                i4 = -1;
            }
            this.f44782c = i4;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m37865e() {
        this.f44780a.m37868b();
        this.f44781b.m32848Q(0);
        this.f44782c = -1;
        this.f44784e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m37866f() {
        if (this.f44781b.m32857e().length == 65025) {
            return;
        }
        ParsableByteArray parsableByteArray = this.f44781b;
        parsableByteArray.m32850S(Arrays.copyOf(parsableByteArray.m32857e(), Math.max(com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader.MAX_PAGE_PAYLOAD, this.f44781b.m32859g())), this.f44781b.m32859g());
    }
}
