package com.unity3d.ads.core.extensions;

import com.google.protobuf.Timestamp;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0003¨\u0006\u0005"}, m150671d2 = {"fromMillis", "Lcom/google/protobuf/Timestamp;", "millis", "", IronSourceConstants.EVENTS_DURATION, "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TimestampExtensionsKt {
    public static final long duration(long j3) {
        return System.nanoTime() - j3;
    }

    @NotNull
    public static final Timestamp fromMillis(long j3) {
        long j4 = 1000;
        Timestamp timestampBuild = Timestamp.newBuilder().setSeconds(j3 / j4).setNanos((int) ((j3 % j4) * ((long) 1000000))).build();
        Intrinsics.m151743i(timestampBuild, "newBuilder().setSeconds(…000000).toInt())).build()");
        return timestampBuild;
    }
}
