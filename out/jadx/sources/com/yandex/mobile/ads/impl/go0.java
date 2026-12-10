package com.yandex.mobile.ads.impl;

import android.location.Location;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class go0 {

    /* JADX INFO: renamed from: a */
    private static final long f152867a = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: a */
    public static boolean m136774a(@NotNull Location updatedLocation, @Nullable Location location) {
        Intrinsics.m151744j(updatedLocation, "updatedLocation");
        if (location == null) {
            return true;
        }
        long time = updatedLocation.getTime() - location.getTime();
        long j3 = f152867a;
        boolean z2 = time > j3;
        boolean z3 = time < (-j3);
        boolean z4 = time > 0;
        int accuracy = (int) (updatedLocation.getAccuracy() - location.getAccuracy());
        boolean z5 = accuracy > 0;
        boolean z6 = accuracy < 0;
        boolean z7 = ((long) accuracy) > 200;
        boolean zM151739e = Intrinsics.m151739e(updatedLocation.getProvider(), location.getProvider());
        if (z2) {
            return true;
        }
        if (!z3) {
            if (z6) {
                return true;
            }
            if (z4 && !z5) {
                return true;
            }
            if (z4 && !z7 && zM151739e) {
                return true;
            }
        }
        return false;
    }
}
