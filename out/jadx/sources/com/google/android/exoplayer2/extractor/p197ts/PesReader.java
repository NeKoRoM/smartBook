package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class PesReader implements TsPayloadReader {

    /* JADX INFO: renamed from: a */
    private final ElementaryStreamReader f76174a;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f76175b = new ParsableBitArray(new byte[10]);

    /* JADX INFO: renamed from: c */
    private int f76176c = 0;

    /* JADX INFO: renamed from: d */
    private int f76177d;

    /* JADX INFO: renamed from: e */
    private TimestampAdjuster f76178e;

    /* JADX INFO: renamed from: f */
    private boolean f76179f;

    /* JADX INFO: renamed from: g */
    private boolean f76180g;

    /* JADX INFO: renamed from: h */
    private boolean f76181h;

    /* JADX INFO: renamed from: i */
    private int f76182i;

    /* JADX INFO: renamed from: j */
    private int f76183j;

    /* JADX INFO: renamed from: k */
    private boolean f76184k;

    /* JADX INFO: renamed from: l */
    private long f76185l;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.f76174a = elementaryStreamReader;
    }

    /* JADX INFO: renamed from: c */
    private boolean m69931c(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m73855a(), i3 - this.f76177d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.m73854V(iMin);
        } else {
            parsableByteArray.m73864l(bArr, this.f76177d, iMin);
        }
        int i4 = this.f76177d + iMin;
        this.f76177d = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: d */
    private boolean m69932d() {
        this.f76175b.m73825p(0);
        int iM73817h = this.f76175b.m73817h(24);
        if (iM73817h != 1) {
            Log.m73742i("PesReader", "Unexpected start code prefix: " + iM73817h);
            this.f76183j = -1;
            return false;
        }
        this.f76175b.m73827r(8);
        int iM73817h2 = this.f76175b.m73817h(16);
        this.f76175b.m73827r(5);
        this.f76184k = this.f76175b.m73816g();
        this.f76175b.m73827r(2);
        this.f76179f = this.f76175b.m73816g();
        this.f76180g = this.f76175b.m73816g();
        this.f76175b.m73827r(6);
        int iM73817h3 = this.f76175b.m73817h(8);
        this.f76182i = iM73817h3;
        if (iM73817h2 == 0) {
            this.f76183j = -1;
        } else {
            int i3 = (iM73817h2 - 3) - iM73817h3;
            this.f76183j = i3;
            if (i3 < 0) {
                Log.m73742i("PesReader", "Found negative packet payload size: " + this.f76183j);
                this.f76183j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private void m69933e() {
        this.f76175b.m73825p(0);
        this.f76185l = C16907C.TIME_UNSET;
        if (this.f76179f) {
            this.f76175b.m73827r(4);
            long jM73817h = ((long) this.f76175b.m73817h(3)) << 30;
            this.f76175b.m73827r(1);
            long jM73817h2 = jM73817h | ((long) (this.f76175b.m73817h(15) << 15));
            this.f76175b.m73827r(1);
            long jM73817h3 = jM73817h2 | ((long) this.f76175b.m73817h(15));
            this.f76175b.m73827r(1);
            if (!this.f76181h && this.f76180g) {
                this.f76175b.m73827r(4);
                long jM73817h4 = ((long) this.f76175b.m73817h(3)) << 30;
                this.f76175b.m73827r(1);
                long jM73817h5 = jM73817h4 | ((long) (this.f76175b.m73817h(15) << 15));
                this.f76175b.m73827r(1);
                long jM73817h6 = jM73817h5 | ((long) this.f76175b.m73817h(15));
                this.f76175b.m73827r(1);
                this.f76178e.m73941b(jM73817h6);
                this.f76181h = true;
            }
            this.f76185l = this.f76178e.m73941b(jM73817h3);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m69934f(int i3) {
        this.f76176c = i3;
        this.f76177d = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo69935a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f76178e = timestampAdjuster;
        this.f76174a.mo69830d(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    /* JADX INFO: renamed from: b */
    public final void mo69936b(ParsableByteArray parsableByteArray, int i3) {
        Assertions.m73590i(this.f76178e);
        if ((i3 & 1) != 0) {
            int i4 = this.f76176c;
            if (i4 != 0 && i4 != 1) {
                if (i4 == 2) {
                    Log.m73742i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f76183j != -1) {
                        Log.m73742i("PesReader", "Unexpected start indicator: expected " + this.f76183j + " more bytes");
                    }
                    this.f76174a.packetFinished();
                }
            }
            m69934f(1);
        }
        while (parsableByteArray.m73855a() > 0) {
            int i5 = this.f76176c;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        if (m69931c(parsableByteArray, this.f76175b.f80562a, Math.min(10, this.f76182i)) && m69931c(parsableByteArray, null, this.f76182i)) {
                            m69933e();
                            i3 |= this.f76184k ? 4 : 0;
                            this.f76174a.mo69828b(this.f76185l, i3);
                            m69934f(3);
                        }
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException();
                        }
                        int iM73855a = parsableByteArray.m73855a();
                        int i6 = this.f76183j;
                        int i7 = i6 != -1 ? iM73855a - i6 : 0;
                        if (i7 > 0) {
                            iM73855a -= i7;
                            parsableByteArray.m73852T(parsableByteArray.m73859f() + iM73855a);
                        }
                        this.f76174a.mo69829c(parsableByteArray);
                        int i8 = this.f76183j;
                        if (i8 != -1) {
                            int i9 = i8 - iM73855a;
                            this.f76183j = i9;
                            if (i9 == 0) {
                                this.f76174a.packetFinished();
                                m69934f(1);
                            }
                        }
                    }
                } else if (m69931c(parsableByteArray, this.f76175b.f80562a, 9)) {
                    m69934f(m69932d() ? 2 : 0);
                }
            } else {
                parsableByteArray.m73854V(parsableByteArray.m73855a());
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    public final void seek() {
        this.f76176c = 0;
        this.f76177d = 0;
        this.f76181h = false;
        this.f76174a.seek();
    }
}
