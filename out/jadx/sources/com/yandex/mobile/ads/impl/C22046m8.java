package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C22046m8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f155401a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21771i5 f155402b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22481t4 f155403c;

    @JvmOverloads
    public C22046m8(@NotNull C22169o8 adStateHolder, @NotNull C21771i5 playbackStateController, @NotNull C22481t4 adInfoStorage) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playbackStateController, "playbackStateController");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        this.f155401a = adStateHolder;
        this.f155402b = playbackStateController;
        this.f155403c = adInfoStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22481t4 m138814a() {
        return this.f155403c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22169o8 m138815b() {
        return this.f155401a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C21771i5 m138816c() {
        return this.f155402b;
    }
}
