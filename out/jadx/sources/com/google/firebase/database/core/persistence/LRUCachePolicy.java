package com.google.firebase.database.core.persistence;

/* JADX INFO: loaded from: classes.dex */
public class LRUCachePolicy implements CachePolicy {

    /* JADX INFO: renamed from: a */
    public final long f90604a;

    public LRUCachePolicy(long j3) {
        this.f90604a = j3;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    /* JADX INFO: renamed from: a */
    public boolean mo84469a(long j3, long j4) {
        return j3 > this.f90604a || j4 > 1000;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    /* JADX INFO: renamed from: b */
    public float mo84470b() {
        return 0.2f;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    /* JADX INFO: renamed from: c */
    public long mo84471c() {
        return 1000L;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    /* JADX INFO: renamed from: d */
    public boolean mo84472d(long j3) {
        return j3 > 1000;
    }
}
