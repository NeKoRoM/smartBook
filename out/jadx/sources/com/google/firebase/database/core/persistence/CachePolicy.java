package com.google.firebase.database.core.persistence;

/* JADX INFO: loaded from: classes10.dex */
public interface CachePolicy {

    /* JADX INFO: renamed from: com.google.firebase.database.core.persistence.CachePolicy$1 */
    class C119951 implements CachePolicy {
        @Override // com.google.firebase.database.core.persistence.CachePolicy
        /* JADX INFO: renamed from: a */
        public boolean mo84469a(long j3, long j4) {
            return false;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        /* JADX INFO: renamed from: b */
        public float mo84470b() {
            return 0.0f;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        /* JADX INFO: renamed from: c */
        public long mo84471c() {
            return Long.MAX_VALUE;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        /* JADX INFO: renamed from: d */
        public boolean mo84472d(long j3) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo84469a(long j3, long j4);

    /* JADX INFO: renamed from: b */
    float mo84470b();

    /* JADX INFO: renamed from: c */
    long mo84471c();

    /* JADX INFO: renamed from: d */
    boolean mo84472d(long j3);
}
