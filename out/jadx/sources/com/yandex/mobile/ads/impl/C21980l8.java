package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l8 */
/* JADX INFO: loaded from: classes11.dex */
public final class C21980l8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f155011a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21714h5 f155012b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22420s4 f155013c;

    @JvmOverloads
    public C21980l8(@NotNull C22113n8 adStateHolder, @NotNull C21714h5 playbackStateController, @NotNull C22420s4 adInfoStorage) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playbackStateController, "playbackStateController");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        this.f155011a = adStateHolder;
        this.f155012b = playbackStateController;
        this.f155013c = adInfoStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22420s4 m138493a() {
        return this.f155013c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22113n8 m138494b() {
        return this.f155011a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C21714h5 m138495c() {
        return this.f155012b;
    }
}
