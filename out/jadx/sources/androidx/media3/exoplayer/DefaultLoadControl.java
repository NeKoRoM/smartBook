package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class DefaultLoadControl implements LoadControl {

    /* JADX INFO: renamed from: a */
    private final DefaultAllocator f40440a;

    /* JADX INFO: renamed from: b */
    private final long f40441b;

    /* JADX INFO: renamed from: c */
    private final long f40442c;

    /* JADX INFO: renamed from: d */
    private final long f40443d;

    /* JADX INFO: renamed from: e */
    private final long f40444e;

    /* JADX INFO: renamed from: f */
    private final int f40445f;

    /* JADX INFO: renamed from: g */
    private final boolean f40446g;

    /* JADX INFO: renamed from: h */
    private final long f40447h;

    /* JADX INFO: renamed from: i */
    private final boolean f40448i;

    /* JADX INFO: renamed from: j */
    private int f40449j;

    /* JADX INFO: renamed from: k */
    private boolean f40450k;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder {
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected DefaultLoadControl(DefaultAllocator defaultAllocator, int i3, int i4, int i5, int i6, int i7, boolean z2, int i8, boolean z3) {
        m33476d(i5, 0, "bufferForPlaybackMs", "0");
        m33476d(i6, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m33476d(i3, i5, "minBufferMs", "bufferForPlaybackMs");
        m33476d(i3, i6, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m33476d(i4, i3, "maxBufferMs", "minBufferMs");
        m33476d(i8, 0, "backBufferDurationMs", "0");
        this.f40440a = defaultAllocator;
        this.f40441b = Util.m32936G0(i3);
        this.f40442c = Util.m32936G0(i4);
        this.f40443d = Util.m32936G0(i5);
        this.f40444e = Util.m32936G0(i6);
        this.f40445f = i7;
        this.f40449j = i7 == -1 ? C16907C.DEFAULT_VIDEO_BUFFER_SIZE : i7;
        this.f40446g = z2;
        this.f40447h = Util.m32936G0(i8);
        this.f40448i = z3;
    }

    /* JADX INFO: renamed from: d */
    private static void m33476d(int i3, int i4, String str, String str2) {
        Assertions.m32641b(i3 >= i4, str + " cannot be less than " + str2);
    }

    /* JADX INFO: renamed from: f */
    private static int m33477f(int i3) {
        switch (i3) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33478g(boolean z2) {
        int i3 = this.f40445f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f40449j = i3;
        this.f40450k = false;
        if (z2) {
            this.f40440a.m36757d();
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: a */
    public boolean mo33479a(long j3, long j4, float f3) {
        boolean z2 = true;
        boolean z3 = this.f40440a.m36756c() >= this.f40449j;
        long jMin = this.f40441b;
        if (f3 > 1.0f) {
            jMin = Math.min(Util.m32979b0(jMin, f3), this.f40442c);
        }
        if (j4 < Math.max(jMin, 500000L)) {
            if (!this.f40446g && z3) {
                z2 = false;
            }
            this.f40450k = z2;
            if (!z2 && j4 < 500000) {
                Log.m32767i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j4 >= this.f40442c || z3) {
            this.f40450k = false;
        }
        return this.f40450k;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: b */
    public void mo33480b(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr) {
        int iM33482e = this.f40445f;
        if (iM33482e == -1) {
            iM33482e = m33482e(rendererArr, exoTrackSelectionArr);
        }
        this.f40449j = iM33482e;
        this.f40440a.m36758e(iM33482e);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: c */
    public boolean mo33481c(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, float f3, boolean z2, long j4) {
        long jM32994g0 = Util.m32994g0(j3, f3);
        long jMin = z2 ? this.f40444e : this.f40443d;
        if (j4 != C16907C.TIME_UNSET) {
            jMin = Math.min(j4 / 2, jMin);
        }
        return jMin <= 0 || jM32994g0 >= jMin || (!this.f40446g && this.f40440a.m36756c() >= this.f40449j);
    }

    /* JADX INFO: renamed from: e */
    protected int m33482e(Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int iM33477f = 0;
        for (int i3 = 0; i3 < rendererArr.length; i3++) {
            if (exoTrackSelectionArr[i3] != null) {
                iM33477f += m33477f(rendererArr[i3].getTrackType());
            }
        }
        return Math.max(C16907C.DEFAULT_VIDEO_BUFFER_SIZE, iM33477f);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public Allocator getAllocator() {
        return this.f40440a;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public long getBackBufferDurationUs() {
        return this.f40447h;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onPrepared() {
        m33478g(false);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onReleased() {
        m33478g(true);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onStopped() {
        m33478g(true);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public boolean retainBackBufferFromKeyframe() {
        return this.f40448i;
    }
}
