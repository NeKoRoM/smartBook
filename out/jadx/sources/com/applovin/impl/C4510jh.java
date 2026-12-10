package com.applovin.impl;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.applovin.impl.jh */
/* JADX INFO: loaded from: classes14.dex */
public final class C4510jh extends AbstractC4329ek {

    /* JADX INFO: renamed from: o */
    private final C4177ah f55523o;

    /* JADX INFO: renamed from: p */
    private final C4177ah f55524p;

    /* JADX INFO: renamed from: q */
    private final a f55525q;

    /* JADX INFO: renamed from: r */
    private Inflater f55526r;

    /* JADX INFO: renamed from: com.applovin.impl.jh$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final C4177ah f55527a = new C4177ah();

        /* JADX INFO: renamed from: b */
        private final int[] f55528b = new int[256];

        /* JADX INFO: renamed from: c */
        private boolean f55529c;

        /* JADX INFO: renamed from: d */
        private int f55530d;

        /* JADX INFO: renamed from: e */
        private int f55531e;

        /* JADX INFO: renamed from: f */
        private int f55532f;

        /* JADX INFO: renamed from: g */
        private int f55533g;

        /* JADX INFO: renamed from: h */
        private int f55534h;

        /* JADX INFO: renamed from: i */
        private int f55535i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m49062a(C4177ah c4177ah, int i3) {
            int iM46114z;
            if (i3 < 4) {
                return;
            }
            c4177ah.m46095g(3);
            int i4 = i3 - 4;
            if ((c4177ah.m46111w() & 128) != 0) {
                if (i4 < 7 || (iM46114z = c4177ah.m46114z()) < 4) {
                    return;
                }
                this.f55534h = c4177ah.m46074C();
                this.f55535i = c4177ah.m46074C();
                this.f55527a.m46089d(iM46114z - 4);
                i4 = i3 - 11;
            }
            int iM46088d = this.f55527a.m46088d();
            int iM46090e = this.f55527a.m46090e();
            if (iM46088d >= iM46090e || i4 <= 0) {
                return;
            }
            int iMin = Math.min(i4, iM46090e - iM46088d);
            c4177ah.m46083a(this.f55527a.m46087c(), iM46088d, iMin);
            this.f55527a.m46093f(iM46088d + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m49064b(C4177ah c4177ah, int i3) {
            if (i3 < 19) {
                return;
            }
            this.f55530d = c4177ah.m46074C();
            this.f55531e = c4177ah.m46074C();
            c4177ah.m46095g(11);
            this.f55532f = c4177ah.m46074C();
            this.f55533g = c4177ah.m46074C();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m49066c(C4177ah c4177ah, int i3) {
            if (i3 % 5 != 2) {
                return;
            }
            c4177ah.m46095g(2);
            Arrays.fill(this.f55528b, 0);
            int i4 = i3 / 5;
            for (int i5 = 0; i5 < i4; i5++) {
                int iM46111w = c4177ah.m46111w();
                int iM46111w2 = c4177ah.m46111w();
                int iM46111w3 = c4177ah.m46111w();
                int iM46111w4 = c4177ah.m46111w();
                double d3 = iM46111w2;
                double d4 = iM46111w3 - 128;
                double d5 = iM46111w4 - 128;
                this.f55528b[iM46111w] = (AbstractC5288xp.m53913a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255) << 8) | (c4177ah.m46111w() << 24) | (AbstractC5288xp.m53913a((int) ((1.402d * d4) + d3), 0, 255) << 16) | AbstractC5288xp.m53913a((int) (d3 + (d5 * 1.772d)), 0, 255);
            }
            this.f55529c = true;
        }

        /* JADX INFO: renamed from: a */
        public C4124a5 m49068a() {
            int iM46111w;
            if (this.f55530d == 0 || this.f55531e == 0 || this.f55534h == 0 || this.f55535i == 0 || this.f55527a.m46090e() == 0 || this.f55527a.m46088d() != this.f55527a.m46090e() || !this.f55529c) {
                return null;
            }
            this.f55527a.m46093f(0);
            int i3 = this.f55534h * this.f55535i;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int iM46111w2 = this.f55527a.m46111w();
                if (iM46111w2 != 0) {
                    iM46111w = i4 + 1;
                    iArr[i4] = this.f55528b[iM46111w2];
                } else {
                    int iM46111w3 = this.f55527a.m46111w();
                    if (iM46111w3 != 0) {
                        iM46111w = ((iM46111w3 & 64) == 0 ? iM46111w3 & 63 : ((iM46111w3 & 63) << 8) | this.f55527a.m46111w()) + i4;
                        Arrays.fill(iArr, i4, iM46111w, (iM46111w3 & 128) == 0 ? 0 : this.f55528b[this.f55527a.m46111w()]);
                    }
                }
                i4 = iM46111w;
            }
            return new C4124a5.b().m45778a(Bitmap.createBitmap(iArr, this.f55534h, this.f55535i, Bitmap.Config.ARGB_8888)).m45783b(this.f55532f / this.f55530d).m45785b(0).m45776a(this.f55533g / this.f55531e, 0).m45777a(0).m45791d(this.f55534h / this.f55530d).m45775a(this.f55535i / this.f55531e).m45781a();
        }

        /* JADX INFO: renamed from: b */
        public void m49069b() {
            this.f55530d = 0;
            this.f55531e = 0;
            this.f55532f = 0;
            this.f55533g = 0;
            this.f55534h = 0;
            this.f55535i = 0;
            this.f55527a.m46089d(0);
            this.f55529c = false;
        }
    }

    public C4510jh() {
        super("PgsDecoder");
        this.f55523o = new C4177ah();
        this.f55524p = new C4177ah();
        this.f55525q = new a();
    }

    /* JADX INFO: renamed from: a */
    private static C4124a5 m49060a(C4177ah c4177ah, a aVar) {
        int iM46090e = c4177ah.m46090e();
        int iM46111w = c4177ah.m46111w();
        int iM46074C = c4177ah.m46074C();
        int iM46088d = c4177ah.m46088d() + iM46074C;
        C4124a5 c4124a5M49068a = null;
        if (iM46088d > iM46090e) {
            c4177ah.m46093f(iM46090e);
            return null;
        }
        if (iM46111w != 128) {
            switch (iM46111w) {
                case 20:
                    aVar.m49066c(c4177ah, iM46074C);
                    break;
                case 21:
                    aVar.m49062a(c4177ah, iM46074C);
                    break;
                case 22:
                    aVar.m49064b(c4177ah, iM46074C);
                    break;
            }
        } else {
            c4124a5M49068a = aVar.m49068a();
            aVar.m49069b();
        }
        c4177ah.m46093f(iM46088d);
        return c4124a5M49068a;
    }

    /* JADX INFO: renamed from: a */
    private void m49061a(C4177ah c4177ah) {
        if (c4177ah.m46076a() <= 0 || c4177ah.m46094g() != 120) {
            return;
        }
        if (this.f55526r == null) {
            this.f55526r = new Inflater();
        }
        if (AbstractC5288xp.m53948a(c4177ah, this.f55524p, this.f55526r)) {
            c4177ah.m46082a(this.f55524p.m46087c(), this.f55524p.m46090e());
        }
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) {
        this.f55523o.m46082a(bArr, i3);
        m49061a(this.f55523o);
        this.f55525q.m49069b();
        ArrayList arrayList = new ArrayList();
        while (this.f55523o.m46076a() >= 3) {
            C4124a5 c4124a5M49060a = m49060a(this.f55523o, this.f55525q);
            if (c4124a5M49060a != null) {
                arrayList.add(c4124a5M49060a);
            }
        }
        return new C4547kh(Collections.unmodifiableList(arrayList));
    }
}
