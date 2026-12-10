package ru.tinkoff.decoro.watchers;

import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
class DiffMeasures {

    /* JADX INFO: renamed from: a */
    private int f188106a;

    /* JADX INFO: renamed from: b */
    private int f188107b;

    /* JADX INFO: renamed from: c */
    private int f188108c;

    /* JADX INFO: renamed from: d */
    private int f188109d;

    /* JADX INFO: renamed from: e */
    private int f188110e;

    /* JADX INFO: renamed from: f */
    private boolean f188111f;

    /* JADX INFO: renamed from: a */
    public void m165979a(int i3, int i4, int i5) {
        int i6;
        this.f188106a = i3;
        boolean z2 = false;
        this.f188108c = 0;
        this.f188109d = 0;
        this.f188107b = 0;
        this.f188110e = -1;
        if (i5 > 0) {
            this.f188109d = 1;
            this.f188107b = i5;
        }
        if (i4 > 0) {
            this.f188109d |= 2;
            this.f188108c = i4;
        }
        int i7 = this.f188107b;
        if (i7 > 0 && (i6 = this.f188108c) > 0 && i7 < i6) {
            z2 = true;
        }
        this.f188111f = z2;
    }

    /* JADX INFO: renamed from: b */
    public int m165980b() {
        return this.f188110e;
    }

    /* JADX INFO: renamed from: c */
    public int m165981c() {
        return this.f188106a + this.f188107b;
    }

    /* JADX INFO: renamed from: d */
    public int m165982d() {
        return (this.f188106a + this.f188108c) - 1;
    }

    /* JADX INFO: renamed from: e */
    public int m165983e() {
        return this.f188108c;
    }

    /* JADX INFO: renamed from: f */
    public int m165984f() {
        return this.f188106a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m165985g() {
        return (this.f188109d & 1) == 1;
    }

    /* JADX INFO: renamed from: h */
    public boolean m165986h() {
        return (this.f188109d & 2) == 2;
    }

    /* JADX INFO: renamed from: i */
    public boolean m165987i() {
        return this.f188111f;
    }

    /* JADX INFO: renamed from: j */
    public void m165988j(int i3) {
        this.f188108c -= this.f188107b;
        this.f188106a += i3;
        this.f188109d &= -2;
    }

    /* JADX INFO: renamed from: k */
    public void m165989k(int i3) {
        this.f188110e = i3;
    }

    public String toString() {
        String str;
        int i3 = this.f188109d;
        if ((i3 & 3) == 3) {
            str = "both";
        } else if ((i3 & 1) == 1) {
            str = "insert";
        } else if ((i3 & 2) == 2) {
            str = "remove";
        } else {
            str = i3 == 0 ? "none" : null;
        }
        if (str != null) {
            return String.format(Locale.getDefault(), "[ DiffMeasures type=%s, diffStartPosition=%d, diffInsertLength=%d, diffRemoveLength=%d, cursor: %d ]", str, Integer.valueOf(this.f188106a), Integer.valueOf(this.f188107b), Integer.valueOf(this.f188108c), Integer.valueOf(this.f188110e));
        }
        throw new IllegalStateException("unknown behaviour for diffType " + this.f188109d);
    }
}
