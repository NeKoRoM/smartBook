package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SectionReader implements TsPayloadReader {

    /* JADX INFO: renamed from: a */
    private final SectionPayloadReader f45516a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45517b = new ParsableByteArray(32);

    /* JADX INFO: renamed from: c */
    private int f45518c;

    /* JADX INFO: renamed from: d */
    private int f45519d;

    /* JADX INFO: renamed from: e */
    private boolean f45520e;

    /* JADX INFO: renamed from: f */
    private boolean f45521f;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.f45516a = sectionPayloadReader;
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo38373a(ParsableByteArray parsableByteArray, int i3) {
        int iM32858f;
        boolean z2 = (i3 & 1) != 0;
        if (z2) {
            iM32858f = parsableByteArray.m32858f() + parsableByteArray.m32839H();
        } else {
            iM32858f = -1;
        }
        if (this.f45521f) {
            if (!z2) {
                return;
            }
            this.f45521f = false;
            parsableByteArray.m32852U(iM32858f);
            this.f45519d = 0;
        }
        while (parsableByteArray.m32854a() > 0) {
            int i4 = this.f45519d;
            if (i4 < 3) {
                if (i4 == 0) {
                    int iM32839H = parsableByteArray.m32839H();
                    parsableByteArray.m32852U(parsableByteArray.m32858f() - 1);
                    if (iM32839H == 255) {
                        this.f45521f = true;
                        return;
                    }
                }
                int iMin = Math.min(parsableByteArray.m32854a(), 3 - this.f45519d);
                parsableByteArray.m32863l(this.f45517b.m32857e(), this.f45519d, iMin);
                int i5 = this.f45519d + iMin;
                this.f45519d = i5;
                if (i5 == 3) {
                    this.f45517b.m32852U(0);
                    this.f45517b.m32851T(3);
                    this.f45517b.m32853V(1);
                    int iM32839H2 = this.f45517b.m32839H();
                    int iM32839H3 = this.f45517b.m32839H();
                    this.f45520e = (iM32839H2 & 128) != 0;
                    this.f45518c = (((iM32839H2 & 15) << 8) | iM32839H3) + 3;
                    int iM32855b = this.f45517b.m32855b();
                    int i6 = this.f45518c;
                    if (iM32855b < i6) {
                        this.f45517b.m32856c(Math.min(4098, Math.max(i6, this.f45517b.m32855b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(parsableByteArray.m32854a(), this.f45518c - this.f45519d);
                parsableByteArray.m32863l(this.f45517b.m32857e(), this.f45519d, iMin2);
                int i7 = this.f45519d + iMin2;
                this.f45519d = i7;
                int i8 = this.f45518c;
                if (i7 != i8) {
                    continue;
                } else {
                    if (!this.f45520e) {
                        this.f45517b.m32851T(i8);
                    } else {
                        if (Util.m33026s(this.f45517b.m32857e(), 0, this.f45518c, -1) != 0) {
                            this.f45521f = true;
                            return;
                        }
                        this.f45517b.m32851T(this.f45518c - 4);
                    }
                    this.f45517b.m32852U(0);
                    this.f45516a.mo38367a(this.f45517b);
                    this.f45519d = 0;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo38374b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f45516a.mo38368b(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.f45521f = true;
    }

    @Override // androidx.media3.extractor.p008ts.TsPayloadReader
    public void seek() {
        this.f45521f = true;
    }
}
