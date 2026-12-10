package com.json;

import com.json.mediationsdk.model.InterstitialPlacement;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ironsource.hi */
/* JADX INFO: loaded from: classes7.dex */
public class C13554hi {

    /* JADX INFO: renamed from: o */
    private static final int f100569o = 0;

    /* JADX INFO: renamed from: a */
    private ArrayList<InterstitialPlacement> f100570a;

    /* JADX INFO: renamed from: b */
    private C12909a4 f100571b;

    /* JADX INFO: renamed from: c */
    private int f100572c;

    /* JADX INFO: renamed from: d */
    private boolean f100573d;

    /* JADX INFO: renamed from: e */
    private int f100574e;

    /* JADX INFO: renamed from: f */
    private int f100575f;

    /* JADX INFO: renamed from: g */
    private C13541h5 f100576g;

    /* JADX INFO: renamed from: h */
    private boolean f100577h;

    /* JADX INFO: renamed from: i */
    private boolean f100578i;

    /* JADX INFO: renamed from: j */
    private long f100579j;

    /* JADX INFO: renamed from: k */
    private boolean f100580k;

    /* JADX INFO: renamed from: l */
    private boolean f100581l;

    /* JADX INFO: renamed from: m */
    private boolean f100582m;

    /* JADX INFO: renamed from: n */
    private InterstitialPlacement f100583n;

    public C13554hi() {
        this.f100570a = new ArrayList<>();
        this.f100571b = new C12909a4();
        this.f100576g = new C13541h5();
    }

    public C13554hi(int i3, boolean z2, int i4, C12909a4 c12909a4, C13541h5 c13541h5, int i5, boolean z3, boolean z4, long j3, boolean z5, boolean z6, boolean z7) {
        this.f100570a = new ArrayList<>();
        this.f100572c = i3;
        this.f100573d = z2;
        this.f100574e = i4;
        this.f100571b = c12909a4;
        this.f100576g = c13541h5;
        this.f100580k = z5;
        this.f100581l = z6;
        this.f100575f = i5;
        this.f100577h = z3;
        this.f100578i = z4;
        this.f100579j = j3;
        this.f100582m = z7;
    }

    /* JADX INFO: renamed from: a */
    public InterstitialPlacement m95179a() {
        for (InterstitialPlacement interstitialPlacement : this.f100570a) {
            if (interstitialPlacement.getIsDefault()) {
                return interstitialPlacement;
            }
        }
        return this.f100583n;
    }

    /* JADX INFO: renamed from: a */
    public InterstitialPlacement m95180a(String str) {
        for (InterstitialPlacement interstitialPlacement : this.f100570a) {
            if (interstitialPlacement.getPlacementName().equals(str)) {
                return interstitialPlacement;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m95181a(InterstitialPlacement interstitialPlacement) {
        if (interstitialPlacement != null) {
            this.f100570a.add(interstitialPlacement);
            if (this.f100583n == null || interstitialPlacement.isPlacementId(0)) {
                this.f100583n = interstitialPlacement;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m95182b() {
        return this.f100575f;
    }

    /* JADX INFO: renamed from: c */
    public int m95183c() {
        return this.f100572c;
    }

    /* JADX INFO: renamed from: d */
    public int m95184d() {
        return this.f100574e;
    }

    /* JADX INFO: renamed from: e */
    public long m95185e() {
        return TimeUnit.SECONDS.toMillis(this.f100574e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m95186f() {
        return this.f100573d;
    }

    /* JADX INFO: renamed from: g */
    public C13541h5 m95187g() {
        return this.f100576g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m95188h() {
        return this.f100578i;
    }

    /* JADX INFO: renamed from: i */
    public long m95189i() {
        return this.f100579j;
    }

    /* JADX INFO: renamed from: j */
    public C12909a4 m95190j() {
        return this.f100571b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m95191k() {
        return this.f100577h;
    }

    /* JADX INFO: renamed from: l */
    public boolean m95192l() {
        return this.f100580k;
    }

    /* JADX INFO: renamed from: m */
    public boolean m95193m() {
        return this.f100582m;
    }

    /* JADX INFO: renamed from: n */
    public boolean m95194n() {
        return this.f100581l;
    }

    public String toString() {
        return "InterstitialConfigurations{parallelLoad=" + this.f100572c + ", bidderExclusive=" + this.f100573d + '}';
    }
}
