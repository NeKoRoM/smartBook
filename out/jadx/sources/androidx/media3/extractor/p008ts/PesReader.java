package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class PesReader implements TsPayloadReader {

    /* JADX INFO: renamed from: a */
    private final ElementaryStreamReader f45474a;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f45475b = new ParsableBitArray(new byte[10]);

    /* JADX INFO: renamed from: c */
    private int f45476c = 0;

    /* JADX INFO: renamed from: d */
    private int f45477d;

    /* JADX INFO: renamed from: e */
    private TimestampAdjuster f45478e;

    /* JADX INFO: renamed from: f */
    private boolean f45479f;

    /* JADX INFO: renamed from: g */
    private boolean f45480g;

    /* JADX INFO: renamed from: h */
    private boolean f45481h;

    /* JADX INFO: renamed from: i */
    private int f45482i;

    /* JADX INFO: renamed from: j */
    private int f45483j;

    /* JADX INFO: renamed from: k */
    private boolean f45484k;

    /* JADX INFO: renamed from: l */
    private long f45485l;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.f45474a = elementaryStreamReader;
    }

    /* JADX INFO: renamed from: c */
    private boolean m38369c(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m32854a(), i3 - this.f45477d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.m32853V(iMin);
        } else {
            parsableByteArray.m32863l(bArr, this.f45477d, iMin);
        }
        int i4 = this.f45477d + iMin;
        this.f45477d = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: d */
    private boolean m38370d() {
        this.f45475b.m32824p(0);
        int iM32816h = this.f45475b.m32816h(24);
        if (iM32816h != 1) {
            Log.m32767i("PesReader", "Unexpected start code prefix: " + iM32816h);
            this.f45483j = -1;
            return false;
        }
        this.f45475b.m32826r(8);
        int iM32816h2 = this.f45475b.m32816h(16);
        this.f45475b.m32826r(5);
        this.f45484k = this.f45475b.m32815g();
        this.f45475b.m32826r(2);
        this.f45479f = this.f45475b.m32815g();
        this.f45480g = this.f45475b.m32815g();
        this.f45475b.m32826r(6);
        int iM32816h3 = this.f45475b.m32816h(8);
        this.f45482i = iM32816h3;
        if (iM32816h2 == 0) {
            this.f45483j = -1;
        } else {
            int i3 = (iM32816h2 - 3) - iM32816h3;
            this.f45483j = i3;
            if (i3 < 0) {
                Log.m32767i("PesReader", "Found negative packet payload size: " + this.f45483j);
                this.f45483j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private void m38371e() {
        this.f45475b.m32824p(0);
        this.f45485l = C16907C.TIME_UNSET;
        if (this.f45479f) {
            this.f45475b.m32826r(4);
            long jM32816h = ((long) this.f45475b.m32816h(3)) << 30;
            this.f45475b.m32826r(1);
            long jM32816h2 = jM32816h | ((long) (this.f45475b.m32816h(15) << 15));
            this.f45475b.m32826r(1);
            long jM32816h3 = jM32816h2 | ((long) this.f45475b.m32816h(15));
            this.f45475b.m32826r(1);
            if (!this.f45481h && this.f45480g) {
                this.f45475b.m32826r(4);
                long jM32816h4 = ((long) this.f45475b.m32816h(3)) << 30;
                this.f45475b.m32826r(1);
                long jM32816h5 = jM32816h4 | ((long) (this.f45475b.m32816h(15) << 15));
                this.f45475b.m32826r(1);
                long jM32816h6 = jM32816h5 | ((long) this.f45475b.m32816h(15));
                this.f45475b.m32826r(1);
                this.f45478e.m32906b(jM32816h6);
                this.f45481h = true;
            }
            this.f45485l = this.f45478e.m32906b(jM32816h3);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m38372f(int i3) {
        this.f45476c = i3;
        this.f45477d = 0;
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    /* JADX INFO: renamed from: a */
    public final void mo38373a(ParsableByteArray parsableByteArray, int i3) {
        Assertions.m32648i(this.f45478e);
        if ((i3 & 1) != 0) {
            int i4 = this.f45476c;
            if (i4 != 0 && i4 != 1) {
                if (i4 == 2) {
                    Log.m32767i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f45483j != -1) {
                        Log.m32767i("PesReader", "Unexpected start indicator: expected " + this.f45483j + " more bytes");
                    }
                    this.f45474a.mo38266d(parsableByteArray.m32859g() == 0);
                }
            }
            m38372f(1);
        }
        while (parsableByteArray.m32854a() > 0) {
            int i5 = this.f45476c;
            if (i5 == 0) {
                parsableByteArray.m32853V(parsableByteArray.m32854a());
            } else if (i5 != 1) {
                if (i5 == 2) {
                    if (m38369c(parsableByteArray, this.f45475b.f39910a, Math.min(10, this.f45482i)) && m38369c(parsableByteArray, null, this.f45482i)) {
                        m38371e();
                        i3 |= this.f45484k ? 4 : 0;
                        this.f45474a.mo38264b(this.f45485l, i3);
                        m38372f(3);
                    }
                } else {
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    int iM32854a = parsableByteArray.m32854a();
                    int i6 = this.f45483j;
                    int i7 = i6 == -1 ? 0 : iM32854a - i6;
                    if (i7 > 0) {
                        iM32854a -= i7;
                        parsableByteArray.m32851T(parsableByteArray.m32858f() + iM32854a);
                    }
                    this.f45474a.mo38263a(parsableByteArray);
                    int i8 = this.f45483j;
                    if (i8 != -1) {
                        int i9 = i8 - iM32854a;
                        this.f45483j = i9;
                        if (i9 == 0) {
                            this.f45474a.mo38266d(false);
                            m38372f(1);
                        }
                    }
                }
            } else if (m38369c(parsableByteArray, this.f45475b.f39910a, 9)) {
                m38372f(m38370d() ? 2 : 0);
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo38374b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f45478e = timestampAdjuster;
        this.f45474a.mo38265c(extractorOutput, trackIdGenerator);
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    public final void seek() {
        this.f45476c = 0;
        this.f45477d = 0;
        this.f45481h = false;
        this.f45474a.seek();
    }
}
