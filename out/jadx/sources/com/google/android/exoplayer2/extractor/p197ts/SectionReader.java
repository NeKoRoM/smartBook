package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SectionReader implements TsPayloadReader {

    /* JADX INFO: renamed from: a */
    private final SectionPayloadReader f76216a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f76217b = new ParsableByteArray(32);

    /* JADX INFO: renamed from: c */
    private int f76218c;

    /* JADX INFO: renamed from: d */
    private int f76219d;

    /* JADX INFO: renamed from: e */
    private boolean f76220e;

    /* JADX INFO: renamed from: f */
    private boolean f76221f;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.f76216a = sectionPayloadReader;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo69935a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f76216a.mo69929a(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.f76221f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo69936b(ParsableByteArray parsableByteArray, int i3) {
        int iM73859f;
        boolean z2 = (i3 & 1) != 0;
        if (z2) {
            iM73859f = parsableByteArray.m73859f() + parsableByteArray.m73840H();
        } else {
            iM73859f = -1;
        }
        if (this.f76221f) {
            if (!z2) {
                return;
            }
            this.f76221f = false;
            parsableByteArray.m73853U(iM73859f);
            this.f76219d = 0;
        }
        while (parsableByteArray.m73855a() > 0) {
            int i4 = this.f76219d;
            if (i4 < 3) {
                if (i4 == 0) {
                    int iM73840H = parsableByteArray.m73840H();
                    parsableByteArray.m73853U(parsableByteArray.m73859f() - 1);
                    if (iM73840H == 255) {
                        this.f76221f = true;
                        return;
                    }
                }
                int iMin = Math.min(parsableByteArray.m73855a(), 3 - this.f76219d);
                parsableByteArray.m73864l(this.f76217b.m73858e(), this.f76219d, iMin);
                int i5 = this.f76219d + iMin;
                this.f76219d = i5;
                if (i5 == 3) {
                    this.f76217b.m73853U(0);
                    this.f76217b.m73852T(3);
                    this.f76217b.m73854V(1);
                    int iM73840H2 = this.f76217b.m73840H();
                    int iM73840H3 = this.f76217b.m73840H();
                    this.f76220e = (iM73840H2 & 128) != 0;
                    this.f76218c = (((iM73840H2 & 15) << 8) | iM73840H3) + 3;
                    int iM73856b = this.f76217b.m73856b();
                    int i6 = this.f76218c;
                    if (iM73856b < i6) {
                        this.f76217b.m73857c(Math.min(4098, Math.max(i6, this.f76217b.m73856b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(parsableByteArray.m73855a(), this.f76218c - this.f76219d);
                parsableByteArray.m73864l(this.f76217b.m73858e(), this.f76219d, iMin2);
                int i7 = this.f76219d + iMin2;
                this.f76219d = i7;
                int i8 = this.f76218c;
                if (i7 != i8) {
                    continue;
                } else {
                    if (!this.f76220e) {
                        this.f76217b.m73852T(i8);
                    } else {
                        if (Util.m74056t(this.f76217b.m73858e(), 0, this.f76218c, -1) != 0) {
                            this.f76221f = true;
                            return;
                        }
                        this.f76217b.m73852T(this.f76218c - 4);
                    }
                    this.f76217b.m73853U(0);
                    this.f76216a.mo69930c(this.f76217b);
                    this.f76219d = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.TsPayloadReader
    public void seek() {
        this.f76221f = true;
    }
}
