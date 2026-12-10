package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class SinglePeriodTimeline extends Timeline {

    /* JADX INFO: renamed from: u */
    private static final Object f77240u = new Object();

    /* JADX INFO: renamed from: v */
    private static final MediaItem f77241v = new MediaItem.Builder().m67659e("SinglePeriodTimeline").m67664j(Uri.EMPTY).m67655a();

    /* JADX INFO: renamed from: h */
    private final long f77242h;

    /* JADX INFO: renamed from: i */
    private final long f77243i;

    /* JADX INFO: renamed from: j */
    private final long f77244j;

    /* JADX INFO: renamed from: k */
    private final long f77245k;

    /* JADX INFO: renamed from: l */
    private final long f77246l;

    /* JADX INFO: renamed from: m */
    private final long f77247m;

    /* JADX INFO: renamed from: n */
    private final long f77248n;

    /* JADX INFO: renamed from: o */
    private final boolean f77249o;

    /* JADX INFO: renamed from: p */
    private final boolean f77250p;

    /* JADX INFO: renamed from: q */
    private final boolean f77251q;

    /* JADX INFO: renamed from: r */
    private final Object f77252r;

    /* JADX INFO: renamed from: s */
    private final MediaItem f77253s;

    /* JADX INFO: renamed from: t */
    private final MediaItem.LiveConfiguration f77254t;

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this.f77242h = j3;
        this.f77243i = j4;
        this.f77244j = j5;
        this.f77245k = j6;
        this.f77246l = j7;
        this.f77247m = j8;
        this.f77248n = j9;
        this.f77249o = z2;
        this.f77250p = z3;
        this.f77251q = z4;
        this.f77252r = obj;
        this.f77253s = (MediaItem) Assertions.m73586e(mediaItem);
        this.f77254t = liveConfiguration;
    }

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem) {
        this(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j4, j5, j6, z2, z3, false, obj, mediaItem, z4 ? mediaItem.f73663f : null);
    }

    public SinglePeriodTimeline(long j3, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem) {
        this(j3, j3, 0L, 0L, z2, z3, z4, obj, mediaItem);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: f */
    public int mo67156f(Object obj) {
        return f77240u.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
        Assertions.m73584c(i3, 0, 1);
        return period.m68285w(null, z2 ? f77240u : null, 0, this.f77245k, -this.f77247m);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: m */
    public int mo68032m() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: q */
    public Object mo67162q(int i3) {
        Assertions.m73584c(i3, 0, 1);
        return f77240u;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: s */
    public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
        long j4;
        Assertions.m73584c(i3, 0, 1);
        long j5 = this.f77248n;
        boolean z2 = this.f77250p;
        if (!z2 || this.f77251q || j3 == 0) {
            j4 = j5;
        } else {
            long j6 = this.f77246l;
            if (j6 != C16907C.TIME_UNSET) {
                j5 += j3;
                if (j5 <= j6) {
                    j4 = j5;
                }
            }
            j4 = -9223372036854775807L;
        }
        return window.m68295i(Timeline.Window.f74253t, this.f77253s, this.f77252r, this.f77242h, this.f77243i, this.f77244j, this.f77249o, z2, this.f77254t, j4, this.f77246l, 0, 0, this.f77247m);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: t */
    public int mo68033t() {
        return 1;
    }
}
