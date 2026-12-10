package com.google.firebase.database.core;

/* JADX INFO: loaded from: classes13.dex */
public final class Tag {

    /* JADX INFO: renamed from: a */
    private final long f90534a;

    public Tag(long j3) {
        this.f90534a = j3;
    }

    /* JADX INFO: renamed from: a */
    public long m84404a() {
        return this.f90534a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Tag.class == obj.getClass() && this.f90534a == ((Tag) obj).f90534a;
    }

    public int hashCode() {
        long j3 = this.f90534a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public String toString() {
        return "Tag{tagNumber=" + this.f90534a + '}';
    }
}
