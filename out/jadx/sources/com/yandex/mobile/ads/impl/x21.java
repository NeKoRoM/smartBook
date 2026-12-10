package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class x21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s62 f160726a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c41 f160727b;

    public x21(@NotNull s62 videoEventController, @NotNull c41 nativeMediaContent) {
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        this.f160726a = videoEventController;
        this.f160727b = nativeMediaContent;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final y21 m142601a() {
        p51 p51VarM134710a = this.f160727b.m134710a();
        if (p51VarM134710a == null) {
            return null;
        }
        s62 s62Var = this.f160726a;
        return new y21(p51VarM134710a, s62Var, s62Var);
    }
}
