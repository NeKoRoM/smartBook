package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.av */
/* JADX INFO: loaded from: classes2.dex */
public final class C21296av {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<uw0> f150086a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<mw0> f150087b;

    public C21296av(@NotNull List<uw0> sdkLogs, @NotNull List<mw0> networkLogs) {
        Intrinsics.m151744j(sdkLogs, "sdkLogs");
        Intrinsics.m151744j(networkLogs, "networkLogs");
        this.f150086a = sdkLogs;
        this.f150087b = networkLogs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<mw0> m134100a() {
        return this.f150087b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<uw0> m134101b() {
        return this.f150086a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21296av)) {
            return false;
        }
        C21296av c21296av = (C21296av) obj;
        return Intrinsics.m151739e(this.f150086a, c21296av.f150086a) && Intrinsics.m151739e(this.f150087b, c21296av.f150087b);
    }

    public final int hashCode() {
        return this.f150087b.hashCode() + (this.f150086a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelLogsData(sdkLogs=" + this.f150086a + ", networkLogs=" + this.f150087b + ")";
    }
}
