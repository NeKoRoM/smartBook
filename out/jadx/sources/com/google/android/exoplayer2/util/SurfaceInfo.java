package com.google.android.exoplayer2.util;

import android.view.Surface;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class SurfaceInfo {

    /* JADX INFO: renamed from: a */
    public final Surface f80601a;

    /* JADX INFO: renamed from: b */
    public final int f80602b;

    /* JADX INFO: renamed from: c */
    public final int f80603c;

    /* JADX INFO: renamed from: d */
    public final int f80604d;

    public SurfaceInfo(Surface surface, int i3, int i4) {
        this(surface, i3, i4, 0);
    }

    public SurfaceInfo(Surface surface, int i3, int i4, int i5) {
        Assertions.m73583b(i5 == 0 || i5 == 90 || i5 == 180 || i5 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f80601a = surface;
        this.f80602b = i3;
        this.f80603c = i4;
        this.f80604d = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceInfo)) {
            return false;
        }
        SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
        return this.f80602b == surfaceInfo.f80602b && this.f80603c == surfaceInfo.f80603c && this.f80604d == surfaceInfo.f80604d && this.f80601a.equals(surfaceInfo.f80601a);
    }

    public int hashCode() {
        return (((((this.f80601a.hashCode() * 31) + this.f80602b) * 31) + this.f80603c) * 31) + this.f80604d;
    }
}
