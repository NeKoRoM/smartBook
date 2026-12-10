package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class PsDurationReader {

    /* JADX INFO: renamed from: c */
    private boolean f76190c;

    /* JADX INFO: renamed from: d */
    private boolean f76191d;

    /* JADX INFO: renamed from: e */
    private boolean f76192e;

    /* JADX INFO: renamed from: a */
    private final TimestampAdjuster f76188a = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: f */
    private long f76193f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private long f76194g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f76195h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f76189b = new ParsableByteArray();

    PsDurationReader() {
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69941a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: b */
    private int m69942b(ExtractorInput extractorInput) {
        this.f76189b.m73850R(Util.f80622f);
        this.f76190c = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m69943f(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: h */
    private int m69944h(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int iMin = (int) Math.min(20000L, extractorInput.getLength());
        long j3 = 0;
        if (extractorInput.getPosition() != j3) {
            positionHolder.f75315a = j3;
            return 1;
        }
        this.f76189b.m73849Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f76189b.m73858e(), 0, iMin);
        this.f76193f = m69945i(this.f76189b);
        this.f76191d = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m69945i(ParsableByteArray parsableByteArray) {
        int iM73860g = parsableByteArray.m73860g();
        for (int iM73859f = parsableByteArray.m73859f(); iM73859f < iM73860g - 3; iM73859f++) {
            if (m69943f(parsableByteArray.m73858e(), iM73859f) == 442) {
                parsableByteArray.m73853U(iM73859f + 4);
                long jM69948l = m69948l(parsableByteArray);
                if (jM69948l != C16907C.TIME_UNSET) {
                    return jM69948l;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: j */
    private int m69946j(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j3 = length - ((long) iMin);
        if (extractorInput.getPosition() != j3) {
            positionHolder.f75315a = j3;
            return 1;
        }
        this.f76189b.m73849Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f76189b.m73858e(), 0, iMin);
        this.f76194g = m69947k(this.f76189b);
        this.f76192e = true;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private long m69947k(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        for (int iM73860g = parsableByteArray.m73860g() - 4; iM73860g >= iM73859f; iM73860g--) {
            if (m69943f(parsableByteArray.m73858e(), iM73860g) == 442) {
                parsableByteArray.m73853U(iM73860g + 4);
                long jM69948l = m69948l(parsableByteArray);
                if (jM69948l != C16907C.TIME_UNSET) {
                    return jM69948l;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: l */
    public static long m69948l(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        if (parsableByteArray.m73855a() < 9) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.m73864l(bArr, 0, 9);
        parsableByteArray.m73853U(iM73859f);
        return !m69941a(bArr) ? C16907C.TIME_UNSET : m69949m(bArr);
    }

    /* JADX INFO: renamed from: m */
    private static long m69949m(byte[] bArr) {
        byte b3 = bArr[0];
        long j3 = (((((long) b3) & 56) >> 3) << 30) | ((((long) b3) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b4 = bArr[2];
        return j3 | (((((long) b4) & 248) >> 3) << 15) | ((((long) b4) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: c */
    public long m69950c() {
        return this.f76195h;
    }

    /* JADX INFO: renamed from: d */
    public TimestampAdjuster m69951d() {
        return this.f76188a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m69952e() {
        return this.f76190c;
    }

    /* JADX INFO: renamed from: g */
    public int m69953g(ExtractorInput extractorInput, PositionHolder positionHolder) {
        if (!this.f76192e) {
            return m69946j(extractorInput, positionHolder);
        }
        if (this.f76194g == C16907C.TIME_UNSET) {
            return m69942b(extractorInput);
        }
        if (!this.f76191d) {
            return m69944h(extractorInput, positionHolder);
        }
        long j3 = this.f76193f;
        if (j3 == C16907C.TIME_UNSET) {
            return m69942b(extractorInput);
        }
        long jM73941b = this.f76188a.m73941b(this.f76194g) - this.f76188a.m73941b(j3);
        this.f76195h = jM73941b;
        if (jM73941b < 0) {
            Log.m73742i("PsDurationReader", "Invalid duration: " + this.f76195h + ". Using TIME_UNSET instead.");
            this.f76195h = C16907C.TIME_UNSET;
        }
        return m69942b(extractorInput);
    }
}
