package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class SinglePeriodTimeline extends Timeline {

    /* JADX INFO: renamed from: u */
    private static final Object f42835u = new Object();

    /* JADX INFO: renamed from: v */
    private static final MediaItem f42836v = new MediaItem.Builder().m31939e("SinglePeriodTimeline").m31944j(Uri.EMPTY).m31935a();

    /* JADX INFO: renamed from: h */
    private final long f42837h;

    /* JADX INFO: renamed from: i */
    private final long f42838i;

    /* JADX INFO: renamed from: j */
    private final long f42839j;

    /* JADX INFO: renamed from: k */
    private final long f42840k;

    /* JADX INFO: renamed from: l */
    private final long f42841l;

    /* JADX INFO: renamed from: m */
    private final long f42842m;

    /* JADX INFO: renamed from: n */
    private final long f42843n;

    /* JADX INFO: renamed from: o */
    private final boolean f42844o;

    /* JADX INFO: renamed from: p */
    private final boolean f42845p;

    /* JADX INFO: renamed from: q */
    private final boolean f42846q;

    /* JADX INFO: renamed from: r */
    private final Object f42847r;

    /* JADX INFO: renamed from: s */
    private final MediaItem f42848s;

    /* JADX INFO: renamed from: t */
    private final MediaItem.LiveConfiguration f42849t;

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this.f42837h = j3;
        this.f42838i = j4;
        this.f42839j = j5;
        this.f42840k = j6;
        this.f42841l = j7;
        this.f42842m = j8;
        this.f42843n = j9;
        this.f42844o = z2;
        this.f42845p = z3;
        this.f42846q = z4;
        this.f42847r = obj;
        this.f42848s = (MediaItem) Assertions.m32644e(mediaItem);
        this.f42849t = liveConfiguration;
    }

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem) {
        this(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j4, j5, j6, z2, z3, false, obj, mediaItem, z4 ? mediaItem.f39029f : null);
    }

    public SinglePeriodTimeline(long j3, boolean z2, boolean z3, boolean z4, Object obj, MediaItem mediaItem) {
        this(j3, j3, 0L, 0L, z2, z3, z4, obj, mediaItem);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: f */
    public int mo32281f(Object obj) {
        return f42835u.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
        Assertions.m32642c(i3, 0, 1);
        return period.m32386w(null, z2 ? f42835u : null, 0, this.f42840k, -this.f42842m);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: m */
    public int mo32286m() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: q */
    public Object mo32288q(int i3) {
        Assertions.m32642c(i3, 0, 1);
        return f42835u;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: s */
    public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
        long j4;
        Assertions.m32642c(i3, 0, 1);
        long j5 = this.f42843n;
        boolean z2 = this.f42845p;
        if (!z2 || this.f42846q || j3 == 0) {
            j4 = j5;
        } else {
            long j6 = this.f42841l;
            if (j6 != C16907C.TIME_UNSET) {
                j5 += j3;
                if (j5 <= j6) {
                    j4 = j5;
                }
            }
            j4 = -9223372036854775807L;
        }
        return window.m32396i(Timeline.Window.f39496t, this.f42848s, this.f42847r, this.f42837h, this.f42838i, this.f42839j, this.f42844o, z2, this.f42849t, j4, this.f42841l, 0, 0, this.f42842m);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: t */
    public int mo32290t() {
        return 1;
    }
}
