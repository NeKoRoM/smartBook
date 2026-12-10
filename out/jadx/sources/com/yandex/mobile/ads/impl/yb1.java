package com.yandex.mobile.ads.impl;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class yb1 {

    /* JADX INFO: renamed from: s */
    private static final ds0.C21498b f161355s = new ds0.C21498b(new Object());

    /* JADX INFO: renamed from: a */
    public final cy1 f161356a;

    /* JADX INFO: renamed from: b */
    public final ds0.C21498b f161357b;

    /* JADX INFO: renamed from: c */
    public final long f161358c;

    /* JADX INFO: renamed from: d */
    public final long f161359d;

    /* JADX INFO: renamed from: e */
    public final int f161360e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final t20 f161361f;

    /* JADX INFO: renamed from: g */
    public final boolean f161362g;

    /* JADX INFO: renamed from: h */
    public final sy1 f161363h;

    /* JADX INFO: renamed from: i */
    public final zy1 f161364i;

    /* JADX INFO: renamed from: j */
    public final List<Metadata> f161365j;

    /* JADX INFO: renamed from: k */
    public final ds0.C21498b f161366k;

    /* JADX INFO: renamed from: l */
    public final boolean f161367l;

    /* JADX INFO: renamed from: m */
    public final int f161368m;

    /* JADX INFO: renamed from: n */
    public final ac1 f161369n;

    /* JADX INFO: renamed from: o */
    public final boolean f161370o;

    /* JADX INFO: renamed from: p */
    public volatile long f161371p;

    /* JADX INFO: renamed from: q */
    public volatile long f161372q;

    /* JADX INFO: renamed from: r */
    public volatile long f161373r;

    public yb1(cy1 cy1Var, ds0.C21498b c21498b, long j3, long j4, int i3, @Nullable t20 t20Var, boolean z2, sy1 sy1Var, zy1 zy1Var, List<Metadata> list, ds0.C21498b c21498b2, boolean z3, int i4, ac1 ac1Var, long j5, long j6, long j7, boolean z4) {
        this.f161356a = cy1Var;
        this.f161357b = c21498b;
        this.f161358c = j3;
        this.f161359d = j4;
        this.f161360e = i3;
        this.f161361f = t20Var;
        this.f161362g = z2;
        this.f161363h = sy1Var;
        this.f161364i = zy1Var;
        this.f161365j = list;
        this.f161366k = c21498b2;
        this.f161367l = z3;
        this.f161368m = i4;
        this.f161369n = ac1Var;
        this.f161371p = j5;
        this.f161372q = j6;
        this.f161373r = j7;
        this.f161370o = z4;
    }

    /* JADX INFO: renamed from: a */
    public static ds0.C21498b m143139a() {
        return f161355s;
    }

    /* JADX INFO: renamed from: a */
    public static yb1 m143140a(zy1 zy1Var) {
        cy1 cy1Var = cy1.f151184b;
        ds0.C21498b c21498b = f161355s;
        return new yb1(cy1Var, c21498b, C16907C.TIME_UNSET, 0L, 1, null, false, sy1.f158520e, zy1Var, yf0.m143224h(), c21498b, false, 0, ac1.f149883e, 0L, 0L, 0L, false);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final yb1 m143141a(int i3) {
        return new yb1(this.f161356a, this.f161357b, this.f161358c, this.f161359d, i3, this.f161361f, this.f161362g, this.f161363h, this.f161364i, this.f161365j, this.f161366k, this.f161367l, this.f161368m, this.f161369n, this.f161371p, this.f161372q, this.f161373r, this.f161370o);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final yb1 m143142a(cy1 cy1Var) {
        return new yb1(cy1Var, this.f161357b, this.f161358c, this.f161359d, this.f161360e, this.f161361f, this.f161362g, this.f161363h, this.f161364i, this.f161365j, this.f161366k, this.f161367l, this.f161368m, this.f161369n, this.f161371p, this.f161372q, this.f161373r, this.f161370o);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final yb1 m143143a(ds0.C21498b c21498b) {
        return new yb1(this.f161356a, this.f161357b, this.f161358c, this.f161359d, this.f161360e, this.f161361f, this.f161362g, this.f161363h, this.f161364i, this.f161365j, c21498b, this.f161367l, this.f161368m, this.f161369n, this.f161371p, this.f161372q, this.f161373r, this.f161370o);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final yb1 m143144a(ds0.C21498b c21498b, long j3, long j4, long j5, long j6, sy1 sy1Var, zy1 zy1Var, List<Metadata> list) {
        return new yb1(this.f161356a, c21498b, j4, j5, this.f161360e, this.f161361f, this.f161362g, sy1Var, zy1Var, list, this.f161366k, this.f161367l, this.f161368m, this.f161369n, this.f161371p, j6, j3, this.f161370o);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final yb1 m143145a(@Nullable t20 t20Var) {
        return new yb1(this.f161356a, this.f161357b, this.f161358c, this.f161359d, this.f161360e, t20Var, this.f161362g, this.f161363h, this.f161364i, this.f161365j, this.f161366k, this.f161367l, this.f161368m, this.f161369n, this.f161371p, this.f161372q, this.f161373r, this.f161370o);
    }
}
