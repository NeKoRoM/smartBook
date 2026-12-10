package androidx.core.graphics;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public final class PathSegment {

    /* JADX INFO: renamed from: a */
    private final PointF f35493a;

    /* JADX INFO: renamed from: b */
    private final float f35494b;

    /* JADX INFO: renamed from: c */
    private final PointF f35495c;

    /* JADX INFO: renamed from: d */
    private final float f35496d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment pathSegment = (PathSegment) obj;
        return Float.compare(this.f35494b, pathSegment.f35494b) == 0 && Float.compare(this.f35496d, pathSegment.f35496d) == 0 && this.f35493a.equals(pathSegment.f35493a) && this.f35495c.equals(pathSegment.f35495c);
    }

    public int hashCode() {
        int iHashCode = this.f35493a.hashCode() * 31;
        float f3 = this.f35494b;
        int iFloatToIntBits = (((iHashCode + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31) + this.f35495c.hashCode()) * 31;
        float f4 = this.f35496d;
        return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
    }

    public String toString() {
        return "PathSegment{start=" + this.f35493a + ", startFraction=" + this.f35494b + ", end=" + this.f35495c + ", endFraction=" + this.f35496d + '}';
    }
}
