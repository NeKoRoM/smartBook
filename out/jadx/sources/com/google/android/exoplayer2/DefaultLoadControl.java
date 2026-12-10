package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DefaultLoadControl implements LoadControl {

    /* JADX INFO: renamed from: a */
    private final DefaultAllocator f73366a;

    /* JADX INFO: renamed from: b */
    private final long f73367b;

    /* JADX INFO: renamed from: c */
    private final long f73368c;

    /* JADX INFO: renamed from: d */
    private final long f73369d;

    /* JADX INFO: renamed from: e */
    private final long f73370e;

    /* JADX INFO: renamed from: f */
    private final int f73371f;

    /* JADX INFO: renamed from: g */
    private final boolean f73372g;

    /* JADX INFO: renamed from: h */
    private int f73373h;

    /* JADX INFO: renamed from: i */
    private boolean f73374i;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder {
    }

    /* JADX INFO: renamed from: e */
    private static int m67239e(int i3) {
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

    /* JADX INFO: renamed from: f */
    private void m67240f(boolean z2) {
        int i3 = this.f73371f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f73373h = i3;
        this.f73374i = false;
        if (z2) {
            this.f73366a.m73306d();
        }
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* JADX INFO: renamed from: a */
    public boolean mo67241a(long j3, long j4, float f3) {
        boolean z2 = true;
        boolean z3 = this.f73366a.m73305c() >= this.f73373h;
        long jMin = this.f73367b;
        if (f3 > 1.0f) {
            jMin = Math.min(Util.m74001W(jMin, f3), this.f73368c);
        }
        if (j4 < Math.max(jMin, 500000L)) {
            if (!this.f73372g && z3) {
                z2 = false;
            }
            this.f73374i = z2;
            if (!z2 && j4 < 500000) {
                Log.m73742i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j4 >= this.f73368c || z3) {
            this.f73374i = false;
        }
        return this.f73374i;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* JADX INFO: renamed from: b */
    public boolean mo67242b(Timeline timeline, MediaPeriodId mediaPeriodId, long j3, float f3, boolean z2, long j4) {
        long jM74013b0 = Util.m74013b0(j3, f3);
        long jMin = z2 ? this.f73370e : this.f73369d;
        if (j4 != C16907C.TIME_UNSET) {
            jMin = Math.min(j4 / 2, jMin);
        }
        return jMin <= 0 || jM74013b0 >= jMin || (!this.f73372g && this.f73366a.m73305c() >= this.f73373h);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* JADX INFO: renamed from: c */
    public void mo67243c(Timeline timeline, MediaPeriodId mediaPeriodId, Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr) {
        int iM67244d = this.f73371f;
        if (iM67244d == -1) {
            iM67244d = m67244d(rendererArr, exoTrackSelectionArr);
        }
        this.f73373h = iM67244d;
        this.f73366a.m73307e(iM67244d);
    }

    /* JADX INFO: renamed from: d */
    protected int m67244d(Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int iM67239e = 0;
        for (int i3 = 0; i3 < rendererArr.length; i3++) {
            if (exoTrackSelectionArr[i3] != null) {
                iM67239e += m67239e(rendererArr[i3].getTrackType());
            }
        }
        return Math.max(C16907C.DEFAULT_VIDEO_BUFFER_SIZE, iM67239e);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public Allocator getAllocator() {
        return this.f73366a;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onPrepared() {
        m67240f(false);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onReleased() {
        m67240f(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onStopped() {
        m67240f(true);
    }
}
