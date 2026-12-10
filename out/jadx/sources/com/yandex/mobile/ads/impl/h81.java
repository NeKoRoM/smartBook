package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class h81 {

    /* JADX INFO: renamed from: a */
    public int f153102a;

    /* JADX INFO: renamed from: b */
    public long f153103b;

    /* JADX INFO: renamed from: c */
    public int f153104c;

    /* JADX INFO: renamed from: d */
    public int f153105d;

    /* JADX INFO: renamed from: e */
    public int f153106e;

    /* JADX INFO: renamed from: f */
    public final int[] f153107f = new int[255];

    /* JADX INFO: renamed from: g */
    private final ca1 f153108g = new ca1(255);

    h81() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136915a(C21435cx c21435cx, long j3) throws IOException {
        if (c21435cx.mo135097a() != c21435cx.mo135109d()) {
            throw new IllegalArgumentException();
        }
        this.f153108g.m134761c(4);
        while (true) {
            if (j3 != -1 && c21435cx.mo135097a() + 4 >= j3) {
                break;
            }
            try {
                if (!c21435cx.mo135105b(this.f153108g.m134762c(), 0, 4, true)) {
                    break;
                }
                this.f153108g.m134766e(0);
                if (this.f153108g.m134784v() == 1332176723) {
                    c21435cx.mo135108c();
                    return true;
                }
                c21435cx.mo135098a(1);
            } catch (EOFException unused) {
            }
        }
        do {
            if (j3 != -1 && c21435cx.mo135097a() >= j3) {
                break;
            }
        } while (c21435cx.m135106c(1) != -1);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136916a(C21435cx c21435cx, boolean z2) throws IOException {
        this.f153102a = 0;
        this.f153103b = 0L;
        this.f153104c = 0;
        this.f153105d = 0;
        this.f153106e = 0;
        this.f153108g.m134761c(27);
        try {
            if (c21435cx.mo135105b(this.f153108g.m134762c(), 0, 27, z2) && this.f153108g.m134784v() == 1332176723) {
                if (this.f153108g.m134782t() != 0) {
                    if (z2) {
                        return false;
                    }
                    throw ga1.m136629a("unsupported bit stream revision");
                }
                this.f153102a = this.f153108g.m134782t();
                this.f153103b = this.f153108g.m134774l();
                this.f153108g.m134776n();
                this.f153108g.m134776n();
                this.f153108g.m134776n();
                int iM134782t = this.f153108g.m134782t();
                this.f153104c = iM134782t;
                this.f153105d = iM134782t + 27;
                this.f153108g.m134761c(iM134782t);
                try {
                    if (c21435cx.mo135105b(this.f153108g.m134762c(), 0, this.f153104c, z2)) {
                        for (int i3 = 0; i3 < this.f153104c; i3++) {
                            this.f153107f[i3] = this.f153108g.m134782t();
                            this.f153106e += this.f153107f[i3];
                        }
                        return true;
                    }
                } catch (EOFException e3) {
                    if (!z2) {
                        throw e3;
                    }
                }
                return false;
            }
        } catch (EOFException e4) {
            if (!z2) {
                throw e4;
            }
        }
        return false;
    }
}
