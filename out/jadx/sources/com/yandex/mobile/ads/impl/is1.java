package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
public final class is1 extends cy1 {

    /* JADX INFO: renamed from: p */
    private static final Object f153903p = new Object();

    /* JADX INFO: renamed from: c */
    private final long f153904c;

    /* JADX INFO: renamed from: d */
    private final long f153905d;

    /* JADX INFO: renamed from: e */
    private final long f153906e;

    /* JADX INFO: renamed from: f */
    private final long f153907f;

    /* JADX INFO: renamed from: g */
    private final long f153908g;

    /* JADX INFO: renamed from: h */
    private final long f153909h;

    /* JADX INFO: renamed from: i */
    private final long f153910i;

    /* JADX INFO: renamed from: j */
    private final boolean f153911j;

    /* JADX INFO: renamed from: k */
    private final boolean f153912k;

    /* JADX INFO: renamed from: l */
    private final boolean f153913l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private final Object f153914m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final rr0 f153915n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private final rr0.C22399e f153916o;

    static {
        new rr0.C22395a().m140451b("SinglePeriodTimeline").m140447a(Uri.EMPTY).m140450a();
    }

    public is1(long j3, long j4, boolean z2, rr0 rr0Var, @Nullable rr0.C22399e c22399e) {
        this.f153904c = C16907C.TIME_UNSET;
        this.f153905d = C16907C.TIME_UNSET;
        this.f153906e = C16907C.TIME_UNSET;
        this.f153907f = j3;
        this.f153908g = j4;
        this.f153909h = 0L;
        this.f153910i = 0L;
        this.f153911j = z2;
        this.f153912k = false;
        this.f153913l = false;
        this.f153914m = null;
        this.f153915n = (rr0) C21988le.m138527a(rr0Var);
        this.f153916o = c22399e;
    }

    public is1(long j3, long j4, boolean z2, boolean z3, rr0 rr0Var) {
        this(j3, j4, z2, rr0Var, z3 ? rr0Var.f157884d : null);
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final int mo135125a() {
        return 1;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final int mo135128a(Object obj) {
        return f153903p.equals(obj) ? 0 : -1;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final cy1.C21439b mo135133a(int i3, cy1.C21439b c21439b, boolean z2) {
        C21988le.m138529a(i3, 1);
        Object obj = z2 ? f153903p : null;
        long j3 = this.f153907f;
        long j4 = -this.f153909h;
        c21439b.getClass();
        return c21439b.m135148a(null, obj, 0, j3, j4, C21650g5.f152669h, false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final cy1.C21441d mo135135a(int i3, cy1.C21441d c21441d, long j3) {
        long j4;
        C21988le.m138529a(i3, 1);
        long j5 = this.f153910i;
        boolean z2 = this.f153912k;
        if (!z2 || this.f153913l || j3 == 0) {
            j4 = j5;
        } else {
            long j6 = this.f153908g;
            if (j6 != C16907C.TIME_UNSET) {
                j5 += j3;
                if (j5 <= j6) {
                    j4 = j5;
                }
            }
            j4 = -9223372036854775807L;
        }
        return c21441d.m135162a(cy1.C21441d.f151197s, this.f153915n, this.f153914m, this.f153904c, this.f153905d, this.f153906e, this.f153911j, z2, this.f153916o, j4, this.f153908g, 0, 0, this.f153909h);
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final Object mo135136a(int i3) {
        C21988le.m138529a(i3, 1);
        return f153903p;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: b */
    public final int mo135137b() {
        return 1;
    }
}
