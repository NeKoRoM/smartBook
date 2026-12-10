package io.appmetrica.analytics.location.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.cache.SynchronizedDataCache;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C24656m extends SynchronizedDataCache {

    /* JADX INFO: renamed from: d */
    public static final long f166125d = 200;

    /* JADX INFO: renamed from: e */
    public static final long f166126e = 50;

    /* JADX INFO: renamed from: a */
    public final C24655l f166128a;

    /* JADX INFO: renamed from: b */
    public static final long f166123b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c */
    public static final long f166124c = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: f */
    public static final List<String> f166127f = Arrays.asList("gps", "network");

    public C24656m() {
        C24655l c24655l = new C24655l(f166124c);
        long j3 = f166123b;
        this(c24655l, j3, 2 * j3);
    }

    public C24656m(C24655l c24655l, long j3, long j4) {
        super(j3, j4, "location");
        this.f166128a = c24655l;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m146025a(@Nullable Location location, @Nullable Location location2, long j3, long j4) {
        boolean zEquals;
        if (location2 == null) {
            return true;
        }
        if (location == null) {
            return false;
        }
        long time = location.getTime() - location2.getTime();
        boolean z2 = time > j3;
        boolean z3 = time < (-j3);
        boolean z4 = time > 0;
        if (z2) {
            return true;
        }
        if (z3) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z5 = accuracy > 0;
        boolean z6 = accuracy < 0;
        boolean z7 = ((long) accuracy) > j4;
        String provider = location.getProvider();
        String provider2 = location2.getProvider();
        if (provider == null) {
            zEquals = provider2 == null;
        } else {
            zEquals = provider.equals(provider2);
        }
        if (z6) {
            return true;
        }
        if (!z4 || z5) {
            return z4 && !z7 && zEquals;
        }
        return true;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.cache.DataCache
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean shouldUpdate(@NonNull Location location) {
        return f166127f.contains(location.getProvider()) && (this.mCachedData.isEmpty() || this.mCachedData.shouldUpdateData() || m146025a(location, (Location) this.mCachedData.getData(), this.f166128a.f166122a, 200L));
    }
}
