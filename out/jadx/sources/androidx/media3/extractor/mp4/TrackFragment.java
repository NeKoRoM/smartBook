package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes14.dex */
final class TrackFragment {

    /* JADX INFO: renamed from: a */
    public DefaultSampleValues f44730a;

    /* JADX INFO: renamed from: b */
    public long f44731b;

    /* JADX INFO: renamed from: c */
    public long f44732c;

    /* JADX INFO: renamed from: d */
    public long f44733d;

    /* JADX INFO: renamed from: e */
    public int f44734e;

    /* JADX INFO: renamed from: f */
    public int f44735f;

    /* JADX INFO: renamed from: l */
    public boolean f44741l;

    /* JADX INFO: renamed from: n */
    public TrackEncryptionBox f44743n;

    /* JADX INFO: renamed from: p */
    public boolean f44745p;

    /* JADX INFO: renamed from: q */
    public long f44746q;

    /* JADX INFO: renamed from: r */
    public boolean f44747r;

    /* JADX INFO: renamed from: g */
    public long[] f44736g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f44737h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f44738i = new int[0];

    /* JADX INFO: renamed from: j */
    public long[] f44739j = new long[0];

    /* JADX INFO: renamed from: k */
    public boolean[] f44740k = new boolean[0];

    /* JADX INFO: renamed from: m */
    public boolean[] f44742m = new boolean[0];

    /* JADX INFO: renamed from: o */
    public final ParsableByteArray f44744o = new ParsableByteArray();

    /* JADX INFO: renamed from: a */
    public void m37832a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32863l(this.f44744o.m32857e(), 0, this.f44744o.m32859g());
        this.f44744o.m32852U(0);
        this.f44745p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m37833b(ExtractorInput extractorInput) {
        extractorInput.readFully(this.f44744o.m32857e(), 0, this.f44744o.m32859g());
        this.f44744o.m32852U(0);
        this.f44745p = false;
    }

    /* JADX INFO: renamed from: c */
    public long m37834c(int i3) {
        return this.f44739j[i3];
    }

    /* JADX INFO: renamed from: d */
    public void m37835d(int i3) {
        this.f44744o.m32848Q(i3);
        this.f44741l = true;
        this.f44745p = true;
    }

    /* JADX INFO: renamed from: e */
    public void m37836e(int i3, int i4) {
        this.f44734e = i3;
        this.f44735f = i4;
        if (this.f44737h.length < i3) {
            this.f44736g = new long[i3];
            this.f44737h = new int[i3];
        }
        if (this.f44738i.length < i4) {
            int i5 = (i4 * 125) / 100;
            this.f44738i = new int[i5];
            this.f44739j = new long[i5];
            this.f44740k = new boolean[i5];
            this.f44742m = new boolean[i5];
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37837f() {
        this.f44734e = 0;
        this.f44746q = 0L;
        this.f44747r = false;
        this.f44741l = false;
        this.f44745p = false;
        this.f44743n = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37838g(int i3) {
        return this.f44741l && this.f44742m[i3];
    }
}
