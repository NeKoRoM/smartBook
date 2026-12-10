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
final class TsDurationReader {

    /* JADX INFO: renamed from: a */
    private final int f76228a;

    /* JADX INFO: renamed from: d */
    private boolean f76231d;

    /* JADX INFO: renamed from: e */
    private boolean f76232e;

    /* JADX INFO: renamed from: f */
    private boolean f76233f;

    /* JADX INFO: renamed from: b */
    private final TimestampAdjuster f76229b = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: g */
    private long f76234g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f76235h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: i */
    private long f76236i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f76230c = new ParsableByteArray();

    TsDurationReader(int i3) {
        this.f76228a = i3;
    }

    /* JADX INFO: renamed from: a */
    private int m69964a(ExtractorInput extractorInput) {
        this.f76230c.m73850R(Util.f80622f);
        this.f76231d = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m69965f(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        int iMin = (int) Math.min(this.f76228a, extractorInput.getLength());
        long j3 = 0;
        if (extractorInput.getPosition() != j3) {
            positionHolder.f75315a = j3;
            return 1;
        }
        this.f76230c.m73849Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f76230c.m73858e(), 0, iMin);
        this.f76234g = m69966g(this.f76230c, i3);
        this.f76232e = true;
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private long m69966g(ParsableByteArray parsableByteArray, int i3) {
        int iM73860g = parsableByteArray.m73860g();
        for (int iM73859f = parsableByteArray.m73859f(); iM73859f < iM73860g; iM73859f++) {
            if (parsableByteArray.m73858e()[iM73859f] == 71) {
                long jM70002c = TsUtil.m70002c(parsableByteArray, iM73859f, i3);
                if (jM70002c != C16907C.TIME_UNSET) {
                    return jM70002c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h */
    private int m69967h(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(this.f76228a, length);
        long j3 = length - ((long) iMin);
        if (extractorInput.getPosition() != j3) {
            positionHolder.f75315a = j3;
            return 1;
        }
        this.f76230c.m73849Q(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f76230c.m73858e(), 0, iMin);
        this.f76235h = m69968i(this.f76230c, i3);
        this.f76233f = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m69968i(ParsableByteArray parsableByteArray, int i3) {
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        for (int i4 = iM73860g - 188; i4 >= iM73859f; i4--) {
            if (TsUtil.m70001b(parsableByteArray.m73858e(), iM73859f, iM73860g, i4)) {
                long jM70002c = TsUtil.m70002c(parsableByteArray, i4, i3);
                if (jM70002c != C16907C.TIME_UNSET) {
                    return jM70002c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    public long m69969b() {
        return this.f76236i;
    }

    /* JADX INFO: renamed from: c */
    public TimestampAdjuster m69970c() {
        return this.f76229b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m69971d() {
        return this.f76231d;
    }

    /* JADX INFO: renamed from: e */
    public int m69972e(ExtractorInput extractorInput, PositionHolder positionHolder, int i3) {
        if (i3 <= 0) {
            return m69964a(extractorInput);
        }
        if (!this.f76233f) {
            return m69967h(extractorInput, positionHolder, i3);
        }
        if (this.f76235h == C16907C.TIME_UNSET) {
            return m69964a(extractorInput);
        }
        if (!this.f76232e) {
            return m69965f(extractorInput, positionHolder, i3);
        }
        long j3 = this.f76234g;
        if (j3 == C16907C.TIME_UNSET) {
            return m69964a(extractorInput);
        }
        long jM73941b = this.f76229b.m73941b(this.f76235h) - this.f76229b.m73941b(j3);
        this.f76236i = jM73941b;
        if (jM73941b < 0) {
            Log.m73742i("TsDurationReader", "Invalid duration: " + this.f76236i + ". Using TIME_UNSET instead.");
            this.f76236i = C16907C.TIME_UNSET;
        }
        return m69964a(extractorInput);
    }
}
