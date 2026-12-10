package io.appmetrica.analytics.coreutils.internal.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public interface CachedDataProvider {

    /* JADX INFO: loaded from: classes14.dex */
    public static class CachedData<T> {

        /* JADX INFO: renamed from: a */
        private final String f162798a;

        /* JADX INFO: renamed from: b */
        private volatile long f162799b;

        /* JADX INFO: renamed from: c */
        private volatile long f162800c;

        /* JADX INFO: renamed from: d */
        private long f162801d = 0;

        /* JADX INFO: renamed from: e */
        private Object f162802e = null;

        public CachedData(long j3, long j4, @NonNull String str) {
            this.f162798a = String.format("[CachedData-%s]", str);
            this.f162799b = j3;
            this.f162800c = j4;
        }

        @Nullable
        public T getData() {
            return (T) this.f162802e;
        }

        @VisibleForTesting
        public long getExpiryTime() {
            return this.f162800c;
        }

        @VisibleForTesting
        public long getRefreshTime() {
            return this.f162799b;
        }

        public final boolean isEmpty() {
            return this.f162802e == null;
        }

        public void setData(@Nullable T t2) {
            this.f162802e = t2;
            this.f162801d = System.currentTimeMillis();
        }

        public void setExpirationPolicy(long j3, long j4) {
            this.f162799b = j3;
            this.f162800c = j4;
        }

        public final boolean shouldClearData() {
            if (this.f162801d == 0) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f162801d;
            return jCurrentTimeMillis > this.f162800c || jCurrentTimeMillis < 0;
        }

        public final boolean shouldUpdateData() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f162801d;
            return jCurrentTimeMillis > this.f162799b || jCurrentTimeMillis < 0;
        }

        @NonNull
        public String toString() {
            return "CachedData{tag='" + this.f162798a + "', refreshTime=" + this.f162799b + ", expiryTime=" + this.f162800c + ", mCachedTime=" + this.f162801d + ", mCachedData=" + this.f162802e + '}';
        }
    }
}
