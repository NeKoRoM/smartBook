package com.google.android.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PgsDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f79005o;

    /* JADX INFO: renamed from: p */
    private final ParsableByteArray f79006p;

    /* JADX INFO: renamed from: q */
    private final CueBuilder f79007q;

    /* JADX INFO: renamed from: r */
    private Inflater f79008r;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class CueBuilder {

        /* JADX INFO: renamed from: a */
        private final ParsableByteArray f79009a = new ParsableByteArray();

        /* JADX INFO: renamed from: b */
        private final int[] f79010b = new int[256];

        /* JADX INFO: renamed from: c */
        private boolean f79011c;

        /* JADX INFO: renamed from: d */
        private int f79012d;

        /* JADX INFO: renamed from: e */
        private int f79013e;

        /* JADX INFO: renamed from: f */
        private int f79014f;

        /* JADX INFO: renamed from: g */
        private int f79015g;

        /* JADX INFO: renamed from: h */
        private int f79016h;

        /* JADX INFO: renamed from: i */
        private int f79017i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m72382e(ParsableByteArray parsableByteArray, int i3) {
            int iM73843K;
            if (i3 < 4) {
                return;
            }
            parsableByteArray.m73854V(3);
            int i4 = i3 - 4;
            if ((parsableByteArray.m73840H() & 128) != 0) {
                if (i4 < 7 || (iM73843K = parsableByteArray.m73843K()) < 4) {
                    return;
                }
                this.f79016h = parsableByteArray.m73846N();
                this.f79017i = parsableByteArray.m73846N();
                this.f79009a.m73849Q(iM73843K - 4);
                i4 = i3 - 11;
            }
            int iM73859f = this.f79009a.m73859f();
            int iM73860g = this.f79009a.m73860g();
            if (iM73859f >= iM73860g || i4 <= 0) {
                return;
            }
            int iMin = Math.min(i4, iM73860g - iM73859f);
            parsableByteArray.m73864l(this.f79009a.m73858e(), iM73859f, iMin);
            this.f79009a.m73853U(iM73859f + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m72383f(ParsableByteArray parsableByteArray, int i3) {
            if (i3 < 19) {
                return;
            }
            this.f79012d = parsableByteArray.m73846N();
            this.f79013e = parsableByteArray.m73846N();
            parsableByteArray.m73854V(11);
            this.f79014f = parsableByteArray.m73846N();
            this.f79015g = parsableByteArray.m73846N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m72384g(ParsableByteArray parsableByteArray, int i3) {
            if (i3 % 5 != 2) {
                return;
            }
            parsableByteArray.m73854V(2);
            Arrays.fill(this.f79010b, 0);
            int i4 = i3 / 5;
            for (int i5 = 0; i5 < i4; i5++) {
                int iM73840H = parsableByteArray.m73840H();
                int iM73840H2 = parsableByteArray.m73840H();
                int iM73840H3 = parsableByteArray.m73840H();
                int iM73840H4 = parsableByteArray.m73840H();
                double d3 = iM73840H2;
                double d4 = iM73840H3 - 128;
                double d5 = iM73840H4 - 128;
                this.f79010b[iM73840H] = (Util.m74050q((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255) << 8) | (parsableByteArray.m73840H() << 24) | (Util.m74050q((int) ((1.402d * d4) + d3), 0, 255) << 16) | Util.m74050q((int) (d3 + (d5 * 1.772d)), 0, 255);
            }
            this.f79011c = true;
        }

        /* JADX INFO: renamed from: d */
        public Cue m72385d() {
            int iM73840H;
            if (this.f79012d == 0 || this.f79013e == 0 || this.f79016h == 0 || this.f79017i == 0 || this.f79009a.m73860g() == 0 || this.f79009a.m73859f() != this.f79009a.m73860g() || !this.f79011c) {
                return null;
            }
            this.f79009a.m73853U(0);
            int i3 = this.f79016h * this.f79017i;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int iM73840H2 = this.f79009a.m73840H();
                if (iM73840H2 != 0) {
                    iM73840H = i4 + 1;
                    iArr[i4] = this.f79010b[iM73840H2];
                } else {
                    int iM73840H3 = this.f79009a.m73840H();
                    if (iM73840H3 != 0) {
                        iM73840H = ((iM73840H3 & 64) == 0 ? iM73840H3 & 63 : ((iM73840H3 & 63) << 8) | this.f79009a.m73840H()) + i4;
                        Arrays.fill(iArr, i4, iM73840H, (iM73840H3 & 128) == 0 ? 0 : this.f79010b[this.f79009a.m73840H()]);
                    }
                }
                i4 = iM73840H;
            }
            return new Cue.Builder().m72214f(Bitmap.createBitmap(iArr, this.f79016h, this.f79017i, Bitmap.Config.ARGB_8888)).m72219k(this.f79014f / this.f79012d).m72220l(0).m72216h(this.f79015g / this.f79013e, 0).m72217i(0).m72222n(this.f79016h / this.f79012d).m72215g(this.f79017i / this.f79013e).m72209a();
        }

        /* JADX INFO: renamed from: h */
        public void m72386h() {
            this.f79012d = 0;
            this.f79013e = 0;
            this.f79014f = 0;
            this.f79015g = 0;
            this.f79016h = 0;
            this.f79017i = 0;
            this.f79009a.m73849Q(0);
            this.f79011c = false;
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
        this.f79005o = new ParsableByteArray();
        this.f79006p = new ParsableByteArray();
        this.f79007q = new CueBuilder();
    }

    /* JADX INFO: renamed from: x */
    private void m72377x(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m73855a() <= 0 || parsableByteArray.m73862j() != 120) {
            return;
        }
        if (this.f79008r == null) {
            this.f79008r = new Inflater();
        }
        if (Util.m74049p0(parsableByteArray, this.f79006p, this.f79008r)) {
            parsableByteArray.m73851S(this.f79006p.m73858e(), this.f79006p.m73860g());
        }
    }

    /* JADX INFO: renamed from: y */
    private static Cue m72378y(ParsableByteArray parsableByteArray, CueBuilder cueBuilder) {
        int iM73860g = parsableByteArray.m73860g();
        int iM73840H = parsableByteArray.m73840H();
        int iM73846N = parsableByteArray.m73846N();
        int iM73859f = parsableByteArray.m73859f() + iM73846N;
        Cue cueM72385d = null;
        if (iM73859f > iM73860g) {
            parsableByteArray.m73853U(iM73860g);
            return null;
        }
        if (iM73840H != 128) {
            switch (iM73840H) {
                case 20:
                    cueBuilder.m72384g(parsableByteArray, iM73846N);
                    break;
                case 21:
                    cueBuilder.m72382e(parsableByteArray, iM73846N);
                    break;
                case 22:
                    cueBuilder.m72383f(parsableByteArray, iM73846N);
                    break;
            }
        } else {
            cueM72385d = cueBuilder.m72385d();
            cueBuilder.m72386h();
        }
        parsableByteArray.m73853U(iM73859f);
        return cueM72385d;
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) {
        this.f79005o.m73851S(bArr, i3);
        m72377x(this.f79005o);
        this.f79007q.m72386h();
        ArrayList arrayList = new ArrayList();
        while (this.f79005o.m73855a() >= 3) {
            Cue cueM72378y = m72378y(this.f79005o, this.f79007q);
            if (cueM72378y != null) {
                arrayList.add(cueM72378y);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }
}
