package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class SurfaceInfo {

    /* JADX INFO: renamed from: a */
    public final Surface f39455a;

    /* JADX INFO: renamed from: b */
    public final int f39456b;

    /* JADX INFO: renamed from: c */
    public final int f39457c;

    /* JADX INFO: renamed from: d */
    public final int f39458d;

    public SurfaceInfo(Surface surface, int i3, int i4) {
        this(surface, i3, i4, 0);
    }

    public SurfaceInfo(Surface surface, int i3, int i4, int i5) {
        Assertions.m32641b(i5 == 0 || i5 == 90 || i5 == 180 || i5 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f39455a = surface;
        this.f39456b = i3;
        this.f39457c = i4;
        this.f39458d = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceInfo)) {
            return false;
        }
        SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
        return this.f39456b == surfaceInfo.f39456b && this.f39457c == surfaceInfo.f39457c && this.f39458d == surfaceInfo.f39458d && this.f39455a.equals(surfaceInfo.f39455a);
    }

    public int hashCode() {
        return (((((this.f39455a.hashCode() * 31) + this.f39456b) * 31) + this.f39457c) * 31) + this.f39458d;
    }
}
