package net.p414sf.jazzlib;

import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes3.dex */
public class Deflater {

    /* JADX INFO: renamed from: a */
    private int f183792a;

    /* JADX INFO: renamed from: b */
    private final boolean f183793b;

    /* JADX INFO: renamed from: c */
    private int f183794c;

    /* JADX INFO: renamed from: d */
    private int f183795d;

    /* JADX INFO: renamed from: e */
    private DeflaterPending f183796e;

    /* JADX INFO: renamed from: f */
    private DeflaterEngine f183797f;

    /* JADX INFO: renamed from: a */
    public int m161598a(byte[] bArr, int i3, int i4) {
        int i5;
        int i6 = this.f183794c;
        if (i6 == 127) {
            throw new IllegalStateException("Deflater closed");
        }
        if (i6 < 16) {
            int i7 = (this.f183792a - 1) >> 1;
            if (i7 < 0 || i7 > 3) {
                i7 = 3;
            }
            int i8 = i7 << 6;
            int i9 = 30720 | i8;
            if ((i6 & 1) != 0) {
                i9 = i8 | 30752;
            }
            this.f183796e.m161679h(i9 + (31 - (i9 % 31)));
            if ((this.f183794c & 1) != 0) {
                int iM161615g = this.f183797f.m161615g();
                this.f183797f.m161618k();
                this.f183796e.m161679h(iM161615g >> 16);
                this.f183796e.m161679h(iM161615g & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
            this.f183794c = (this.f183794c & 12) | 16;
        }
        int i10 = i4;
        while (true) {
            int iM161673b = this.f183796e.m161673b(bArr, i3, i10);
            i3 += iM161673b;
            this.f183795d += iM161673b;
            i10 -= iM161673b;
            if (i10 == 0 || (i5 = this.f183794c) == 30) {
                break;
            }
            if (!this.f183797f.m161614a((i5 & 4) != 0, (i5 & 8) != 0)) {
                int i11 = this.f183794c;
                if (i11 == 16) {
                    return i4 - i10;
                }
                if (i11 == 20) {
                    if (this.f183792a != 0) {
                        for (int i12 = ((-this.f183796e.m161674c()) & 7) + 8; i12 > 0; i12 -= 10) {
                            this.f183796e.m161676e(2, 10);
                        }
                    }
                    this.f183794c = 16;
                } else if (i11 == 28) {
                    this.f183796e.m161672a();
                    if (!this.f183793b) {
                        int iM161615g2 = this.f183797f.m161615g();
                        this.f183796e.m161679h(iM161615g2 >> 16);
                        this.f183796e.m161679h(iM161615g2 & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                    }
                    this.f183794c = 30;
                }
            }
        }
        return i4 - i10;
    }

    /* JADX INFO: renamed from: b */
    public void m161599b() {
        this.f183794c |= 12;
    }

    /* JADX INFO: renamed from: c */
    public boolean m161600c() {
        return this.f183794c == 30 && this.f183796e.m161675d();
    }

    /* JADX INFO: renamed from: d */
    void m161601d() {
        this.f183794c |= 4;
    }

    /* JADX INFO: renamed from: e */
    public int m161602e() {
        return this.f183797f.m161616h();
    }

    /* JADX INFO: renamed from: f */
    public int m161603f() {
        return this.f183795d;
    }

    protected void finalize() {
    }

    /* JADX INFO: renamed from: g */
    public boolean m161604g() {
        return this.f183797f.m161617j();
    }

    /* JADX INFO: renamed from: h */
    public void m161605h(byte[] bArr, int i3, int i4) {
        if ((this.f183794c & 8) != 0) {
            throw new IllegalStateException("finish()/end() already called");
        }
        this.f183797f.m161619l(bArr, i3, i4);
    }
}
