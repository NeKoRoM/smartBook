package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class kc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f154578a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22421s5 f154579b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22880z9 f154580c;

    @JvmOverloads
    public kc1(@NotNull C22169o8 adStateHolder, @NotNull C22421s5 adPlayerEventsController, @NotNull C22880z9 adsLoaderPlaybackErrorConverter) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(adsLoaderPlaybackErrorConverter, "adsLoaderPlaybackErrorConverter");
        this.f154578a = adStateHolder;
        this.f154579b = adPlayerEventsController;
        this.f154580c = adsLoaderPlaybackErrorConverter;
    }

    /* JADX INFO: renamed from: a */
    public final void m138121a(@Nullable Exception exc) {
        c52 c52Var;
        bd1 bd1VarM139383c = this.f154578a.m139383c();
        tj0 tj0VarM134353d = bd1VarM139383c != null ? bd1VarM139383c.m134353d() : null;
        mi0 mi0VarM139378a = tj0VarM134353d != null ? this.f154578a.m139378a(tj0VarM134353d) : null;
        if (mi0VarM139378a == null || mi0.f155540b == mi0VarM139378a) {
            return;
        }
        if (exc != null) {
            this.f154580c.getClass();
            c52Var = C22880z9.m143528c(exc);
        } else {
            c52Var = new c52(c52.EnumC21389a.f150781D, new C21436cy());
        }
        this.f154579b.mo133983a(tj0VarM134353d, c52Var);
    }
}
