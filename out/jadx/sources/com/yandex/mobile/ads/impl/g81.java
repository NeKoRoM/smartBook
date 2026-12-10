package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
final class g81 {

    /* JADX INFO: renamed from: a */
    private final h81 f152712a = new h81();

    /* JADX INFO: renamed from: b */
    private final ca1 f152713b = new ca1(0, new byte[OggPageHeader.MAX_PAGE_PAYLOAD]);

    /* JADX INFO: renamed from: c */
    private int f152714c = -1;

    /* JADX INFO: renamed from: d */
    private int f152715d;

    /* JADX INFO: renamed from: e */
    private boolean f152716e;

    g81() {
    }

    /* JADX INFO: renamed from: a */
    public final h81 m136622a() {
        return this.f152712a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136623a(C21435cx c21435cx) throws IOException {
        int i3;
        int i4;
        int i5;
        if (this.f152716e) {
            this.f152716e = false;
            this.f152713b.m134761c(0);
        }
        while (true) {
            if (this.f152716e) {
                return true;
            }
            if (this.f152714c < 0) {
                if (this.f152712a.m136915a(c21435cx, -1L) && this.f152712a.m136916a(c21435cx, true)) {
                    h81 h81Var = this.f152712a;
                    int i6 = h81Var.f153105d;
                    if ((h81Var.f153102a & 1) == 1 && this.f152713b.m134765e() == 0) {
                        this.f152715d = 0;
                        int i7 = 0;
                        do {
                            int i8 = this.f152715d;
                            h81 h81Var2 = this.f152712a;
                            if (i8 >= h81Var2.f153104c) {
                                break;
                            }
                            int[] iArr = h81Var2.f153107f;
                            this.f152715d = i8 + 1;
                            i5 = iArr[i8];
                            i7 += i5;
                        } while (i5 == 255);
                        i6 += i7;
                        i4 = this.f152715d;
                    } else {
                        i4 = 0;
                    }
                    try {
                        c21435cx.mo135098a(i6);
                        this.f152714c = i4;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int i9 = this.f152714c;
            this.f152715d = 0;
            int i10 = 0;
            do {
                int i11 = this.f152715d;
                int i12 = i9 + i11;
                h81 h81Var3 = this.f152712a;
                if (i12 >= h81Var3.f153104c) {
                    break;
                }
                int[] iArr2 = h81Var3.f153107f;
                this.f152715d = i11 + 1;
                i3 = iArr2[i12];
                i10 += i3;
            } while (i3 == 255);
            int i13 = this.f152714c + this.f152715d;
            if (i10 > 0) {
                ca1 ca1Var = this.f152713b;
                ca1Var.m134755a(ca1Var.m134765e() + i10);
                try {
                    c21435cx.mo135101a(this.f152713b.m134762c(), this.f152713b.m134765e(), i10, false);
                    ca1 ca1Var2 = this.f152713b;
                    ca1Var2.m134764d(ca1Var2.m134765e() + i10);
                    this.f152716e = this.f152712a.f153107f[i13 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i13 == this.f152712a.f153104c) {
                i13 = -1;
            }
            this.f152714c = i13;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ca1 m136624b() {
        return this.f152713b;
    }

    /* JADX INFO: renamed from: c */
    public final void m136625c() {
        h81 h81Var = this.f152712a;
        h81Var.f153102a = 0;
        h81Var.f153103b = 0L;
        h81Var.f153104c = 0;
        h81Var.f153105d = 0;
        h81Var.f153106e = 0;
        this.f152713b.m134761c(0);
        this.f152714c = -1;
        this.f152716e = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m136626d() {
        if (this.f152713b.m134762c().length == 65025) {
            return;
        }
        ca1 ca1Var = this.f152713b;
        ca1Var.m134756a(this.f152713b.m134765e(), Arrays.copyOf(ca1Var.m134762c(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.f152713b.m134765e())));
    }
}
