package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;

/* JADX INFO: loaded from: classes3.dex */
final class OggPageHeader {

    /* JADX INFO: renamed from: a */
    public int f44785a;

    /* JADX INFO: renamed from: b */
    public int f44786b;

    /* JADX INFO: renamed from: c */
    public long f44787c;

    /* JADX INFO: renamed from: d */
    public long f44788d;

    /* JADX INFO: renamed from: e */
    public long f44789e;

    /* JADX INFO: renamed from: f */
    public long f44790f;

    /* JADX INFO: renamed from: g */
    public int f44791g;

    /* JADX INFO: renamed from: h */
    public int f44792h;

    /* JADX INFO: renamed from: i */
    public int f44793i;

    /* JADX INFO: renamed from: j */
    public final int[] f44794j = new int[255];

    /* JADX INFO: renamed from: k */
    private final ParsableByteArray f44795k = new ParsableByteArray(255);

    OggPageHeader() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m37867a(ExtractorInput extractorInput, boolean z2) throws ParserException {
        m37868b();
        this.f44795k.m32848Q(27);
        if (!ExtractorUtil.m37256b(extractorInput, this.f44795k.m32857e(), 0, 27, z2) || this.f44795k.m32841J() != 1332176723) {
            return false;
        }
        int iM32839H = this.f44795k.m32839H();
        this.f44785a = iM32839H;
        if (iM32839H != 0) {
            if (z2) {
                return false;
            }
            throw ParserException.m32136d("unsupported bit stream revision");
        }
        this.f44786b = this.f44795k.m32839H();
        this.f44787c = this.f44795k.m32872v();
        this.f44788d = this.f44795k.m32874x();
        this.f44789e = this.f44795k.m32874x();
        this.f44790f = this.f44795k.m32874x();
        int iM32839H2 = this.f44795k.m32839H();
        this.f44791g = iM32839H2;
        this.f44792h = iM32839H2 + 27;
        this.f44795k.m32848Q(iM32839H2);
        if (!ExtractorUtil.m37256b(extractorInput, this.f44795k.m32857e(), 0, this.f44791g, z2)) {
            return false;
        }
        for (int i3 = 0; i3 < this.f44791g; i3++) {
            this.f44794j[i3] = this.f44795k.m32839H();
            this.f44793i += this.f44794j[i3];
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m37868b() {
        this.f44785a = 0;
        this.f44786b = 0;
        this.f44787c = 0L;
        this.f44788d = 0L;
        this.f44789e = 0L;
        this.f44790f = 0L;
        this.f44791g = 0;
        this.f44792h = 0;
        this.f44793i = 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m37869c(ExtractorInput extractorInput) {
        return m37870d(extractorInput, -1L);
    }

    /* JADX INFO: renamed from: d */
    public boolean m37870d(ExtractorInput extractorInput, long j3) {
        Assertions.m32640a(extractorInput.getPosition() == extractorInput.getPeekPosition());
        this.f44795k.m32848Q(4);
        while (true) {
            if ((j3 != -1 && extractorInput.getPosition() + 4 >= j3) || !ExtractorUtil.m37256b(extractorInput, this.f44795k.m32857e(), 0, 4, true)) {
                break;
            }
            this.f44795k.m32852U(0);
            if (this.f44795k.m32841J() == 1332176723) {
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
