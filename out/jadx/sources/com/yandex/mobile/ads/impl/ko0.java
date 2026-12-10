package com.yandex.mobile.ads.impl;

import android.location.Location;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ko0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final go0 f154734a = new go0();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location m138295a(@NotNull List<? extends Location> locations) {
        Intrinsics.m151744j(locations, "locations");
        Location location = null;
        for (Location location2 : locations) {
            this.f154734a.getClass();
            if (go0.m136774a(location2, location)) {
                location = location2;
            }
        }
        return location;
    }
}
