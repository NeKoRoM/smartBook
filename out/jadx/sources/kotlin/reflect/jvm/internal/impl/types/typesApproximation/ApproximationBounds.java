package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class ApproximationBounds<T> {

    /* JADX INFO: renamed from: a */
    private final Object f180100a;

    /* JADX INFO: renamed from: b */
    private final Object f180101b;

    public ApproximationBounds(Object obj, Object obj2) {
        this.f180100a = obj;
        this.f180101b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m157630a() {
        return this.f180100a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m157631b() {
        return this.f180101b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m157632c() {
        return this.f180100a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m157633d() {
        return this.f180101b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproximationBounds)) {
            return false;
        }
        ApproximationBounds approximationBounds = (ApproximationBounds) obj;
        return Intrinsics.m151739e(this.f180100a, approximationBounds.f180100a) && Intrinsics.m151739e(this.f180101b, approximationBounds.f180101b);
    }

    public int hashCode() {
        Object obj = this.f180100a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f180101b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f180100a + ", upper=" + this.f180101b + ')';
    }
}
