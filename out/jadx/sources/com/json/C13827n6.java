package com.json;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.n6 */
/* JADX INFO: loaded from: classes7.dex */
public class C13827n6 {

    /* JADX INFO: renamed from: q */
    private static final int f102235q = 0;

    /* JADX INFO: renamed from: a */
    private C12909a4 f102236a;

    /* JADX INFO: renamed from: b */
    private int f102237b;

    /* JADX INFO: renamed from: c */
    private long f102238c;

    /* JADX INFO: renamed from: d */
    private boolean f102239d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C13315b7> f102240e;

    /* JADX INFO: renamed from: f */
    private C13315b7 f102241f;

    /* JADX INFO: renamed from: g */
    private int f102242g;

    /* JADX INFO: renamed from: h */
    private int f102243h;

    /* JADX INFO: renamed from: i */
    private C13541h5 f102244i;

    /* JADX INFO: renamed from: j */
    private boolean f102245j;

    /* JADX INFO: renamed from: k */
    private boolean f102246k;

    /* JADX INFO: renamed from: l */
    private long f102247l;

    /* JADX INFO: renamed from: m */
    private boolean f102248m;

    /* JADX INFO: renamed from: n */
    private boolean f102249n;

    /* JADX INFO: renamed from: o */
    private boolean f102250o;

    /* JADX INFO: renamed from: p */
    private long f102251p;

    public C13827n6() {
        this.f102236a = new C12909a4();
        this.f102240e = new ArrayList<>();
    }

    public C13827n6(int i3, long j3, boolean z2, C12909a4 c12909a4, int i4, C13541h5 c13541h5, int i5, boolean z3, boolean z4, long j4, boolean z5, boolean z6, boolean z7, long j5) {
        this.f102240e = new ArrayList<>();
        this.f102237b = i3;
        this.f102238c = j3;
        this.f102239d = z2;
        this.f102236a = c12909a4;
        this.f102242g = i4;
        this.f102243h = i5;
        this.f102244i = c13541h5;
        this.f102245j = z3;
        this.f102246k = z4;
        this.f102247l = j4;
        this.f102248m = z5;
        this.f102249n = z6;
        this.f102250o = z7;
        this.f102251p = j5;
    }

    /* JADX INFO: renamed from: a */
    public int m97068a() {
        return this.f102237b;
    }

    /* JADX INFO: renamed from: a */
    public C13315b7 m97069a(String str) {
        for (C13315b7 c13315b7 : this.f102240e) {
            if (c13315b7.getPlacementName().equals(str)) {
                return c13315b7;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m97070a(C13315b7 c13315b7) {
        if (c13315b7 != null) {
            this.f102240e.add(c13315b7);
            if (this.f102241f == null || c13315b7.isPlacementId(0)) {
                this.f102241f = c13315b7;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m97071b() {
        return this.f102238c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m97072c() {
        return this.f102239d;
    }

    /* JADX INFO: renamed from: d */
    public C13541h5 m97073d() {
        return this.f102244i;
    }

    /* JADX INFO: renamed from: e */
    public boolean m97074e() {
        return this.f102246k;
    }

    /* JADX INFO: renamed from: f */
    public long m97075f() {
        return this.f102247l;
    }

    /* JADX INFO: renamed from: g */
    public int m97076g() {
        return this.f102243h;
    }

    /* JADX INFO: renamed from: h */
    public C12909a4 m97077h() {
        return this.f102236a;
    }

    /* JADX INFO: renamed from: i */
    public int m97078i() {
        return this.f102242g;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public C13315b7 m97079j() {
        for (C13315b7 c13315b7 : this.f102240e) {
            if (c13315b7.getIsDefault()) {
                return c13315b7;
            }
        }
        return this.f102241f;
    }

    /* JADX INFO: renamed from: k */
    public long m97080k() {
        return this.f102251p;
    }

    /* JADX INFO: renamed from: l */
    public boolean m97081l() {
        return this.f102245j;
    }

    /* JADX INFO: renamed from: m */
    public boolean m97082m() {
        return this.f102248m;
    }

    /* JADX INFO: renamed from: n */
    public boolean m97083n() {
        return this.f102250o;
    }

    /* JADX INFO: renamed from: o */
    public boolean m97084o() {
        return this.f102249n;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.f102237b + ", bidderExclusive=" + this.f102239d + '}';
    }
}
