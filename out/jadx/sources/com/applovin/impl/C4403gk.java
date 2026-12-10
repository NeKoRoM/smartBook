package com.applovin.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.gk */
/* JADX INFO: loaded from: classes14.dex */
public final class C4403gk extends AbstractC4370fo {

    /* JADX INFO: renamed from: q */
    private static final Object f54732q = new Object();

    /* JADX INFO: renamed from: r */
    private static final C4946sd f54733r = new C4946sd.c().m51509b("SinglePeriodTimeline").m51505a(Uri.EMPTY).m51508a();

    /* JADX INFO: renamed from: c */
    private final long f54734c;

    /* JADX INFO: renamed from: d */
    private final long f54735d;

    /* JADX INFO: renamed from: f */
    private final long f54736f;

    /* JADX INFO: renamed from: g */
    private final long f54737g;

    /* JADX INFO: renamed from: h */
    private final long f54738h;

    /* JADX INFO: renamed from: i */
    private final long f54739i;

    /* JADX INFO: renamed from: j */
    private final long f54740j;

    /* JADX INFO: renamed from: k */
    private final boolean f54741k;

    /* JADX INFO: renamed from: l */
    private final boolean f54742l;

    /* JADX INFO: renamed from: m */
    private final boolean f54743m;

    /* JADX INFO: renamed from: n */
    private final Object f54744n;

    /* JADX INFO: renamed from: o */
    private final C4946sd f54745o;

    /* JADX INFO: renamed from: p */
    private final C4946sd.f f54746p;

    public C4403gk(long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z2, boolean z3, boolean z4, Object obj, C4946sd c4946sd, C4946sd.f fVar) {
        this.f54734c = j3;
        this.f54735d = j4;
        this.f54736f = j5;
        this.f54737g = j6;
        this.f54738h = j7;
        this.f54739i = j8;
        this.f54740j = j9;
        this.f54741k = z2;
        this.f54742l = z3;
        this.f54743m = z4;
        this.f54744n = obj;
        this.f54745o = (C4946sd) AbstractC4198b1.m46363a(c4946sd);
        this.f54746p = fVar;
    }

    public C4403gk(long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, Object obj, C4946sd c4946sd) {
        this(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j4, j5, j6, z2, z3, false, obj, c4946sd, z4 ? c4946sd.f58002c : null);
    }

    public C4403gk(long j3, boolean z2, boolean z3, boolean z4, Object obj, C4946sd c4946sd) {
        this(j3, j3, 0L, 0L, z2, z3, z4, obj, c4946sd);
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public int mo48066a() {
        return 1;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public int mo46326a(Object obj) {
        return f54732q.equals(obj) ? 0 : -1;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public AbstractC4370fo.b mo46328a(int i3, AbstractC4370fo.b bVar, boolean z2) {
        AbstractC4198b1.m46362a(i3, 0, 1);
        return bVar.m48083a(null, z2 ? f54732q : null, 0, this.f54737g, -this.f54739i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public AbstractC4370fo.d mo46330a(int i3, AbstractC4370fo.d dVar, long j3) {
        long j4;
        AbstractC4198b1.m46362a(i3, 0, 1);
        long j5 = this.f54740j;
        boolean z2 = this.f54742l;
        if (!z2 || this.f54743m || j3 == 0) {
            j4 = j5;
        } else {
            long j6 = this.f54738h;
            if (j6 != C16907C.TIME_UNSET) {
                j5 += j3;
                if (j5 <= j6) {
                    j4 = j5;
                }
            }
            j4 = -9223372036854775807L;
        }
        return dVar.m48101a(AbstractC4370fo.d.f54495s, this.f54745o, this.f54744n, this.f54734c, this.f54735d, this.f54736f, this.f54741k, z2, this.f54746p, j4, this.f54738h, 0, 0, this.f54739i);
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public int mo48072b() {
        return 1;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public Object mo46334b(int i3) {
        AbstractC4198b1.m46362a(i3, 0, 1);
        return f54732q;
    }
}
