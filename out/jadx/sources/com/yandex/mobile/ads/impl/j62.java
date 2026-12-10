package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<String> f154081a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f154082b;

    public j62(@Nullable String str, @NotNull List clickTrackings) {
        Intrinsics.m151744j(clickTrackings, "clickTrackings");
        this.f154081a = clickTrackings;
        this.f154082b = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m137689a() {
        return this.f154082b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> m137690b() {
        return this.f154081a;
    }
}
