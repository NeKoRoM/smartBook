package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
final class PsDurationReader {

    /* JADX INFO: renamed from: c */
    private boolean f45490c;

    /* JADX INFO: renamed from: d */
    private boolean f45491d;

    /* JADX INFO: renamed from: e */
    private boolean f45492e;

    /* JADX INFO: renamed from: a */
    private final TimestampAdjuster f45488a = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: f */
    private long f45493f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private long f45494g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f45495h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45489b = new ParsableByteArray();

    PsDurationReader() {
    }

    /* JADX INFO: renamed from: a */
    private static boolean m38379a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: b */
    private int m38380b(ExtractorInput extractorInput) {
        this.f45489b.m32849R(Util.f39948f);
        this.f45490c = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m38381f(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: h */
    private int m38382h(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int iMin = (int) Math.min(20000L, extractorInput.getLength());
        long j3 = 0;
        if (extractorInput.getPosition() != j3) {
            positionHolder.f44084a = j3;
            return 1;
        }
        this.f45489b.m32848Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f45489b.m32857e(), 0, iMin);
        this.f45493f = m38383i(this.f45489b);
        this.f45491d = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m38383i(ParsableByteArray parsableByteArray) {
        int iM32859g = parsableByteArray.m32859g();
        for (int iM32858f = parsableByteArray.m32858f(); iM32858f < iM32859g - 3; iM32858f++) {
            if (m38381f(parsableByteArray.m32857e(), iM32858f) == 442) {
                parsableByteArray.m32852U(iM32858f + 4);
                long jM38386l = m38386l(parsableByteArray);
                if (jM38386l != C16907C.TIME_UNSET) {
                    return jM38386l;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: j */
    private int m38384j(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j3 = length - ((long) iMin);
        if (extractorInput.getPosition() != j3) {
            positionHolder.f44084a = j3;
            return 1;
        }
        this.f45489b.m32848Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f45489b.m32857e(), 0, iMin);
        this.f45494g = m38385k(this.f45489b);
        this.f45492e = true;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private long m38385k(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        for (int iM32859g = parsableByteArray.m32859g() - 4; iM32859g >= iM32858f; iM32859g--) {
            if (m38381f(parsableByteArray.m32857e(), iM32859g) == 442) {
                parsableByteArray.m32852U(iM32859g + 4);
                long jM38386l = m38386l(parsableByteArray);
                if (jM38386l != C16907C.TIME_UNSET) {
                    return jM38386l;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: l */
    public static long m38386l(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        if (parsableByteArray.m32854a() < 9) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.m32863l(bArr, 0, 9);
        parsableByteArray.m32852U(iM32858f);
        return !m38379a(bArr) ? C16907C.TIME_UNSET : m38387m(bArr);
    }

    /* JADX INFO: renamed from: m */
    private static long m38387m(byte[] bArr) {
        byte b3 = bArr[0];
        long j3 = (((((long) b3) & 56) >> 3) << 30) | ((((long) b3) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b4 = bArr[2];
        return j3 | (((((long) b4) & 248) >> 3) << 15) | ((((long) b4) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: c */
    public long m38388c() {
        return this.f45495h;
    }

    /* JADX INFO: renamed from: d */
    public TimestampAdjuster m38389d() {
        return this.f45488a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38390e() {
        return this.f45490c;
    }

    /* JADX INFO: renamed from: g */
    public int m38391g(ExtractorInput extractorInput, PositionHolder positionHolder) {
        if (!this.f45492e) {
            return m38384j(extractorInput, positionHolder);
        }
        if (this.f45494g == C16907C.TIME_UNSET) {
            return m38380b(extractorInput);
        }
        if (!this.f45491d) {
            return m38382h(extractorInput, positionHolder);
        }
        long j3 = this.f45493f;
        if (j3 == C16907C.TIME_UNSET) {
            return m38380b(extractorInput);
        }
        this.f45495h = this.f45488a.m32907c(this.f45494g) - this.f45488a.m32906b(j3);
        return m38380b(extractorInput);
    }
}
