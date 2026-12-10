package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedLong extends Number implements Comparable<UnsignedLong>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final UnsignedLong f88143c = new UnsignedLong(0);

    /* JADX INFO: renamed from: d */
    public static final UnsignedLong f88144d = new UnsignedLong(1);

    /* JADX INFO: renamed from: f */
    public static final UnsignedLong f88145f = new UnsignedLong(-1);

    /* JADX INFO: renamed from: b */
    private final long f88146b;

    private UnsignedLong(long j3) {
        this.f88146b = j3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(UnsignedLong unsignedLong) {
        Preconditions.m79303q(unsignedLong);
        return UnsignedLongs.m81781a(this.f88146b, unsignedLong.f88146b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j3 = this.f88146b;
        if (j3 >= 0) {
            return j3;
        }
        return ((j3 & 1) | (j3 >>> 1)) * 2.0d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.f88146b == ((UnsignedLong) obj).f88146b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j3 = this.f88146b;
        if (j3 >= 0) {
            return j3;
        }
        return ((j3 & 1) | (j3 >>> 1)) * 2.0f;
    }

    public int hashCode() {
        return Longs.m81732e(this.f88146b);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f88146b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f88146b;
    }

    public String toString() {
        return UnsignedLongs.m81785e(this.f88146b);
    }
}
