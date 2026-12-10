package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
final class TsDurationReader {

    /* JADX INFO: renamed from: a */
    private final int f45528a;

    /* JADX INFO: renamed from: d */
    private boolean f45531d;

    /* JADX INFO: renamed from: e */
    private boolean f45532e;

    /* JADX INFO: renamed from: f */
    private boolean f45533f;

    /* JADX INFO: renamed from: b */
    private final TimestampAdjuster f45529b = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: g */
    private long f45534g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f45535h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: i */
    private long f45536i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45530c = new ParsableByteArray();

    TsDurationReader(int i3) {
        this.f45528a = i3;
    }

    /* JADX INFO: renamed from: a */
    private int m38402a(ExtractorInput extractorInput) {
        this.f45530c.m32849R(Util.f39948f);
        this.f45531d = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m38403f(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        int iMin = (int) Math.min(this.f45528a, extractorInput.getLength());
        long j3 = 0;
        if (extractorInput.getPosition() != j3) {
            positionHolder.f44084a = j3;
            return 1;
        }
        this.f45530c.m32848Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f45530c.m32857e(), 0, iMin);
        this.f45534g = m38404g(this.f45530c, i3);
        this.f45532e = true;
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private long m38404g(ParsableByteArray parsableByteArray, int i3) {
        int iM32859g = parsableByteArray.m32859g();
        for (int iM32858f = parsableByteArray.m32858f(); iM32858f < iM32859g; iM32858f++) {
            if (parsableByteArray.m32857e()[iM32858f] == 71) {
                long jM38440c = TsUtil.m38440c(parsableByteArray, iM32858f, i3);
                if (jM38440c != C16907C.TIME_UNSET) {
                    return jM38440c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h */
    private int m38405h(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(this.f45528a, length);
        long j3 = length - ((long) iMin);
        if (extractorInput.getPosition() != j3) {
            positionHolder.f44084a = j3;
            return 1;
        }
        this.f45530c.m32848Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f45530c.m32857e(), 0, iMin);
        this.f45535h = m38406i(this.f45530c, i3);
        this.f45533f = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m38406i(ParsableByteArray parsableByteArray, int i3) {
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        for (int i4 = iM32859g - 188; i4 >= iM32858f; i4--) {
            if (TsUtil.m38439b(parsableByteArray.m32857e(), iM32858f, iM32859g, i4)) {
                long jM38440c = TsUtil.m38440c(parsableByteArray, i4, i3);
                if (jM38440c != C16907C.TIME_UNSET) {
                    return jM38440c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    public long m38407b() {
        return this.f45536i;
    }

    /* JADX INFO: renamed from: c */
    public TimestampAdjuster m38408c() {
        return this.f45529b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m38409d() {
        return this.f45531d;
    }

    /* JADX INFO: renamed from: e */
    public int m38410e(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        if (i3 <= 0) {
            return m38402a(extractorInput);
        }
        if (!this.f45533f) {
            return m38405h(extractorInput, positionHolder, i3);
        }
        if (this.f45535h == C16907C.TIME_UNSET) {
            return m38402a(extractorInput);
        }
        if (!this.f45532e) {
            return m38403f(extractorInput, positionHolder, i3);
        }
        long j3 = this.f45534g;
        if (j3 == C16907C.TIME_UNSET) {
            return m38402a(extractorInput);
        }
        this.f45536i = this.f45529b.m32907c(this.f45535h) - this.f45529b.m32906b(j3);
        return m38402a(extractorInput);
    }
}
