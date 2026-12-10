package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class TrackFragment {

    /* JADX INFO: renamed from: a */
    public DefaultSampleValues f75822a;

    /* JADX INFO: renamed from: b */
    public long f75823b;

    /* JADX INFO: renamed from: c */
    public long f75824c;

    /* JADX INFO: renamed from: d */
    public long f75825d;

    /* JADX INFO: renamed from: e */
    public int f75826e;

    /* JADX INFO: renamed from: f */
    public int f75827f;

    /* JADX INFO: renamed from: l */
    public boolean f75833l;

    /* JADX INFO: renamed from: n */
    public TrackEncryptionBox f75835n;

    /* JADX INFO: renamed from: p */
    public boolean f75837p;

    /* JADX INFO: renamed from: q */
    public long f75838q;

    /* JADX INFO: renamed from: r */
    public boolean f75839r;

    /* JADX INFO: renamed from: g */
    public long[] f75828g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f75829h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f75830i = new int[0];

    /* JADX INFO: renamed from: j */
    public long[] f75831j = new long[0];

    /* JADX INFO: renamed from: k */
    public boolean[] f75832k = new boolean[0];

    /* JADX INFO: renamed from: m */
    public boolean[] f75834m = new boolean[0];

    /* JADX INFO: renamed from: o */
    public final ParsableByteArray f75836o = new ParsableByteArray();

    /* JADX INFO: renamed from: a */
    public void m69767a(ExtractorInput extractorInput) {
        extractorInput.readFully(this.f75836o.m73858e(), 0, this.f75836o.m73860g());
        this.f75836o.m73853U(0);
        this.f75837p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m69768b(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73864l(this.f75836o.m73858e(), 0, this.f75836o.m73860g());
        this.f75836o.m73853U(0);
        this.f75837p = false;
    }

    /* JADX INFO: renamed from: c */
    public long m69769c(int i3) {
        return this.f75831j[i3];
    }

    /* JADX INFO: renamed from: d */
    public void m69770d(int i3) {
        this.f75836o.m73849Q(i3);
        this.f75833l = true;
        this.f75837p = true;
    }

    /* JADX INFO: renamed from: e */
    public void m69771e(int i3, int i4) {
        this.f75826e = i3;
        this.f75827f = i4;
        if (this.f75829h.length < i3) {
            this.f75828g = new long[i3];
            this.f75829h = new int[i3];
        }
        if (this.f75830i.length < i4) {
            int i5 = (i4 * 125) / 100;
            this.f75830i = new int[i5];
            this.f75831j = new long[i5];
            this.f75832k = new boolean[i5];
            this.f75834m = new boolean[i5];
        }
    }

    /* JADX INFO: renamed from: f */
    public void m69772f() {
        this.f75826e = 0;
        this.f75838q = 0L;
        this.f75839r = false;
        this.f75833l = false;
        this.f75837p = false;
        this.f75835n = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m69773g(int i3) {
        return this.f75833l && this.f75834m[i3];
    }
}
