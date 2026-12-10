package com.json;

import com.json.mediationsdk.model.Placement;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ironsource.pp */
/* JADX INFO: loaded from: classes12.dex */
public class C13920pp {

    /* JADX INFO: renamed from: p */
    private static final int f102550p = 0;

    /* JADX INFO: renamed from: a */
    private ArrayList<Placement> f102551a;

    /* JADX INFO: renamed from: b */
    private C12909a4 f102552b;

    /* JADX INFO: renamed from: c */
    private int f102553c;

    /* JADX INFO: renamed from: d */
    private boolean f102554d;

    /* JADX INFO: renamed from: e */
    private int f102555e;

    /* JADX INFO: renamed from: f */
    private int f102556f;

    /* JADX INFO: renamed from: g */
    private int f102557g;

    /* JADX INFO: renamed from: h */
    private boolean f102558h;

    /* JADX INFO: renamed from: i */
    private long f102559i;

    /* JADX INFO: renamed from: j */
    private boolean f102560j;

    /* JADX INFO: renamed from: k */
    private boolean f102561k;

    /* JADX INFO: renamed from: l */
    private boolean f102562l;

    /* JADX INFO: renamed from: m */
    private Placement f102563m;

    /* JADX INFO: renamed from: n */
    private C13541h5 f102564n;

    /* JADX INFO: renamed from: o */
    private boolean f102565o;

    public C13920pp() {
        this.f102551a = new ArrayList<>();
        this.f102552b = new C12909a4();
    }

    public C13920pp(int i3, boolean z2, int i4, int i5, C12909a4 c12909a4, C13541h5 c13541h5, int i6, boolean z3, boolean z4, long j3, boolean z5, boolean z6, boolean z7) {
        this.f102551a = new ArrayList<>();
        this.f102553c = i3;
        this.f102554d = z2;
        this.f102555e = i4;
        this.f102552b = c12909a4;
        this.f102556f = i5;
        this.f102564n = c13541h5;
        this.f102557g = i6;
        this.f102565o = z3;
        this.f102558h = z4;
        this.f102559i = j3;
        this.f102560j = z5;
        this.f102561k = z6;
        this.f102562l = z7;
    }

    /* JADX INFO: renamed from: a */
    public Placement m97490a() {
        for (Placement placement : this.f102551a) {
            if (placement.getIsDefault()) {
                return placement;
            }
        }
        return this.f102563m;
    }

    /* JADX INFO: renamed from: a */
    public Placement m97491a(String str) {
        for (Placement placement : this.f102551a) {
            if (placement.getPlacementName().equals(str)) {
                return placement;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m97492a(Placement placement) {
        if (placement != null) {
            this.f102551a.add(placement);
            if (this.f102563m == null || placement.isPlacementId(0)) {
                this.f102563m = placement;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m97493b() {
        return this.f102557g;
    }

    /* JADX INFO: renamed from: c */
    public int m97494c() {
        return this.f102556f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m97495d() {
        return this.f102565o;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<Placement> m97496e() {
        return this.f102551a;
    }

    /* JADX INFO: renamed from: f */
    public boolean m97497f() {
        return this.f102560j;
    }

    /* JADX INFO: renamed from: g */
    public int m97498g() {
        return this.f102553c;
    }

    /* JADX INFO: renamed from: h */
    public int m97499h() {
        return this.f102555e;
    }

    /* JADX INFO: renamed from: i */
    public long m97500i() {
        return TimeUnit.SECONDS.toMillis(this.f102555e);
    }

    /* JADX INFO: renamed from: j */
    public boolean m97501j() {
        return this.f102554d;
    }

    /* JADX INFO: renamed from: k */
    public C13541h5 m97502k() {
        return this.f102564n;
    }

    /* JADX INFO: renamed from: l */
    public boolean m97503l() {
        return this.f102558h;
    }

    /* JADX INFO: renamed from: m */
    public long m97504m() {
        return this.f102559i;
    }

    /* JADX INFO: renamed from: n */
    public C12909a4 m97505n() {
        return this.f102552b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m97506o() {
        return this.f102562l;
    }

    /* JADX INFO: renamed from: p */
    public boolean m97507p() {
        return this.f102561k;
    }

    public String toString() {
        return "RewardedVideoConfigurations{parallelLoad=" + this.f102553c + ", bidderExclusive=" + this.f102554d + '}';
    }
}
